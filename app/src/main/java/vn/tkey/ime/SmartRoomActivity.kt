package vn.tkey.ime

// Phong go thu cho Tu dong dong mu, dua theo "Phong go thu" cua TKey (tuannvbg/TKey, GPL-3.0).

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.SystemClock
import android.text.Editable
import android.text.InputType
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextWatcher
import android.text.style.ForegroundColorSpan
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import vn.tkey.R
import vn.tkey.engine.Method

private class RoomLine(val target: String, val telex: String, val vni: String, val ms: String)

private val ROOM_LINES = listOf(
    RoomLine("Tiếng Việt", "Tiengs Vietj", "Tieng1 Viet5", "Tieng8 Viet9"),
    RoomLine("Yêu thương", "Yeu thuwowng", "Yeu thu7o7ng", "Yeu th[]ng"),
    RoomLine("Miền Nam", "Mienf Nam", "Mien2 Nam", "Mien5 Nam"),
    RoomLine("Hiểu biết", "Hieur biets", "Hieu3 biet1", "Hieu6 biet8"),
    RoomLine("Điều kiện", "Ddieuf kienj", "D9ieu2 kien5", "D0ieu5 kien9"),
    RoomLine("Chiều nay", "Chieuf nay", "Chieu2 nay", "Chieu5 nay"),
    RoomLine("Rượu nếp", "Ruouj neesp", "Ruou5 ne6p1", "Ruou9 ne38p"),
    RoomLine("Hươu cao cổ", "Huou cao coor", "Huou cao co63", "Huou cao co46"),
    RoomLine("Khuyên bảo", "Khuyen baor", "Khuyen bao3", "Khuyen bao6"),
    RoomLine("Xin chào", "Xin chaof", "Xin chao2", "Xin chao5")
)

private val ROOM_STYLES = listOf(Method.TELEX, Method.VNI, Method.MICROSOFT)
private val ROOM_STYLE_NAMES = listOf("Telex", "VNI", "Microsoft")

/** Phong go thu: bat Tu dong dong mu tam thoi, go 10 dong, cham diem tren 100. Ra ngoai van nhu cu. */
class SmartRoomActivity : Activity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(UiLanguage.wrap(newBase))
    }

    private lateinit var settings: KeyboardSettings
    private lateinit var startMethod: Method
    private var startAuto = false
    private var keepOn = false

    private lateinit var field: EditText
    private lateinit var progress: TextView
    private lateinit var good: TextView
    private lateinit var skip: TextView
    private lateinit var target: TextView
    private lateinit var keys: TextView
    private lateinit var lessonGroup: LinearLayout
    private lateinit var finishGroup: LinearLayout
    private lateinit var score: TextView
    private lateinit var summary: TextView
    private lateinit var message: TextView
    private lateinit var turnOn: TextView
    private val tabViews = ArrayList<TextView>()

    private var style = 0
    private var index = 0
    private var correct = 0
    private var correctChars = 0
    private var startedAt = 0L
    private var advancing = false

    private fun dark(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun bg() = if (dark()) 0xFF000000.toInt() else 0xFFF2F2F7.toInt()
    private fun card() = if (dark()) 0xFF1C1C1E.toInt() else Color.WHITE
    private fun ink() = if (dark()) Color.WHITE else 0xFF111114.toInt()
    private fun muted() = if (dark()) 0xFF98989F.toInt() else 0xFF6C6C70.toInt()
    private fun accent() = 0xFF4C84FF.toInt()
    private fun segmentBg() = if (dark()) 0xFF2C2C2E.toInt() else 0xFFE9E9EE.toInt()
    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius.toFloat()
    }

    private fun text(value: String, size: Float, color: Int = ink(), bold: Boolean = false) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.room_title)
        actionBar?.hide()
        settings = KeyboardSettings(this)
        startMethod = settings.method
        startAuto = settings.autoMarks
        style = ROOM_STYLES.indexOf(startMethod).takeIf { it >= 0 } ?: 0
        settings.method = ROOM_STYLES[style]
        settings.autoMarks = true

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg())
            isFillViewport = true
        }
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(32))
        }
        scroll.addView(column)
        setContentView(scroll)

        column.addView(text("\u2190", 26f, accent()).apply {
            gravity = Gravity.CENTER_VERTICAL
            minHeight = dp(44)
            isClickable = true
            setOnClickListener { finish() }
        })
        column.addView(text(getString(R.string.room_title), 30f, bold = true).apply { setPadding(dp(4), dp(4), 0, dp(8)) })
        column.addView(text(getString(R.string.room_intro), 14f, muted()))
        if (!startAuto) {
            column.addView(text(getString(R.string.room_trial_note), 13f, muted()).apply {
                setPadding(0, dp(8), 0, 0)
            })
        }

        val tabs = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        for (i in ROOM_STYLE_NAMES.indices) {
            val tab = tabView(ROOM_STYLE_NAMES[i]) { selectTab(i) }
            tabViews.add(tab)
            tabs.addView(tab, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(8) })
        }
        column.addView(tabs, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(12); bottomMargin = dp(8) })

        val cardBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(card(), dp(20))
            setPadding(dp(16), dp(14), dp(16), dp(16))
        }
        column.addView(cardBox, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })

        lessonGroup = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val head = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(44)
        }
        progress = text("", 14f, muted())
        good = text(getString(R.string.learn_good), 15f, 0xFF2E7D32.toInt(), bold = true).apply { visibility = View.GONE }
        skip = text(getString(R.string.room_skip), 15f, accent(), bold = true).apply {
            setPadding(dp(8), dp(8), dp(8), dp(8))
            isClickable = true
            setOnClickListener { next() }
        }
        head.addView(progress, LinearLayout.LayoutParams(0, -2, 1f))
        head.addView(good)
        head.addView(skip)
        lessonGroup.addView(head)
        lessonGroup.addView(text(getString(R.string.learn_type_this), 14f, muted()).apply { setPadding(0, dp(8), 0, 0) })
        target = text("", 34f, bold = true)
        lessonGroup.addView(target)
        keys = text("", 15f, muted()).apply { setPadding(0, dp(6), 0, dp(6)) }
        lessonGroup.addView(keys)
        field = EditText(this).apply {
            hint = getString(R.string.learn_field_hint)
            textSize = 26f
            setTextColor(ink())
            setHintTextColor(muted())
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            isSingleLine = true
            addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
                override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {
                    if (startedAt == 0L && (s?.length ?: 0) > 0) startedAt = SystemClock.elapsedRealtime()
                }
                override fun afterTextChanged(s: Editable?) = checkDone()
            })
        }
        lessonGroup.addView(field, LinearLayout.LayoutParams(-1, -2))
        cardBox.addView(lessonGroup)

        finishGroup = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
        }
        score = text("", 26f, accent(), bold = true)
        finishGroup.addView(score)
        summary = text("", 14f, muted()).apply { setPadding(0, dp(6), 0, dp(6)) }
        finishGroup.addView(summary)
        message = text("", 15f)
        finishGroup.addView(message)
        val buttons = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        buttons.addView(text(getString(R.string.room_again), 16f, Color.WHITE, bold = true).apply {
            gravity = Gravity.CENTER
            background = rounded(accent(), dp(12))
            setPadding(dp(20), dp(12), dp(20), dp(12))
            isClickable = true
            setOnClickListener { restart() }
        }, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(10) })
        turnOn = text(getString(R.string.room_turn_on_named, getString(R.string.smart_marks)), 16f, accent(), bold = true).apply {
            gravity = Gravity.CENTER
            background = rounded(segmentBg(), dp(12))
            setPadding(dp(20), dp(12), dp(20), dp(12))
            isClickable = true
            setOnClickListener {
                keepOn = true
                settings.autoMarks = true
                visibility = View.GONE
                message.text = ""
            }
        }
        buttons.addView(turnOn, LinearLayout.LayoutParams(-2, -2))
        finishGroup.addView(buttons, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(14) })
        cardBox.addView(finishGroup)

        refresh()
        field.postDelayed({ focusField() }, 250)
    }

    override fun onDestroy() {
        settings.method = startMethod
        settings.autoMarks = if (keepOn) true else startAuto
        super.onDestroy()
    }

    private fun tabView(name: String, onTap: () -> Unit) = TextView(this).apply {
        text = name
        textSize = 16f
        setTypeface(typeface, Typeface.BOLD)
        gravity = Gravity.CENTER
        setPadding(dp(18), dp(9), dp(18), dp(9))
        isClickable = true
        setOnClickListener { onTap() }
    }

    private fun imm() = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager

    private fun focusField() {
        field.requestFocus()
        imm().showSoftInput(field, 0)
    }

    private fun selectTab(i: Int) {
        if (style == i) return
        style = i
        settings.method = ROOM_STYLES[style]
        field.setText("")
        refresh()
        field.clearFocus()
        imm().hideSoftInputFromWindow(field.windowToken, 0)
        field.postDelayed({ focusField() }, 250)
    }

    private fun restart() {
        index = 0
        correct = 0
        correctChars = 0
        startedAt = 0L
        advancing = false
        field.setText("")
        refresh()
        focusField()
    }

    private fun checkDone() {
        val line = ROOM_LINES.getOrNull(index) ?: return
        if (advancing || field.text.toString().trim() != line.target) return
        advancing = true
        correct++
        correctChars += line.target.length
        good.visibility = View.VISIBLE
        skip.visibility = View.GONE
        field.postDelayed({
            advancing = false
            index++
            field.setText("")
            refresh()
        }, 500)
    }

    private fun next() {
        if (advancing) return
        index++
        field.setText("")
        refresh()
    }

    private fun refresh() {
        for (i in tabViews.indices) {
            val on = i == style
            tabViews[i].background = rounded(if (on) accent() else segmentBg(), dp(10))
            tabViews[i].setTextColor(if (on) Color.WHITE else ink())
        }

        val line = ROOM_LINES.getOrNull(index)
        if (line == null) {
            lessonGroup.visibility = View.GONE
            finishGroup.visibility = View.VISIBLE
            val points = correct * 100 / ROOM_LINES.size
            val seconds = if (startedAt == 0L) 0 else ((SystemClock.elapsedRealtime() - startedAt) / 1000).toInt()
            val wordsPerMinute = if (seconds > 0) (correctChars / 5.0 * 60 / seconds).toInt() else 0
            score.text = getString(R.string.room_result, points)
            summary.text = getString(R.string.room_summary, correct, ROOM_LINES.size, seconds, wordsPerMinute)
            message.text = if (startAuto || keepOn) "" else getString(R.string.room_like_msg)
            turnOn.visibility = if (startAuto || keepOn) View.GONE else View.VISIBLE
            return
        }
        lessonGroup.visibility = View.VISIBLE
        finishGroup.visibility = View.GONE
        good.visibility = View.GONE
        skip.visibility = View.VISIBLE
        progress.text = "${index + 1} / ${ROOM_LINES.size}"
        target.text = line.target
        val pressed = when (style) {
            1 -> line.vni
            2 -> line.ms
            else -> line.telex
        }
        val label = getString(R.string.learn_keys) + ": "
        keys.text = SpannableStringBuilder(label + pressed).apply {
            setSpan(ForegroundColorSpan(accent()), label.length, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
    }
}
