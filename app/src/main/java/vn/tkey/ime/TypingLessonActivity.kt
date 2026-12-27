package vn.tkey.ime

// Bai hoc dua theo man "Hoc go tieng Viet" cua TKey (tuannvbg/TKey, GPL-3.0), dua tren Vikey cua Tony Dinh.

import android.app.Activity
import android.content.Context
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
import vn.tkey.engine.Method

/** Mot dong can go: chu can ra, va phim bam trong Telex va trong VNI. */
private class Lesson(val target: String, val telex: String, val vni: String)

private val LESSONS = listOf(
    Lesson("ă", "aw", "a8"), Lesson("â", "aa", "a6"), Lesson("ê", "ee", "e6"), Lesson("ô", "oo", "o6"),
    Lesson("ơ", "ow", "o7"), Lesson("ư", "uw", "u7"), Lesson("đ", "dd", "d9"),
    Lesson("má", "mas", "ma1"), Lesson("mà", "maf", "ma2"), Lesson("mả", "mar", "ma3"),
    Lesson("mã", "max", "ma4"), Lesson("mạ", "maj", "ma5"),
    Lesson("tiếng", "tieengs", "tie6ng1"), Lesson("Việt", "Vieetj", "Vie6t5"),
    Lesson("Việt Nam", "Vieetj Nam", "Vie6t5 Nam"), Lesson("đường", "dduwowngf", "d9u7o7ng2"),
    Lesson("Xin chào", "Xin chaof", "Xin chao2"), Lesson("Cảm ơn", "Carm own", "Ca3m o7n"),
    Lesson("Chúc mừng năm mới", "Chucs muwngf nawm mowis", "Chuc1 mu7ng2 na8m mo7i1")
)

/** Hoc go Telex hoac VNI: go tung dong, phim can bam hien ngay duoi dong do. */
class TypingLessonActivity : Activity() {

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
    private lateinit var tabTelex: TextView
    private lateinit var tabVni: TextView
    private lateinit var marks: TextView
    private lateinit var tones: TextView

    private var vni = false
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
        title = "Học gõ tiếng Việt"
        actionBar?.hide()
        settings = KeyboardSettings(this)
        startMethod = settings.method
        startAuto = settings.autoMarks
        settings.autoMarks = false
        vni = startMethod == Method.VNI
        settings.method = if (vni) Method.VNI else Method.TELEX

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

        column.addView(text("\u2039  Quay lại", 16f, accent()).apply {
            gravity = Gravity.CENTER_VERTICAL
            minHeight = dp(44)
            isClickable = true
            setOnClickListener { finish() }
        })
        column.addView(text("Học gõ tiếng Việt", 30f, bold = true).apply { setPadding(dp(4), dp(4), 0, dp(8)) })
        column.addView(text("Chọn kiểu gõ rồi gõ từng dòng. Các phím cần bấm hiện ngay bên dưới.", 14f, muted()))

        val tabs = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        tabTelex = tabView("Telex") { selectTab(false) }
        tabVni = tabView("VNI") { selectTab(true) }
        tabs.addView(tabTelex, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(8) })
        tabs.addView(tabVni, LinearLayout.LayoutParams(-2, -2))
        column.addView(tabs, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(12); bottomMargin = dp(8) })

        column.addView(text("Bài học dùng kiểu gõ chuẩn: TGKey tự đặt Kiểu gõ thành Telex hoặc VNI theo tab bạn chọn và tắt Tự đóng mũ, rồi trả lại khi bạn thoát.", 13f, muted()))

        val current = Settings.Secure.getString(contentResolver, Settings.Secure.DEFAULT_INPUT_METHOD)
        if (current?.startsWith(packageName) != true) {
            column.addView(text("Hãy chọn TGKey làm bàn phím (nút đổi bàn phím) để luyện gõ.", 14f, 0xFFFF453A.toInt()).apply {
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
        good = text("Tốt!", 15f, 0xFF2E7D32.toInt(), bold = true).apply { visibility = View.GONE }
        clear = text("Xóa", 15f, accent(), bold = true).apply {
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
        lessonGroup.addView(text("Hãy gõ", 14f, muted()).apply { setPadding(0, dp(8), 0, 0) })
        target = text("", 34f, bold = true)
        lessonGroup.addView(target)
        keys = text("", 17f, muted()).apply { setPadding(0, dp(6), 0, dp(6)) }
        lessonGroup.addView(keys)
        field = EditText(this).apply {
            hint = "Gõ vào đây"
            textSize = 26f
            setTextColor(ink())
            setHintTextColor(muted())
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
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
        finishGroup.addView(text("Hoàn thành!", 22f, bold = true))
        result = text("", 18f, accent(), bold = true).apply { setPadding(0, dp(8), 0, dp(4)) }
        finishGroup.addView(result)
        message = text("", 15f)
        finishGroup.addView(message)
        finishGroup.addView(text("Học lại từ đầu", 16f, Color.WHITE, bold = true).apply {
            gravity = Gravity.CENTER
            background = rounded(accent(), dp(12))
            setPadding(dp(20), dp(12), dp(20), dp(12))
            isClickable = true
            setOnClickListener { restart() }
        }, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(14) })
        cardBox.addView(finishGroup)

        column.addView(text("Dấu chữ", 18f, bold = true).apply { setPadding(0, dp(18), 0, dp(4)) })
        marks = text("", 14f).apply { typeface = Typeface.MONOSPACE }
        column.addView(marks)
        column.addView(text("Dấu thanh", 18f, bold = true).apply { setPadding(0, dp(14), 0, dp(4)) })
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

    /** TGKey doc kieu go khi bat dau mot o nhap: an roi hien lai de no dung kieu moi. */
    private fun restartInput() {
        field.clearFocus()
        imm().hideSoftInputFromWindow(field.windowToken, 0)
        field.postDelayed({ focusField() }, 250)
    }

    private fun selectTab(useVni: Boolean) {
        if (vni == useVni) return
        vni = useVni
        settings.method = if (vni) Method.VNI else Method.TELEX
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
        tabTelex.background = rounded(if (!vni) accent() else segmentBg(), dp(10))
        tabTelex.setTextColor(if (!vni) Color.WHITE else ink())
        tabVni.background = rounded(if (vni) accent() else segmentBg(), dp(10))
        tabVni.setTextColor(if (vni) Color.WHITE else ink())

        marks.text = if (vni) {
            "a6 = â   e6 = ê   o6 = ô\na8 = ă   o7 = ơ   u7 = ư   d9 = đ"
        } else {
            "aa = â   ee = ê   oo = ô\naw = ă   ow = ơ   uw = ư   dd = đ"
        }
        tones.text = if (vni) {
            "1 = á   2 = à   3 = ả   4 = ã   5 = ạ"
        } else {
            "s = á   f = à   r = ả   x = ã   j = ạ"
        }

        val lesson = LESSONS.getOrNull(index)
        if (lesson == null) {
            lessonGroup.visibility = View.GONE
            finishGroup.visibility = View.VISIBLE
            result.text = "${LESSONS.size - cleared} / ${LESSONS.size} dòng gõ đúng không cần xóa"
            message.text = if (cleared == 0) "Tuyệt vời! Bạn gõ chuẩn cả bài." else "Khá lắm! Học lại để gõ trọn không cần xóa."
            return
        }
        lessonGroup.visibility = View.VISIBLE
        finishGroup.visibility = View.GONE
        good.visibility = View.GONE
        clear.visibility = View.VISIBLE
        progress.text = "${index + 1} / ${LESSONS.size}"
        target.text = lesson.target
        val pressed = if (vni) lesson.vni else lesson.telex
        keys.text = SpannableStringBuilder("Phím: $pressed").apply {
            setSpan(ForegroundColorSpan(accent()), 6, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
    }
}
