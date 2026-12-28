package vn.tkey.ime

// Cac hop thoai quan ly nhu TKey: emoji rieng, thanh ngu va cum rieng, tu da hoc.

import android.app.Activity
import android.app.AlertDialog
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast

class ManageDialogs(private val activity: Activity) {

    private class Entry(val key: String, val title: String, val sub: String?, val emoji: String?)

    private fun dark(): Boolean =
        (activity.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    /** Mau theo giao dien ban phim dang chon, nen hop thoai doi mau cung giao dien. */
    private val pal: Palette = Themes.resolve(KeyboardSettings(activity).themeId, dark())

    private fun withAlpha(color: Int, alpha: Int) = (color and 0x00FFFFFF) or (alpha shl 24)

    private fun panelBg() = pal.bg
    private fun ink() = pal.ink
    private fun muted() = withAlpha(pal.ink, 0xA6)
    private fun accent() = pal.accent
    private fun line() = withAlpha(pal.ink, 0x59)
    private fun buttonText(): Int {
        val c = pal.accent
        val lum = 0.299 * Color.red(c) + 0.587 * Color.green(c) + 0.114 * Color.blue(c)
        return if (lum > 160) Color.BLACK else Color.WHITE
    }

    private fun styledButton(text: String) = Button(activity).apply {
        this.text = text
        isAllCaps = false
        setTextColor(buttonText())
        background = GradientDrawable().apply {
            setColor(accent())
            cornerRadius = dp(10).toFloat()
        }
        setPadding(dp(18), dp(8), dp(18), dp(8))
    }

    /** Ap mau giao dien len mot hop thoai: nen, chu va nut. */
    private fun style(dialog: AlertDialog) {
        dialog.window?.setBackgroundDrawable(GradientDrawable().apply {
            setColor(panelBg())
            cornerRadius = dp(24).toFloat()
        })
        for (which in intArrayOf(AlertDialog.BUTTON_POSITIVE, AlertDialog.BUTTON_NEGATIVE)) {
            dialog.getButton(which)?.setTextColor(accent())
        }
        dialog.findViewById<TextView>(android.R.id.message)?.setTextColor(ink())
    }
    private fun dp(v: Int): Int = (v * activity.resources.displayMetrics.density).toInt()
    private fun toast(text: String) = Toast.makeText(activity, text, Toast.LENGTH_SHORT).show()

    private fun label(text: String, size: Float, color: Int = ink(), bold: Boolean = false) = TextView(activity).apply {
        this.text = text
        textSize = size
        setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
    }

    private fun field(hint: String) = EditText(activity).apply {
        this.hint = hint
        textSize = 16f
        setTextColor(ink())
        setHintTextColor(muted())
        inputType = InputType.TYPE_CLASS_TEXT
        setSingleLine(false)
        maxLines = 2
        setPadding(dp(14), dp(12), dp(14), dp(12))
        background = GradientDrawable().apply {
            setColor(Color.TRANSPARENT)
            cornerRadius = dp(8).toFloat()
            setStroke(dp(1), line())
        }
    }

    private fun link(text: String, onTap: () -> Unit) = TextView(activity).apply {
        this.text = text
        textSize = 15f
        setTextColor(accent())
        setTypeface(typeface, Typeface.BOLD)
        setPadding(dp(10), dp(10), dp(10), dp(10))
        isClickable = true
        setOnClickListener { onTap() }
    }

    private fun dim(button: Button) {
        button.alpha = if (button.isEnabled) 1f else 0.4f
    }

    private fun spacer(h: Int) = View(activity).apply { layoutParams = LinearLayout.LayoutParams(-1, dp(h)) }

    private fun onChange(edit: EditText, action: () -> Unit) {
        edit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
            override fun afterTextChanged(s: Editable?) = action()
        })
    }

    /** Danh sach co Sua / Xoa tren moi dong. */
    private inner class Rows(
        val view: ListView,
        private val onEdit: ((Entry) -> Unit)?,
        private val onDelete: (Entry) -> Unit
    ) : BaseAdapter() {
        var data: List<Entry> = emptyList()

        init { view.adapter = this }

        fun show(items: List<Entry>) {
            data = items
            notifyDataSetChanged()
        }

        override fun getCount() = data.size
        override fun getItem(position: Int): Any = data[position]
        override fun getItemId(position: Int) = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val entry = data[position]
            val row = LinearLayout(activity).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, dp(6), 0, dp(6))
            }
            if (entry.emoji != null) {
                row.addView(label(entry.emoji, 26f), LinearLayout.LayoutParams(dp(48), -2))
            }
            val texts = LinearLayout(activity).apply { orientation = LinearLayout.VERTICAL }
            texts.addView(label(entry.title, 16f))
            if (entry.sub != null) texts.addView(label(entry.sub, 13f, muted()))
            row.addView(texts, LinearLayout.LayoutParams(0, -2, 1f))
            if (onEdit != null) row.addView(link(activity.tr("S\u1EEDa")) { onEdit.invoke(entry) })
            row.addView(link(activity.tr("X\u00F3a")) { onDelete(entry) })
            return row
        }
    }

    private fun listBox(rows: Rows, height: Int = 280): ListView {
        rows.view.divider = null
        rows.view.isVerticalScrollBarEnabled = true
        rows.view.layoutParams = LinearLayout.LayoutParams(-1, dp(height))
        return rows.view
    }

    private fun showDialog(content: View, title: TextView): AlertDialog {
        val scroll = android.widget.ScrollView(activity)
        val column = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(12), dp(20), dp(0))
        }
        column.addView(title)
        column.addView(spacer(12))
        column.addView(content)
        scroll.addView(column)
        val dialog = AlertDialog.Builder(activity)
            .setView(scroll)
            .setPositiveButton(activity.tr("Xong"), null)
            .show()
        style(dialog)
        return dialog
    }

    // ------------------------------------------------------------ emoji rieng

    fun emojiDialog() {
        UserEmoji.init(activity)
        EmojiStore.load(activity.applicationContext)
        var chosen: String? = null
        var editing: String? = null

        val title = label("", 22f)
        val word = field(activity.tr("T\u1EEB ho\u1EB7c c\u1EE5m hai t\u1EEB"))
        val query = field(activity.tr("T\u00ECm emoji theo t\u00EAn (vd: b\u00E3o, m\u00E8o)"))
        val picks = LinearLayout(activity).apply { orientation = LinearLayout.HORIZONTAL }
        val picksScroll = HorizontalScrollView(activity).apply {
            isHorizontalScrollBarEnabled = false
            addView(picks)
        }
        val status = label(activity.tr("Ch\u01B0a ch\u1ECDn emoji"), 13f, muted())
        val save = styledButton(activity.tr("L\u01B0u")).apply { isEnabled = false }
        val filter = field(activity.tr("T\u00ECm trong danh s\u00E1ch"))

        lateinit var rows: Rows

        fun entries(): List<Entry> {
            val q = Idioms.norm(filter.text.toString())
            return UserEmoji.all(activity).entries
                .filter { q.isEmpty() || it.key.contains(q) }
                .map { Entry(it.key, it.key, null, it.value) }
        }

        fun refresh() {
            title.text = activity.tr("Emoji ri\u00EAng ({0})", UserEmoji.all(activity).size)
            rows.show(entries())
        }

        fun updateSave() {
            status.text = if (chosen == null) activity.tr("Ch\u01B0a ch\u1ECDn emoji") else activity.tr("\u0110\u00E3 ch\u1ECDn: {0}", chosen.toString())
            save.isEnabled = chosen != null && UserEmoji.key(word.text.toString()) != null
            dim(save)
        }

        fun showPicks() {
            picks.removeAllViews()
            val q = query.text.toString()
            if (q.isBlank()) return
            for (item in EmojiCore.search(EmojiStore.items, EmojiStore.extra, q).take(30)) {
                picks.addView(label(item.char, 28f).apply {
                    setPadding(dp(8), dp(4), dp(8), dp(4))
                    isClickable = true
                    setOnClickListener {
                        chosen = item.char
                        updateSave()
                    }
                })
            }
            if (picks.childCount == 0) picks.addView(label(activity.tr("Kh\u00F4ng t\u00ECm th\u1EA5y"), 13f, muted()))
        }

        rows = Rows(ListView(activity), { entry ->
            word.setText(entry.key)
            chosen = entry.emoji
            editing = entry.key
            updateSave()
        }) { entry ->
            UserEmoji.remove(activity, entry.key)
            if (editing == entry.key) editing = null
            refresh()
            toast(activity.tr("\u0110\u00E3 x\u00F3a"))
        }

        onChange(word) { updateSave() }
        onChange(query) { showPicks() }
        onChange(filter) { rows.show(entries()) }
        save.setOnClickListener {
            val emoji = chosen ?: return@setOnClickListener
            val old = editing
            val newKey = UserEmoji.key(word.text.toString()) ?: return@setOnClickListener
            if (old != null && old != newKey) UserEmoji.remove(activity, old)
            UserEmoji.put(activity, newKey, emoji)
            word.setText("")
            query.setText("")
            chosen = null
            editing = null
            updateSave()
            refresh()
            toast(activity.tr("\u0110\u00E3 l\u01B0u"))
        }

        val content = LinearLayout(activity).apply { orientation = LinearLayout.VERTICAL }
        content.addView(word, LinearLayout.LayoutParams(-1, -2))
        content.addView(spacer(8))
        content.addView(query, LinearLayout.LayoutParams(-1, -2))
        content.addView(picksScroll, LinearLayout.LayoutParams(-1, -2))
        val statusRow = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(status, LinearLayout.LayoutParams(0, -2, 1f))
            addView(save, LinearLayout.LayoutParams(-2, -2))
        }
        content.addView(statusRow)
        content.addView(spacer(8))
        content.addView(filter, LinearLayout.LayoutParams(-1, -2))
        content.addView(spacer(8))
        content.addView(listBox(rows))
        updateSave()
        refresh()
        showDialog(content, title)
    }

    // ------------------------------------------------------------ thanh ngu va cum rieng

    fun idiomDialog() {
        var editing: String? = null
        val title = label("", 22f)
        val input = field(activity.tr("C\u1EE5m m\u1EDBi, t\u1EEB 2 \u0111\u1EBFn 12 t\u1EEB"))
        val hint = label(activity.tr("G\u00F5 c\u1EA3 c\u1EE5m, v\u00ED d\u1EE5: m\u01B0a d\u1EA7m th\u1EA5m l\u00E2u"), 13f, muted())
        val add = styledButton(activity.tr("Th\u00EAm")).apply { isEnabled = false }
        val filter = field(activity.tr("T\u00ECm trong danh s\u00E1ch"))

        lateinit var rows: Rows

        fun entries(): List<Entry> {
            val q = Idioms.norm(filter.text.toString())
            return Idioms.userPhrases(activity)
                .filter { q.isEmpty() || it.contains(q) }
                .map { Entry(it, it, activity.tr("c\u1EE7a anh"), null) }
        }

        fun refresh() {
            title.text = activity.tr("Th\u00E0nh ng\u1EEF, c\u1EE5m t\u1EEB ({0})", Idioms.userPhrases(activity).size)
            rows.show(entries())
            add.text = if (editing == null) activity.tr("Th\u00EAm") else activity.tr("L\u01B0u")
        }

        rows = Rows(ListView(activity), { entry ->
            input.setText(entry.key)
            editing = entry.key
            refresh()
        }) { entry ->
            Idioms.removeUser(activity, entry.key)
            if (editing == entry.key) editing = null
            refresh()
            toast(activity.tr("\u0110\u00E3 x\u00F3a"))
        }

        onChange(input) {
            add.isEnabled = Idioms.cleanPhrase(input.text.toString()) != null
            dim(add)
        }
        dim(add)
        onChange(filter) { rows.show(entries()) }
        add.setOnClickListener {
            val text = input.text.toString()
            val clean = Idioms.cleanPhrase(text)
            if (clean == null) {
                toast(activity.tr("C\u1EE5m c\u1EA7n t\u1EEB 2 \u0111\u1EBFn 12 t\u1EEB"))
                return@setOnClickListener
            }
            val old = editing
            if (old != null && old != clean) Idioms.removeUser(activity, old)
            if (Idioms.addUser(activity, clean) || old == clean) {
                input.setText("")
                editing = null
                refresh()
                toast(activity.tr("\u0110\u00E3 l\u01B0u"))
            } else {
                toast(activity.tr("C\u1EE5m \u0111\u00E3 c\u00F3"))
            }
        }

        val content = LinearLayout(activity).apply { orientation = LinearLayout.VERTICAL }
        content.addView(input, LinearLayout.LayoutParams(-1, -2))
        val addRow = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(hint, LinearLayout.LayoutParams(0, -2, 1f))
            addView(add, LinearLayout.LayoutParams(-2, -2))
        }
        content.addView(addRow)
        content.addView(spacer(8))
        content.addView(filter, LinearLayout.LayoutParams(-1, -2))
        content.addView(spacer(8))
        content.addView(listBox(rows))
        refresh()
        showDialog(content, title)
    }

    // ------------------------------------------------------------ tu da hoc

    fun learnedDialog() {
        val provider = VietnameseSuggestionProvider(activity)
        val title = label("", 22f)
        val filter = field(activity.tr("T\u00ECm trong danh s\u00E1ch"))
        lateinit var rows: Rows

        fun entries(): List<Entry> {
            val q = Idioms.norm(filter.text.toString())
            return provider.learnedList()
                .filter { q.isEmpty() || it.first.contains(q) }
                .map { Entry(it.first, it.first, "\u00D7" + it.second, null) }
        }

        fun refresh() {
            title.text = activity.tr("T\u1EEB \u0111\u00E3 h\u1ECDc ({0})", provider.learnedList().size)
            rows.show(entries())
        }

        rows = Rows(ListView(activity), null) { entry ->
            provider.forget(entry.key)
            refresh()
        }
        onChange(filter) { rows.show(entries()) }

        val content = LinearLayout(activity).apply { orientation = LinearLayout.VERTICAL }
        content.addView(filter, LinearLayout.LayoutParams(-1, -2))
        content.addView(spacer(8))
        content.addView(listBox(rows, 360))
        refresh()
        showDialog(content, title)
    }

    fun confirmForgetAll(onDone: () -> Unit) {
        val dialog = AlertDialog.Builder(activity)
            .setMessage(activity.tr("X\u00F3a to\u00E0n b\u1ED9 t\u1EEB v\u00E0 c\u1EB7p t\u1EEB \u0111\u00E3 h\u1ECDc tr\u00EAn m\u00E1y n\u00E0y?"))
            .setNegativeButton(android.R.string.cancel, null)
            .setPositiveButton(activity.tr("X\u00F3a")) { _, _ ->
                VietnameseSuggestionProvider(activity).forgetAll()
                toast(activity.tr("\u0110\u00E3 x\u00F3a"))
                onDone()
            }
            .show()
        style(dialog)
    }
}
