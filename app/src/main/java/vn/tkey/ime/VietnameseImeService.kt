package vn.tkey.ime

import android.content.Intent
import android.inputmethodservice.InputMethodService
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.text.InputType
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.LinearLayout
import vn.tkey.R
import vn.tkey.engine.Method
import vn.tkey.engine.VietnameseEngine

class VietnameseImeService : InputMethodService() {

    private val settings by lazy { KeyboardSettings(this) }

    private var method = Method.TELEX
    private var engine = VietnameseEngine(method)
    private var literal = false
    private var upper = false
    private var composingEnd: Int? = null
    private var cursor: Int? = null

    override fun onStartInput(info: EditorInfo?, restarting: Boolean) {
        super.onStartInput(info, restarting)
        method = settings.method
        rebuildEngine()
        cursor = info?.initialSelEnd?.takeIf { it >= 0 }
        val type = info?.inputType ?: 0
        val variation = type and InputType.TYPE_MASK_VARIATION
        literal = (type and InputType.TYPE_MASK_CLASS) != InputType.TYPE_CLASS_TEXT ||
            variation in setOf(
                InputType.TYPE_TEXT_VARIATION_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
                InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS,
                InputType.TYPE_TEXT_VARIATION_URI
            )
        upper = false
    }

    override fun onFinishInput() {
        resetWord()
        cursor = null
        super.onFinishInput()
    }

    /** Sau khi nguoi dung doi cai dat va quay lai, ban phim nap lai ngay. */
    override fun onWindowShown() {
        super.onWindowShown()
        if (settings.method != method) {
            method = settings.method
            currentInputConnection?.finishComposingText()
            rebuildEngine()
            setInputView(onCreateInputView())
        } else if (!engine.text.isEmpty()) {
            // Giu nguyen tu dang go, chi cap nhat hai cong tac.
            rebuildEngine(keepWord = true)
        }
    }

    override fun onUpdateSelection(
        oldStart: Int, oldEnd: Int, start: Int, end: Int,
        candidatesStart: Int, candidatesEnd: Int
    ) {
        super.onUpdateSelection(oldStart, oldEnd, start, end, candidatesStart, candidatesEnd)
        cursor = end.takeIf { it >= 0 }
        if (engine.text.isNotEmpty() &&
            (start != end || candidatesEnd < 0 || end != candidatesEnd)
        ) {
            currentInputConnection?.finishComposingText()
            resetWord()
        }
    }

    override fun onCreateInputView(): View {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }

        fun row() = LinearLayout(this).also { box.addView(it) }

        fun key(row: LinearLayout, label: CharSequence, weight: Float = 1f, press: () -> Unit) {
            row.addView(Button(this).apply {
                text = label
                isAllCaps = false
                minWidth = 0
                minimumWidth = 0
                setPadding(0, 0, 0, 0)
                setOnClickListener { tap(); press() }
            }, LinearLayout.LayoutParams(0, -2, weight))
        }

        for (line in listOf("1234567890", "qwertyuiop", "asdfghjkl", "zxcvbnm")) {
            val r = row()
            for (c in line) key(r, if (upper) c.uppercase() else c.toString()) {
                put(if (upper) c.uppercaseChar() else c)
            }
        }

        val bottom = row()
        key(bottom, getString(if (method == Method.TELEX) R.string.method_telex else R.string.method_vni), 1.5f) {
            currentInputConnection?.finishComposingText()
            method = if (method == Method.TELEX) Method.VNI else Method.TELEX
            settings.method = method
            resetWord()
            setInputView(onCreateInputView())
        }
        key(bottom, "⇧") { upper = !upper; setInputView(onCreateInputView()) }
        key(bottom, ",", 0.8f) { put(',') }
        key(bottom, getString(R.string.key_space), 2f) { put(' ') }
        key(bottom, ".", 0.8f) { put('.') }
        key(bottom, "⌫", 1.2f) { backspace() }
        key(bottom, "↵") {
            currentInputConnection?.finishComposingText()
            resetWord()
            if (!sendDefaultEditorAction(true)) sendKeyChar('\n')
        }
        key(bottom, "⚙", 0.9f) {
            currentInputConnection?.finishComposingText()
            resetWord()
            startActivity(Intent(this@VietnameseImeService, SettingsActivity::class.java))
        }
        return box
    }

    private fun rebuildEngine(keepWord: Boolean = false) {
        val word = if (keepWord) engine.text else ""
        engine = VietnameseEngine(
            method,
            validate = settings.validation,
            englishDetection = settings.englishDetection
        )
        if (word.isNotEmpty()) {
            for (c in word) engine.feed(c)
            composingEnd = cursor?.let { it + word.length } ?: composingEnd
        } else {
            composingEnd = null
        }
    }

    private fun resetWord() {
        engine.reset()
        composingEnd = null
    }

    private fun tap() {
        if (!settings.vibrate) return
        val vibrator = getSystemService(Vibrator::class.java) ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(12, VibrationEffect.DEFAULT_AMPLITUDE))
        }
    }

    private fun put(c: Char) {
        val ic = currentInputConnection ?: return
        if (literal || !c.isLetterOrDigit()) {
            ic.finishComposingText()
            resetWord()
            ic.commitText(c.toString(), 1)
            return
        }
        val before = engine.text.length
        val next = engine.feed(c)
        composingEnd = (composingEnd ?: cursor)?.let { it - before + next.length }
        if (!ic.setComposingText(next, 1)) resetWord()
    }

    private fun backspace() {
        val ic = currentInputConnection ?: return
        val oldLength = engine.text.length
        val restored = engine.undo()
        if (restored != null) {
            composingEnd = composingEnd?.let { it - oldLength + restored.length }
            if (!ic.setComposingText(restored, 1)) resetWord()
            if (restored.isEmpty()) {
                ic.finishComposingText()
                resetWord()
            }
            return
        }
        if (!ic.getSelectedText(0).isNullOrEmpty()) {
            ic.commitText("", 1)
            return
        }
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N ||
            !ic.deleteSurroundingTextInCodePoints(1, 0)
        ) {
            val tail = ic.getTextBeforeCursor(2, 0)?.toString().orEmpty()
            val count = if (tail.length == 2 && Character.isSurrogatePair(tail[0], tail[1])) 2 else 1
            ic.deleteSurroundingText(count, 0)
        }
    }
}
