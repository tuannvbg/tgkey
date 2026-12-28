package vn.tkey.ime

// Bai hoc dua theo man "Hoc go tieng Viet" cua TKey (tuannvbg/TKey, GPL-3.0), dua tren Vikey cua Tony Dinh.
// Co them kieu Microsoft (bo cuc Vietnamese cua Windows).

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.provider.Settings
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

/** Mot dong can go: chu can ra, va phim bam trong Telex, VNI va Microsoft. */
private class Lesson(val target: String, val telex: String, val vni: String, val ms: String)

private val LESSONS = listOf(
    Lesson("ă", "aw", "a8", "a1"), Lesson("â", "aa", "a6", "a2"), Lesson("ê", "ee", "e6", "e3"),
    Lesson("ô", "oo", "o6", "o4"), Lesson("ơ", "ow", "o7", "]"), Lesson("ư", "uw", "u7", "["),
    Lesson("đ", "dd", "d9", "d0"),
    Lesson("má", "mas", "ma1", "ma8"), Lesson("mà", "maf", "ma2", "ma5"), Lesson("mả", "mar", "ma3", "ma6"),
    Lesson("mã", "max", "ma4", "ma7"), Lesson("mạ", "maj", "ma5", "ma9"),
    Lesson("tiếng", "tieengs", "tie6ng1", "tie38ng"), Lesson("Việt", "Vieetj", "Vie6t5", "Vie39t"),
    Lesson("Việt Nam", "Vieetj Nam", "Vie6t5 Nam", "Vie39t Nam"), Lesson("đường", "dduwowngf", "d9u7o7ng2", "d0[]ng5"),
    Lesson("Xin chào", "Xin chaof", "Xin chao2", "Xin chao5"), Lesson("Cảm ơn", "Carm own", "Ca3m o7n", "Ca6m ]n"),
    Lesson("Chúc mừng năm mới", "Chucs muwngf nawm mowis", "Chuc1 mu7ng2 na8m mo7i1", "Chuc8 m[ng5 na1m m]i8")
)

private val STYLES = listOf(Method.TELEX, Method.VNI, Method.MICROSOFT)
private val STYLE_NAMES = listOf("Telex", "VNI", "Microsoft")

/** Hoc go Telex, VNI hoac Microsoft: go tung dong, phim can bam hien ngay duoi dong do. */
class TypingLessonActivity : Activity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(UiLanguage.wrap(newBase))
    }

    private lateinit var settings: KeyboardSettings
    private lateinit var startMethod: Method
    private var startAuto = false
    private lateinit var field: EditText
    private lateinit var progress: TextView
    private lateinit var good: TextView
    private lateinit var clear: TextView
    private lateinit var target: TextView
    private lateinit var keys: TextView
    private lateinit var lessonGroup: LinearLayout
    private lateinit var finishGroup: LinearLayout
    private lateinit var result: TextView
    private lateinit var message: TextView
    private lateinit var marks: TextView
    private lateinit var tones: TextView
    private val tabViews = ArrayList<TextView>()

    private var style = 0
    private var index = 0
    private var cleared = 0
    private var usedClear = false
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
        title = getString(R.string.learn_title)
        actionBar?.hide()
        settings = KeyboardSettings(this)
        startMethod = settings.method
        startAuto = settings.autoMarks
        settings.autoMarks = false
        style = STYLES.indexOf(startMethod).takeIf { it >= 0 } ?: 0
        settings.method = STYLES[style]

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
        column.addView(text(getString(R.string.learn_title), 30f, bold = true).apply { setPadding(dp(4), dp(4), 0, dp(8)) })
        column.addView(text(getString(R.string.learn_intro), 14f, muted()))

        val tabs = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        for (i in STYLE_NAMES.indices) {
            val tab = tabView(STYLE_NAMES[i]) { selectTab(i) }
            tabViews.add(tab)
            tabs.addView(tab, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(8) })
        }
        column.addView(tabs, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(12); bottomMargin = dp(8) })

        column.addView(text(getString(R.string.learn_standard_note), 13f, muted()))

        val current = Settings.Secure.getString(contentResolver, Settings.Secure.DEFAULT_INPUT_METHOD)
        if (current?.startsWith(packageName) != true) {
            column.addView(text(getString(R.string.learn_need_tkey), 14f, 0xFFFF453A.toInt()).apply {
                setPadding(0, dp(8), 0, 0)
            })
        }

        val cardBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(card(), dp(20))
            setPadding(dp(16), dp(14), dp(16), dp(16))
        }
        column.addView(cardBox, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) })

        lessonGroup = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val head = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(44)
        }
        progress = text("", 14f, muted())
        good = text(getString(R.string.learn_good), 15f, 0xFF2E7D32.toInt(), bold = true).apply { visibility = View.GONE }
        clear = text(getString(R.string.learn_again), 15f, accent(), bold = true).apply {
            setPadding(dp(8), dp(8), dp(8), dp(8))
            isClickable = true
            setOnClickListener {
                if (!usedClear) cleared++
                usedClear = true
                field.setText("")
                focusField()
            }
        }
        head.addView(progress, LinearLayout.LayoutParams(0, -2, 1f))
        head.addView(good)
        head.addView(clear)
        lessonGroup.addView(head)
        lessonGroup.addView(text(getString(R.string.learn_type_this), 14f, muted()).apply { setPadding(0, dp(8), 0, 0) })
        target = text("", 34f, bold = true)
        lessonGroup.addView(target)
        keys = text("", 17f, muted()).apply { setPadding(0, dp(6), 0, dp(6)) }
        lessonGroup.addView(keys)
        field = EditText(this).apply {
            hint = getString(R.string.learn_field_hint)
            textSize = 26f
            setTextColor(ink())
            setHintTextColor(muted())
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            privateImeOptions = "vn.tkey.lesson"
            isSingleLine = true
            addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
                override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
                override fun afterTextChanged(s: Editable?) = checkDone()
            })
        }
        lessonGroup.addView(field, LinearLayout.LayoutParams(-1, -2))
        cardBox.addView(lessonGroup)

        finishGroup = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
        }
        finishGroup.addView(text(getString(R.string.learn_finish), 20f, bold = true))
        result = text("", 18f, accent(), bold = true).apply { setPadding(0, dp(8), 0, dp(4)) }
        finishGroup.addView(result)
        message = text("", 15f)
        finishGroup.addView(message)
        val buttons = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        buttons.addView(text(getString(R.string.learn_restart), 16f, Color.WHITE, bold = true).apply {
            gravity = Gravity.CENTER
            background = rounded(accent(), dp(12))
            setPadding(dp(20), dp(12), dp(20), dp(12))
            isClickable = true
            setOnClickListener { restart() }
        }, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(10) })
        buttons.addView(text(getString(R.string.smart_room_btn), 16f, accent(), bold = true).apply {
            gravity = Gravity.CENTER
            background = rounded(segmentBg(), dp(12))
            setPadding(dp(20), dp(12), dp(20), dp(12))
            isClickable = true
            setOnClickListener {
                startActivity(Intent(this@TypingLessonActivity, SmartRoomActivity::class.java))
                finish()
            }
        })
        finishGroup.addView(buttons, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(14) })
        cardBox.addView(finishGroup)

        column.addView(text(getString(R.string.learn_marks), 18f, bold = true).apply { setPadding(0, dp(18), 0, dp(4)) })
        marks = text("", 14f).apply { typeface = Typeface.MONOSPACE }
        column.addView(marks)
        column.addView(text(getString(R.string.learn_tones), 18f, bold = true).apply { setPadding(0, dp(14), 0, dp(4)) })
        tones = text("", 14f).apply { typeface = Typeface.MONOSPACE }
        column.addView(tones)

        refresh()
        field.postDelayed({ focusField() }, 250)
    }

    override fun onDestroy() {
        settings.method = startMethod
        settings.autoMarks = startAuto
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

    /** Ban phim doc kieu go khi bat dau mot o nhap: an roi hien lai de no dung kieu moi. */
    private fun restartInput() {
        field.clearFocus()
        imm().hideSoftInputFromWindow(field.windowToken, 0)
        field.postDelayed({ focusField() }, 250)
    }

    private fun selectTab(i: Int) {
        if (style == i) return
        style = i
        settings.method = STYLES[style]
        field.setText("")
        refresh()
        restartInput()
    }

    private fun restart() {
        index = 0
        cleared = 0
        usedClear = false
        advancing = false
        field.setText("")
        refresh()
        focusField()
    }

    private fun checkDone() {
        val lesson = LESSONS.getOrNull(index) ?: return
        if (advancing || field.text.toString().trim() != lesson.target) return
        advancing = true
        good.visibility = View.VISIBLE
        clear.visibility = View.GONE
        field.postDelayed({
            advancing = false
            usedClear = false
            index++
            field.setText("")
            refresh()
        }, 600)
    }

    private fun refresh() {
        for (i in tabViews.indices) {
            val on = i == style
            tabViews[i].background = rounded(if (on) accent() else segmentBg(), dp(10))
            tabViews[i].setTextColor(if (on) Color.WHITE else ink())
        }

        marks.text = when (style) {
            1 -> "a6 = \u00E2   e6 = \u00EA   o6 = \u00F4\na8 = \u0103   o7 = \u01A1   u7 = \u01B0   d9 = \u0111"
            2 -> "a1 = \u0103   a2 = \u00E2   e3 = \u00EA   o4 = \u00F4\n[ = \u01B0   ] = \u01A1   d0 = \u0111"
            else -> "aa = \u00E2   ee = \u00EA   oo = \u00F4\naw = \u0103   ow = \u01A1   uw = \u01B0   dd = \u0111"
        }
        tones.text = when (style) {
            1 -> "1 = \u00E1   2 = \u00E0   3 = \u1EA3   4 = \u00E3   5 = \u1EA1"
            2 -> "8 = \u00E1   5 = \u00E0   6 = \u1EA3   7 = \u00E3   9 = \u1EA1"
            else -> "s = \u00E1   f = \u00E0   r = \u1EA3   x = \u00E3   j = \u1EA1"
        }

        val lesson = LESSONS.getOrNull(index)
        if (lesson == null) {
            lessonGroup.visibility = View.GONE
            finishGroup.visibility = View.VISIBLE
            result.text = getString(R.string.learn_result, LESSONS.size - cleared, LESSONS.size)
            message.text = getString(if (cleared == 0) R.string.learn_msg_top else R.string.learn_msg_ok)
            return
        }
        lessonGroup.visibility = View.VISIBLE
        finishGroup.visibility = View.GONE
        good.visibility = View.GONE
        clear.visibility = View.VISIBLE
        progress.text = getString(R.string.learn_progress, index + 1, LESSONS.size)
        target.text = lesson.target
        val pressed = when (style) {
            1 -> lesson.vni
            2 -> lesson.ms
            else -> lesson.telex
        }
        val label = getString(R.string.learn_keys) + ": "
        keys.text = SpannableStringBuilder(label + pressed).apply {
            setSpan(ForegroundColorSpan(accent()), label.length, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
    }
}
