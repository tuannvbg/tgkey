package vn.tkey.ime

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import vn.tkey.R

/** The festival screen: the top effect, the fireworks style (with live previews) and a switch for each festival of the year. */
@Suppress("DEPRECATION")
class FestivalActivity : Activity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(UiLanguage.wrap(newBase))
    }

    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.fest_title)
        actionBar?.hide()
        val root = FrameLayout(this)
        root.setBackgroundColor(bg())
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            setPadding(0, 0, 0, dp(24))
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(8), dp(16), dp(16))
        }
        scroll.addView(content)
        root.addView(scroll, FrameLayout.LayoutParams(-1, -1))
        root.setOnApplyWindowInsetsListener { v, insets ->
            v.setPadding(0, insets.systemWindowInsetTop, 0, insets.systemWindowInsetBottom)
            insets
        }
        window.statusBarColor = bg()
        window.decorView.systemUiVisibility = if (dark()) 0 else View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        setContentView(root)
        render()
    }

    private fun dark(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun bg() = if (dark()) 0xFF000000.toInt() else 0xFFF2F2F7.toInt()
    private fun card() = if (dark()) 0xFF1C1C1E.toInt() else Color.WHITE
    private fun ink() = if (dark()) Color.WHITE else 0xFF111114.toInt()
    private fun muted() = if (dark()) 0xFF98989F.toInt() else 0xFF6C6C70.toInt()
    private fun accent() = 0xFF4C84FF.toInt()
    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
        }

    private fun caption(text: String): TextView = TextView(this).apply {
        this.text = text.uppercase()
        textSize = 13f
        setTextColor(muted())
        setPadding(dp(16), dp(20), dp(16), dp(8))
    }

    private fun cardBox(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        background = rounded(card(), dp(20))
        setPadding(dp(10), dp(10), dp(10), dp(6))
    }

    private fun label(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 17f
        setTextColor(ink())
    }

    private fun choiceRow(name: String, selected: Boolean, onTap: () -> Unit): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        minimumHeight = dp(48)
        setPadding(dp(6), dp(6), dp(6), dp(6))
        addView(label(name), LinearLayout.LayoutParams(0, -2, 1f))
        addView(TextView(this@FestivalActivity).apply {
            text = if (selected) "\u2713" else ""
            textSize = 20f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(accent())
            minWidth = dp(24)
            gravity = Gravity.CENTER
        })
        isClickable = true
        setOnClickListener { onTap() }
    }

    private fun switchRow(name: String, checked: Boolean, onChange: (Boolean) -> Unit): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        minimumHeight = dp(48)
        setPadding(dp(6), dp(6), dp(6), dp(6))
        val toggle = Switch(this@FestivalActivity).apply {
            isChecked = checked
            setOnCheckedChangeListener { _, value -> onChange(value) }
        }
        addView(label(name), LinearLayout.LayoutParams(0, -2, 1f))
        addView(toggle)
        isClickable = true
        setOnClickListener { toggle.isChecked = !toggle.isChecked }
    }

    /** A live preview of an effect (the greeting and the year are always in English here). */
    private fun preview(setup: FestiveView.() -> Unit): View {
        val v = FestiveView(this)
        v.autoDemo = true
        v.onLight = false
        v.setup()
        v.background = rounded(Color.BLACK, dp(12))
        v.clipToOutline = true
        return v
    }

    private fun render() {
        content.removeAllViews()
        content.addView(TextView(this).apply {
            text = tr("\u2039  Quay l\u1EA1i")
            textSize = 16f
            setTextColor(accent())
            gravity = Gravity.CENTER_VERTICAL
            minHeight = dp(44)
            isClickable = true
            setOnClickListener { finish() }
        })
        content.addView(TextView(this).apply {
            text = getString(R.string.fest_title)
            textSize = 34f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(ink())
            setPadding(dp(4), dp(4), 0, dp(8))
        })

        content.addView(caption(getString(R.string.fest_effect)))
        val modes = getString(R.string.fest_modes).split("|")
        val modeBox = cardBox()
        modes.forEachIndexed { i, name ->
            modeBox.addView(choiceRow(name, FestPrefs.mode(this) == i) {
                FestPrefs.setMode(this, i)
                render()
            })
        }
        content.addView(modeBox, LinearLayout.LayoutParams(-1, -2))

        content.addView(caption(getString(R.string.fw_pick_title)))
        val styles = getString(R.string.fw_styles).split("|")
        for (id in FireworksStyles.ids) {
            val box = cardBox()
            if (id != FireworksStyles.RANDOM) {
                box.addView(preview {
                    greeting = "Happy New Year"
                    bigText = "2027"
                    tone = 1
                    season = FireworksStyles.season(id)
                }, LinearLayout.LayoutParams(-1, dp(56)))
            }
            box.addView(choiceRow(styles.getOrElse(id) { "" }, FestPrefs.style(this) == id) {
                FestPrefs.setStyle(this, id)
                render()
            })
            content.addView(box, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
        }

        content.addView(caption(getString(R.string.fest_list)))
        val lang = FestPrefs.language(this)
        for (f in Festivals.all) {
            val box = cardBox()
            box.addView(preview {
                greeting = Festivals.greeting(f.id, "en")
                greetingList = null
                bigText = if (f.showYear) "2027" else null
                tone = f.tone
                shapeTheme = f.shapeTheme
                zodiac = if (f.shapeTheme == 1) Festivals.zodiacEmoji(2027).takeIf { Paint().hasGlyph(it) } else null
                season = FireworksStyles.resolve(f.season, FestPrefs.style(this@FestivalActivity), f.shapesOK, random = 0)
            }, LinearLayout.LayoutParams(-1, dp(56)))
            val name = Festivals.greeting(f.id, lang) ?: f.id
            box.addView(switchRow(name, FestPrefs.isOn(this, f.id)) { FestPrefs.setOn(this, f.id, it) })
            content.addView(box, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
        }
    }
}
