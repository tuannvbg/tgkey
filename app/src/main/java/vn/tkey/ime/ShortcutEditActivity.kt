package vn.tkey.ime

import android.app.Activity
import android.app.AlertDialog
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.InputFilter
import android.text.InputType
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

/** Dialog for adding or editing a shortcut (abbreviation + full text), like TKey: Paste, Delete, Cancel, Save. */
class ShortcutEditActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val d = resources.displayMetrics.density
        val shortcuts = Shortcuts(this)
        val old = intent.getStringExtra("edit")
        val oldValue = old?.let { shortcuts.all()[it] }.orEmpty()

        val head = TextView(this).apply { textSize = 20f; text = tr("G\u00F5 t\u1EAFt") }
        val abbr = EditText(this).apply {
            hint = tr("T\u1EEB vi\u1EBFt t\u1EAFt (a\u2013z, 0\u20139)")
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            filters = arrayOf(
                InputFilter { src, _, _, _, _, _ ->
                    src.filter { it.code < 128 && it.isLetterOrDigit() }.toString().lowercase()
                },
                InputFilter.LengthFilter(20)
            )
            setText(old.orEmpty())
            setSelection(text.length)
        }
        val full = EditText(this).apply {
            hint = tr("N\u1ED9i dung thay th\u1EBF")
            gravity = Gravity.TOP
            minLines = 3
            filters = arrayOf(InputFilter.LengthFilter(2000))
            setText(oldValue)
        }

        fun toast(message: String) = Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
        fun changed() = abbr.text.toString() != old.orEmpty() || full.text.toString().trim() != oldValue
        fun tryExit() {
            if (changed() && (abbr.text.isNotBlank() || full.text.isNotBlank())) {
                AlertDialog.Builder(this).setMessage(tr("G\u00F5 t\u1EAFt ch\u01B0a \u0111\u01B0\u1EE3c l\u01B0u. Tho\u00E1t kh\u00F4ng l\u01B0u?"))
                    .setPositiveButton(tr("Tho\u00E1t")) { _, _ -> finish() }
                    .setNegativeButton(tr("\u1EDE l\u1EA1i"), null)
                    .show()
            } else {
                finish()
            }
        }

        val paste = Button(this).apply {
            text = tr("D\u00E1n")
            setOnClickListener {
                val clip = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val pasted = clip.primaryClip?.getItemAt(0)?.coerceToText(this@ShortcutEditActivity)?.toString().orEmpty()
                full.text.insert(full.selectionStart.coerceAtLeast(0), pasted)
            }
        }
        val delete = Button(this).apply {
            text = tr("XO\u00C1")
            setOnClickListener {
                shortcuts.remove(old.orEmpty())
                toast(tr("\u0110\u00E3 xo\u00E1 g\u00F5 t\u1EAFt."))
                finish()
            }
        }
        val cancel = Button(this).apply { text = tr("H\u1EE6Y"); setOnClickListener { tryExit() } }
        val save = Button(this).apply {
            text = tr("L\u01AFU")
            setOnClickListener {
                val key = abbr.text.toString().trim().lowercase()
                val value = full.text.toString().trim()
                if (key.isEmpty() || value.isEmpty()) {
                    toast(tr("Nh\u1EADp c\u1EA3 t\u1EEB vi\u1EBFt t\u1EAFt v\u00E0 n\u1ED9i dung."))
                    return@setOnClickListener
                }
                if (old != null && old != key) shortcuts.remove(old)
                shortcuts.put(key, value)
                toast(tr("\u0110\u00E3 l\u01B0u g\u00F5 t\u1EAFt."))
                finish()
            }
        }

        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        fun add(button: Button) {
            button.textSize = 13f
            button.minWidth = 0
            button.minimumWidth = 0
            button.setPadding((6 * d).toInt(), 0, (6 * d).toInt(), 0)
            row.addView(button, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        }
        add(paste)
        if (old != null) add(delete)
        add(cancel)
        add(save)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding((20 * d).toInt(), (20 * d).toInt(), (20 * d).toInt(), (8 * d).toInt())
            addView(head)
            addView(abbr)
            addView(full)
            addView(row)
        }
        setContentView(box)
        window.setLayout((resources.displayMetrics.widthPixels * 0.92f).toInt(), WindowManager.LayoutParams.WRAP_CONTENT)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
        (if (old == null) abbr else full).requestFocus()
    }
}
