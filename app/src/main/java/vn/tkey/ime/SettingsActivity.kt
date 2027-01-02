package vn.tkey.ime

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.TypedValue
import android.view.Gravity
import android.text.Editable
import android.text.TextWatcher
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ListView
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import vn.tkey.R
import vn.tkey.engine.Method

/** Man hinh Cai dat: the bo goc, thanh dieu huong 4 tab, khong phu thuoc thu vien ngoai. */
@Suppress("DEPRECATION")
class SettingsActivity : Activity() {

    private var createdLang: String? = null

    override fun attachBaseContext(newBase: android.content.Context) {
        createdLang = KeyboardSettings(newBase).uiLanguage
        super.attachBaseContext(UiLanguage.wrap(newBase))
    }

    private lateinit var settings: KeyboardSettings
    private val shortcuts by lazy { Shortcuts(this) }
    private val notes by lazy { Notes(this) }
    private val excluded by lazy { ExcludedApps(this) }
    private val appLanguages by lazy { AppLanguages(this) }

    private lateinit var content: LinearLayout
    private lateinit var nav: LinearLayout
    private var tab = 0

    private val tabTitles get() = listOf(tr("Cài đặt"), tr("Giao diện"), tr("Tiện ích"), tr("Giới thiệu"))
    private val tabGlyphs = listOf("\u2328", "\u25D0", "\u270E", "\u24D8")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        settings = KeyboardSettings(this)
        title = getString(R.string.settings_title)
        actionBar?.hide()
        tab = savedInstanceState?.getInt("tab") ?: intent.getIntExtra("tab", 0)

        val root = FrameLayout(this)
        root.setBackgroundColor(bg())

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            setPadding(0, 0, 0, dp(110))
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(8), dp(16), dp(16))
        }
        scroll.addView(content)
        root.addView(scroll, FrameLayout.LayoutParams(-1, -1))

        nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(6), dp(6), dp(6), dp(6))
            background = rounded(card(), dp(34), stroke = line())
            elevation = dp(8).toFloat()
        }
        root.addView(
            nav,
            FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL).apply {
                bottomMargin = dp(20)
            }
        )

        root.setOnApplyWindowInsetsListener { v, insets ->
            v.setPadding(0, insets.systemWindowInsetTop, 0, insets.systemWindowInsetBottom)
            insets
        }
        window.statusBarColor = bg()
        window.decorView.systemUiVisibility =
            if (dark()) 0 else View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        val langNow = KeyboardSettings(this).uiLanguage
        if (createdLang != null && createdLang != langNow) {
            recreate()
            return
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("tab", tab)
    }

    // ---------------------------------------------------------------- mau sac

    private fun dark(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun bg() = if (dark()) 0xFF000000.toInt() else 0xFFF2F2F7.toInt()
    private fun card() = if (dark()) 0xFF1C1C1E.toInt() else Color.WHITE
    private fun ink() = if (dark()) Color.WHITE else 0xFF111114.toInt()
    private fun muted() = if (dark()) 0xFF98989F.toInt() else 0xFF6C6C70.toInt()
    private fun line() = if (dark()) 0xFF38383A.toInt() else 0xFFE5E5EA.toInt()
    private fun accent() = 0xFF4C84FF.toInt()
    private fun segmentBg() = if (dark()) 0xFF2C2C2E.toInt() else 0xFFE9E9EE.toInt()

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int, stroke: Int? = null): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            if (stroke != null) setStroke(dp(1), stroke)
        }

    // ---------------------------------------------------------------- khung trang

    private fun render() {
        content.removeAllViews()
        content.addView(TextView(this).apply {
            text = tr("\u2039  Quay lại")
            textSize = 16f
            setTextColor(accent())
            gravity = Gravity.CENTER_VERTICAL
            minHeight = dp(44)
            isClickable = true
            setOnClickListener { finish() }
        })
        content.addView(TextView(this).apply {
            text = if (tab == 0) "TGKey" else tabTitles[tab]
            textSize = 34f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(ink())
            setPadding(dp(4), dp(4), 0, dp(8))
        })

        when (tab) {
            0 -> pageTyping()
            1 -> pageTheme()
            2 -> pageShortcuts()
            else -> pageAbout()
        }
        renderNav()
    }

    private fun renderNav() {
        nav.removeAllViews()
        for (i in tabTitles.indices) {
            val selected = i == tab
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(14), dp(7), dp(14), dp(7))
                minimumWidth = dp(70)
                background = if (selected) rounded(accent(), dp(28)) else null
                isClickable = true
                setOnClickListener {
                    tab = i
                    render()
                }
            }
            item.addView(TextView(this).apply {
                text = tabGlyphs[i]
                textSize = 20f
                gravity = Gravity.CENTER
                setTextColor(if (selected) Color.WHITE else muted())
            })
            item.addView(TextView(this).apply {
                text = tabTitles[i]
                textSize = 11f
                gravity = Gravity.CENTER
                setTextColor(if (selected) Color.WHITE else muted())
            })
            nav.addView(item)
        }
    }

    // ---------------------------------------------------------------- thanh phan

    private fun caption(text: String): TextView = TextView(this).apply {
        this.text = text.uppercase()
        textSize = 13f
        setTextColor(muted())
        setPadding(dp(16), dp(20), dp(16), dp(8))
    }

    private fun footnote(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 13f
        setTextColor(muted())
        setPadding(dp(16), dp(8), dp(16), 0)
    }

    private fun cardOf(vararg rows: View): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        background = rounded(card(), dp(20))
        clipToOutline = true
        rows.forEachIndexed { index, view ->
            if (index > 0) {
                addView(View(this@SettingsActivity).apply { setBackgroundColor(line()) },
                    LinearLayout.LayoutParams(-1, 1).apply { leftMargin = dp(16) })
            }
            addView(view, LinearLayout.LayoutParams(-1, -2))
        }
    }

    private fun addCard(vararg rows: View) {
        content.addView(cardOf(*rows), LinearLayout.LayoutParams(-1, -2))
    }

    private fun row(
        title: String,
        subtitle: String? = null,
        trailing: View? = null,
        onTap: (() -> Unit)? = null
    ): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        minimumHeight = dp(58)
        setPadding(dp(16), dp(10), dp(16), dp(10))
        val labels = LinearLayout(this@SettingsActivity).apply {
            orientation = LinearLayout.VERTICAL
            addView(TextView(this@SettingsActivity).apply {
                text = title
                textSize = 17f
                setTextColor(ink())
            })
            if (subtitle != null) {
                addView(TextView(this@SettingsActivity).apply {
                    text = subtitle
                    textSize = 14f
                    setTextColor(muted())
                    setPadding(0, dp(2), 0, 0)
                })
            }
        }
        addView(labels, LinearLayout.LayoutParams(0, -2, 1f))
        if (trailing != null) {
            if (trailing is TextView) {
                trailing.maxWidth = (resources.displayMetrics.widthPixels * 0.4f).toInt()
                trailing.gravity = Gravity.END
            }
            addView(trailing, LinearLayout.LayoutParams(-2, -2).apply { leftMargin = dp(12) })
        }
        if (onTap != null) {
            isClickable = true
            val value = TypedValue()
            if (this@SettingsActivity.theme.resolveAttribute(android.R.attr.selectableItemBackground, value, true) &&
                value.resourceId != 0
            ) {
                setBackgroundResource(value.resourceId)
            }
            setOnClickListener { onTap() }
        }
    }

    private fun linkText(label: String): TextView = TextView(this).apply {
        text = label
        textSize = 16f
        setTextColor(accent())
    }

    private fun chevron(value: String? = null): TextView = TextView(this).apply {
        text = if (value.isNullOrEmpty()) "\u203A" else "$value  \u203A"
        textSize = 16f
        setTextColor(muted())
    }

    private fun toggleRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit): LinearLayout {
        val toggle = Switch(this).apply {
            isChecked = checked
            setOnCheckedChangeListener { _, value -> onChange(value) }
        }
        return row(title, subtitle, toggle) { toggle.isChecked = !toggle.isChecked }
    }

    /** Khoi canh bao va nut cua Tu dong mu, dat ngay duoi cong tac nhu TKey. */
    private fun smartMarksNote(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(14), dp(16), dp(16))
        addView(TextView(this@SettingsActivity).apply {
            text = getString(R.string.smart_warn)
            textSize = 15f
            setTextColor(0xFFFF9F8A.toInt())
        })
        addView(outlineButton(getString(R.string.smart_learn_btn)) {
            startActivity(Intent(this@SettingsActivity, TypingLessonActivity::class.java))
        }, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(12) })
        addView(TextView(this@SettingsActivity).apply {
            text = getString(R.string.smart_note)
            textSize = 13f
            setTextColor(muted())
            setPadding(0, dp(14), 0, 0)
        })
        val buttons = LinearLayout(this@SettingsActivity).apply { orientation = LinearLayout.HORIZONTAL }
        buttons.addView(TextView(this@SettingsActivity).apply {
            text = getString(R.string.smart_room_btn)
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = rounded(accent(), dp(24))
            setPadding(dp(20), dp(10), dp(20), dp(10))
            isClickable = true
            setOnClickListener { startActivity(Intent(this@SettingsActivity, SmartRoomActivity::class.java)) }
        }, LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(10) })
        buttons.addView(outlineButton(getString(R.string.send_feedback)) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/tuannvbg/tgkey/issues")))
        })
        addView(buttons, LinearLayout.LayoutParams(-2, -2).apply { topMargin = dp(12) })
    }

    private fun outlineButton(label: String, onTap: () -> Unit): TextView = TextView(this).apply {
        text = label
        textSize = 15f
        gravity = Gravity.CENTER
        setTextColor(accent())
        setPadding(dp(20), dp(10), dp(20), dp(10))
        background = rounded(Color.TRANSPARENT, dp(24), stroke = accent())
        isClickable = true
        setOnClickListener { onTap() }
    }

    private fun segmented(options: List<String>, selected: Int, onSelect: (Int) -> Unit): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(3), dp(3), dp(3), dp(3))
            background = rounded(segmentBg(), dp(13))
            options.forEachIndexed { index, label ->
                addView(TextView(this@SettingsActivity).apply {
                    text = label
                    textSize = 14f
                    gravity = Gravity.CENTER
                    minHeight = dp(40)
                    setTypeface(typeface, if (index == selected) Typeface.BOLD else Typeface.NORMAL)
                    setTextColor(if (index == selected) Color.WHITE else ink())
                    if (index == selected) background = rounded(accent(), dp(10))
                    isClickable = true
                    setOnClickListener { onSelect(index) }
                }, LinearLayout.LayoutParams(0, -2, 1f))
            }
        }

    /** Like [segmented] but wraps onto several rows, for labels that do not fit on one line. */
    private fun segmentedRows(options: List<String>, selected: Int, perRow: Int, onSelect: (Int) -> Unit): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(3), dp(3), dp(3), dp(3))
            background = rounded(segmentBg(), dp(13))
            options.chunked(perRow).forEachIndexed { row, chunk ->
                addView(LinearLayout(this@SettingsActivity).apply {
                    orientation = LinearLayout.HORIZONTAL
                    chunk.forEachIndexed { col, label ->
                        val index = row * perRow + col
                        addView(TextView(this@SettingsActivity).apply {
                            text = label
                            textSize = 14f
                            gravity = Gravity.CENTER
                            minHeight = dp(44)
                            maxLines = 1
                            setTypeface(typeface, if (index == selected) Typeface.BOLD else Typeface.NORMAL)
                            setTextColor(if (index == selected) Color.WHITE else ink())
                            if (index == selected) background = rounded(accent(), dp(10))
                            isClickable = true
                            setOnClickListener { onSelect(index) }
                        }, LinearLayout.LayoutParams(0, -2, 1f))
                    }
                }, LinearLayout.LayoutParams(-1, -2))
            }
        }

    /** Thanh chon do rung khi cham phim, rung thu ngay khi keo. */
    private fun feelRow(): LinearLayout {
        val names = listOf(tr("Rất nhẹ"), tr("Nhẹ"), tr("Vừa"), tr("Mạnh"), tr("Rất mạnh"))
        val label = TextView(this).apply {
            text = tr("Độ rung: {0}", names[settings.typingFeel])
            textSize = 16f
            setTextColor(ink())
        }
        val bar = SeekBar(this).apply {
            max = TypingFeel.LEVELS - 1
            progress = settings.typingFeel
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    settings.typingFeel = value
                    label.text = tr("Độ rung: {0}", names[value])
                    TypingFeel.buzz(this@SettingsActivity, value)
                }

                override fun onStartTrackingTouch(bar: SeekBar?) {}

                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            addView(label)
            addView(bar, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) })
        }
    }

    private fun toast(text: String) = Toast.makeText(this, text, Toast.LENGTH_SHORT).show()

    // ---------------------------------------------------------------- tab 1: kieu go

    private fun isEnabled(): Boolean {
        val manager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        return manager.enabledInputMethodList.any { it.packageName == packageName }
    }

    private fun isDefault(): Boolean =
        Settings.Secure.getString(contentResolver, Settings.Secure.DEFAULT_INPUT_METHOD)
            ?.startsWith("$packageName/") == true

    private fun pageTyping() {
        val enabled = isEnabled()
        val default = isDefault()
        val badge = TextView(this).apply {
            text = if (enabled && default) "\u2713" else "!"
            textSize = 18f
            setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(if (enabled && default) 0xFF30D158.toInt() else 0xFFFF9F0A.toInt())
            }
            minWidth = dp(34)
            minHeight = dp(34)
        }
        val status = when {
            enabled && default -> tr("TGKey đang là bàn phím mặc định") to tr("Thử gõ ở bất kỳ ô nhập nào.")
            enabled -> tr("TGKey đã bật") to tr("Chọn TGKey làm bàn phím mặc định để dùng.")
            else -> tr("TGKey chưa được bật") to tr("Bật TGKey trong hệ thống để bắt đầu gõ.")
        }
        addCard(
            row(status.first, status.second, badge),
            row(tr("Bật TGKey trong hệ thống"), tr("Mở danh sách bàn phím của máy"), chevron()) {
                startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
            },
            row(tr("Chọn TGKey làm bàn phím mặc định"), tr("Mở bảng chọn bàn phím"), chevron()) {
                (getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager).showInputMethodPicker()
            }
        )

        content.addView(caption(tr("Thử bàn phím")))
        addCard(LinearLayout(this).apply {
            setPadding(dp(12), dp(12), dp(12), dp(12))
            addView(EditText(this@SettingsActivity).apply {
                hint = tr("Chạm vào đây, chọn TGKey bằng nút đổi bàn phím rồi gõ")
                textSize = 17f
                inputType = android.text.InputType.TYPE_CLASS_TEXT or
                    android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES or
                    android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE
                minLines = 2
                gravity = Gravity.TOP
                setTextColor(ink())
                setHintTextColor(muted())
                background = rounded(segmentBg(), dp(12))
                setPadding(dp(14), dp(12), dp(14), dp(12))
            }, LinearLayout.LayoutParams(-1, -2))
        })

        content.addView(caption(tr("Kiểu gõ")))
        val methods = listOf(Method.TELEX, Method.TELEX_SMART, Method.VNI, Method.MICROSOFT, Method.HYBRID, Method.TELEX_MS)
        val labels = listOf("Telex", "Smart", "VNI", "Microsoft", "Telex + VNI", "Telex + MS")
        val descriptions = listOf(
            tr("Telex chuẩn: dấu thanh đặt sau chữ, quen thuộc như UniKey."),
            tr("Telex Smart: cho gõ dấu thanh trước hoặc sau dấu chữ, toisw hay toiws đều ra tới."),
            tr("VNI: gõ dấu bằng phím số, 1–5 là dấu thanh, 6–8 là dấu chữ."),
            tr("Microsoft: bố cục Vietnamese của Windows, 1 ă, 2 â, 3 ê, 4 ô, 5–9 là dấu thanh."),
            tr("Telex + VNI: gõ được cả hai kiểu, dấu thanh bằng chữ như Telex và bằng số như VNI."),
            tr("Telex + Microsoft: dấu thanh bằng chữ như Telex hoặc bằng số 5–9 như Microsoft; 1 ă, 2 â, 3 ê, 4 ô; [ ư, ] ơ.")
        )
        val current = methods.indexOf(settings.method).coerceAtLeast(0)
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            addView(segmentedRows(labels, current, 3) { index ->
                settings.method = methods[index]
                if (settings.pickSwitchesToVi) settings.englishMode = false
                render()
            })
            addView(TextView(this@SettingsActivity).apply {
                text = descriptions[current]
                textSize = 14f
                setTextColor(muted())
                setPadding(dp(4), dp(10), dp(4), dp(2))
            })
        }
        addCard(box)

        addCard(
            row(tr("Học gõ tiếng Việt"), tr("Luyện Telex hoặc VNI qua 19 dòng ngắn"), chevron()) {
                startActivity(Intent(this, TypingLessonActivity::class.java))
            }
        )

        content.addView(caption(tr("Tính năng")))
        addCard(
            toggleRow(tr("Nhận diện tiếng Anh"), tr("Giữ nguyên từ tiếng Anh thông dụng"), settings.englishDetection) {
                settings.englishDetection = it
            },
            toggleRow(tr("Tự chuyển Anh/Việt"), tr("Tự chuyển sang tiếng Anh khi gõ từ tiếng Anh, và về tiếng Việt khi gõ từ tiếng Việt. Tắt: bàn phím luôn ở yên ngôn ngữ đang chọn, chỉ đổi khi bạn chạm VI/EN."), settings.autoSwitch) {
                settings.autoSwitch = it
                render()
            },
            *(if (settings.autoSwitch) arrayOf<View>(
                row(
                    "EN → VI khi nhấn Space (thử nghiệm)",
                    "Không kích hoạt: giữ logic cũ. Ưu tiên Anh: giữ sex. Ưu tiên Việt: sex (Telex), se4 (VNI) → sẽ sau Space.",
                    linkText(arrayOf("Không kích hoạt", "Ưu tiên tiếng Anh", "Ưu tiên tiếng Việt")[settings.autoSwitchOnSpaceMode])
                ) {
                    AlertDialog.Builder(this)
                        .setTitle("EN → VI khi nhấn Space")
                        .setSingleChoiceItems(
                            arrayOf("Không kích hoạt", "Ưu tiên tiếng Anh", "Ưu tiên tiếng Việt"),
                            settings.autoSwitchOnSpaceMode
                        ) { dialog, which ->
                            settings.autoSwitchOnSpaceMode = which
                            dialog.dismiss()
                            render()
                        }
                        .show()
                },
                toggleRow(tr("Tạm dừng 5 giây"), tr("Sau khi bạn chạm VI/EN, không tự chuyển trong 5 giây."), settings.autoSwitchPause) {
                    settings.autoSwitchPause = it
                }
            ) else emptyArray<View>()),
            row(
                tr("Đặt dấu"),
                tr("Vị trí dấu trên oa, oe, uy: kiểu mới (hoà, thuý) hoặc kiểu cũ (hòa, thúy)."),
                linkText(if (settings.modernTone) tr("hoà, thuý") else tr("hòa, thúy"))
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Đặt dấu"))
                    .setSingleChoiceItems(
                        arrayOf(tr("hoà, thuý (kiểu mới)"), tr("hòa, thúy (kiểu cũ)")),
                        if (settings.modernTone) 0 else 1
                    ) { d, which ->
                        settings.modernTone = which == 0
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            toggleRow(tr("Kiểm tra chính tả"), tr("Chỉ thêm dấu khi từ đúng quy tắc chính tả tiếng Việt."), settings.validation) {
                settings.validation = it
            },
            toggleRow(tr("Trả lại phím khi sai"), tr("Khi gõ xong một từ không phải tiếng Việt hợp lệ, trả lại đúng các phím đã gõ. Cần bật Kiểm tra chính tả."), settings.restoreInvalid) {
                settings.restoreInvalid = it
            },
            toggleRow(tr("Xóa trọn chữ cái"), tr("Bật: tô → t. Tắt: tô → to khi đang gõ Telex."), settings.deleteWholeLetter) {
                settings.deleteWholeLetter = it
            },
            toggleRow(tr("Thêm dấu tự do"), tr("Giữ phím dấu gõ sớm và đặt dấu khi từ đã đủ: truongf rồi w thành trường."), settings.freeMarks) {
                settings.freeMarks = it
            },
            toggleRow(tr("Telex cải tiến"), tr("Gõ đôi ở đầu từ: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th. Gõ uu ra ươ (nuucs ra nước)."), settings.telexPlus) {
                settings.telexPlus = it
            },
            toggleRow(tr("Gõ nhanh phụ âm đầu"), tr("Ở đầu từ: f = ph, j = gi, w = qu. Ví dụ: was ra quá. Chỉ dùng với Telex."), settings.quickStart) {
                settings.quickStart = it
            },
            toggleRow(tr("Gõ nhanh phụ âm cuối"), tr("Sau nguyên âm: h = nh, k = ch, g = ng. Ví dụ: arh ra ảnh."), settings.quickEnd) {
                settings.quickEnd = it
            },
            toggleRow(tr("Rung khi bấm phím"), tr("Rung nhẹ mỗi lần chạm phím"), settings.vibrate) {
                settings.vibrate = it
            },
            feelRow(),
            toggleRow(getString(R.string.key_sound), getString(R.string.key_sound_tip), settings.keySound) {
                settings.keySound = it
            },
            toggleRow(getString(R.string.autocap), getString(R.string.autocap_tip), settings.autoCapital) {
                settings.autoCapital = it
            },
            toggleRow(getString(R.string.double_space), getString(R.string.double_space_tip), settings.doubleSpace) {
                settings.doubleSpace = it
            },
            toggleRow(getString(R.string.web_english), getString(R.string.web_english_tip), settings.webEnglish) {
                settings.webEnglish = it
            },
            toggleRow(getString(R.string.typing_status), getString(R.string.typing_status_tip), settings.typingStatus) {
                settings.typingStatus = it
            },
            row(
                tr("Cách hiện dòng báo kiểu gõ"),
                tr("Default: luôn hiện để biết đang dùng kiểu gõ nào. TGKey: chỉ hiện ít giây khi mở bàn phím hoặc đổi kiểu gõ."),
                linkText(if (settings.statusMode == 0) "Default" else "TGKey")
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Cách hiện dòng báo kiểu gõ"))
                    .setSingleChoiceItems(arrayOf(tr("Default (luôn hiển thị)"), tr("TGKey (hiện ít giây)")), settings.statusMode) { d, which ->
                        settings.statusMode = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            row(
                getString(R.string.style_lang_title),
                null,
                linkText(getString(if (settings.pickSwitchesToVi) R.string.style_lang_vi else R.string.style_lang_keep))
            ) {
                AlertDialog.Builder(this)
                    .setTitle(getString(R.string.style_lang_title))
                    .setSingleChoiceItems(
                        arrayOf(getString(R.string.style_lang_vi), getString(R.string.style_lang_keep)),
                        if (settings.pickSwitchesToVi) 0 else 1
                    ) { d, which ->
                        settings.pickSwitchesToVi = which == 0
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            toggleRow(getString(R.string.smart_marks), getString(R.string.smart_marks_tip), settings.autoMarks) {
                settings.autoMarks = it
            },
            smartMarksNote(),
            toggleRow(tr("Phím emoji cạnh phím cách"), tr("Tắt để phím cách rộng hơn. Vẫn mở emoji bằng icon trên thanh công cụ"), settings.bottomEmoji) {
                settings.bottomEmoji = it
            },
            toggleRow(tr("Gợi ý emoji"), tr("Hiện emoji trên thanh gợi ý khi gõ từ như mưa, ok, cảm ơn"), settings.emojiHints) {
                settings.emojiHints = it
            },
            toggleRow(tr("Gợi ý cụm từ"), tr("Gợi ý phần còn lại của thành ngữ, tục ngữ và cụm hay dùng"), settings.phraseHints) {
                settings.phraseHints = it
            },
            row(
                tr("Cỡ emoji trong bảng"),
                tr("TGKey: emoji to, tăng theo chiều cao bàn phím. Vikey: kiểu gốc, 3 hàng và 7 cột."),
                linkText(if (settings.emojiStyle == 1) "Vikey" else "TGKey")
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Cỡ emoji trong bảng"))
                    .setSingleChoiceItems(arrayOf(tr("TGKey (to, chọn 3–6 hàng)"), tr("Vikey (3 hàng, 7 cột)")), settings.emojiStyle) { d, which ->
                        settings.emojiStyle = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            row(
                tr("Kiểu gợi ý cụm từ"),
                tr("TGKey: thành ngữ, tục ngữ (gõ chó: chó cắn áo rách). TKey: từ ghép hai chữ (chó con, chó mèo). Laban Key: hoàn thành chữ đang gõ (chóng, chóng mặt)."),
                linkText(arrayOf("TGKey", "TKey", "Laban Key")[settings.suggestStyle])
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Kiểu gợi ý cụm từ"))
                    .setSingleChoiceItems(arrayOf(tr("TGKey (mặc định): thành ngữ, tục ngữ"), tr("TKey: từ ghép hai chữ"), tr("Laban Key: hoàn thành chữ đang gõ")), settings.suggestStyle) { d, which ->
                        settings.suggestStyle = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            row(
                tr("Nhãn phím cách"),
                tr("TGKey: phím cách ghi TGKey khi gõ tiếng Việt, English khi gõ tiếng Anh. Vietnamese: ghi Vietnamese/English. Dấu cách: ghi chữ dấu cách theo ngôn ngữ giao diện."),
                linkText(arrayOf("TGKey", "Vietnamese", "Dấu cách")[settings.spaceLabel])
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Nhãn phím cách"))
                    .setSingleChoiceItems(arrayOf(tr("TGKey và English (mặc định)"), tr("Vietnamese và English"), tr("Dấu cách và English")), settings.spaceLabel) { d, which ->
                        settings.spaceLabel = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            row(
                tr("Giao diện thanh gợi ý"),
                tr("TGKey: ghi chú bên trái, cài đặt bên phải. TKey: thêm vạch ngăn giữa các ô. Laban Key: nút menu bên trái, nút emoji bên phải (giữ để vào cài đặt)."),
                linkText(arrayOf("TGKey", "TKey", "Laban Key", "CleverType")[settings.barLayout])
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Giao diện thanh gợi ý"))
                    .setSingleChoiceItems(arrayOf(tr("TGKey (mặc định)"), tr("TKey: có vạch ngăn"), tr("Laban Key: menu và emoji"), "CleverType"), settings.barLayout) { d, which ->
                        settings.barLayout = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            row(
                tr("Ngữ cảnh gợi ý"),
                tr("Chuẩn: giữ các từ đã gõ trước đó để gợi ý đúng cụm, kể cả ở ô chat. Nâng cao: thêm gợi ý từ tiếp theo theo cặp từ."),
                linkText(if (settings.suggestContext == 1) tr("Nâng cao") else tr("Chuẩn"))
            ) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Ngữ cảnh gợi ý"))
                    .setSingleChoiceItems(
                        arrayOf(tr("Chuẩn (giữ ngữ cảnh)"), tr("Nâng cao (gợi ý từ tiếp theo theo cặp từ)")),
                        settings.suggestContext
                    ) { d, which ->
                        settings.suggestContext = which
                        d.dismiss()
                        render()
                    }
                    .show()
            },
            toggleRow(tr("Học từ bạn hay gõ"), tr("Gợi ý ưu tiên những từ và cụm từ bạn hay dùng. Chỉ lưu từ, ngay trên máy; bỏ qua ô mật khẩu, web, email."), settings.learnWords) {
                settings.learnWords = it
            },
            toggleRow(tr("Tôn trọng chế độ ẩn danh"), tr("Khi ứng dụng yêu cầu bàn phím đừng học (ví dụ tab ẩn danh của trình duyệt), TGKey sẽ ngừng học các từ bạn gõ ở đó. Mặc định tắt: vẫn học ở mọi nơi trừ ô mật khẩu."), settings.respectIncognito) {
                settings.respectIncognito = it
            },
            toggleRow(tr("Gợi ý ở ô web và trình duyệt"), tr("Bật: gợi ý, sửa chữ và học từ cả ở ô mà trang web yêu cầu không gợi ý (như Gemini, ô tìm kiếm). Ô mật khẩu, địa chỉ web và email vẫn bị bỏ qua."), settings.suggestInWeb) {
                settings.suggestInWeb = it
            },
            row(tr("Xóa các từ đã học"), null, linkText(tr("Xóa"))) {
                ManageDialogs(this).confirmForgetAll { }
            },
            row(tr("Xem và xóa từng từ"), null, linkText(tr("Mở"))) {
                ManageDialogs(this).learnedDialog()
            },
            row(tr("Emoji riêng cho từ"), tr("Chọn emoji riêng cho một từ hoặc cụm hai từ"), linkText(tr("Mở"))) {
                ManageDialogs(this).emojiDialog()
            },
            row(tr("Thành ngữ và cụm từ riêng"), tr("Thêm, sửa, xóa cụm để thanh gợi ý đoán phần còn lại"), linkText(tr("Mở"))) {
                ManageDialogs(this).idiomDialog()
            },
            toggleRow(tr("Hàng số phía trên"), tr("Hiện hàng 1–0 trên các chữ cái"), settings.numberRow) {
                settings.numberRow = it
            },
            toggleRow(tr("Hàng phím lập trình"), tr("Esc, Tab, Ctrl, mũi tên, / - | (hợp với Termux)"), settings.devRow) {
                settings.devRow = it
            }
        )
        content.addView(caption(tr("Bố cục")))
        val sizeLabel = TextView(this).apply {
            text = tr("Cỡ phím: {0}%", settings.keyScale)
            textSize = 16f
            setTextColor(ink())
        }
        val slider = SeekBar(this).apply {
            max = 50
            progress = settings.keyScale - 80
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(bar: SeekBar?, value: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    settings.keyScale = 80 + value
                    sizeLabel.text = tr("Cỡ phím: {0}%", 80 + value)
                }

                override fun onStartTrackingTouch(bar: SeekBar?) {}

                override fun onStopTrackingTouch(bar: SeekBar?) {}
            })
        }
        val sizeBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            addView(sizeLabel)
            addView(slider, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) })

        // keyboard_size_patch: ba co ban phim, ap dung ngay
        val sizePreset = when {
            settings.keyScale <= 92 -> 0
            settings.keyScale >= 112 -> 2
            else -> 1
        }
        addView(segmented(listOf(tr("Nhỏ"), tr("Mặc định"), tr("Lớn")), sizePreset) { index ->
            settings.keyScale = when (index) { 0 -> 88; 2 -> 115; else -> 100 }
            sizeLabel.text = tr("Cỡ phím {0}", settings.keyScale)
            slider.progress = settings.keyScale - 80
            render()
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) })
        }
        val handBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            addView(TextView(this@SettingsActivity).apply {
                text = tr("Chế độ một tay")
                textSize = 16f
                setTextColor(ink())
                setPadding(dp(4), 0, 0, dp(8))
            })
            addView(segmented(listOf(tr("Tắt"), tr("Bên trái"), tr("Bên phải")), settings.oneHand) { index ->
                settings.oneHand = index
                render()
            })
        }
        addCard(sizeBox, handBox)
        content.addView(footnote(tr("Cỡ phím và chế độ một tay áp dụng ở lần mở bàn phím kế tiếp. Trong chế độ một tay, nút ↔ cạnh bàn phím về toàn chiều rộng; bật lại ở đây.")))

                content.addView(caption(tr("Hiệu ứng chuyển Anh/Việt")))
        val langAnimNames = arrayOf(tr("Viên thuốc bung"), tr("Trượt chữ"), tr("Lật"), tr("Mờ dần"), tr("Tắt hiệu ứng"), tr("Ngẫu nhiên"))
        addCard(
            row(tr("Hiệu ứng nút VI/EN"), tr("Hiện khi đổi ngôn ngữ hoặc khi tự chuyển."),
                linkText(langAnimNames[settings.langAnim])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Hiệu ứng chuyển Anh/Việt"))
                    .setSingleChoiceItems(langAnimNames, settings.langAnim) { dlg, which ->
                        settings.langAnim = which
                        dlg.dismiss()
                        render()
                    }
                    .show()
            }
        )
        content.addView(caption(tr("Tiện ích gõ")))
        addCard(
            toggleRow(tr("Gợi ý ngày tháng"),
                tr("Gõ \"hôm nay\", \"ngày mai\", \"hôm qua\"... thì dải gợi ý đưa ra ngày đầy đủ."), settings.dateHints) {
                settings.dateHints = it
            },
            toggleRow(tr("Vuốt trái để xóa cả từ"),
                tr("Vuốt sang trái trên phím xóa để xóa cả từ trước con trỏ."), settings.swipeDelete) {
                settings.swipeDelete = it
            },
            toggleRow(tr("Hiện dấu nhỏ trên phím"),
                tr("Telex: ghi dấu ở góc phím s, f, r, x, j; z xóa dấu. VNI, Telex + VNI, Microsoft và Telex + Microsoft: tự hiện hàng số với ký hiệu ở góc (VNI: 1 đến 5 dấu thanh, 6 đến 9 mũ, râu, trăng, đ, 0 xóa dấu; Microsoft: 1 đến 4 ă â ê ô, 5 đến 9 dấu thanh, 0 đ)."), settings.toneHints) {
                settings.toneHints = it
                render()
            },
            toggleRow(tr("Phím [ ] cho kiểu Microsoft"),
                tr("Kiểu Microsoft: phím dấu phẩy thành [ (ư) và phím dấu chấm thành ] (ơ). Giữ phím để gõ dấu phẩy hoặc dấu chấm."), settings.msBrackets) {
                settings.msBrackets = it
                render()
            },
            row(tr("Từ ẩn khỏi gợi ý"), tr("Những từ không muốn thấy trong dải gợi ý. Chữ bạn đang gõ vẫn hiện bình thường."),
                linkText(HiddenWords.parse(settings.hiddenWords).size.toString())) {
                val input = EditText(this).apply {
                    setText(settings.hiddenWords)
                    hint = tr("Các từ cách nhau bằng dấu phẩy")
                    minLines = 3
                    gravity = Gravity.TOP or Gravity.START
                    setPadding(dp(20), dp(12), dp(20), dp(12))
                }
                AlertDialog.Builder(this)
                    .setTitle(tr("Từ ẩn khỏi gợi ý"))
                    .setView(input)
                    .setPositiveButton(tr("Lưu")) { _, _ ->
                        settings.hiddenWords = input.text.toString().trim()
                        render()
                    }
                    .setNegativeButton(tr("Hủy"), null)
                    .show()
            }
        )
        content.addView(footnote(tr("Gợi ý ngày tháng, vuốt xóa từ và từ ẩn có hiệu lực ngay ở lần gõ kế tiếp.")))

        content.addView(caption(tr("Phím cách")))
        val spaceFbNames = arrayOf(tr("Tắt"), tr("Rung"), tr("Tiếng"), tr("Rung + tiếng"))
        val spaceSoundNames = arrayOf(
            tr("Bíp"), tr("Gõ nhẹ"), tr("Mõ gỗ"), tr("Giọt nước"), tr("Chuông nhỏ"), tr("Bốp"),
            tr("Chim"), tr("Gió"), tr("Sóng"), tr("Sấm chớp"), tr("Mưa"), tr("Dế")
        )
        addCard(
            toggleRow(tr("Giữ phím cách để di chuyển con trỏ"),
                tr("Giữ phím cách rồi trượt ngang để dời con trỏ, trượt dọc để lên xuống dòng (ô nhiều dòng)."), settings.spaceCursor) {
                settings.spaceCursor = it
            },
            row(tr("Phản hồi phím cách"), tr("Rung hoặc phát tiếng khi nhấn phím cách, để biết khi bấm nhầm. Mặc định tắt."),
                linkText(spaceFbNames[settings.spaceFeedback])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Phản hồi phím cách"))
                    .setSingleChoiceItems(spaceFbNames, settings.spaceFeedback) { dlg, which ->
                        settings.spaceFeedback = which
                        dlg.dismiss()
                        render()
                    }
                    .show()
            },
            row(tr("Khi gõ tiếng Việt"), null, linkText(spaceSoundNames[settings.spaceSound])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Khi gõ tiếng Việt"))
                    .setSingleChoiceItems(spaceSoundNames, settings.spaceSound) { dlg, which ->
                        settings.spaceSound = which
                        SpaceFeedback.play(this, 2, which)
                        dlg.dismiss()
                        render()
                    }
                    .show()
            },
            row(tr("Khi gõ tiếng Anh"), null, linkText(spaceSoundNames[settings.spaceSoundEn])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Khi gõ tiếng Anh"))
                    .setSingleChoiceItems(spaceSoundNames, settings.spaceSoundEn) { dlg, which ->
                        settings.spaceSoundEn = which
                        SpaceFeedback.play(this, 2, which)
                        dlg.dismiss()
                        render()
                    }
                    .show()
            }
        )
        content.addView(footnote(tr("Tiếng phím cách chỉ phát khi phản hồi có chọn tiếng.")))

        content.addView(caption(tr("Hiệu ứng khi gõ")))
        val fxNames = arrayOf(tr("Tắt"), tr("Cột nhạc"), tr("Sóng"), tr("Gương"), tr("Chấm sáng"))
        val fxThemes = arrayOf(tr("Neon"), tr("Hoàng hôn"), tr("Đại dương"), tr("Cầu vồng"))
        addCard(
            row(tr("Hiệu ứng gõ phím"), tr("Dải màu nhảy theo nhịp gõ, hiện phía trên dải gợi ý."),
                linkText(fxNames[settings.typingFx])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Hiệu ứng gõ phím"))
                    .setSingleChoiceItems(fxNames, settings.typingFx) { dlg, which ->
                        settings.typingFx = which
                        dlg.dismiss()
                        render()
                    }
                    .show()
            },
            row(tr("Màu hiệu ứng"), null, linkText(fxThemes[settings.typingFxTheme])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Màu hiệu ứng"))
                    .setSingleChoiceItems(fxThemes, settings.typingFxTheme) { dlg, which ->
                        settings.typingFxTheme = which
                        dlg.dismiss()
                        render()
                    }
                    .show()
            }
        )
        content.addView(footnote(tr("Áp dụng ở lần mở bàn phím kế tiếp.")))
        val pillNames = arrayOf(tr("Tiếng Việt"), tr("Tên kiểu gõ"))
        addCard(
            row(tr("Chữ khi chuyển sang tiếng Việt"), tr("Nút VI báo \"Tiếng Việt\" hoặc tên kiểu gõ đang dùng (Telex + VNI, Microsoft...)."),
                linkText(pillNames[if (settings.langPillMethod) 1 else 0])) {
                AlertDialog.Builder(this)
                    .setTitle(tr("Chữ khi chuyển sang tiếng Việt"))
                    .setSingleChoiceItems(pillNames, if (settings.langPillMethod) 1 else 0) { dlg, which ->
                        settings.langPillMethod = which == 1
                        dlg.dismiss()
                        render()
                    }
                    .show()
            }
        )
content.addView(footnote(getString(R.string.settings_note)))
    }

    // ---------------------------------------------------------------- tab 2: giao dien

    /** Mau ban phim, phim thuong, phim chuc nang cua mot giao dien, theo che do sang/toi cua may. */
    private fun palette(theme: ThemeDef): Palette = if (dark()) theme.dark else theme.light

    private fun keyboardPreview(theme: ThemeDef): View {
        val colors = palette(theme)
        val board = colors.bg
        val key = colors.key
        val special = colors.special
        val tint = colors.accent
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
            background = rounded(board, dp(14))
            fun keyRow(count: Int, inset: Int = 0) {
                addView(LinearLayout(this@SettingsActivity).apply {
                    orientation = LinearLayout.HORIZONTAL
                    setPadding(dp(inset), 0, dp(inset), 0)
                    repeat(count) {
                        addView(View(this@SettingsActivity).apply { background = rounded(key, dp(5)) },
                            LinearLayout.LayoutParams(0, dp(26), 1f).apply { setMargins(dp(2), dp(3), dp(2), dp(3)) })
                    }
                })
            }
            keyRow(10)
            keyRow(9, 8)
            keyRow(7, 16)
            addView(LinearLayout(this@SettingsActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                addView(View(this@SettingsActivity).apply { background = rounded(special, dp(5)) },
                    LinearLayout.LayoutParams(0, dp(26), 1.4f).apply { setMargins(dp(2), dp(3), dp(2), dp(3)) })
                addView(View(this@SettingsActivity).apply { background = rounded(key, dp(5)) },
                    LinearLayout.LayoutParams(0, dp(26), 5f).apply { setMargins(dp(2), dp(3), dp(2), dp(3)) })
                addView(View(this@SettingsActivity).apply { background = rounded(tint, dp(5)) },
                    LinearLayout.LayoutParams(0, dp(26), 1.4f).apply { setMargins(dp(2), dp(3), dp(2), dp(3)) })
            })
        }
    }

    private fun pageTheme() {
        val current = Themes.byId(settings.themeId)
        addCard(LinearLayout(this).apply {
            setPadding(dp(12), dp(12), dp(12), dp(12))
            addView(keyboardPreview(current), LinearLayout.LayoutParams(-1, -2))
        })
        content.addView(footnote(tr("Áp dụng ở lần mở bàn phím kế tiếp. Một số bảng màu tham khảo từ VietTelex (MIT).")))

        content.addView(caption(tr("Giao diện")))
        val rows = Themes.ALL.map { theme ->
            val selected = theme.id == current.id
            val colors = palette(theme)
            val swatch = View(this).apply {
                background = GradientDrawable().apply {
                    shape = GradientDrawable.OVAL
                    setColor(colors.bg)
                    setStroke(dp(3), if (selected) accent() else colors.key)
                }
            }
            val mark = TextView(this).apply {
                text = if (selected) "\u2713" else ""
                textSize = 20f
                setTypeface(typeface, Typeface.BOLD)
                setTextColor(accent())
                minWidth = dp(24)
                gravity = Gravity.CENTER
            }
            row(tr(theme.name), null, mark) {
                settings.themeId = theme.id
                render()
            }.also { view ->
                view.addView(swatch, 0, LinearLayout.LayoutParams(dp(28), dp(28)).apply { rightMargin = dp(14) })
            }
        }
        addCard(*rows.toTypedArray())

        content.addView(caption(tr("Tự đổi theo giờ")))
        val nightThemes = Themes.ALL
        addCard(
            toggleRow(tr("Đổi giao diện theo giờ"),
                tr("Ban ngày dùng giao diện đã chọn ở trên, ban đêm tự chuyển sang giao diện ban đêm."), settings.autoTheme) {
                settings.autoTheme = it
                render()
            },
            row(tr("Bắt đầu ban đêm"), null, linkText(ThemeSchedule.clock(settings.autoThemeFrom))) {
                val from = settings.autoThemeFrom
                android.app.TimePickerDialog(this, { _, h, m ->
                    settings.autoThemeFrom = h * 60 + m
                    render()
                }, from / 60, from % 60, true).show()
            },
            row(tr("Kết thúc ban đêm"), null, linkText(ThemeSchedule.clock(settings.autoThemeTo))) {
                val to = settings.autoThemeTo
                android.app.TimePickerDialog(this, { _, h, m ->
                    settings.autoThemeTo = h * 60 + m
                    render()
                }, to / 60, to % 60, true).show()
            },
            row(tr("Giao diện ban đêm"), null, linkText(tr(Themes.byId(settings.nightThemeId).name))) {
                val names = nightThemes.map { tr(it.name) }.toTypedArray()
                AlertDialog.Builder(this)
                    .setTitle(tr("Giao diện ban đêm"))
                    .setSingleChoiceItems(names, nightThemes.indexOfFirst { it.id == settings.nightThemeId }) { dlg, which ->
                        settings.nightThemeId = nightThemes[which].id
                        dlg.dismiss()
                        render()
                    }
                    .show()
            }
        )
        content.addView(footnote(tr("Giao diện đổi ở lần mở bàn phím kế tiếp sau khi đến giờ.")))
    }

    // ---------------------------------------------------------------- tab 3: go tat va ghi chu

    private fun pageShortcuts() {
        content.addView(caption(tr("Gõ tắt")))
        addCard(
            row(tr("Danh sách gõ tắt"), tr("{0} mục", shortcuts.all().size), chevron()) {
                editText(
                    title = getString(R.string.settings_shortcuts),
                    initial = shortcuts.asText(),
                    hint = tr("vn=Việt Nam"),
                    deletionCount = { next ->
                        val keys = next.lineSequence()
                            .filter { '=' in it && it.substringAfter('=').isNotBlank() }
                            .map { it.substringBefore('=').trim().lowercase() }.toSet()
                        shortcuts.all().keys.count { it !in keys }
                    }
                ) {
                    shortcuts.replaceAll(it)
                    toast(getString(R.string.settings_saved))
                    render()
                }
            }
        )
        content.addView(footnote(getString(R.string.settings_shortcuts_hint)))

        content.addView(caption(tr("Ghi chú")))
        addCard(
            row(tr("Danh sách ghi chú"), tr("{0} ghi chú", notes.all().size), chevron()) {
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
                    render()
                }
            }
        )
        content.addView(footnote(tr("Bấm nút ghi chú bên trái thanh gợi ý để mở bảng ghi chú và bộ nhớ tạm khi đang gõ.")))

        content.addView(caption(tr("Ứng dụng tắt TGKey")))
        addCard(
            row(tr("Chọn ứng dụng"), tr("{0} ứng dụng", excluded.all().size), chevron()) { showAppPicker(false) }
        )
        content.addView(footnote(tr("Ở các ứng dụng này TGKey gõ đúng phím bấm: không Telex, không gợi ý. Hợp với Termux và game.")))

        content.addView(caption(tr("Ngôn ngữ theo ứng dụng")))
        addCard(
            row(tr("Chọn ứng dụng"), tr("{0} ứng dụng", appLanguages.all().size), chevron()) { showAppPicker(true) }
        )
        content.addView(footnote(tr("Mỗi ứng dụng có thể tự mở bằng tiếng Việt hoặc tiếng Anh. Rời ứng dụng, TGKey trả lại ngôn ngữ bạn đang dùng.")))

        // festival section
        val festPal = Themes.resolve(settings.themeId, dark())
        fun festMix(base: Int, with: Int, ratio: Float): Int {
            fun ch(shift: Int): Int {
                val x = (base shr shift) and 0xFF
                val y = (with shr shift) and 0xFF
                return (x + (y - x) * ratio).toInt().coerceIn(0, 255)
            }
            return (0xFF shl 24) or (ch(16) shl 16) or (ch(8) shl 8) or ch(0)
        }
        fun festLight(c: Int): Boolean = (0.299 * android.graphics.Color.red(c) + 0.587 * android.graphics.Color.green(c) +
            0.114 * android.graphics.Color.blue(c)) / 255.0 > 0.55
        val festBanner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = android.graphics.drawable.GradientDrawable(
                android.graphics.drawable.GradientDrawable.Orientation.TL_BR,
                intArrayOf(festMix(festPal.bg, festPal.accent, 0.1f), festMix(festPal.bg, festPal.accent, 0.3f), festMix(festPal.bg, festPal.accent, 0.55f))
            ).apply { cornerRadius = dp(20).toFloat() }
            clipToOutline = true
            isClickable = true
            setOnClickListener { startActivity(Intent(this@SettingsActivity, FestivalActivity::class.java)) }
            val fx = FestiveView(this@SettingsActivity).apply {
                autoDemo = true
                onLight = festLight(festPal.bg)
                accent = festPal.accent
                season = FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, FestPrefs.style(this@SettingsActivity), true, random = 0)
                val wishes = FestPrefs.dailyWishes(this@SettingsActivity)
                greetingList = wishes
                greeting = wishes.firstOrNull()
            }
            addView(fx, LinearLayout.LayoutParams(-1, dp(56)))
            val icon = "\uD83C\uDF86"
            addView(LinearLayout(this@SettingsActivity).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(16), dp(10), dp(16), dp(2))
                addView(TextView(this@SettingsActivity).apply {
                    text = if (android.graphics.Paint().hasGlyph(icon)) icon + "  " + getString(R.string.fest_title) else getString(R.string.fest_title)
                    textSize = 22f
                    setTypeface(typeface, Typeface.BOLD)
                    setTextColor(festPal.ink)
                }, LinearLayout.LayoutParams(0, -2, 1f))
                addView(TextView(this@SettingsActivity).apply {
                    text = getString(R.string.fest_new)
                    textSize = 12f
                    setTypeface(typeface, Typeface.BOLD)
                    setTextColor(if (festLight(festPal.accent)) 0xFF111114.toInt() else android.graphics.Color.WHITE)
                    setPadding(dp(10), dp(3), dp(10), dp(3))
                    background = rounded(festPal.accent, dp(12))
                })
            })
            addView(TextView(this@SettingsActivity).apply {
                text = getString(R.string.fest_sub)
                textSize = 14f
                setTextColor((0xCC shl 24) or (festPal.ink and 0xFFFFFF))
                setPadding(dp(16), 0, dp(16), dp(14))
            })
        }
        content.addView(festBanner, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(20); bottomMargin = dp(10) })
        val festModes = getString(R.string.fest_modes).split("|")
        val festToday = FestPrefs.todayFestival(this)
        val festRows = ArrayList<View>()
        if (festToday != null) {
            val name = Festivals.greeting(festToday, FestPrefs.language(this)) ?: festToday
            festRows.add(row(getString(R.string.fest_today, name), null, linkText(getString(R.string.fest_off_today))) {
                FestPrefs.dismissToday(this, festToday)
                render()
            })
        }
        festRows.add(row(getString(R.string.fest_effect), getString(R.string.fest_sub), chevron(festModes.getOrElse(FestPrefs.mode(this)) { "" })) {
            AlertDialog.Builder(this)
                .setTitle(getString(R.string.fest_effect))
                .setSingleChoiceItems(festModes.toTypedArray(), FestPrefs.mode(this)) { d, which ->
                    FestPrefs.setMode(this, which)
                    d.dismiss()
                    render()
                }
                .show()
        })
        festRows.add(toggleRow(getString(R.string.fest_emoji), getString(R.string.fest_emoji_sub), FestPrefs.emojiOn(this)) {
            FestPrefs.setEmojiOn(this, it)
        })
        festRows.add(row(getString(R.string.fest_list), null, chevron()) {
            startActivity(Intent(this@SettingsActivity, FestivalActivity::class.java))
        })
        addCard(*festRows.toTypedArray())

        content.addView(caption(tr("Sao lưu")))
        addCard(
            toggleRow(tr("Xuất và nhập ghi chú"), tr("Ghi chú và các ghi chú đã ghim."), settings.backupNotes) { setBackup(0, it) },
            toggleRow(tr("Xuất và nhập gõ tắt"), tr("Gõ tắt, danh sách ứng dụng tắt TGKey và ngôn ngữ theo ứng dụng. Luôn phải bật ít nhất một mục."), settings.backupShortcuts) { setBackup(1, it) },
            toggleRow(
                tr("Xuất và nhập từ đã học"),
                tr("Các từ bạn hay gõ, cùng emoji riêng cho từ (khoá \"emoji\") và thành ngữ riêng (khoá \"idioms\"); nhập gộp vào, không nhân đôi."),
                settings.backupLearned
            ) { setBackup(2, it) },
            row(tr("Xuất {0} ra tệp", backupNames()), null, chevron()) { startExport() },
            row(tr("Nhập {0} từ tệp", backupNames()), tr("Gộp vào dữ liệu hiện có, bỏ mục trùng"), chevron()) { startImport() }
        )
        content.addView(footnote(tr("Xuất để giữ dữ liệu khi gỡ hoặc cài lại TGKey. Nhập chỉ lấy những mục đang bật, gộp vào và bỏ mục trùng.")))
    }

    private fun backupNames(): String =
        listOfNotNull(
            tr("ghi chú").takeIf { settings.backupNotes },
            tr("gõ tắt").takeIf { settings.backupShortcuts },
            tr("từ đã học").takeIf { settings.backupLearned }
        ).joinToString(", ")

    private fun setBackup(kind: Int, on: Boolean) {
        val flags = booleanArrayOf(settings.backupNotes, settings.backupShortcuts, settings.backupLearned)
        flags[kind] = on
        if (flags.none { it }) {
            toast(tr("Luôn phải bật ít nhất một mục."))
        } else {
            settings.backupNotes = flags[0]
            settings.backupShortcuts = flags[1]
            settings.backupLearned = flags[2]
        }
        render()
    }

    private class AppEntry(val label: String, val pkg: String)

    private fun installedApps(extra: Collection<String>): List<AppEntry> {
        val manager = packageManager
        val launcher = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val listed = manager.queryIntentActivities(launcher, 0)
            .map { AppEntry(it.loadLabel(manager).toString(), it.activityInfo.packageName) }
            .filter { it.pkg != packageName }
            .distinctBy { it.pkg }
        val known = listed.map { it.pkg }.toSet()
        return listed + extra.filter { it !in known }.map { AppEntry(it, it) }
    }

    private fun languageName(lang: String?): String = when (lang) {
        "vi" -> tr("Tiếng Việt")
        "en" -> tr("Tiếng Anh")
        else -> tr("Mặc định")
    }

    private fun appRow(app: AppEntry, languages: Boolean, onChanged: () -> Unit): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(4), dp(8), dp(4), dp(8))
        }
        val labels = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(TextView(this@SettingsActivity).apply {
                text = app.label
                textSize = 16f
                setTextColor(ink())
            })
            addView(TextView(this@SettingsActivity).apply {
                text = app.pkg
                textSize = 12f
                setTextColor(muted())
            })
        }
        box.addView(labels, LinearLayout.LayoutParams(0, -2, 1f))
        if (languages) {
            val pill = TextView(this).apply {
                text = languageName(appLanguages.get(app.pkg))
                textSize = 14f
                setTextColor(accent())
                setPadding(dp(12), dp(6), dp(12), dp(6))
                background = rounded(segmentBg(), dp(16))
            }
            pill.setOnClickListener {
                val next = when (appLanguages.get(app.pkg)) {
                    null -> "vi"
                    "vi" -> "en"
                    else -> null
                }
                appLanguages.set(app.pkg, next)
                pill.text = languageName(next)
                onChanged()
            }
            box.addView(pill, LinearLayout.LayoutParams(-2, -2).apply { leftMargin = dp(12) })
        } else {
            val toggle = Switch(this).apply {
                isChecked = app.pkg in excluded.all()
                setOnCheckedChangeListener { _, on ->
                    excluded.set(app.pkg, on)
                    onChanged()
                }
            }
            box.addView(toggle, LinearLayout.LayoutParams(-2, -2).apply { leftMargin = dp(12) })
            box.setOnClickListener { toggle.isChecked = !toggle.isChecked }
        }
        return box
    }

    /** Hop thoai chon ung dung co o tim kiem: [languages] = ngon ngu rieng, nguoc lai = ung dung tat TGKey. */
    private fun showAppPicker(languages: Boolean) {
        val apps = installedApps(if (languages) appLanguages.all().keys else excluded.all())
        val title = if (languages) tr("Ngôn ngữ theo ứng dụng") else tr("Ứng dụng tắt TGKey")
        val hint = if (languages) {
            tr("Chọn ngôn ngữ gõ riêng cho từng ứng dụng. Mỗi lần mở ứng dụng, TGKey tự chuyển sang ngôn ngữ đó. \"Mặc định\" giữ nguyên ngôn ngữ bạn đang dùng.")
        } else {
            tr("Ở những ứng dụng bạn bật, bàn phím gõ thẳng đúng phím bạn nhấn: không Telex, không gợi ý, không sửa lỗi. Hợp với Termux hay game.")
        }
        fun count(): Int = if (languages) appLanguages.all().size else excluded.all().size

        val titleView = TextView(this).apply {
            text = title + " (" + count() + ")"
            textSize = 22f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(ink())
            setPadding(0, dp(22), 0, dp(10))
        }
        var shown: List<AppEntry> = emptyList()
        val appAdapter = object : BaseAdapter() {
            override fun getCount(): Int = shown.size
            override fun getItem(position: Int): Any = shown[position]
            override fun getItemId(position: Int): Long = position.toLong()
            override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View =
                appRow(shown[position], languages) { titleView.text = title + " (" + count() + ")" }
        }
        fun applyFilter(query: String) {
            val needle = query.trim().lowercase()
            val on = if (languages) appLanguages.all().keys else excluded.all()
            shown = apps
                .filter { needle.isEmpty() || it.label.lowercase().contains(needle) || it.pkg.lowercase().contains(needle) }
                .sortedWith(compareByDescending<AppEntry> { it.pkg in on }.thenBy { it.label.lowercase() })
            appAdapter.notifyDataSetChanged()
        }

        val search = EditText(this).apply {
            this.hint = tr("Tìm ứng dụng")
            setSingleLine()
            textSize = 16f
            setTextColor(ink())
            setHintTextColor(muted())
            setPadding(dp(14), dp(10), dp(14), dp(10))
            background = rounded(Color.TRANSPARENT, dp(10), stroke = line())
        }
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) = applyFilter(s?.toString().orEmpty())
        })
        val list = ListView(this).apply {
            divider = null
            adapter = appAdapter
        }
        applyFilter("")

        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), 0, dp(24), 0)
            addView(titleView)
            addView(TextView(this@SettingsActivity).apply {
                text = hint
                textSize = 13f
                setTextColor(muted())
                setPadding(0, 0, 0, dp(8))
            })
            addView(search)
            addView(list, LinearLayout.LayoutParams(-1, dp(340)))
        }
        val style = if (dark()) android.R.style.Theme_DeviceDefault_Dialog_Alert
            else android.R.style.Theme_DeviceDefault_Light_Dialog_Alert
        val dialog = AlertDialog.Builder(this, style)
            .setView(body)
            .setPositiveButton(tr("Xong"), null)
            .setOnDismissListener { render() }
            .create()
        dialog.window?.setBackgroundDrawable(rounded(card(), dp(24)))
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)?.setTextColor(accent())
    }

    private fun startExport() {
        val stamp = java.text.SimpleDateFormat("yyyyMMdd-HHmm", java.util.Locale.US).format(java.util.Date())
        val intent = Intent(Intent.ACTION_CREATE_DOCUMENT)
            .addCategory(Intent.CATEGORY_OPENABLE)
            .setType("application/json")
            .putExtra(Intent.EXTRA_TITLE, "tgkey-backup-$stamp.json")
        startActivityForResult(intent, REQ_EXPORT)
    }

    private fun startImport() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
            .addCategory(Intent.CATEGORY_OPENABLE)
            .setType("*/*")
        startActivityForResult(intent, REQ_IMPORT)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data
        if (resultCode != RESULT_OK || uri == null) return
        when (requestCode) {
            REQ_EXPORT -> {
                val ok = runCatching {
                    contentResolver.openOutputStream(uri)?.use {
                        it.write(Backup.export(this, settings.backupNotes, settings.backupShortcuts, settings.backupLearned).toByteArray(Charsets.UTF_8))
                    } != null
                }.getOrDefault(false)
                toast(if (ok) tr("Đã xuất tệp sao lưu.") else tr("Không ghi được tệp."))
            }
            REQ_IMPORT -> {
                val text = runCatching {
                    contentResolver.openInputStream(uri)?.use { it.readBytes().toString(Charsets.UTF_8) }
                }.getOrNull()
                val result = text?.let { Backup.import(this, it, settings.backupNotes, settings.backupShortcuts, settings.backupLearned) }
                if (result == null) {
                    toast(tr("Tệp không đúng định dạng."))
                } else {
                    toast(tr("Đã nhập {0} ghi chú, {1} gõ tắt, {2} ứng dụng, {3} từ, {4} emoji, {5} cụm mới.", result.notes, result.shortcuts, result.apps, result.words, result.emoji, result.idioms))
                    render()
                }
            }
        }
    }

    private fun editText(
        title: String,
        initial: String,
        hint: String,
        deletionCount: (String) -> Int,
        onSave: (String) -> Unit
    ) {
        val input = EditText(this).apply {
            setText(initial)
            this.hint = hint
            minLines = 6
            gravity = Gravity.TOP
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
                        }
                        .show()
                }
            }
        }
        dialog.show()
    }

    // ---------------------------------------------------------------- tab 4: gioi thieu

    private fun pageAbout() {
        val info = runCatching { packageManager.getPackageInfo(packageName, 0) }.getOrNull()
        val name = info?.versionName ?: "?"
        @Suppress("DEPRECATION")
        val code = info?.versionCode ?: 0
        addCard(
            row(getString(R.string.about_version), null, TextView(this).apply {
                text = "$name ($code)"
                textSize = 16f
                setTextColor(muted())
            }),
            row(getString(R.string.about_styles), "Telex \u00B7 Smart \u00B7 VNI \u00B7 Microsoft"),
            row(getString(R.string.language_title), null, chevron(UiLanguage.nameOf(settings.uiLanguage))) {
                pickLanguage()
            },
            row(getString(R.string.about_source), null, chevron()) {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/tuannvbg/tgkey")))
            }
        )
        addCard(
            LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(14), dp(16), dp(16))
                addView(TextView(this@SettingsActivity).apply {
                    text = getString(R.string.about_text)
                    textSize = 14f
                    setTextColor(ink())
                })
            }
        )
        pageChangelogFooter()
    }

    /** Chan trang Gioi thieu: 5 thay doi moi nhat va loi vao man hinh day du. */
    private fun pageChangelogFooter() {
        val entries = runCatching { Changelog.load(this) }.getOrDefault(emptyList())
        if (entries.isEmpty()) return
        content.addView(caption(tr("Thay đổi gần đây")))
        val recent = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(10), dp(16), dp(12))
            var lastVersion = ""
            for (entry in Changelog.recent(entries, 5)) {
                if (entry.version != lastVersion) {
                    lastVersion = entry.version
                    addView(TextView(this@SettingsActivity).apply {
                        text = if (entry.date.isEmpty()) entry.version else entry.version + "  \u00B7  " + entry.date
                        textSize = 13f
                        setTypeface(typeface, Typeface.BOLD)
                        setTextColor(accent())
                        setPadding(0, dp(6), 0, dp(2))
                    })
                }
                addView(TextView(this@SettingsActivity).apply {
                    text = "\u2022  " + entry.text
                    textSize = 14f
                    setTextColor(ink())
                    setPadding(0, dp(4), 0, dp(4))
                })
            }
        }
        addCard(recent, row(tr("Tất cả thay đổi"), null, chevron()) {
            startActivity(Intent(this, ChangelogActivity::class.java))
        })
    }

    private fun pickLanguage() {
        val codes = listOf(UiLanguage.SYSTEM) + UiLanguage.ALL.map { it.first }
        val names = listOf(tr("System / Theo m\u00E1y")) + UiLanguage.ALL.map { it.second }
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.language_title))
            .setSingleChoiceItems(names.toTypedArray(), codes.indexOf(settings.uiLanguage).coerceAtLeast(0)) { dialog, which ->
                settings.uiLanguage = codes[which]
                dialog.dismiss()
                recreate()
            }
            .show()
    }

    companion object {
        private const val REQ_EXPORT = 4101
        private const val REQ_IMPORT = 4102
    }
}
