package vn.tkey.ime

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ArrayAdapter
import android.widget.AdapterView
import android.widget.Spinner
import android.view.View
import android.widget.ScrollView
import android.widget.Switch
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import vn.tkey.R
import vn.tkey.engine.Method

/** Man hinh Cai dat toi gian, khong phu thuoc thu vien ngoai. */
class SettingsActivity : Activity() {

    private lateinit var settings: KeyboardSettings
    private val shortcuts by lazy { Shortcuts(this) }
    private val notes by lazy { Notes(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        settings = KeyboardSettings(this)
        title = getString(R.string.settings_title)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (24 * resources.displayMetrics.density).toInt()
            setPadding(pad, pad, pad, pad)
        }

        box.addView(header(getString(R.string.settings_method)))
        box.addView(methodGroup())

        box.addView(header(getString(R.string.settings_keyboard_theme)))
        val themes = KeyboardTheme.values()
        box.addView(Spinner(this).apply {
            adapter = ArrayAdapter(this@SettingsActivity, android.R.layout.simple_spinner_dropdown_item,
                listOf(R.string.theme_system, R.string.theme_light, R.string.theme_dark, R.string.theme_blue)
                    .map { getString(it) })
            setSelection(settings.theme.ordinal)
            onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    settings.theme = themes[position]
                }
                override fun onNothingSelected(parent: AdapterView<*>?) = Unit
            }
        })

        box.addView(header(getString(R.string.settings_shortcuts)))
        box.addView(hint(getString(R.string.settings_shortcuts_hint)))
        box.addView(action(getString(R.string.settings_shortcuts_edit)) {
            editText(
                title = getString(R.string.settings_shortcuts),
                initial = shortcuts.asText(),
                hint = "vn=Việt Nam",
                deletionCount = { next ->
                    val keys = next.lineSequence().filter { '=' in it && it.substringAfter('=').isNotBlank() }
                        .map { it.substringBefore('=').trim().lowercase() }.toSet()
                    shortcuts.all().keys.count { it !in keys }
                }
            ) {
                shortcuts.replaceAll(it)
                toast(getString(R.string.settings_saved))
            }
        })

        box.addView(header(getString(R.string.settings_notes)))
        box.addView(action(getString(R.string.settings_notes_edit)) {
            editText(
                title = getString(R.string.settings_notes),
                initial = notes.text,
                hint = getString(R.string.tools_note_hint),
                deletionCount = { next ->
                    val remaining = next.lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toMutableList()
                    notes.all().count { !remaining.remove(it) }
                }
            ) {
                notes.text = it
                toast(getString(R.string.settings_saved))
            }
        })

        box.addView(header(getString(R.string.settings_switches)))
        box.addView(toggle(R.string.settings_english, settings.englishDetection) {
            settings.englishDetection = it
        })
        box.addView(toggle(R.string.settings_validate, settings.validation) {
            settings.validation = it
        })
        box.addView(toggle(R.string.settings_vibrate, settings.vibrate) {
            settings.vibrate = it
        })

        box.addView(hint(getString(R.string.settings_note)))

        setContentView(ScrollView(this).apply { addView(box) })
    }

    private fun methodGroup(): RadioGroup {
        val group = RadioGroup(this)
        val options = listOf(
            Method.TELEX to getString(R.string.method_telex),
            Method.TELEX_SMART to getString(R.string.method_telex_smart),
            Method.VNI to getString(R.string.method_vni),
            Method.MICROSOFT to getString(R.string.method_microsoft)
        )
        options.forEachIndexed { index, (method, label) ->
            val button = RadioButton(this).apply {
                id = index + 1000
                text = label
                isChecked = settings.method == method
                setOnCheckedChangeListener { _, checked -> if (checked) settings.method = method }
            }
            group.addView(button)
        }
        return group
    }

    private fun toggle(labelRes: Int, checked: Boolean, onChange: (Boolean) -> Unit): Switch =
        Switch(this).apply {
            setText(labelRes)
            isChecked = checked
            setPadding(0, 16, 0, 16)
            setOnCheckedChangeListener { _, value -> onChange(value) }
        }

    private fun header(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 18f
        setPadding(0, 24, 0, 8)
    }

    private fun hint(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 14f
        setPadding(0, 24, 0, 0)
    }

    private fun action(label: String, onTap: () -> Unit): TextView = TextView(this).apply {
        text = label
        textSize = 16f
        setPadding(0, dp(12), 0, dp(12))
        isClickable = true
        setOnClickListener { onTap() }
    }

    private fun editText(title: String, initial: String, hint: String, deletionCount: (String) -> Int, onSave: (String) -> Unit) {
        val input = EditText(this).apply {
            setText(initial)
            this.hint = hint
            minLines = 6
            gravity = android.view.Gravity.TOP
        }
        val dialog = AlertDialog.Builder(this)
            .setTitle(title)
            .setView(input)
            .setPositiveButton(R.string.tools_note_save, null)
            .setNegativeButton(android.R.string.cancel, null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val next = input.text.toString()
                val removed = deletionCount(next)
                if (removed == 0) {
                    onSave(next)
                    dialog.dismiss()
                } else {
                    AlertDialog.Builder(this)
                        .setMessage(getString(R.string.confirm_delete_items, removed))
                        .setNegativeButton(android.R.string.cancel, null)
                        .setPositiveButton(R.string.confirm_delete) { _, _ ->
                            onSave(next)
                            dialog.dismiss()
                        }.show()
                }
            }
        }
        dialog.show()
    }

    private fun toast(text: String) =
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
}
