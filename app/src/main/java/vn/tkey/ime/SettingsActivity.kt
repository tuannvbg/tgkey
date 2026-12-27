package vn.tkey.ime

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import vn.tkey.R
import vn.tkey.engine.Method

/** Man hinh Cai dat toi gian, khong phu thuoc thu vien ngoai. */
class SettingsActivity : Activity() {

    private lateinit var settings: KeyboardSettings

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
            Method.VNI to getString(R.string.method_vni),
            Method.MICROSOFT_WINDOWS to getString(R.string.method_ms_windows),
            Method.MICROSOFT_UNIKEY to getString(R.string.method_ms_unikey)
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
}
