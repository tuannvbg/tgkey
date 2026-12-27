package vn.tkey.ime

import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.inputmethodservice.InputMethodService
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.os.VibrationEffect
import android.os.Vibrator
import android.text.InputType
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.AbsListView
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView
import vn.tkey.R
import vn.tkey.engine.Method
import vn.tkey.engine.VietnameseEngine

class VietnameseImeService : InputMethodService() {

    private val settings by lazy { KeyboardSettings(this) }
    private val provider by lazy { VietnameseSuggestionProvider(this) }
    private val spell by lazy { VietnameseSpellCorrector(provider) }
    private val ui = Handler(Looper.getMainLooper())

    private var method = Method.TELEX
    private var engine = VietnameseEngine(method)
    private var literal = false
    private var upper = false
    private var capsLock = false
    private var lastShiftTap = 0L
    private var shiftKey: TextView? = null
    private var symbols = false
    private var composingEnd: Int? = null
    private var cursor: Int? = null
    private var lastWord = ""
    private var repeatTask: Runnable? = null

    // emoji: bang emoji (panel), che do tim emoji (search)
    private var emojiPanel = false
    private var emojiSearch = false
    private var emojiGroup = 0
    private var searchText = ""
    private val recents by lazy { EmojiRecents(this) }
    private var searchQueryView: TextView? = null
    private var searchResultsBox: LinearLayout? = null

    private val letterKeys = ArrayList<Pair<TextView, Char>>()
    private val slots = ArrayList<TextView>()
    private val pending = ArrayList<String>()

    override fun onCreate() {
        super.onCreate()
        val app = applicationContext
        Thread { EmojiStore.load(app) }.start()
    }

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
        capsLock = false
        lastWord = ""
        if (emojiPanel || emojiSearch) {
            emojiPanel = false
            emojiSearch = false
            searchText = ""
            setInputView(onCreateInputView())
        }
        updateSuggestions()
    }

    override fun onFinishInput() {
        resetWord()
        cursor = null
        super.onFinishInput()
    }

    override fun onWindowShown() {
        super.onWindowShown()
        if (settings.method != method) {
            method = settings.method
            currentInputConnection?.finishComposingText()
            rebuildEngine()
            setInputView(onCreateInputView())
        } else if (!engine.text.isEmpty()) {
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

    // ---------------------------------------------------------------- giao dien

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    private fun isNight(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES

    private fun shape(color: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(7).toFloat()
    }

    private fun keyBackground(special: Boolean): StateListDrawable {
        val night = isNight()
        val normal = if (special) {
            if (night) 0xFF2B2B30.toInt() else 0xFFC9CDD4.toInt()
        } else {
            if (night) 0xFF3A3A40.toInt() else Color.WHITE
        }
        val pressed = if (night) 0xFF5A5A62.toInt() else 0xFFB4B9C2.toInt()
        return StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_pressed), shape(pressed))
            addState(intArrayOf(), shape(normal))
        }
    }

    private fun textColor(): Int = if (isNight()) Color.WHITE else 0xFF1B1B1F.toInt()

    private fun newRow(box: LinearLayout): LinearLayout {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        box.addView(row, LinearLayout.LayoutParams(-1, -2))
        return row
    }

    private fun spacer(row: LinearLayout, weight: Float) {
        row.addView(View(this), LinearLayout.LayoutParams(0, 1, weight))
    }

    private fun makeKey(label: String, special: Boolean = false, size: Float = 20f, onTap: () -> Unit): TextView {
        val tv = TextView(this)
        tv.text = label
        tv.gravity = Gravity.CENTER
        tv.textSize = size
        tv.setTextColor(textColor())
        tv.background = keyBackground(special)
        tv.isClickable = true
        tv.setOnClickListener {
            tap()
            onTap()
            updateSuggestions()
        }
        return tv
    }

    private fun addKey(row: LinearLayout, key: View, weight: Float, heightDp: Int = 46) {
        val lp = LinearLayout.LayoutParams(0, dp(heightDp), weight)
        lp.setMargins(dp(2), dp(3), dp(2), dp(3))
        row.addView(key, lp)
    }

    private fun caseOf(c: Char): Char = if (upper) c.uppercaseChar() else c

    private fun refreshCase() {
        for ((tv, c) in letterKeys) tv.text = caseOf(c).toString()
        shiftKey?.let {
            it.text = if (capsLock) "\u21EA" else "\u21E7"
            it.background = keyBackground(special = !upper)
        }
    }

    /** Bam mot lan: viet hoa mot chu. Bam hai lan lien tiep: khoa chu hoa (Caps Lock). */
    private fun onShiftTap() {
        val now = SystemClock.uptimeMillis()
        val doubleTap = now - lastShiftTap < 400
        lastShiftTap = now
        when {
            capsLock -> {
                capsLock = false
                upper = false
            }
            doubleTap && upper -> capsLock = true
            else -> upper = !upper
        }
        refreshCase()
    }

    private fun letterRow(box: LinearLayout, chars: String, indent: Float = 0f) {
        val row = newRow(box)
        if (indent > 0f) spacer(row, indent)
        for (c in chars) {
            val key = makeKey(caseOf(c).toString()) {
                put(caseOf(c))
                if (upper && !capsLock) {
                    upper = false
                    refreshCase()
                }
            }
            letterKeys.add(Pair(key, c))
            addKey(row, key, 1f)
        }
        if (indent > 0f) spacer(row, indent)
    }

    private fun symbolRow(box: LinearLayout, chars: String) {
        val row = newRow(box)
        for (c in chars) addKey(row, makeKey(c.toString()) { putLiteral(c) }, 1f)
    }

    private fun backspaceKey(): TextView {
        val key = makeKey("\u232B", special = true, size = 18f) { }
        key.setOnClickListener(null)
        key.setOnTouchListener { v, ev ->
            when (ev.action) {
                MotionEvent.ACTION_DOWN -> {
                    v.isPressed = true
                    tap()
                    backspace()
                    updateSuggestions()
                    val task = object : Runnable {
                        override fun run() {
                            backspace()
                            updateSuggestions()
                            ui.postDelayed(this, 45)
                        }
                    }
                    repeatTask = task
                    ui.postDelayed(task, 380)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    v.isPressed = false
                    stopRepeat()
                }
            }
            true
        }
        return key
    }

    private fun stopRepeat() {
        repeatTask?.let { ui.removeCallbacks(it) }
        repeatTask = null
    }

    private fun methodLabel(): String = when (method) {
        Method.TELEX -> "Telex"
        Method.VNI -> "VNI"
        Method.MICROSOFT_WINDOWS -> "MS-W"
        Method.MICROSOFT_UNIKEY -> "MS-U"
    }

    private fun enterKey(): TextView = makeKey("\u21B5", special = true, size = 20f) {
        if (emojiSearch) {
            closeEmoji()
        } else {
            currentInputConnection?.finishComposingText()
            resetWord()
            lastWord = ""
            if (!sendDefaultEditorAction(true)) sendKeyChar('\n')
        }
    }

    override fun onCreateInputView(): View {
        letterKeys.clear()
        slots.clear()
        pending.clear()

        if (emojiPanel) return buildEmojiPanel()

        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setBackgroundColor(if (isNight()) 0xFF1F1F23.toInt() else 0xFFE8EAEE.toInt())
        box.setPadding(dp(3), dp(2), dp(3), dp(4))

        val strip = newRow(box)
        if (emojiSearch) {
            buildSearchStrip(strip)
        } else {
        for (i in 0 until 3) {
            val tv = TextView(this)
            tv.gravity = Gravity.CENTER
            tv.textSize = 17f
            tv.maxLines = 1
            tv.setTextColor(textColor())
            tv.isClickable = true
            tv.setOnClickListener { pickSuggestion(i) }
            slots.add(tv)
            strip.addView(tv, LinearLayout.LayoutParams(0, dp(40), 1f))
        }
        val gear = TextView(this)
        gear.text = "\u2699"
        gear.gravity = Gravity.CENTER
        gear.textSize = 20f
        gear.setTextColor(textColor())
        gear.isClickable = true
        gear.setOnClickListener {
            currentInputConnection?.finishComposingText()
            resetWord()
            val open = Intent(this, SettingsActivity::class.java)
            open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(open)
        }
        strip.addView(gear, LinearLayout.LayoutParams(0, dp(40), 0.5f))
        }

        val digits = newRow(box)
        for (c in "1234567890") {
            addKey(digits, makeKey(c.toString(), size = 16f) { put(c) }, 1f, 40)
        }

        if (!symbols) {
            letterRow(box, "qwertyuiop")
            letterRow(box, "asdfghjkl", indent = 0.5f)

            val r3 = newRow(box)
            val shift = makeKey("\u21E7", special = true, size = 20f) { onShiftTap() }
            shiftKey = shift
            addKey(r3, shift, 1.4f)
            for (c in "zxcvbnm") {
                val key = makeKey(caseOf(c).toString()) {
                    put(caseOf(c))
                    if (upper && !capsLock) {
                        upper = false
                        refreshCase()
                    }
                }
                letterKeys.add(Pair(key, c))
                addKey(r3, key, 1f)
            }
            addKey(r3, backspaceKey(), 1.4f)
            refreshCase()

            val bottom = newRow(box)
            addKey(bottom, makeKey("?123", special = true, size = 14f) {
                currentInputConnection?.finishComposingText()
                resetWord()
                symbols = true
                setInputView(onCreateInputView())
            }, 1.3f)
            addKey(bottom, makeKey(methodLabel(), special = true, size = 14f) {
                currentInputConnection?.finishComposingText()
                resetWord()
                method = Method.values()[(method.ordinal + 1) % Method.values().size]
                settings.method = method
                rebuildEngine()
                setInputView(onCreateInputView())
            }, 1.3f)
            addKey(bottom, makeKey("\uD83D\uDE0A", special = true, size = 18f) { openEmojiPanel() }, 1f)
            addKey(bottom, makeKey(",") { putLiteral(',') }, 0.8f)
            addKey(bottom, makeKey(getString(R.string.key_space), size = 15f) { put(' ') }, 3.2f)
            addKey(bottom, makeKey(".") { putLiteral('.') }, 0.8f)
            addKey(bottom, enterKey(), 1.3f)
        } else {
            symbolRow(box, "@#\$%&-+()/")
            val r3 = newRow(box)
            for (c in "*\"':;!?") addKey(r3, makeKey(c.toString()) { putLiteral(c) }, 1f)
            addKey(r3, backspaceKey(), 1.4f)
            val bottom = newRow(box)
            addKey(bottom, makeKey("ABC", special = true, size = 14f) {
                symbols = false
                setInputView(onCreateInputView())
            }, 1.3f)
            addKey(bottom, makeKey(",") { putLiteral(',') }, 0.8f)
            addKey(bottom, makeKey(getString(R.string.key_space), size = 15f) { put(' ') }, 3.6f)
            addKey(bottom, makeKey(".") { putLiteral('.') }, 0.8f)
            addKey(bottom, enterKey(), 1.3f)
        }

        updateSuggestions()
        return box
    }

    // ---------------------------------------------------------------- goi y

    private fun updateSuggestions() {
        pending.clear()
        if (!literal && slots.isNotEmpty()) {
            val word = engine.text
            if (word.isEmpty()) {
                if (lastWord.isNotEmpty()) pending.addAll(provider.nextWord(lastWord))
            } else {
                pending.add(word)
                spell.correct(word)?.let { if (it !in pending) pending.add(it) }
                for (s in provider.suggest(word)) if (s !in pending) pending.add(s)
            }
        }
        for (i in slots.indices) slots[i].text = pending.getOrNull(i) ?: ""
    }

    private fun pickSuggestion(index: Int) {
        val word = pending.getOrNull(index) ?: return
        val ic = currentInputConnection ?: return
        tap()
        ic.commitText(word + " ", 1)
        provider.learn(word)
        provider.learnPair(lastWord.ifEmpty { null }, word)
        lastWord = word
        engine.reset()
        composingEnd = null
        updateSuggestions()
    }

    // ---------------------------------------------------------------- go phim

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

    private fun putLiteral(c: Char) {
        if (emojiSearch) {
            searchPut(c)
            return
        }
        val ic = currentInputConnection ?: return
        ic.finishComposingText()
        resetWord()
        lastWord = ""
        ic.commitText(c.toString(), 1)
    }

    private fun put(c: Char) {
        if (emojiSearch) {
            searchPut(c)
            return
        }
        val ic = currentInputConnection ?: return
        if (literal || !c.isLetterOrDigit()) {
            val word = engine.text
            ic.finishComposingText()
            if (!literal && c == ' ' && word.length >= 2) {
                provider.learn(word)
                provider.learnPair(lastWord.ifEmpty { null }, word)
                lastWord = word
            } else if (c != ' ') {
                lastWord = ""
            }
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
        if (emojiSearch) {
            searchBackspace()
            return
        }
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

    // ---------------------------------------------------------------- emoji

    private fun openEmojiPanel() {
        currentInputConnection?.finishComposingText()
        resetWord()
        lastWord = ""
        emojiSearch = false
        emojiPanel = true
        setInputView(onCreateInputView())
    }

    private fun openEmojiSearch() {
        engine.reset()
        composingEnd = null
        searchText = ""
        emojiPanel = false
        emojiSearch = true
        setInputView(onCreateInputView())
    }

    private fun closeEmoji() {
        emojiPanel = false
        emojiSearch = false
        searchText = ""
        engine.reset()
        composingEnd = null
        setInputView(onCreateInputView())
    }

    private fun commitEmoji(emoji: String) {
        val ic = currentInputConnection ?: return
        tap()
        ic.commitText(emoji, 1)
        recents.add(emoji)
        lastWord = ""
        if (emojiSearch) closeEmoji()
    }

    private fun searchPut(c: Char) {
        if (c.isLetterOrDigit()) {
            engine.feed(c)
        } else {
            searchText += engine.text + c
            engine.reset()
        }
        refreshSearch()
    }

    private fun searchBackspace() {
        if (engine.undo() == null && searchText.isNotEmpty()) {
            searchText = searchText.dropLast(1)
        }
        refreshSearch()
    }

    private fun emojiTextView(emoji: String, sizeSp: Float): TextView {
        val tv = TextView(this)
        tv.text = emoji
        tv.gravity = Gravity.CENTER
        tv.textSize = sizeSp
        return tv
    }

    private fun buildSearchStrip(strip: LinearLayout) {
        val query = TextView(this)
        query.gravity = Gravity.CENTER_VERTICAL
        query.textSize = 16f
        query.maxLines = 1
        query.setPadding(dp(10), 0, dp(6), 0)
        query.setTextColor(textColor())
        searchQueryView = query
        strip.addView(query, LinearLayout.LayoutParams(0, dp(44), 1.1f))

        val scroll = HorizontalScrollView(this)
        scroll.isHorizontalScrollBarEnabled = false
        val results = LinearLayout(this)
        results.orientation = LinearLayout.HORIZONTAL
        scroll.addView(results, LinearLayout.LayoutParams(-2, -1))
        searchResultsBox = results
        strip.addView(scroll, LinearLayout.LayoutParams(0, dp(44), 2.4f))

        val close = TextView(this)
        close.text = "\u2715"
        close.gravity = Gravity.CENTER
        close.textSize = 18f
        close.setTextColor(textColor())
        close.isClickable = true
        close.setOnClickListener {
            tap()
            closeEmoji()
        }
        strip.addView(close, LinearLayout.LayoutParams(dp(40), dp(44)))

        refreshSearch()
    }

    private fun refreshSearch() {
        val queryView = searchQueryView ?: return
        val box = searchResultsBox ?: return
        val text = searchText + engine.text
        queryView.text = if (text.isEmpty()) "T\u00ECm emoji (Anh/Vi\u1EC7t)\u2026" else text
        queryView.alpha = if (text.isEmpty()) 0.5f else 1f

        val found: List<String> = if (text.isBlank()) {
            recents.list()
        } else {
            EmojiCore.search(EmojiStore.items, EmojiStore.extra, text).map { it.char }
        }

        box.removeAllViews()
        if (found.isEmpty() && text.isNotBlank()) {
            val none = TextView(this)
            none.text = if (EmojiStore.ready && EmojiStore.items.isEmpty()) {
                "Ch\u01B0a c\u00F3 d\u1EEF li\u1EC7u emoji"
            } else {
                "Kh\u00F4ng t\u00ECm th\u1EA5y"
            }
            none.gravity = Gravity.CENTER_VERTICAL
            none.textSize = 14f
            none.alpha = 0.6f
            none.setTextColor(textColor())
            box.addView(none, LinearLayout.LayoutParams(-2, -1))
            return
        }
        for (e in found.take(40)) {
            val tv = emojiTextView(e, 24f)
            tv.setOnClickListener { commitEmoji(e) }
            box.addView(tv, LinearLayout.LayoutParams(dp(44), -1))
        }
    }

    private fun emojiList(): List<String> =
        if (emojiGroup < 0) {
            recents.list()
        } else {
            EmojiStore.items.filter { it.group == emojiGroup }.map { it.char }
        }

    private fun buildEmojiPanel(): View {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setBackgroundColor(if (isNight()) 0xFF1F1F23.toInt() else 0xFFE8EAEE.toInt())
        box.setPadding(dp(3), dp(2), dp(3), dp(4))

        val tabsRow = newRow(box)
        addKey(tabsRow, makeKey("ABC", special = true, size = 14f) { closeEmoji() }, 1.3f, 44)

        val scroll = HorizontalScrollView(this)
        scroll.isHorizontalScrollBarEnabled = false
        val inner = LinearLayout(this)
        inner.orientation = LinearLayout.HORIZONTAL
        scroll.addView(inner, LinearLayout.LayoutParams(-2, -1))
        tabsRow.addView(scroll, LinearLayout.LayoutParams(0, dp(50), 6f))
        addKey(tabsRow, backspaceKey(), 1.3f, 44)

        val prefs = getSharedPreferences("tgkey_emoji", MODE_PRIVATE)
        var rows = prefs.getInt("grid_rows", 6).coerceIn(3, 6)
        val rowPicker = Spinner(this).apply {
            contentDescription = "Số hàng emoji"
            adapter = ArrayAdapter(this@VietnameseImeService, android.R.layout.simple_spinner_item,
                (3..6).map { "$it hàng emoji" }).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
            setSelection(rows - 3)
        }
        box.addView(rowPicker, LinearLayout.LayoutParams(-1, dp(36)))

        val note = TextView(this)
        note.gravity = Gravity.CENTER
        note.textSize = 15f
        note.setTextColor(textColor())
        note.alpha = 0.6f
        box.addView(note, LinearLayout.LayoutParams(-1, dp(216)))

        val grid = GridView(this)
        grid.numColumns = 8
        grid.stretchMode = GridView.STRETCH_COLUMN_WIDTH
        grid.setSelector(android.R.color.transparent)
        grid.isVerticalScrollBarEnabled = false
        box.addView(grid, LinearLayout.LayoutParams(-1, dp(216)))

        val tabViews = ArrayList<Pair<Int, TextView>>()
        val selectedColor = if (isNight()) 0xFF4A4A52.toInt() else 0xFFC9CDD4.toInt()

        fun showGroup() {
            for ((g, tv) in tabViews) {
                tv.background = if (g == emojiGroup) shape(selectedColor) else null
            }
            grid.numColumns = rows + 2
            val list = emojiList()
            val empty = list.isEmpty()
            note.visibility = if (empty) View.VISIBLE else View.GONE
            grid.visibility = if (empty) View.GONE else View.VISIBLE
            if (empty) {
                note.text = when {
                    emojiGroup < 0 -> "Ch\u01B0a c\u00F3 emoji d\u00F9ng g\u1EA7n \u0111\u00E2y"
                    !EmojiStore.ready -> "\u0110ang t\u1EA3i emoji\u2026"
                    else -> "Ch\u01B0a c\u00F3 d\u1EEF li\u1EC7u emoji"
                }
            } else {
                grid.adapter = EmojiAdapter(list, rows)
                grid.setSelection(0)
            }
        }

        val tabs = listOf(-2 to "\uD83D\uDD0D", -1 to "\uD83D\uDD52") +
            EmojiCore.GROUP_ICONS.mapIndexed { i, icon -> i to icon }
        for ((g, icon) in tabs) {
            val tv = emojiTextView(icon, 20f)
            tv.isClickable = true
            tv.setOnClickListener {
                tap()
                if (g == -2) {
                    openEmojiSearch()
                } else {
                    emojiGroup = g
                    showGroup()
                }
            }
            if (g != -2) tabViews.add(Pair(g, tv))
            inner.addView(tv, LinearLayout.LayoutParams(dp(44), dp(44)))
        }

        grid.setOnItemClickListener { _, _, position, _ ->
            emojiList().getOrNull(position)?.let { commitEmoji(it) }
        }
        rowPicker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val next = position + 3
                if (rows == next) return
                rows = next
                prefs.edit().putInt("grid_rows", rows).apply()
                showGroup()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        showGroup()
        return box
    }

    private inner class EmojiAdapter(private val data: List<String>, private val rows: Int) : BaseAdapter() {
        override fun getCount(): Int = data.size
        override fun getItem(position: Int): Any = data[position]
        override fun getItemId(position: Int): Long = position.toLong()
        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val tv = (convertView as? TextView) ?: TextView(this@VietnameseImeService).apply {
                gravity = Gravity.CENTER
                textSize = (42 - rows * 3).toFloat()
                layoutParams = AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(216) / rows)
            }
            tv.text = data[position]
            return tv
        }
    }
}
