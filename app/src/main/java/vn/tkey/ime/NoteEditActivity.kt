package vn.tkey.ime

import android.app.Activity
import android.app.AlertDialog
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.InputFilter
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

/** Dialog for adding or editing a note, like TKey: Paste, Delete, Cancel, Save. */
class NoteEditActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val d = resources.displayMetrics.density
        val notes = Notes(this)
        val old = intent.getStringExtra("edit")

        val head = TextView(this).apply { textSize = 20f; text = tr("Ghi ch\u00FA") }
        val field = EditText(this).apply {
            hint = tr("Nh\u1EADp ghi ch\u00FA\u2026")
            gravity = Gravity.TOP
            minLines = 5
            filters = arrayOf(InputFilter.LengthFilter(2000))
            setText(old.orEmpty())
            setSelection(text.length)
        }

        fun toast(message: String) = Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
        fun tryExit() {
            val text = field.text.toString().trim()
            if (text.isNotEmpty() && text != old.orEmpty()) {
                AlertDialog.Builder(this).setMessage(tr("Ghi ch\u00FA ch\u01B0a \u0111\u01B0\u1EE3c l\u01B0u. Tho\u00E1t kh\u00F4ng l\u01B0u?"))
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
                val pasted = clip.primaryClip?.getItemAt(0)?.coerceToText(this@NoteEditActivity)?.toString().orEmpty()
                field.text.insert(field.selectionStart.coerceAtLeast(0), pasted)
            }
        }
        val delete = Button(this).apply {
            text = tr("XO\u00C1")
            setOnClickListener {
                notes.remove(old.orEmpty())
                toast(tr("\u0110\u00E3 xo\u00E1 ghi ch\u00FA."))
                finish()
            }
        }
        val cancel = Button(this).apply { text = tr("H\u1EE6Y"); setOnClickListener { tryExit() } }
        val save = Button(this).apply {
            text = tr("L\u01AFU")
            setOnClickListener {
                val text = field.text.toString().replace('\n', ' ').trim()
                if (text.isEmpty()) {
                    toast(tr("Ghi ch\u00FA \u0111ang tr\u1ED1ng."))
                    return@setOnClickListener
                }
                if (old != null) notes.replace(old, text) else notes.add(text)
                toast(tr("\u0110\u00E3 l\u01B0u ghi ch\u00FA."))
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
            addView(field)
            addView(row)
        }
        setContentView(box)
        window.setLayout((resources.displayMetrics.widthPixels * 0.92f).toInt(), WindowManager.LayoutParams.WRAP_CONTENT)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
        field.requestFocus()
    }
}
