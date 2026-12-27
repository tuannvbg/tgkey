package vn.tkey.ime

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.Toast
import android.os.Bundle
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

    private lateinit var setupStatus: TextView
    private lateinit var chooseKeyboard: Button
    private val imeManager by lazy { getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager }
    private val imeComponent by lazy { ComponentName(this, VietnameseImeService::class.java) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        settings = KeyboardSettings(this)
        title = "Cài đặt bàn phím TGKey"
        actionBar?.setDisplayHomeAsUpEnabled(true)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            val pad = (24 * resources.displayMetrics.density).toInt()
            setPadding(pad, pad, pad, pad)
        }

        if (actionBar == null) {
            box.addView(Button(this).apply {
                text = "Quay lại"
                setOnClickListener { finish() }
            })
        }
        box.addView(header("Thiết lập bàn phím"))
        setupStatus = TextView(this)
        box.addView(setupStatus)
        box.addView(Button(this).apply {
            text = "1. Bật TGKey trong hệ thống"
            setOnClickListener {
                try {
                    startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
                } catch (_: ActivityNotFoundException) {
                    Toast.makeText(this@SettingsActivity, "Mở Cài đặt hệ thống và tìm Bàn phím", Toast.LENGTH_LONG).show()
                }
            }
        })
        chooseKeyboard = Button(this).apply {
            text = "2. Chọn TGKey làm mặc định"
            setOnClickListener { imeManager.showInputMethodPicker() }
        }
        box.addView(chooseKeyboard)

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

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onResume() {
        super.onResume()
        refreshKeyboardStatus()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) refreshKeyboardStatus()
    }

    private fun refreshKeyboardStatus() {
        if (!::setupStatus.isInitialized || !::chooseKeyboard.isInitialized) return
        val enabled = imeManager.enabledInputMethodList.any {
            ComponentName.unflattenFromString(it.id) == imeComponent
        }
        val selected = Settings.Secure.getString(contentResolver, Settings.Secure.DEFAULT_INPUT_METHOD)
            ?.let { ComponentName.unflattenFromString(it) } == imeComponent
        chooseKeyboard.isEnabled = enabled
        setupStatus.text = when {
            selected -> "TGKey đang là bàn phím mặc định."
            enabled -> "TGKey đã bật. Bấm bước 2 rồi chọn TGKey."
            else -> "TGKey chưa bật. Bấm bước 1 để thêm vào danh sách."
        }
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
