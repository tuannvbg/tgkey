package vn.tkey.ime

import android.app.AlertDialog
import android.media.AudioManager
import android.media.ToneGenerator
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.animation.Keyframe
import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.graphics.Color
import android.graphics.Typeface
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
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextUtils
import android.text.style.StyleSpan
import android.widget.EditText
import android.widget.ScrollView
import android.view.Gravity
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.AbsListView
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import vn.tkey.R
import vn.tkey.engine.Method
import vn.tkey.engine.VietnameseEngine

/** Mot muc trong bang ghi chu, bo nho tam hoac go tat. */
private const val TOOL_NONE = 0
private const val TOOL_CALC = 1
private const val TOOL_TEXT = 2
private const val KIND_WORD = 0
private const val KIND_EMOJI = 1
private const val KIND_PHRASE = 2
private const val KIND_PHRASE_MID = 3
private const val KIND_VI = 4

private data class ToolItem(
    val key: String,
    val title: String,
    val detail: String?,
    val pinned: Boolean,
    val insert: String
)

private enum class ToolsInput { NOTE, SHORTCUT_ABBR, SHORTCUT_VALUE, SEARCH }

class VietnameseImeService : InputMethodService() {

    private val settings by lazy { KeyboardSettings(this) }

    private var spaceLabelWatched = false
    private val spaceLabelWatcher =
        android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if ((key == "space_label" || key == "key_scale")) setInputView(onCreateInputView())
        }

    private val provider by lazy { VietnameseSuggestionProvider(this) }
    private val shortcuts by lazy { Shortcuts(this) }
    private val notes by lazy { Notes(this) }
    private val excludedApps by lazy { ExcludedApps(this) }
    private val clips by lazy { Clips(this) }
    private val spell by lazy { VietnameseSpellCorrector(provider) }
    private val ui = Handler(Looper.getMainLooper())

    private var method = Method.TELEX
    private var engine = VietnameseEngine(method)
    private var literal = false
    private var rawType = 0
    /** O web, email hoac dia chi web: bat dau bang tieng Anh. */
    private var webField = false
    private var webEnglishNow = false

    private var effectiveEnglish: Boolean
        get() = if (webField) webEnglishNow else settings.englishMode
        set(value) {
            if (webField) webEnglishNow = value else settings.englishMode = value
        }
    private var clickTone: ToneGenerator? = null
    private var incognito = false
    private var noSuggest = false
    private var excludedNow = false
    private val appLanguages by lazy { AppLanguages(this) }
    private var lastPackage: String? = null
    private var baseEnglish: Boolean? = null
    private var upper = false
    private var capsLock = false
    private var lastShiftTap = 0L
    private var shiftKey: TextView? = null
    private var symbols = false
    private var symbolsPage = 0
    private var composingEnd: Int? = null
    private var cursor: Int? = null
    private var lastWord = ""

    // Tu chuyen Anh/Viet (theo TKey): chi chay khi cong tac bat; tat thi khong dung toi ngon ngu.
    private val autoSwitch = vn.tkey.engine.AutoSwitch()
    private val autoEnglishWord = StringBuilder()
    private var autoUndoUntil = 0L
    private var autoPrevEnglish = false
    private var repeatTask: Runnable? = null

    // emoji: bang emoji (panel), che do tim emoji (search)
    private var emojiPanel = false
    private var ctrlOn = false
    private var engineAuto = false
    private var engineModern = false
    private var engineFree = false
    private var engineQuick = ""
    private var statusView: TextView? = null
    private val hideStatus = Runnable { statusView?.visibility = View.INVISIBLE }
    private var ctrlKey: TextView? = null
    private var renderedRows = ""
    private var toolMode = TOOL_NONE
    private var selStart = 0
    private var selEnd = 0
    private var toolsPanel = false
    private var toolsTab = 0
    private var toolsQuery = ""
    private var toolsSortAz = false
    private var toolsSelected: String? = null
    private var toolsConfirmDelete = false
    private var toolsConfirmClear = false
    private var toolsInput: ToolsInput? = null
    private var toolsInputEdit: String? = null
    private var toolsAbbr = ""
    private var toolsText = ""
    private var toolsFieldView: TextView? = null
    private var lastClip = ""
    private var emojiSearch = false
    private var emojiGroup = 0
    private var searchText = ""
    private val recents by lazy { EmojiRecents(this) }
    private var searchQueryView: TextView? = null
    private var searchResultsBox: LinearLayout? = null

    private val letterKeys = ArrayList<Pair<TextView, Char>>()
    private val slots = ArrayList<TextView>()
    private val slotDividers = ArrayList<View>()
    private var festive: FestiveView? = null
    private var typingFx: TypingFxView? = null
    private var renderedFest = ""
    private val pending = ArrayList<String>()
    private val pendingKind = ArrayList<Int>()
    private val slotAnims = arrayOfNulls<ObjectAnimator>(3)
    private val recent = ArrayList<String>()
    private var hiddenRaw: String? = null
    private var hiddenSet: Set<String> = emptySet()
    private var stripLangPill: TextView? = null
    private var stripLangAnim: android.animation.ValueAnimator? = null
    private val collapsePillTask = Runnable { collapseLangPill() }

    override fun onCreate() {
        super.onCreate()
        Thread {
            try { applicationContext.assets.open("words_en.txt").bufferedReader().useLines { vn.tkey.engine.EnglishWords.load(it) } } catch (e: Throwable) { }
            try { applicationContext.assets.open("words_vn.txt").bufferedReader().useLines { vn.tkey.engine.EnglishWords.loadVn(it) } } catch (e: Throwable) { }
        }.start()
        val app = applicationContext
        Thread { EmojiStore.load(app) }.start()
        UserEmoji.init(app)
    }

    override fun onStartInput(info: EditorInfo?, restarting: Boolean) {
        super.onStartInput(info, restarting)
        method = settings.method
        rebuildEngine()
        cursor = info?.initialSelEnd?.takeIf { it >= 0 }
        autoEnglishWord.setLength(0)
        autoUndoUntil = 0L
        val type = info?.inputType ?: 0
        rawType = type
        val variation = type and InputType.TYPE_MASK_VARIATION
        val typeClass = type and InputType.TYPE_MASK_CLASS
        val isText = typeClass == InputType.TYPE_CLASS_TEXT ||
            (typeClass == 0 && (type and (InputType.TYPE_MASK_VARIATION or InputType.TYPE_MASK_FLAGS)) != 0)
        // Per-app typing language: apply the app's rule when the app changes, restore the user's choice after.
        val appPkg = info?.packageName
        if (appPkg != lastPackage) {
            lastPackage = appPkg
            val rule = if (appPkg == null || appPkg == packageName || excludedApps.has(appPkg)) null else appLanguages.get(appPkg)
            var languageChanged = false
            if (rule != null) {
                if (baseEnglish == null) baseEnglish = settings.englishMode
                val wantEnglish = rule == "en"
                if (settings.englishMode != wantEnglish) {
                    settings.englishMode = wantEnglish
                    languageChanged = true
                }
            } else {
                baseEnglish?.let { base ->
                    if (settings.englishMode != base) {
                        settings.englishMode = base
                        languageChanged = true
                    }
                    baseEnglish = null
                }
            }
            if (languageChanged) setInputView(onCreateInputView())
        }
        val wasWebField = webField
        webField = isText && variation in setOf(
            InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
            InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS,
            InputType.TYPE_TEXT_VARIATION_URI
        )
        if (!restarting || !wasWebField || !webField) {
            webEnglishNow = webField && (settings.webEnglish || settings.englishMode)
        }
        excludedNow = excludedApps.has(info?.packageName)
        literal = excludedNow || !isText || variation in setOf(
            InputType.TYPE_TEXT_VARIATION_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
        )
        incognito = settings.respectIncognito && info != null &&
            (info.imeOptions and EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0
        noSuggest = !settings.suggestInWeb && (type and InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS) != 0
        ctrlOn = false
        recent.clear()
        Idioms.load(this)
        Idioms.loadUser(this)
        upper = false
        capsLock = false
        lastWord = ""
        if (emojiPanel || emojiSearch || toolsPanel) {
            emojiPanel = false
            emojiSearch = false
            toolsPanel = false
            toolsInput = null
            toolsText = ""
            searchText = ""
            setInputView(onCreateInputView())
        }
        updateSuggestions()
    }

    private fun literalReason(): String {
        val cls = rawType and InputType.TYPE_MASK_CLASS
        val variation = rawType and InputType.TYPE_MASK_VARIATION
        return when {
            cls == InputType.TYPE_CLASS_TEXT && variation in setOf(
                InputType.TYPE_TEXT_VARIATION_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
                InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
            ) -> tr("\u00F4 m\u1EADt kh\u1EA9u")
            cls == InputType.TYPE_CLASS_NUMBER || cls == InputType.TYPE_CLASS_PHONE || cls == InputType.TYPE_CLASS_DATETIME ->
                tr("\u00F4 s\u1ED1 ho\u1EB7c \u0111i\u1EC7n tho\u1EA1i")
            else -> tr("\u00F4 nh\u1EADp th\u00F4 (kh\u00F4ng b\u1ECF d\u1EA5u)")
        }
    }

    override fun onFinishInput() {
        webField = false
        webEnglishNow = false
        resetWord()
        cursor = null
        super.onFinishInput()
    }

    private var shownBottomEmoji: Boolean? = null

    override fun onWindowShown() {
        super.onWindowShown()
        if (settings.spaceFeedback >= 2) SpaceFeedback.prepare(this)
        val bottomEmojiNow = settings.bottomEmoji
        if (shownBottomEmoji != null && shownBottomEmoji != bottomEmojiNow) {
            setInputView(onCreateInputView())
        }
        shownBottomEmoji = bottomEmojiNow
        captureClip()
        flashStatus()
        if (settings.method != method || engineAuto != settings.autoMarks || engineModern != settings.modernTone ||
            engineFree != settings.freeMarks || engineQuick != quickKey()
        ) {
            method = settings.method
            currentInputConnection?.finishComposingText()
            rebuildEngine()
            setInputView(onCreateInputView())
        } else if (renderedTheme != settings.activeThemeId() || renderedNight != systemNight() ||
            renderedRows != rowsKey() || renderedFest != FestPrefs.signature(this)
        ) {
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
        if (barOpen) ui.post { toggleBar(false) }
        cursor = end.takeIf { it >= 0 }
        selStart = start
        selEnd = end
        if (engine.text.isNotEmpty() &&
            (start != end || candidatesEnd < 0 || end != candidatesEnd)
        ) {
            currentInputConnection?.finishComposingText()
            resetWord()
        }
            if (start != end || oldStart != oldEnd) updateSuggestions()
    }

    // ---------------------------------------------------------------- che do mot tay (y tuong tu TKey)

    private fun wrapOneHand(box: LinearLayout): View {
        val side = settings.oneHand
        if (side == 0) return box
        val outer = LinearLayout(this)
        outer.orientation = LinearLayout.HORIZONTAL
        outer.setBackgroundColor(boardColor())
        val width = (resources.displayMetrics.widthPixels * 0.84f).toInt()
        val boardLp = LinearLayout.LayoutParams(width, -2)
        val barLp = LinearLayout.LayoutParams(0, -1, 1f)
        val bar = buildOneHandBar(side)
        if (side == 1) {
            outer.addView(box, boardLp)
            outer.addView(bar, barLp)
        } else {
            outer.addView(bar, barLp)
            outer.addView(box, boardLp)
        }
        return outer
    }

    /** Hai nut canh ban phim: chuyen sang ben kia, va ve toan chieu rong (tat che do mot tay). */
    private fun buildOneHandBar(side: Int): View {
        val bar = LinearLayout(this)
        bar.orientation = LinearLayout.VERTICAL
        bar.gravity = Gravity.CENTER
        val swap = makeKey(if (side == 1) "\u2192" else "\u2190", special = true, size = 22f) {
            settings.oneHand = if (side == 1) 2 else 1
            setInputView(onCreateInputView())
        }
        val full = makeKey("\u2194", special = true, size = 22f) {
            settings.oneHand = 0
            setInputView(onCreateInputView())
        }
        for (key in listOf(swap, full)) {
            bar.addView(key, LinearLayout.LayoutParams(-1, dp(46)).apply { setMargins(dp(3), dp(8), dp(3), dp(8)) })
        }
        return bar
    }

    // ---------------------------------------------------------------- hang phim lap trinh (tu TKey)

    private fun rowsKey(): String =
        "${settings.numberRow}${settings.devRow}${settings.keyScale}${settings.oneHand}${settings.suggestStyle}${settings.barLayout}${settings.statusMode}${settings.typingFx}${settings.typingFxTheme}${settings.toneHints}${settings.msBrackets}"

    private fun sendKeyCode(code: Int) {
        currentInputConnection?.finishComposingText()
        resetWord()
        lastWord = ""
        sendDownUpKeyEvents(code)
    }

    private fun devKey(row: LinearLayout, label: String, size: Float, code: Int) {
        addKey(row, makeKey(label, special = true, size = size) { sendKeyCode(code) }, 1f, 38)
    }

    private fun buildDevRow(box: LinearLayout) {
        val row = newRow(box)
        devKey(row, "Esc", 13f, KeyEvent.KEYCODE_ESCAPE)
        devKey(row, "Tab", 13f, KeyEvent.KEYCODE_TAB)
        val ctrl = makeKey("Ctrl", special = true, size = 13f) {
            ctrlOn = !ctrlOn
            refreshCtrl()
        }
        ctrlKey = ctrl
        addKey(row, ctrl, 1f, 38)
        refreshCtrl()
        devKey(row, "\u2190", 19f, KeyEvent.KEYCODE_DPAD_LEFT)
        devKey(row, "\u2191", 19f, KeyEvent.KEYCODE_DPAD_UP)
        devKey(row, "\u2193", 19f, KeyEvent.KEYCODE_DPAD_DOWN)
        devKey(row, "\u2192", 19f, KeyEvent.KEYCODE_DPAD_RIGHT)
        for (c in "/-|") {
            addKey(row, makeKey(c.toString(), special = true, size = 16f) { putLiteral(c) }, 1f, 38)
        }
    }

    private fun refreshCtrl() {
        ctrlKey?.background = keyBackground(special = !ctrlOn)
    }

    /** Ctrl + chu: gui phim that voi co Ctrl (Termux: Ctrl+C, Ctrl+D...). */
    private fun sendCtrl(c: Char) {
        ctrlOn = false
        refreshCtrl()
        val code = KeyEvent.keyCodeFromString("KEYCODE_" + c.uppercaseChar())
        val ic = currentInputConnection ?: return
        if (code == KeyEvent.KEYCODE_UNKNOWN) return
        ic.finishComposingText()
        resetWord()
        val now = SystemClock.uptimeMillis()
        val meta = KeyEvent.META_CTRL_ON or KeyEvent.META_CTRL_LEFT_ON
        ic.sendKeyEvent(KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0, meta))
        ic.sendKeyEvent(KeyEvent(now, now, KeyEvent.ACTION_UP, code, 0, meta))
    }

    // ---------------------------------------------------------------- ghi chu, bo nho tam, go tat

    private fun captureClip() {
        val manager = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
        val text = manager.primaryClip?.takeIf { it.itemCount > 0 }
            ?.getItemAt(0)?.coerceToText(this)?.toString()?.trim().orEmpty()
        if (text.isEmpty() || text == lastClip) return
        lastClip = text
        clips.add(text)
    }

    private fun pasteClip() {
        val manager = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
        val text = manager.primaryClip?.takeIf { it.itemCount > 0 }
            ?.getItemAt(0)?.coerceToText(this)?.toString().orEmpty()
        if (text.isEmpty()) {
            toast(tr("Bộ nhớ tạm trống"))
            return
        }
        currentInputConnection?.finishComposingText()
        resetWord()
        currentInputConnection?.commitText(text, 1)
    }

    private fun toast(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()

    private fun refreshTools() = setInputView(onCreateInputView())

    private fun openToolsPanel() {
        currentInputConnection?.finishComposingText()
        resetWord()
        lastWord = ""
        emojiPanel = false
        emojiSearch = false
        toolsInput = null
        toolsSelected = null
        toolsConfirmDelete = false
        toolsConfirmClear = false
        toolsPanel = true
        refreshTools()
    }

    private fun closeToolsPanel() {
        toolsPanel = false
        toolsInput = null
        toolsInputEdit = null
        toolsText = ""
        toolsQuery = ""
        toolsSelected = null
        toolsConfirmDelete = false
        toolsConfirmClear = false
        engine.reset()
        composingEnd = null
        refreshTools()
    }

    /** Bo dau va chu hoa de tim kiem khong phan biet dau. */
    private fun fold(text: String): String =
        java.text.Normalizer.normalize(text.lowercase(), java.text.Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
            .replace('\u0111', 'd')

    private fun toolItems(): List<ToolItem> {
        val all: List<ToolItem> = when (toolsTab) {
            0 -> notes.all().map { ToolItem(it, it, null, notes.isPinned(it), it) }
            1 -> clips.all().map { ToolItem(it, it, null, clips.isPinned(it), it) }
            else -> shortcuts.all().map { (k, v) -> ToolItem(k, k, v, shortcuts.isPinned(k), v) }
        }
        val query = fold(toolsQuery.trim())
        val found = if (query.isEmpty()) all else all.filter {
            fold(it.title + " " + (it.detail ?: "")).contains(query)
        }
        val ordered = if (toolsSortAz && toolsTab != 1) found.sortedBy { fold(it.title) } else found
        return ordered.filter { it.pinned } + ordered.filterNot { it.pinned }
    }

    private fun insertItem(item: ToolItem) {
        val ic = currentInputConnection ?: return
        tap()
        // Go tat (tab 3) hieu {date}, {time}, {clip}; ghi chu va clipboard giu nguyen.
        val text = if (toolsTab >= 2) Macros.expand(this, item.insert, !effectiveEnglish) else item.insert
        ic.commitText(text, 1)
        lastWord = ""
        closeToolsPanel()
    }

    private fun togglePin(item: ToolItem) {
        when (toolsTab) {
            0 -> notes.togglePin(item.key)
            1 -> clips.togglePin(item.key)
            else -> shortcuts.togglePin(item.key)
        }
        refreshTools()
    }

    private fun deleteItem(item: ToolItem) {
        when (toolsTab) {
            0 -> notes.remove(item.key)
            1 -> clips.remove(item.key)
            else -> shortcuts.remove(item.key)
        }
        toolsSelected = null
        toolsConfirmDelete = false
        toast(tr("\u0110\u00E3 xo\u00E1 m\u1EE5c."))
        refreshTools()
    }

    private fun clearTab() {
        val removed = when (toolsTab) {
            0 -> notes.clearUnpinned()
            1 -> clips.clearUnpinned()
            else -> shortcuts.clearUnpinned()
        }
        toolsConfirmClear = false
        toast(tr("\u0110\u00E3 xo\u00E1 {0} m\u1EE5c (gi\u1EEF c\u00E1c m\u1EE5c \u0111\u00E3 ghim).", removed))
        refreshTools()
    }

    private fun mutedColor(): Int = mix(palette().ink, palette().bg, 0.45f)

    private fun toolsTextButton(text: String, color: Int, size: Float = 14f, onTap: () -> Unit): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            gravity = Gravity.CENTER
            setTextColor(color)
            setPadding(dp(10), 0, dp(10), 0)
            isClickable = true
            setOnClickListener {
                tap()
                onTap()
            }
        }

    private fun buildToolsPanel(): View {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setBackgroundColor(boardColor())
        box.setPadding(dp(3), dp(2), dp(3), dp(4))

        val tabs = newRow(box)
        tabs.gravity = Gravity.CENTER_VERTICAL
        tabs.addView(toolsTextButton("\u2039", textColor(), 30f) { closeToolsPanel() },
            LinearLayout.LayoutParams(dp(44), dp(44)))
        val names = listOf(tr("GHI CH\u00DA"), tr("B\u1EA2NG NH\u1EDA T\u1EA0M"), tr("G\u00D5 T\u1EAET"))
        for (index in names.indices) {
            val selected = index == toolsTab
            val column = LinearLayout(this)
            column.orientation = LinearLayout.VERTICAL
            column.gravity = Gravity.CENTER
            column.isClickable = true
            column.setOnClickListener {
                tap()
                toolsTab = index
                toolsQuery = ""
                toolsSelected = null
                toolsConfirmDelete = false
                toolsConfirmClear = false
                refreshTools()
            }
            val label = TextView(this)
            label.text = names[index]
            label.textSize = 14f
            label.gravity = Gravity.CENTER
            label.setTypeface(label.typeface, Typeface.BOLD)
            label.setTextColor(if (selected) palette().accent else textColor())
            column.addView(label, LinearLayout.LayoutParams(-2, 0, 1f))
            val underline = View(this)
            underline.setBackgroundColor(if (selected) palette().accent else Color.TRANSPARENT)
            column.addView(underline, LinearLayout.LayoutParams(-1, dp(3)))
            tabs.addView(column, LinearLayout.LayoutParams(0, dp(44), 1f))
        }

        buildToolsToolbar(box)

        val scroll = ScrollView(this)
        val list = LinearLayout(this)
        list.orientation = LinearLayout.VERTICAL
        list.setPadding(dp(2), dp(4), dp(2), dp(4))
        val items = toolItems()
        if (items.isEmpty()) {
            list.addView(TextView(this).apply {
                text = if (toolsQuery.isNotEmpty()) tr("Kh\u00F4ng t\u00ECm th\u1EA5y.") else tr("Ch\u01B0a c\u00F3 m\u1EE5c n\u00E0o.")
                textSize = 15f
                gravity = Gravity.CENTER
                setTextColor(mutedColor())
                setPadding(0, dp(40), 0, 0)
            }, LinearLayout.LayoutParams(-1, -2))
        }
        for (item in items) {
            list.addView(buildToolCard(item),
                LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(6) })
            if (toolsSelected == item.key) {
                list.addView(buildToolActions(item),
                    LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(6) })
            }
        }
        scroll.addView(list)
        box.addView(scroll, LinearLayout.LayoutParams(-1, dp(230)))
        return box
    }

    private fun buildToolsToolbar(box: LinearLayout) {
        val row = newRow(box)
        row.gravity = Gravity.CENTER_VERTICAL

        val left = TextView(this)
        left.textSize = 14f
        left.maxLines = 1
        left.setTextColor(mutedColor())
        left.gravity = Gravity.CENTER_VERTICAL
        left.setPadding(dp(10), 0, dp(4), 0)
        if (toolsQuery.isNotEmpty()) {
            left.text = tr("T\u00ECm: {0}  \u2715", toolsQuery)
            left.isClickable = true
            left.setOnClickListener {
                tap()
                toolsQuery = ""
                refreshTools()
            }
        } else if (toolsTab == 1) {
            left.text = tr("\u2605 \u0111\u1EC3 ghim \u00B7 gi\u1EEF l\u00E2u \u0111\u1EC3 xo\u00E1")
        } else {
            left.text = if (toolsSortAz) "A \u2192 Z" else tr("M\u1EDBi nh\u1EA5t")
        }
        row.addView(left, LinearLayout.LayoutParams(0, dp(40), 1f))

        row.addView(toolsTextButton("\uD83D\uDD0D", textColor(), 18f) {
            toolsText = toolsQuery
            startToolsInput(ToolsInput.SEARCH, null, toolsQuery)
        }, LinearLayout.LayoutParams(-2, dp(40)))

        if (toolsTab != 1) {
            row.addView(toolsTextButton("\u21C5", textColor(), 20f) {
                toolsSortAz = !toolsSortAz
                refreshTools()
            }, LinearLayout.LayoutParams(-2, dp(40)))
        }

        val clearLabel = if (toolsConfirmClear) tr("B\u1EA4M L\u1EA0I \u0110\u1EC2 XO\u00C1") else tr("XO\u00C1 H\u1EBET")
        row.addView(toolsTextButton(clearLabel, if (toolsConfirmClear) 0xFFFF453A.toInt() else textColor()) {
            if (toolsConfirmClear) {
                clearTab()
            } else {
                toolsConfirmClear = true
                refreshTools()
                ui.postDelayed({
                    if (toolsConfirmClear && toolsPanel && toolsInput == null) {
                        toolsConfirmClear = false
                        refreshTools()
                    }
                }, 3000)
            }
        }, LinearLayout.LayoutParams(-2, dp(40)))

        if (toolsTab != 1) {
            row.addView(toolsTextButton("+", textColor(), 24f) {
                if (toolsTab == 0) {
                    launchToolEdit(false, null)
                } else {
                    launchToolEdit(true, null)
                }
            }, LinearLayout.LayoutParams(-2, dp(40)))
        }
    }

    private fun buildToolCard(item: ToolItem): View {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.HORIZONTAL
        card.gravity = Gravity.CENTER_VERTICAL
        card.background = shape(palette().key)
        card.setPadding(dp(14), dp(10), dp(4), dp(10))
        card.isClickable = true
        card.setOnClickListener { insertItem(item) }
        card.setOnLongClickListener {
            tap()
            toolsSelected = item.key
            toolsConfirmDelete = false
            refreshTools()
            true
        }

        val label = TextView(this)
        label.textSize = 16f
        label.maxLines = 2
        label.ellipsize = TextUtils.TruncateAt.END
        label.setTextColor(textColor())
        if (item.detail != null) {
            val styled = SpannableStringBuilder(item.title)
            styled.setSpan(StyleSpan(Typeface.BOLD), 0, styled.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            styled.append("  \u2192  ").append(item.detail)
            label.text = styled
        } else {
            label.text = item.title.replace('\n', ' ')
        }
        card.addView(label, LinearLayout.LayoutParams(0, -2, 1f))

        val star = toolsTextButton(
            if (item.pinned) "\u2605" else "\u2606",
            if (item.pinned) palette().accent else mutedColor(),
            22f
        ) { togglePin(item) }
        card.addView(star, LinearLayout.LayoutParams(dp(48), dp(40)))
        return card
    }

    private fun buildToolActions(item: ToolItem): View {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        if (toolsConfirmDelete) {
            row.addView(TextView(this).apply {
                text = tr("Xo\u00E1 m\u1EE5c n\u00E0y?")
                textSize = 14f
                gravity = Gravity.CENTER_VERTICAL
                setTextColor(textColor())
                setPadding(dp(8), 0, dp(8), 0)
            }, LinearLayout.LayoutParams(0, dp(40), 1.2f))
            addKey(row, makeKey(tr("Hu\u1EF7"), special = true, size = 14f) {
                toolsConfirmDelete = false
                refreshTools()
            }, 1f, 40)
            addKey(row, makeKey(tr("Xo\u00E1 ngay"), special = true, size = 14f) { deleteItem(item) }, 1f, 40)
            return row
        }
        if (toolsTab == 1) {
            addKey(row, makeKey(tr("L\u01B0u ghi ch\u00FA"), special = true, size = 14f) {
                notes.add(item.key)
                toast(tr("\u0110\u00E3 l\u01B0u v\u00E0o ghi ch\u00FA."))
                toolsSelected = null
                refreshTools()
            }, 1.3f, 40)
        } else {
            addKey(row, makeKey(tr("S\u1EEDa"), special = true, size = 14f) {
                if (toolsTab == 0) {
                    launchToolEdit(false, item.key)
                } else {
                    launchToolEdit(true, item.key)
                }
            }, 1f, 40)
        }
        addKey(row, makeKey(tr("Xo\u00E1"), special = true, size = 14f) {
            toolsConfirmDelete = true
            refreshTools()
        }, 1f, 40)
        addKey(row, makeKey(tr("Hu\u1EF7"), special = true, size = 14f) {
            toolsSelected = null
            refreshTools()
        }, 1f, 40)
        return row
    }

    // Nhap noi dung ghi chu, go tat, tim kiem bang chinh ban phim chu (giong tim emoji).

    /** Opens the TKey-style dialog to add or edit a note or a shortcut. */
    private fun launchToolEdit(shortcut: Boolean, edit: String?) {
        toolsSelected = null
        val target = if (shortcut) ShortcutEditActivity::class.java else NoteEditActivity::class.java
        val intent = Intent(this, target).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS)
        if (edit != null) intent.putExtra("edit", edit)
        startActivity(intent)
    }

    private fun startToolsInput(kind: ToolsInput, edit: String?, initial: String) {
        engine.reset()
        composingEnd = null
        toolsInput = kind
        toolsInputEdit = edit
        toolsText = initial
        toolsSelected = null
        toolsConfirmDelete = false
        refreshTools()
    }

    private fun finishToolsInput() {
        toolsInput = null
        toolsInputEdit = null
        toolsText = ""
        engine.reset()
        composingEnd = null
        refreshTools()
    }

    private fun toolsHint(): String = when (toolsInput) {
        ToolsInput.NOTE -> tr("Nh\u1EADp ghi ch\u00FA\u2026")
        ToolsInput.SHORTCUT_ABBR -> tr("T\u1EEB vi\u1EBFt t\u1EAFt (a\u2013z, 0\u20139)\u2026")
        ToolsInput.SHORTCUT_VALUE -> tr("N\u1ED9i dung thay cho \u201C{0}\u201D\u2026", toolsAbbr)
        ToolsInput.SEARCH -> tr("T\u00ECm\u2026")
        null -> ""
    }

    private fun buildToolsInputStrip(strip: LinearLayout) {
        val field = TextView(this)
        field.gravity = Gravity.CENTER_VERTICAL
        field.textSize = 16f
        field.maxLines = 1
        field.ellipsize = TextUtils.TruncateAt.START
        field.setPadding(dp(10), 0, dp(6), 0)
        field.setTextColor(textColor())
        toolsFieldView = field
        strip.addView(field, LinearLayout.LayoutParams(0, dp(44), 1f))

        strip.addView(toolsTextButton("\u2713", palette().accent, 24f) { confirmToolsInput() },
            LinearLayout.LayoutParams(dp(48), dp(44)))
        strip.addView(toolsTextButton("\u2715", textColor(), 18f) { cancelToolsInput() },
            LinearLayout.LayoutParams(dp(44), dp(44)))
        refreshToolsField()
    }

    private fun refreshToolsField() {
        val view = toolsFieldView ?: return
        val text = toolsText + engine.text
        view.text = if (text.isEmpty()) toolsHint() else text
        view.alpha = if (text.isEmpty()) 0.5f else 1f
    }

    private fun toolsPut(c: Char) {
        if (toolsInput == ToolsInput.SHORTCUT_ABBR) {
            val plain = c.code < 128 && c.isLetterOrDigit()
            if (plain && toolsText.length < 20) toolsText += c.lowercaseChar()
        } else if (c.isLetterOrDigit()) {
            engine.feed(c)
        } else {
            toolsText += engine.text + c
            engine.reset()
        }
        refreshToolsField()
    }

    private fun toolsBackspace() {
        if (toolsInput == ToolsInput.SHORTCUT_ABBR) {
            toolsText = toolsText.dropLast(1)
        } else if (engine.undo() == null && toolsText.isNotEmpty()) {
            toolsText = toolsText.dropLast(1)
        }
        refreshToolsField()
    }

    private fun cancelToolsInput() {
        if (toolsInput == ToolsInput.SEARCH) toolsQuery = ""
        finishToolsInput()
    }

    private fun confirmToolsInput() {
        val text = (toolsText + engine.text).trim()
        engine.reset()
        when (toolsInput) {
            ToolsInput.NOTE -> {
                if (text.isEmpty()) {
                    toast(tr("Ghi ch\u00FA \u0111ang tr\u1ED1ng."))
                    return
                }
                val old = toolsInputEdit
                if (old != null) {
                    notes.replace(old, text)
                    toast(tr("\u0110\u00E3 s\u1EEDa ghi ch\u00FA."))
                    finishToolsInput()
                } else {
                    notes.add(text)
                    toast(tr("\u0110\u00E3 l\u01B0u ghi ch\u00FA. Nh\u1EADp ti\u1EBFp ho\u1EB7c b\u1EA5m \u2715 \u0111\u1EC3 quay l\u1EA1i."))
                    toolsText = ""
                    refreshToolsField()
                }
            }
            ToolsInput.SHORTCUT_ABBR -> {
                if (text.isEmpty()) {
                    toast(tr("Nh\u1EADp t\u1EEB vi\u1EBFt t\u1EAFt tr\u01B0\u1EDBc."))
                    return
                }
                toolsAbbr = text.lowercase()
                toolsInput = ToolsInput.SHORTCUT_VALUE
                toolsText = toolsInputEdit?.let { shortcuts.all()[it] }.orEmpty()
                refreshTools()
            }
            ToolsInput.SHORTCUT_VALUE -> {
                if (text.isEmpty()) {
                    toast(tr("Nh\u1EADp n\u1ED9i dung thay th\u1EBF."))
                    return
                }
                val old = toolsInputEdit
                if (old != null && old != toolsAbbr) shortcuts.remove(old)
                shortcuts.put(toolsAbbr, text)
                if (old != null) {
                    toast(tr("\u0110\u00E3 s\u1EEDa g\u00F5 t\u1EAFt."))
                    finishToolsInput()
                } else {
                    toast(tr("\u0110\u00E3 l\u01B0u g\u00F5 t\u1EAFt \u201C{0}\u201D. Nh\u1EADp ti\u1EBFp ho\u1EB7c b\u1EA5m \u2715 \u0111\u1EC3 quay l\u1EA1i.", toolsAbbr))
                    toolsAbbr = ""
                    toolsInput = ToolsInput.SHORTCUT_ABBR
                    toolsText = ""
                    refreshTools()
                }
            }
            ToolsInput.SEARCH -> {
                toolsQuery = text
                finishToolsInput()
            }
            null -> Unit
        }
    }

    // ---------------------------------------------------------------- giao dien

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    private var renderedTheme: String? = null
    private var renderedNight: Boolean? = null

    private fun systemNight(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES

    private fun palette(): Palette = Themes.resolve(settings.activeThemeId(), systemNight())

    private fun boardColor(): Int = palette().bg

    /** Pha mau [base] voi [with] theo ty le [ratio] (0..1). */
    private fun mix(base: Int, with: Int, ratio: Float): Int {
        fun channel(shift: Int): Int {
            val a = (base shr shift) and 0xFF
            val b = (with shr shift) and 0xFF
            return (a + (b - a) * ratio).toInt().coerceIn(0, 255)
        }
        return (0xFF shl 24) or (channel(16) shl 16) or (channel(8) shl 8) or channel(0)
    }

    private fun shape(color: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(7).toFloat()
    }

    private fun keyBackground(special: Boolean): StateListDrawable {
        val colors = palette()
        val normal = if (special) colors.special else colors.key
        val pressed = mix(normal, Color.rgb(82, 155, 255), 0.48f)
        return StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_pressed), keyShape(pressed, colors))
            addState(intArrayOf(), keyShape(normal, colors))
        }
    }

    // Phim co vien sang va bong chan phim (theme kinh); khong co thi ve nhu cu.
    private fun keyShape(color: Int, colors: Palette): android.graphics.drawable.Drawable {
        if (colors.rim == 0 && colors.shadow == 0) return shape(color)
        val face = shape(color).apply {
            if (colors.rim != 0) {
                val w = (0.8f * resources.displayMetrics.density).toInt().coerceAtLeast(1)
                setStroke(w, colors.rim)
            }
        }
        if (colors.shadow == 0) return face
        return android.graphics.drawable.LayerDrawable(arrayOf(shape(colors.shadow), face)).apply {
            setLayerInset(1, 0, 0, 0, dp(1))
        }
    }

    private fun textColor(): Int = palette().ink

    private fun newRow(box: LinearLayout): LinearLayout {
        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        box.addView(row, LinearLayout.LayoutParams(-1, -2))
        return row
    }

    private fun spacer(row: LinearLayout, weight: Float) {
        row.addView(View(this), LinearLayout.LayoutParams(0, 1, weight))
    }

    private val suggestTask = Runnable { updateSuggestions() }

    /** Gop cac lan lam moi goi y khi go nhanh: chu hien truoc, goi y tinh sau cho trang thai moi nhat. */
    private fun scheduleSuggestions() {
        ui.removeCallbacks(suggestTask)
        ui.postDelayed(suggestTask, 40)
    }

    private fun makeKey(label: String, special: Boolean = false, size: Float = 20f, onTap: () -> Unit): TextView {
        val tv = HintKeyView(this)
        tv.text = label
        tv.gravity = Gravity.CENTER
        tv.textSize = size
        tv.setTextColor(textColor())
        tv.background = keyBackground(special)
        tv.isClickable = true
        var firedDown = false
        val fire = {
            tap()
            onTap()
            scheduleSuggestions()
        }
        tv.setOnTouchListener { v, ev ->
            when (ev.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    firedDown = false
                    if (!v.hasOnLongClickListeners()) {
                        firedDown = true
                        fire()
                    }
                }
                MotionEvent.ACTION_CANCEL -> firedDown = false
            }
            false
        }
        tv.setOnClickListener {
            if (firedDown) firedDown = false else fire()
        }
        return tv
    }

    private fun addKey(row: LinearLayout, key: View, weight: Float, heightDp: Int = 46) {
        val lp = LinearLayout.LayoutParams(0, dp((heightDp * settings.keyScale / 100f).toInt()), weight)
        lp.setMargins(dp(2), dp(3), dp(2), dp(3))
        row.addView(key, lp)
    }

    /** Ky hieu dau nho tren phim (Telex: s f r x j z), chi khi bat tuy chon va dang go tieng Viet. */
    private fun toneHint(c: Char): String? {
        if (!settings.toneHints || effectiveEnglish) return null
        return if (method == Method.TELEX || method == Method.TELEX_SMART || method == Method.HYBRID || method == Method.TELEX_MS) {
            when (c.lowercaseChar()) {
                's' -> "\u00B4"
                'f' -> "`"
                'r' -> "\u02C0"
                'x' -> "~"
                'j' -> "."
                'z' -> "\u00D7"
                else -> null
            }
        } else null
    }

    /** Kieu Microsoft (tieng Viet): phim dau phay thanh "[" (ra u co rau), phim dau cham thanh "]" (ra o co rau); giu phim de go dau cau. */
    private fun msBrackets(): Boolean = settings.msBrackets && (method == Method.MICROSOFT || method == Method.TELEX_MS) && !effectiveEnglish

    private fun punctKey(punct: Char, bracket: Char): TextView {
        if (!msBrackets()) return makeKey(punct.toString()) { putLiteral(punct) }
        val key = makeKey(bracket.toString()) { put(bracket) }
        (key as? HintKeyView)?.apply {
            corner = if (bracket == '[') "\u01B0" else "\u01A1"
            cornerLow = punct.toString()
        }
        key.setOnLongClickListener {
            tap()
            putLiteral(punct)
            true
        }
        return key
    }

    /** Hang so hien khi bat tuy chon o cai dat, hoac tu hien khi bat dau nho tren phim va dang go VNI, Telex + VNI hoac Microsoft. */
    private fun numberRowShown(): Boolean =
        settings.numberRow ||
            (settings.toneHints && !effectiveEnglish && (method == Method.VNI || method == Method.HYBRID || method == Method.MICROSOFT || method == Method.TELEX_MS))

    /** Ky hieu dau nho tren hang so: VNI, Telex + VNI (dau thanh, mu, rau, trang) va Microsoft (chu co dau, dau thanh). */
    private fun digitHint(c: Char): String? {
        if (!settings.toneHints || effectiveEnglish) return null
        return when (method) {
            Method.VNI, Method.HYBRID -> when (c) {
                '1' -> "\u00B4"
                '2' -> "`"
                '3' -> "\u02C0"
                '4' -> "~"
                '5' -> "."
                '6' -> "^"
                '7' -> "\u02BC"
                '8' -> "\u02D8"
                '9' -> "\u0111"
                '0' -> "\u00D7"
                else -> null
            }
            Method.MICROSOFT, Method.TELEX_MS -> when (c) {
                '1' -> "\u0103"
                '2' -> "\u00E2"
                '3' -> "\u00EA"
                '4' -> "\u00F4"
                '5' -> "`"
                '6' -> "\u02C0"
                '7' -> "~"
                '8' -> "\u00B4"
                '9' -> "."
                '0' -> "\u0111"
                else -> null
            }
            else -> null
        }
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
            (key as? HintKeyView)?.corner = toneHint(c)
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
        var downX = 0f
        key.setOnTouchListener { v, ev ->
            when (ev.action) {
                MotionEvent.ACTION_MOVE -> {
                    // Vuot trai tren phim xoa: xoa ca tu truoc con tro (vuot tiep thi xoa tiep).
                    if (settings.swipeDelete && ev.x < downX - dp(48)) {
                        stopRepeat()
                        deleteWordBefore()
                        downX = ev.x
                    }
                }
                MotionEvent.ACTION_DOWN -> {
                    downX = ev.x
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

    /**
     * Phim cach: cham ra dau cach (kem phan hoi rung/tieng neu bat); giu 0,4 giay de vao che do con tro,
     * truot ngang de di chuyen con tro, truot doc de len xuong dong (chi o o nhieu dong). Hoc tu TKey.
     * Con tro di chuyen bang phim mui ten, nen dung o moi ung dung.
     */
    private fun spaceKey(labelOf: () -> String, size: Float): TextView {
        val key = makeKey(labelOf(), size = size) { }
        key.setOnClickListener(null)
        val slop = dp(16)
        val stepX = dp(12)
        val stepY = dp(28)
        var downX = 0f
        var downY = 0f
        var lastX = 0f
        var lastY = 0f
        var anchorX = 0f
        var anchorY = 0f
        var cursorMode = false
        var moved = false
        var hold: Runnable? = null
        fun cancelHold() {
            hold?.let { ui.removeCallbacks(it) }
            hold = null
        }
        fun press() {
            tap()
            SpaceFeedback.play(this, settings.spaceFeedback, if (effectiveEnglish) settings.spaceSoundEn else settings.spaceSound)
            put(' ')
            scheduleSuggestions()
        }
        key.setOnTouchListener { v, ev ->
            when (ev.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    v.isPressed = true
                    downX = ev.x; downY = ev.y; lastX = ev.x; lastY = ev.y
                    cursorMode = false
                    moved = false
                    if (settings.spaceCursor) {
                        val task = Runnable {
                            cursorMode = true
                            anchorX = lastX
                            anchorY = lastY
                            currentInputConnection?.finishComposingText()
                            resetWord()
                            key.text = "\u2194"
                            v.performHapticFeedback(android.view.HapticFeedbackConstants.LONG_PRESS)
                        }
                        hold = task
                        ui.postDelayed(task, 400)
                    }
                }
                MotionEvent.ACTION_MOVE -> {
                    lastX = ev.x; lastY = ev.y
                    if (cursorMode) {
                        val cols = ((ev.x - anchorX) / stepX).toInt().coerceIn(-8, 8)
                        if (cols != 0) {
                            val code = if (cols > 0) KeyEvent.KEYCODE_DPAD_RIGHT else KeyEvent.KEYCODE_DPAD_LEFT
                            repeat(Math.abs(cols)) { sendKeyCode(code) }
                            anchorX += cols * stepX
                        }
                        val multiLine = ((currentInputEditorInfo?.inputType ?: 0) and InputType.TYPE_TEXT_FLAG_MULTI_LINE) != 0
                        val rows = ((ev.y - anchorY) / stepY).toInt().coerceIn(-3, 3)
                        if (rows != 0) {
                            if (multiLine) {
                                val code = if (rows > 0) KeyEvent.KEYCODE_DPAD_DOWN else KeyEvent.KEYCODE_DPAD_UP
                                repeat(Math.abs(rows)) { sendKeyCode(code) }
                            }
                            anchorY += rows * stepY
                        }
                    } else if (!moved && (Math.abs(ev.x - downX) > slop || Math.abs(ev.y - downY) > slop)) {
                        moved = true
                        cancelHold()
                    }
                }
                MotionEvent.ACTION_UP -> {
                    v.isPressed = false
                    cancelHold()
                    if (cursorMode) {
                        cursorMode = false
                        key.text = labelOf()
                    } else if (!moved) {
                        press()
                    }
                }
                MotionEvent.ACTION_CANCEL -> {
                    v.isPressed = false
                    cancelHold()
                    if (cursorMode) {
                        cursorMode = false
                        key.text = labelOf()
                    }
                }
            }
            true
        }
        return key
    }

    /** Xoa tu truoc con tro (kem khoang trang dang sau no). */
    private fun deleteWordBefore() {
        val ic = currentInputConnection ?: return
        ic.finishComposingText()
        resetWord()
        recent.clear()
        lastWord = ""
        val before = ic.getTextBeforeCursor(200, 0)?.toString().orEmpty()
        if (before.isEmpty()) return
        var i = before.length
        while (i > 0 && before[i - 1].isWhitespace()) i--
        while (i > 0 && !before[i - 1].isWhitespace()) i--
        val count = before.length - i
        if (literal) repeat(count) { sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL) } else ic.deleteSurroundingText(count, 0)
        updateSuggestions()
    }

    private fun stopRepeat() {
        repeatTask?.let { ui.removeCallbacks(it) }
        repeatTask = null
    }

    private fun canLearn(): Boolean = settings.learnWords && !incognito && !noSuggest && !literal && !webField

    private fun learnWord(word: String) {
        if (canLearn()) provider.learn(word)
    }

    private fun learnPairOf(previous: String?, next: String) {
        if (canLearn()) provider.learnPair(previous, next)
    }

    /** Chuoi theo ngon ngu giao dien da chon (khong doi ngu canh cua dich vu ban phim). */
    private fun localized(id: Int, vararg args: Any): String = UiLanguage.wrap(this).getString(id, *args)

    /** Ten kieu go dang dung, de bao tren dong trang thai va tren nut ngon ngu. */
    private fun methodName(): String = methodNameOf(method)

    private fun methodNameOf(value: Method): String = when (value) {
        Method.TELEX -> "Telex"
        Method.TELEX_SMART -> "Telex Smart"
        Method.VNI -> "VNI"
        Method.MICROSOFT -> "Microsoft"
        Method.HYBRID -> "Telex + VNI"
        Method.TELEX_MS -> "Telex + Microsoft"
    }

    private fun statusText(): String {
        if (effectiveEnglish && !literal) return "EN"
        val name = methodName()
        val label = if (settings.autoMarks) localized(R.string.kb_status_smart, name) else name
        val base = localized(R.string.kb_status, label)
        // Cho biet vi sao thanh goi y dang tat o o nhap nay.
        val why = when {
            excludedNow -> tr("\u1EE9ng d\u1EE5ng t\u1EA1m t\u1EAFt TGKey")
            literal -> literalReason()
            noSuggest -> tr("\u00F4 y\u00EAu c\u1EA7u kh\u00F4ng g\u1EE3i \u00FD")
            else -> null
        }
        return if (why == null) base else tr("{0} \u00B7 kh\u00F4ng g\u1EE3i \u00FD: {1}", base, why)
    }

    /** Hien dong bao kieu go vai giay roi an (khong doi chieu cao ban phim). */
    private fun flashStatus() {
        val view = statusView ?: return
        view.text = statusText()
        view.visibility = View.VISIBLE
        ui.removeCallbacks(hideStatus)
        if (settings.statusMode == 0) return
        ui.postDelayed(hideStatus, 2500)
    }

    private fun languageKey(): TextView {
        val english = effectiveEnglish
        val key = makeKey(if (english) "EN" else "VI", special = true, size = 14f) {
            currentInputConnection?.finishComposingText()
            resetWord()
            lastWord = ""
            effectiveEnglish = !english
            autoSwitch.manual(SystemClock.uptimeMillis())
            autoUndoUntil = 0L
            setInputView(onCreateInputView())
        }
        key.contentDescription = if (english) tr("Tiếng Anh, chạm để chuyển sang tiếng Việt")
            else tr("Tiếng Việt, chạm để chuyển sang tiếng Anh")
        key.setOnLongClickListener {
            android.widget.PopupMenu(this, key).apply {
                Method.values().forEachIndexed { index, value ->
                    menu.add(0, index, index, methodLabel(value)).apply {
                        isCheckable = true
                        isChecked = value == method
                    }
                }
                setOnMenuItemClickListener { item ->
                    currentInputConnection?.finishComposingText()
                    resetWord()
                    lastWord = ""
                    method = Method.values()[item.itemId]
                    settings.method = method
                    if (settings.pickSwitchesToVi) effectiveEnglish = false
                    rebuildEngine()
                    setInputView(onCreateInputView())
                    true
                }
                show()
            }
            true
        }
        return key
    }

    /** Giu kieu hoa cua tu dang go: "Huyet" -> "Huyet ap", "HUYET" -> "HUYET AP". */
    private fun matchCase(word: String, candidate: String): String {
        if (word.isEmpty() || candidate.isEmpty()) return candidate
        val letters = word.filter { it.isLetter() }
        if (letters.length > 1 && letters.all { it.isUpperCase() }) return candidate.uppercase()
        if (word[0].isUpperCase() && candidate[0].isLowerCase()) return candidate.replaceFirstChar { it.uppercaseChar() }
        return candidate
    }

    /** Nhan phim cach theo 3 kieu: TGKey/English, Vietnamese/English, dau cach/English. */
    private fun spaceKeyLabel(): String = when (settings.spaceLabel) {
        1 -> if (effectiveEnglish) "English" else "Vietnamese"
        2 -> if (effectiveEnglish) "English" else localized(R.string.key_space)
        else -> if (effectiveEnglish) "English" else "TGKey"
    }

    /** Co chu tu thu nho khi nhan dai de khong bi cat. */
    private fun spaceLabelSize(): Float {
        val n = spaceKeyLabel().length
        return when {
            n > 10 -> 11f
            n > 7 -> 12f
            else -> 15f
        }
    }

    private fun openSettingsScreen() {
        currentInputConnection?.finishComposingText()
        resetWord()
        val open = Intent(this, SettingsActivity::class.java)
        open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(open)
    }

    /** Thanh goi y theo kieu da chon: 0 TGKey, 1 TKey, 2 Laban Key. */

    private var lastLangAnim = -1

    private fun resetPill(pill: TextView) {
        ui.removeCallbacks(collapsePillTask)
        stripLangAnim?.cancel()
        pill.animate().cancel()
        pill.alpha = 1f
        pill.translationY = 0f
        pill.rotationX = 0f
        val lp = pill.layoutParams
        lp.width = dp(38)
        pill.layoutParams = lp
        pill.background = shape(palette().special)
    }

    private fun refreshLanguageLayout() {
        setInputView(onCreateInputView())
        playLangAnim(effectiveEnglish)
    }

    private fun playLangAnim(toEnglish: Boolean) {
        val pill = stripLangPill ?: return
        var kind = settings.langAnim
        if (kind == 5) {
            kind = (0..3).filter { it != lastLangAnim }.random()
            lastLangAnim = kind
        }
        val label = if (toEnglish) "EN" else "VI"
        when (kind) {
            0 -> unfurlLangPill(toEnglish)
            1 -> {
                resetPill(pill)
                val shift = dp(14).toFloat()
                pill.animate().translationY(-shift).alpha(0f).setDuration(100L).withEndAction {
                    pill.text = label
                    pill.translationY = shift
                    pill.animate().translationY(0f).alpha(1f).setDuration(140L).start()
                }.start()
            }
            2 -> {
                resetPill(pill)
                pill.cameraDistance = resources.displayMetrics.density * 8000f
                pill.animate().rotationX(90f).setDuration(110L).withEndAction {
                    pill.text = label
                    pill.rotationX = -90f
                    pill.animate().rotationX(0f).setDuration(110L).start()
                }.start()
            }
            3 -> {
                resetPill(pill)
                pill.animate().alpha(0f).setDuration(90L).withEndAction {
                    pill.text = label
                    pill.animate().alpha(1f).setDuration(110L).start()
                }.start()
            }
            else -> {
                resetPill(pill)
                pill.text = label
            }
        }
    }

    private fun unfurlLangPill(toEnglish: Boolean) {
        val pill = stripLangPill ?: return
        ui.removeCallbacks(collapsePillTask)
        stripLangAnim?.cancel()
        val startW = pill.width.takeIf { it > 0 } ?: dp(38)
        // Sang tieng Viet: mac dinh bao "Tieng Viet"; tuy chon bao ten kieu go (Telex + VNI...).
        val fullText = if (toEnglish) "English" else if (settings.langPillMethod) methodName() else "Tiếng Việt"
        val endW = minOf(maxOf(dp(102), pill.paint.measureText(fullText).toInt() + dp(24)), dp(150))
        pill.text = fullText
        pill.background = shape(mix(palette().key, palette().accent, 0.28f))

        val anim = android.animation.ValueAnimator.ofInt(startW, endW).apply {
            duration = 240L
            interpolator = android.view.animation.DecelerateInterpolator()
            addUpdateListener { va ->
                val lp = pill.layoutParams
                lp.width = va.animatedValue as Int
                pill.layoutParams = lp
            }
        }
        stripLangAnim = anim
        anim.start()
        ui.postDelayed(collapsePillTask, 1200L)
    }

    private fun collapseLangPill() {
        val pill = stripLangPill ?: return
        stripLangAnim?.cancel()
        val startW = pill.width
        val endW = dp(38)
        val anim = android.animation.ValueAnimator.ofInt(startW, endW).apply {
            duration = 220L
            interpolator = android.view.animation.AccelerateDecelerateInterpolator()
            addUpdateListener { va ->
                val lp = pill.layoutParams
                lp.width = va.animatedValue as Int
                pill.layoutParams = lp
            }
            addListener(object : android.animation.AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: android.animation.Animator) {
                    pill.text = if (effectiveEnglish) "EN" else "VI"
                    pill.background = shape(palette().special)
                }
            })
        }
        stripLangAnim = anim
        anim.start()
    }

    private var barOpen = false
    private var stripBox: LinearLayout? = null

    private fun openSettingsTab(tab: Int) {
        currentInputConnection?.finishComposingText()
        resetWord()
        lastWord = ""
        val open = Intent(this, SettingsActivity::class.java)
        open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        open.putExtra("tab", tab)
        startActivity(open)
    }

    private fun toggleBar(open: Boolean) {
        if (barOpen == open) return
        barOpen = open
        val strip = stripBox ?: return
        stripLangAnim?.cancel()
        ui.removeCallbacks(collapsePillTask)
        for (anim in slotAnims) anim?.cancel()
        slotAnims.fill(null)
        slots.clear()
        slotDividers.clear()
        stripLangPill = null
        strip.removeAllViews()
        buildSuggestStrip(strip)
        if (!open) updateSuggestions()
        strip.alpha = 0f
        strip.animate().alpha(1f).setDuration(140L).start()
    }

    private fun buildToolRow(strip: LinearLayout) {
        fun item(glyph: String, desc: String, onTap: () -> Unit) {
            val key = makeKey(glyph, special = true, size = 22f) {
                toggleBar(false)
                onTap()
            }
            key.contentDescription = desc
            key.background = null
            val lp = LinearLayout.LayoutParams(0, dp(44), 1f)
            strip.addView(key, lp)
        }
        strip.minimumHeight = dp(44)
        item("\u270E", localized(R.string.tools_notes)) { openToolsPanel() }
        item("\u25D0", tr("Giao diện")) { openSettingsTab(1) }
        item("\u2699\uFE0E", localized(R.string.settings_title)) { openSettingsTab(0) }
        item("\u2750", tr("Dán")) { pasteClip() }
        item("\u263A\uFE0E", "Emoji") { openEmojiPanel() }
        item("\u2715", tr("Đóng")) { }
    }

    private fun buildSuggestStrip(strip: LinearLayout) {
        stripBox = strip
        if (barOpen && settings.barLayout != 2) {
            buildToolRow(strip)
            return
        }
        val english = effectiveEnglish
        val langPill = TextView(this).apply {
            text = if (english) "EN" else "VI"
            gravity = Gravity.CENTER
            textSize = 14f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(textColor())
            background = shape(palette().special)
            isClickable = true
            setOnClickListener {
                tap()
                val next = !effectiveEnglish
                effectiveEnglish = next
                refreshLanguageLayout()
            }
            setOnLongClickListener {
                tap()
                openToolsPanel()
                true
            }
        }
        stripLangPill = langPill
        val pillLp = LinearLayout.LayoutParams(dp(38), dp(36)).apply {
            gravity = Gravity.CENTER_VERTICAL
            leftMargin = dp(4)
            rightMargin = dp(4)
        }
        strip.addView(langPill, pillLp)

        val layout = settings.barLayout
        if (layout == 2) {
            val menu = makeKey("\u2630", special = true, size = 18f) { openToolsPanel() }
            menu.contentDescription = localized(R.string.tools_notes)
            menu.setOnLongClickListener { openSettingsScreen(); true }
            strip.addView(menu, LinearLayout.LayoutParams(dp(48), dp(44)))
        }
        for (i in 0 until 3) {
            if (i > 0) {
                val divider = View(this)
                divider.setBackgroundColor(textColor())
                divider.alpha = 0.25f
                slotDividers.add(divider)
                strip.addView(divider, LinearLayout.LayoutParams(dp(1), dp(20)).apply { gravity = Gravity.CENTER_VERTICAL })
            }
            val tv = TextView(this)
            tv.gravity = Gravity.CENTER
            tv.textSize = 17f
            tv.setPadding(dp(10), 0, dp(10), 0)
            tv.maxLines = 1
            tv.setHorizontallyScrolling(true)
            tv.setTextColor(textColor())
            tv.isClickable = true
            tv.setOnClickListener { pickSuggestion(i) }
            slots.add(tv)
            strip.addView(tv, LinearLayout.LayoutParams(0, dp(40), 1f))
        }
        val flex = View(this)
        strip.addView(flex, LinearLayout.LayoutParams(0, dp(40), 0.001f))
        if (layout == 2) {
            val smile = makeKey("\uD83D\uDE0A", special = true, size = 20f) { openEmojiPanel() }
            smile.setOnLongClickListener { openSettingsScreen(); true }
            strip.addView(smile, LinearLayout.LayoutParams(dp(48), dp(44)))
        } else {
            val gear = TextView(this)
            gear.text = "\u2699"
            gear.gravity = Gravity.CENTER
            gear.textSize = 20f
            gear.setTextColor(textColor())
            gear.isClickable = true
            gear.isFocusable = true
            gear.contentDescription = localized(R.string.settings_title)
            gear.text = if (layout == 3) "🧰" else "\u2630"
            gear.setOnClickListener { tap(); if (layout == 3) showMoreMenu(gear) else toggleBar(true) }
            strip.addView(gear, LinearLayout.LayoutParams(dp(48), dp(44)))
        }
    }

    private fun showMoreMenu(anchor: View) {
        val popup = android.widget.PopupMenu(this, anchor)
        val m = popup.menu
        m.add(0, 41, 0, "☑  " + tr("Chọn tất cả"))
        m.add(0, 42, 1, "✂  " + tr("Cắt"))
        m.add(0, 43, 2, "▣  " + tr("Sao chép"))
        m.add(0, 5, 3, "📋  " + tr("Dán"))
        val langMenu = m.addSubMenu(0, 3, 6, "🌐  " + tr("Ngôn ngữ"))
        langMenu.add(0, 100, 0, (if (settings.uiLanguage == UiLanguage.SYSTEM) "✓  " else "") + tr("System / Theo m\u00E1y"))
        UiLanguage.ALL.forEachIndexed { idx, lang ->
            langMenu.add(0, 101 + idx, idx + 1, (if (settings.uiLanguage == lang.first) "✓  " else "") + lang.second)
        }
        m.add(0, 4, 7, "📝  " + localized(R.string.tools_notes))
        m.add(0, 6, 9, "😊  Emoji")
        m.add(0, 7, 10, "🎨  " + tr("Giao diện"))
        val size = m.addSubMenu(0, 20, 11, "📏  " + tr("Cỡ phím"))
        size.add(0, 21, 0, "▪️  " + tr("Nhỏ"))
        size.add(0, 22, 1, "◼️  " + tr("Mặc định"))
        size.add(0, 23, 2, "⬛  " + tr("Lớn"))
        val hand = m.addSubMenu(0, 30, 12, "✋  " + tr("Chế độ một tay"))
        hand.add(0, 31, 0, "🚫  " + tr("Tắt"))
        hand.add(0, 32, 1, "👈  " + tr("Bên trái"))
        hand.add(0, 33, 2, "👉  " + tr("Bên phải"))
        m.add(0, 8, 13, "⚙️  " + localized(R.string.settings_title))
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                in 100..199 -> {
                    settings.uiLanguage = if (item.itemId == 100) UiLanguage.SYSTEM else UiLanguage.ALL[item.itemId - 101].first
                    setInputView(onCreateInputView())
                }
                4 -> openToolsPanel()
                5 -> pasteClip()
                41 -> currentInputConnection?.performContextMenuAction(android.R.id.selectAll)
                42 -> currentInputConnection?.performContextMenuAction(android.R.id.cut)
                43 -> currentInputConnection?.performContextMenuAction(android.R.id.copy)
                6 -> openEmojiPanel()
                7 -> openSettingsTab(1)
                8 -> openSettingsTab(0)
                21 -> settings.keyScale = 88
                22 -> settings.keyScale = 100
                23 -> settings.keyScale = 115
                31, 32, 33 -> {
                    settings.oneHand = item.itemId - 31
                    setInputView(onCreateInputView())
                }
            }
            true
        }
        popup.show()
    }

    private fun methodLabel(value: Method = method): String = methodNameOf(value)
    private fun enterKey(): TextView = makeKey("\u21B5", special = true, size = 20f) {
        if (toolsInput != null) {
            confirmToolsInput()
        } else if (emojiSearch) {
            closeEmoji()
        } else {
            currentInputConnection?.finishComposingText()
            resetWord()
            lastWord = ""
            recent.clear()
            if (!sendDefaultEditorAction(true)) sendKeyChar('\n')
        }
    }

    override fun onCreateInputView(): View {
        if (!spaceLabelWatched) {
            getSharedPreferences(KeyboardSettings.FILE, MODE_PRIVATE)
                .registerOnSharedPreferenceChangeListener(spaceLabelWatcher)
            spaceLabelWatched = true
        }

        renderedTheme = settings.activeThemeId()
        renderedNight = systemNight()
        renderedRows = rowsKey()
        renderedFest = FestPrefs.signature(this)
        letterKeys.clear()
        for (anim in slotAnims) anim?.cancel()
        slotAnims.fill(null)
        slots.clear()
        slotDividers.clear()
        clearPending()

        if (toolsPanel && toolsInput == null) return buildToolsPanel()

        if (emojiPanel) return buildEmojiPanel()

        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setBackgroundColor(boardColor())
        box.setPadding(dp(3), dp(2), dp(3), dp(4))

        // The festive band: snow, petals, confetti or fireworks on a festival day (or the effect the user picked).
        festive = null
        if (toolsInput == null && !emojiSearch) {
            val fx = FestiveView(this)
            val bgc = boardColor()
            val light = (0.299 * android.graphics.Color.red(bgc) + 0.587 * android.graphics.Color.green(bgc) +
                0.114 * android.graphics.Color.blue(bgc)) / 255.0 > 0.55
            if (FestPrefs.configure(fx, this, light, palette().accent)) {
                box.addView(fx, LinearLayout.LayoutParams(-1, dp(56)))
                festive = fx
            }
        }

        // Hieu ung khi go phim (cot nhac, song, guong, cham sang), hoc tu TKey.
        typingFx = null
        if (settings.typingFx != TypingFxView.OFF && toolsInput == null && !emojiSearch) {
            val fx = TypingFxView(this)
            fx.themeIndex = settings.typingFxTheme
            fx.style = settings.typingFx
            box.addView(fx, LinearLayout.LayoutParams(-1, dp(32)))
            typingFx = fx
        }

        statusView = null
        if (settings.typingStatus && toolsInput == null && !emojiSearch) {
            val status = TextView(this)
            status.textSize = 11f
            status.setTextColor(textColor())
            status.alpha = 0.65f
            status.maxLines = 1
            status.setPadding(dp(10), 0, dp(10), 0)
            status.visibility = View.INVISIBLE
            box.addView(status, LinearLayout.LayoutParams(-1, dp(14)))
            statusView = status
        }

        val strip = newRow(box)
        if (toolsInput != null) {
            buildToolsInputStrip(strip)
        } else if (emojiSearch) {
            buildSearchStrip(strip)
        } else {
        buildSuggestStrip(strip)
        }

        if (settings.devRow && toolsInput == null && !emojiSearch) buildDevRow(box)
        if (numberRowShown()) {
            val digits = newRow(box)
            for (c in "1234567890") {
                addKey(digits, makeKey(c.toString(), size = 16f) { put(c) }.also { (it as? HintKeyView)?.corner = digitHint(c) }, 1f, 40)
            }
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
            (key as? HintKeyView)?.corner = toneHint(c)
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
            addKey(bottom, languageKey(), 1.3f)
            if (settings.bottomEmoji) addKey(bottom, makeKey("\uD83D\uDE0A", special = true, size = 18f) { openEmojiPanel() }, 1f)
            addKey(bottom, punctKey(',', '['), 0.8f)
            addKey(bottom, spaceKey({ spaceKeyLabel() }, spaceLabelSize()), if (settings.bottomEmoji) 3.2f else 4.2f)
            addKey(bottom, punctKey('.', ']'), 0.8f)
            addKey(bottom, enterKey(), 1.3f)
        } else {
            val r3: LinearLayout
            if (symbolsPage == 0) {
                symbolRow(box, "@#\$%&-+()/")
                r3 = newRow(box)
                addKey(r3, makeKey("=\\<", special = true, size = 14f) {
                    symbolsPage = 1
                    setInputView(onCreateInputView())
                }, 1.4f)
                for (c in "*\"':;!?") addKey(r3, makeKey(c.toString()) { putLiteral(c) }, 1f)
            } else {
                symbolRow(box, "[]{}#%^*+=")
                symbolRow(box, "_\\|~<>\u20AC\u00A3\u00A5\u2022")
                r3 = newRow(box)
                addKey(r3, makeKey("?123", special = true, size = 14f) {
                    symbolsPage = 0
                    setInputView(onCreateInputView())
                }, 1.4f)
                for (c in ".,?!'") addKey(r3, makeKey(c.toString()) { putLiteral(c) }, 1f)
            }
            addKey(r3, backspaceKey(), 1.4f)
            val bottom = newRow(box)
            addKey(bottom, makeKey("ABC", special = true, size = 14f) {
                symbols = false
                symbolsPage = 0
                setInputView(onCreateInputView())
            }, 1.3f)
            addKey(bottom, makeKey(",") { putLiteral(',') }, 0.8f)
            addKey(bottom, spaceKey({ localized(R.string.key_space) }, 15f), 3.6f)
            addKey(bottom, makeKey(".") { putLiteral('.') }, 0.8f)
            addKey(bottom, enterKey(), 1.3f)
        }

        updateSuggestions()
        flashStatus()
        return wrapOneHand(box)
    }

    // ---------------------------------------------------------------- goi y

    private fun clearPending() {
        pending.clear()
        pendingKind.clear()
    }

    private fun hiddenWords(): Set<String> {
        val raw = settings.hiddenWords
        if (raw != hiddenRaw) {
            hiddenRaw = raw
            hiddenSet = HiddenWords.parse(raw)
        }
        return hiddenSet
    }

    private fun addPending(text: String, kind: Int) {
        // Tu an khoi goi y: bo qua goi y chua tu do, nhung luon giu chu nguoi dung dang go.
        if (kind != KIND_EMOJI && text != engine.text && HiddenWords.hides(hiddenWords(), text)) return
        pending.add(text)
        pendingKind.add(kind)
    }

    private fun pushRecent(word: String) {
        val clean = word.lowercase().trim()
        if (clean.isEmpty()) return
        recent.add(clean)
        while (recent.size > 3) recent.removeAt(0)
    }

    /** Rebuilds the earlier words from the text before the cursor when the app made us forget them (chat boxes). */
    private fun restoreContext() {
        if (recent.isNotEmpty() || literal) return
        val ic = currentInputConnection ?: return
        val before = ic.getTextBeforeCursor(60, 0)?.toString() ?: return
        val composing = engine.text.length
        val head = if (composing in 0..before.length) before.dropLast(composing) else before
        val line = head.substringAfterLast('\n')
        if (line.isEmpty() || !line.last().isWhitespace()) return
        val words = ArrayList<String>()
        for (token in line.trim().split(Regex("\\s+")).asReversed()) {
            if (token.isEmpty() || !token.all { it.isLetterOrDigit() } || words.size >= 3) break
            words.add(0, token)
        }
        for (word in words) pushRecent(word)
        if (lastWord.isEmpty() && words.isNotEmpty()) lastWord = words.last().lowercase()
    }

    private val glyphPaint by lazy { android.graphics.Paint() }

    private fun drawable(emoji: String): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.M || glyphPaint.hasGlyph(emoji)

    /** Emoji cho tu hoac cum hai tu vua go (cum dai truoc), chi khi may ve duoc. */
    private fun emojiFor(words: List<String>): String? {
        for (k in minOf(2, words.size) downTo 1) {
            val found = EmojiHints.lookup(words.takeLast(k).joinToString(" "))
            if (found != null && drawable(found)) return found
        }
        if (EmojiStore.ready && words.isNotEmpty()) {
            val found = EmojiCore.exact(EmojiStore.items, EmojiStore.extra, words.last())
            if (found != null && drawable(found)) return found
        }
        return null
    }

    /** Khi chua go chu nao: emoji cua tu vua go, phan con lai cua thanh ngu, roi tu ke tiep. */
    private fun idleCells() {
        if (settings.emojiHints) emojiFor(recent)?.let { addPending(it, KIND_EMOJI) }
        if (settings.phraseHints && recent.isNotEmpty()) {
            for (rest in Idioms.rest(recent, 2, Idioms.UI_COMMON)) {
                if (textCount() < 2 && rest !in pending) addPending(rest, KIND_PHRASE)
            }
        }
        if (settings.suggestContext == 1 && recent.isNotEmpty()) {
            for (next in provider.nextAfter(recent)) {
                if (textCount() < 2 && next !in pending) addPending(next, KIND_WORD)
            }
        }
        if (lastWord.isNotEmpty()) {
            for (next in provider.nextWord(lastWord)) {
                if (textCount() < 2 && next !in pending) addPending(next, KIND_WORD)
            }
        }
    }

    private fun updateSuggestions() {
        try {
            updateSuggestionsCore()
        } catch (e: Throwable) {
            // Chan doan: hien ten loi o o dau tien thay vi de thanh goi y trong.
            clearPending()
            toolMode = TOOL_NONE
            addPending("\u26A0 " + e.javaClass.simpleName, KIND_WORD)
            layoutCells()
            renderSlots()
        }
    }

    private fun updateSuggestionsCore() {
        clearPending()
        toolMode = TOOL_NONE
        if (!literal && !noSuggest && slots.isNotEmpty()) {
            restoreContext()
            val word = engine.text
            if (effectiveEnglish && autoEnglishWord.isNotEmpty() && autoSwitchActive()) {
                enViCells()
            } else if (word.isEmpty()) {
                if (!toolCells() && !effectiveEnglish) idleCells()
            } else {
                // Thu tu uu tien: cum rieng cua nguoi dung, thanh ngu co san, roi moi toi goi y tu dien.
                val phrases = if (settings.phraseHints) midWordPhrases(word) else emptyList()
                for (phrase in phrases) addPending(phrase, KIND_PHRASE_MID)
                if (phrases.isEmpty()) addPending(word, KIND_WORD)
                if (settings.dateHints) DateWords.offer(recent.lastOrNull(), word)?.let { addPending(it, KIND_PHRASE_MID) }
                if (textCount() < 2) {
                    for (candidate in provider.suggest(word)) {
                        if (textCount() >= 2) break
                        val shownCandidate = matchCase(word, candidate)
                        if (shownCandidate !in pending && !candidate.equals(word, ignoreCase = true)) {
                            addPending(shownCandidate, KIND_WORD)
                        }
                    }
                }
                if (textCount() < 2) {
                    spell.correct(word)?.let {
                        if (PrefixMatch.matches(it, word) && matchCase(word, it) !in pending && it != word) addPending(matchCase(word, it), KIND_WORD)
                    }
                }
                if (phrases.isNotEmpty() && textCount() < 2) addPending(word, KIND_WORD)
                if (settings.emojiHints) {
                    val emoji = EmojiHints.lookup(word.lowercase())
                        ?: if (EmojiStore.ready) EmojiCore.exact(EmojiStore.items, EmojiStore.extra, word) else null
                    if (emoji != null && drawable(emoji)) addPending(emoji, KIND_EMOJI)
                }
            }
        }
        if (toolMode == TOOL_NONE) layoutCells()
        renderSlots()
    }

    /** Cum thanh ngu bat dau bang cac tu vua go cong voi tu dang go: tra ve "tu dang go + phan con lai". */
    private fun midWordPhrases(word: String): List<String> {
        when (settings.suggestStyle) {
            1 -> return tkeyPhrases(word)
            2 -> return labanPhrases(word)
        }
        val typed = recent + word.lowercase()
        val (matched, rests) = Idioms.match(typed, 2, Idioms.UI_COMMON)
        if (matched == 0) return emptyList()
        return rests.map { word + " " + it }
    }

    /** Kieu TKey: tu ghep hai chu bat dau bang chu dang go ("cho" -> "cho con", "cho meo"). */
    private fun tkeyPhrases(word: String): List<String> {
        val out = LinkedHashSet<String>()
        val typed = recent + word.lowercase()
        val (matched, rests) = Idioms.match(typed, 60, Idioms.UI_COMMON)
        if (matched >= 1) for (rest in rests) if (!rest.contains(' ')) out.add(word + " " + rest)
        for (candidate in provider.suggest(word, 40)) {
            if (out.size >= 3) break
            val parts = candidate.split(' ')
            if (parts.size == 2 && parts[0].equals(word, ignoreCase = true)) out.add(matchCase(word, candidate))
        }
        return out.take(3)
    }

    /** Kieu Laban Key: hoan thanh chu dang go ("cho" -> "chong mat", "chong"). */
    private fun labanPhrases(word: String): List<String> {
        val out = LinkedHashSet<String>()
        val key = EmojiCore.fold(word)
        for (candidate in provider.suggest(word, 40)) {
            if (out.size >= 3) break
            val first = EmojiCore.fold(candidate.substringBefore(' '))
            if (first.startsWith(key) && first.length > key.length) out.add(matchCase(word, candidate))
        }
        return out.toList()
    }

    private fun textCount(): Int = pendingKind.count { it != KIND_EMOJI }

    /** Kieu Laban Key: hai o chu (tu hoac cum), mot o emoji; thieu o nao thi o con lai gian ra. */
    private fun layoutCells() {
        val texts = ArrayList<Pair<String, Int>>()
        var emoji: String? = null
        for (i in pending.indices) {
            if (pendingKind[i] == KIND_EMOJI) {
                if (emoji == null) emoji = pending[i]
            } else {
                texts.add(pending[i] to pendingKind[i])
            }
        }
        clearPending()
        for (i in 0 until 2) {
            val item = texts.getOrNull(i)
            addPending(item?.first ?: "", item?.second ?: KIND_WORD)
        }
        addPending(emoji ?: "", KIND_EMOJI)
    }

    private fun renderSlots() {
        val laban = toolMode == TOOL_NONE
        for (i in slots.indices) {
            val tv = slots[i]
            val text = pending.getOrNull(i) ?: ""
            val emojiCell = laban && i == 2
            tv.visibility = if (text.isEmpty()) View.GONE else View.VISIBLE
            if (i > 0) slotDividers.getOrNull(i - 1)?.visibility = tv.visibility
            tv.textSize = if (emojiCell) 22f else 17f
            // Khong co emoji thi o 2 va 3 gop lai neu tu goi y dai.
            val noEmoji = laban && pending.getOrNull(2).isNullOrEmpty()
            val merged = laban && i == 1 && noEmoji && text.length > 14
            (tv.layoutParams as? LinearLayout.LayoutParams)?.weight = if (emojiCell) 0.5f else if (merged) 2f else 1f
            val kind = pendingKind.getOrNull(i) ?: KIND_WORD
            val shown = if (laban && kind == KIND_PHRASE && recent.isNotEmpty()) recent.last() + " " + text else text
            if (tv.text.toString() != shown) tv.text = shown
            startPing(tv, i)
        }
    }

    /**
     * Chu ngan: can giua, khong cuon. Chu dai: bat dau tu trai, troi sang phai roi troi nguoc lai.
     * Khong dat scrollX ve 0 khi dang can giua o che do cuon ngang, vi se day chu ra ngoai o.
     */
    private fun startPing(tv: TextView, index: Int) {
        slotAnims[index]?.cancel()
        slotAnims[index] = null
        tv.setHorizontallyScrolling(false)
        tv.gravity = Gravity.CENTER
        tv.scrollTo(0, 0)
        if (tv.visibility != View.VISIBLE) return
        val shown = tv.text.toString()
        tv.post {
            if (tv.text.toString() != shown || slotAnims[index] != null) return@post
            val room = tv.width - tv.paddingLeft - tv.paddingRight
            val overflow = (tv.paint.measureText(shown) - room).toInt()
            if (room <= 0 || overflow <= dp(6)) return@post
            tv.setHorizontallyScrolling(true)
            tv.gravity = Gravity.CENTER_VERTICAL or Gravity.START
            tv.scrollTo(0, 0)
            val anim = ObjectAnimator.ofPropertyValuesHolder(
                tv,
                PropertyValuesHolder.ofKeyframe(
                    "scrollX",
                    Keyframe.ofInt(0f, 0),
                    Keyframe.ofInt(0.15f, 0),
                    Keyframe.ofInt(0.5f, overflow),
                    Keyframe.ofInt(0.65f, overflow),
                    Keyframe.ofInt(1f, 0)
                )
            )
            anim.duration = overflow * 45L + 2600L
            anim.repeatCount = ValueAnimator.INFINITE
            anim.interpolator = LinearInterpolator()
            slotAnims[index] = anim
            anim.start()
        }
    }

    /** Van ban dang chon: cac kieu chu khac; ket thuc bang "=" sau phep tinh: ket qua (tu TKey). */
    private fun toolCells(): Boolean {
        val ic = currentInputConnection ?: return false
        val selected = ic.getSelectedText(0)?.toString()
        if (!selected.isNullOrEmpty()) {
            if (selected.length > 2000) return false
            val options = TextTools.options(selected)
            if (options.isEmpty()) return false
            for (option in options) addPending(option, KIND_WORD)
            toolMode = TOOL_TEXT
            return true
        }
        val before = ic.getTextBeforeCursor(120, 0)?.toString().orEmpty()
        if (!before.endsWith("=")) return false
        val outcome = Calc.outcome(before, true) ?: return false
        if (outcome.problem != null || outcome.answers.isEmpty()) return false
        for (answer in outcome.answers) addPending(answer, KIND_WORD)
        toolMode = TOOL_CALC
        return true
    }

    private fun pickSuggestion(index: Int) {
        val word = pending.getOrNull(index)?.takeIf { it.isNotEmpty() } ?: return
        val ic = currentInputConnection ?: return
        tap()
        if (toolMode == TOOL_CALC) {
            ic.commitText(word, 1)
            lastWord = ""
            updateSuggestions()
            return
        }
        if (toolMode == TOOL_TEXT) {
            val start = minOf(selStart, selEnd)
            ic.beginBatchEdit()
            ic.commitText(word, 1)
            if (start >= 0) ic.setSelection(start, start + word.length)
            ic.endBatchEdit()
            return
        }
        val kind = pendingKind.getOrNull(index) ?: KIND_WORD
        if (effectiveEnglish && autoEnglishWord.isNotEmpty() && autoSwitchActive() && (kind == KIND_VI || kind == KIND_WORD)) {
            pickEnglishCell(word, kind == KIND_VI)
            return
        }
        if (kind == KIND_EMOJI) {
            val typed = engine.text
            if (typed.isNotEmpty()) {
                ic.commitText("$typed $word ", 1)
                learnWord(typed)
            } else {
                ic.commitText("$word ", 1)
            }
            recent.clear()
            lastWord = ""
            engine.reset()
            composingEnd = null
            updateSuggestions()
            return
        }
        if (kind == KIND_PHRASE_MID) {
            ic.commitText("$word ", 1)
            for (part in word.split(' ')) pushRecent(part)
            lastWord = word.substringAfterLast(' ')
            engine.reset()
            composingEnd = null
            updateSuggestions()
            return
        }
        if (kind == KIND_PHRASE) {
            ic.commitText("$word ", 1)
            for (part in word.split(' ')) pushRecent(part)
            lastWord = word.substringAfterLast(' ')
            engine.reset()
            composingEnd = null
            updateSuggestions()
            return
        }
        ic.commitText(word + " ", 1)
        learnWord(word)
        learnPairOf(lastWord.ifEmpty { null }, word)
        lastWord = word
        pushRecent(word)
        engine.reset()
        composingEnd = null
        updateSuggestions()
    }

    // ---------------------------------------------------------------- go phim

    private fun quickKey() = "${settings.telexPlus}${settings.quickStart}${settings.quickEnd}"

    // ---------------------------------------------------------------- tu chuyen Anh/Viet (theo TKey)
    /** Che do EN, Tu chuyen bat: o dau la chu dang go, o ke la chu Viet neu cac phim go ra am tiet hop le (theo TKey). */
    private fun enViCells() {
        val raw = autoEnglishWord.toString()
        addPending(raw, KIND_WORD)
        val vi = autoSwitch.suggestionFor(raw, method) ?: return
        addPending(vi, KIND_VI)
    }

    /** Cham o goi y khi dang o EN: chu Viet thi thay chu tho va ve VI; chu goc thi giu nguyen, o lai EN. */
    private fun pickEnglishCell(word: String, vietnamese: Boolean) {
        val ic = currentInputConnection ?: return
        val raw = autoEnglishWord.toString()
        autoEnglishWord.setLength(0)
        if (ic.getTextBeforeCursor(raw.length, 0)?.toString() != raw) { updateSuggestions(); return }
        if (vietnamese) {
            ic.deleteSurroundingText(raw.length, 0)
            ic.commitText(word + " ", 1)
            lastWord = word
            resetWord()
            autoSwitchTo(false)
        } else {
            ic.commitText(" ", 1)
            lastWord = raw
            updateSuggestions()
        }
    }


    private fun autoSwitchActive(): Boolean {
        autoSwitch.enabled = settings.autoSwitch
        autoSwitch.vietnameseOnSpaceMode = settings.autoSwitchOnSpaceMode
        autoSwitch.pauseAfterManual = settings.autoSwitchPause
        if (!autoSwitch.enabled || literal || webField || excludedNow) return false
        val pkg = lastPackage
        return pkg == null || appLanguages.get(pkg) == null
    }

    private fun autoSwitchTo(english: Boolean) {
        autoPrevEnglish = effectiveEnglish
        autoUndoUntil = SystemClock.uptimeMillis() + 3000L
        effectiveEnglish = english
        ui.post {
            if (effectiveEnglish == english && isInputViewShown) refreshLanguageLayout()
        }
    }

    /** Che do VI: mot tu vua xong va da bi giu nguyen vi la tieng Anh thi chuyen sang EN. */
    private fun autoSwitchViWordEnd() {
        if (effectiveEnglish || !autoSwitchActive()) return
        val now = SystemClock.uptimeMillis()
        if (autoSwitch.toEnglish(now, engine.englishHeld, engine.undoUsed, engine.rawText) ||
            autoSwitch.toEnglishWord(now, engine.rawText, engine.text, engine.undoUsed)) autoSwitchTo(true)
    }

    /** Che do EN: gom cac phim cua tu; het tu ma la tieng Viet hop le thi sua tu do va chuyen ve VI. */
    private fun autoSwitchEnKey(c: Char) {
        if (c.isLetterOrDigit()) autoUndoUntil = 0L
        if (!effectiveEnglish || !autoSwitchActive()) {
            autoEnglishWord.setLength(0)
            return
        }
        if (c.isLetterOrDigit() && c.code < 128) {
            autoEnglishWord.append(c)
            return
        }
        val raw = autoEnglishWord.toString()
        autoEnglishWord.setLength(0)
        if (raw.isEmpty()) return
        if (settings.autoSwitchOnSpaceMode != 0 && c != ' ') return
        val vi = autoSwitch.vietnameseFor(SystemClock.uptimeMillis(), raw, method) ?: return
        val ic = currentInputConnection ?: return
        if (ic.getTextBeforeCursor(raw.length, 0)?.toString() != raw) return
        ic.deleteSurroundingText(raw.length, 0)
        ic.commitText(vi, 1)
        autoSwitchTo(false)
    }

    /** Bam xoa ngay sau mot lan tu chuyen: tra ve ngon ngu cu va tam dung tu chuyen. */
    private fun autoSwitchUndo() {
        if (effectiveEnglish && autoEnglishWord.isNotEmpty()) autoEnglishWord.setLength(autoEnglishWord.length - 1)
        if (autoUndoUntil == 0L) return
        val now = SystemClock.uptimeMillis()
        val fresh = now <= autoUndoUntil
        autoUndoUntil = 0L
        if (!fresh) return
        effectiveEnglish = autoPrevEnglish
        autoSwitch.manual(now)
        ui.post { setInputView(onCreateInputView()) }
    }

    private fun rebuildEngine(keepWord: Boolean = false) {
        val word = if (keepWord) engine.text else ""
        engineAuto = settings.autoMarks
        engineModern = settings.modernTone
        engineFree = settings.freeMarks
        engineQuick = quickKey()
        engine = VietnameseEngine(
            method,
            validate = settings.validation,
            englishDetection = settings.englishDetection,
            autoMarks = engineAuto,
            modernTone = engineModern,
            freeMarks = engineFree,
            telexPlus = settings.telexPlus,
            quickStart = settings.quickStart,
            quickEnd = settings.quickEnd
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
        if (settings.vibrate) TypingFeel.buzz(this, settings.typingFeel)
        if (settings.keySound) playClick()
    }

    /** Short click, silent when the phone is on vibrate or silent. */
    private fun playClick() {
        val audio = getSystemService(AudioManager::class.java) ?: return
        if (audio.ringerMode != AudioManager.RINGER_MODE_NORMAL) return
        val tone = clickTone ?: ToneGenerator(AudioManager.STREAM_SYSTEM, 35).also { clickTone = it }
        tone.startTone(ToneGenerator.TONE_PROP_BEEP, 18)
    }

    override fun onDestroy() {
        clickTone?.release()
        clickTone = null
        super.onDestroy()
    }

    private fun putLiteral(c: Char) {
        if (toolsInput != null) {
            toolsPut(c)
            return
        }
        if (emojiSearch) {
            searchPut(c)
            return
        }
        val ic = currentInputConnection ?: return
        ic.finishComposingText()
        resetWord()
        lastWord = ""
        recent.clear()
        ic.commitText(c.toString(), 1)
    }

    /** True in the typing-lesson practice field, where the keyboard must not change what was typed. */
    private fun isLessonField(): Boolean =
        currentInputEditorInfo?.privateImeOptions == "vn.tkey.lesson"

    private fun put(c0: Char) {
        festive?.kick()
        typingFx?.kick()
        var c = c0
        val icForRules = currentInputConnection
        if (icForRules != null && !literal && !webField && engine.text.isEmpty()) {
            val needBefore = (c == ' ' && settings.doubleSpace) ||
                (c.isLetter() && c.isLowerCase() && settings.autoCapital)
            val before = if (needBefore) icForRules.getTextBeforeCursor(2, 0)?.toString() else null
            val dsBefore = if (before != null && before.length == 2 && before[1] == ' ' && before[0].isLetterOrDigit()) " " else before?.takeIf { it.length == 1 }
            if (TypingRules.doubleSpacePeriod(settings.doubleSpace, true, c, dsBefore)) {
                icForRules.deleteSurroundingText(1, 0)
                icForRules.commitText(". ", 1)
                resetWord()
                lastWord = ""
                recent.clear()
                return
            }
            if (!isLessonField() && (toolsInput != null || TypingRules.fieldAllowsCaps(currentInputEditorInfo?.inputType ?: 0)) &&
                TypingRules.capitalize(settings.autoCapital, true, c, before)
            ) {
                c = c.uppercaseChar()
            }
        }
        if (toolsInput != null) {
            toolsPut(c)
            return
        }
        if (ctrlOn && c.isLetter()) {
            sendCtrl(c)
            return
        }
        if (emojiSearch) {
            searchPut(c)
            return
        }
        val ic = currentInputConnection ?: return
        autoSwitchEnKey(c)
        if (effectiveEnglish) {
            ic.commitText(c.toString(), 1)
            return
        }
        val letterLike = c.isLetterOrDigit() || ((method == Method.MICROSOFT || method == Method.TELEX_MS) && (c == '[' || c == ']'))
        if (literal || !letterLike) {
            var word = engine.text
            // Go tat: go tu khoa roi bam dau cach hoac dau cau.
            if (!literal && word.isNotEmpty()) {
                shortcuts.get(word)?.let { value ->
                    // Commit while the shortcut is still composing so it is replaced.
                    if (!ic.commitText(Macros.expand(this, value, !effectiveEnglish) + c, 1)) return
                    resetWord()
                    lastWord = word
                    setInputView(onCreateInputView())
                    return
                }
            }
            if (!literal) {
                autoSwitchViWordEnd()
            val resolved = engine.wordForCommit()
                if (resolved != word && ic.setComposingText(resolved, 1)) word = resolved
            }
            if (!literal && settings.validation && settings.restoreInvalid && word.isNotEmpty() && !engine.undoUsed) {
                val raw = engine.rawText
                if (TypingRules.restoreRawKeys(word, raw, vn.tkey.engine.SyllableValidator.isAcceptable(word))) {
                    if (ic.setComposingText(raw, 1)) word = raw
                }
            }
            ic.finishComposingText()
            if (!literal && c == ' ' && word.isNotEmpty()) pushRecent(word)
            if (!literal && c == ' ' && word.length >= 2) {
                learnWord(word)
                learnPairOf(lastWord.ifEmpty { null }, word)
                lastWord = word
            } else if (c != ' ') {
                lastWord = ""
                recent.clear()
            }
            resetWord()
            ic.commitText(c.toString(), 1)
            return
        }
        val before = engine.text.length
        autoUndoUntil = 0L
        val next = engine.feed(c)
        composingEnd = (composingEnd ?: cursor)?.let { it - before + next.length }
        if (!ic.setComposingText(next, 1)) resetWord()
    }

    private fun backspace() {
        if (toolsInput != null) {
            toolsBackspace()
            return
        }
        if (emojiSearch) {
            searchBackspace()
            return
        }
        val ic = currentInputConnection ?: return
        autoSwitchUndo()
        val oldLength = engine.text.length
        if (settings.deleteWholeLetter && !literal && oldLength > 0) {
            val composing = engine.text
            val end = composing.offsetByCodePoints(composing.length, -1)
            if (ic.commitText(composing.substring(0, end), 1)) resetWord()
            return
        }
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
        recent.clear()
        lastWord = ""
        if (literal) {
            // Terminals (Termux) and raw-key fields ignore deleteSurroundingText.
            sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL)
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
        toolsPanel = false
        toolsInput = null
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
        queryView.text = if (text.isEmpty()) tr("T\u00ECm emoji (Anh/Vi\u1EC7t)\u2026") else text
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
                tr("Ch\u01B0a c\u00F3 d\u1EEF li\u1EC7u emoji")
            } else {
                tr("Kh\u00F4ng t\u00ECm th\u1EA5y")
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

    /** Chieu cao bang emoji: kieu to tang theo co phim; kieu Vikey co dinh. */
    private fun panelHeightDp(): Int =
        if (settings.emojiStyle == 1) 216 else 216 * settings.keyScale / 100

    private fun buildEmojiPanel(): View {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setBackgroundColor(boardColor())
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
        val vikey = settings.emojiStyle == 1
        var rows = if (vikey) 3 else prefs.getInt("grid_rows", 6).coerceIn(3, 6)
        val rowPicker = Spinner(this).apply {
            contentDescription = tr("Số hàng emoji")
            adapter = ArrayAdapter(this@VietnameseImeService, android.R.layout.simple_spinner_item,
                (3..6).map { tr("{0} hàng emoji", it) }).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
            setSelection(rows - 3)
        }
        if (!vikey) box.addView(rowPicker, LinearLayout.LayoutParams(-1, dp(36)))

        val note = TextView(this)
        note.gravity = Gravity.CENTER
        note.textSize = 15f
        note.setTextColor(textColor())
        note.alpha = 0.6f
        box.addView(note, LinearLayout.LayoutParams(-1, dp(panelHeightDp())))

        val grid = GridView(this)
        grid.numColumns = 8
        grid.stretchMode = GridView.STRETCH_COLUMN_WIDTH
        grid.setSelector(android.R.color.transparent)
        grid.isVerticalScrollBarEnabled = false
        box.addView(grid, LinearLayout.LayoutParams(-1, dp(panelHeightDp())))

        val tabViews = ArrayList<Pair<Int, TextView>>()
        val selectedColor = mix(palette().bg, palette().ink, 0.18f)

        fun showGroup() {
            for ((g, tv) in tabViews) {
                tv.background = if (g == emojiGroup) shape(selectedColor) else null
            }
            grid.numColumns = if (vikey) 7 else rows + 2
            val list = emojiList()
            val empty = list.isEmpty()
            note.visibility = if (empty) View.VISIBLE else View.GONE
            grid.visibility = if (empty) View.GONE else View.VISIBLE
            if (empty) {
                note.text = when {
                    emojiGroup < 0 -> tr("Ch\u01B0a c\u00F3 emoji d\u00F9ng g\u1EA7n \u0111\u00E2y")
                    !EmojiStore.ready -> tr("\u0110ang t\u1EA3i emoji\u2026")
                    else -> tr("Ch\u01B0a c\u00F3 d\u1EEF li\u1EC7u emoji")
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
                textSize = (42 - rows * 3) * (if (settings.emojiStyle == 1) 1f else settings.keyScale / 100f)
                layoutParams = AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(panelHeightDp()) / rows)
            }
            tv.text = data[position]
            return tv
        }
    }
}
