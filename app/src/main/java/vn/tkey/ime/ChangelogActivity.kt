package vn.tkey.ime

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import vn.tkey.BuildConfig

/** Man hinh "Tat ca thay doi": gom theo phien ban, ban moi nhat mo san, cac ban cu gap lai. */
@Suppress("DEPRECATION")
class ChangelogActivity : Activity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(UiLanguage.wrap(newBase))
    }

    private lateinit var content: LinearLayout
    private var groups: List<Pair<String, List<ChangeEntry>>> = emptyList()
    private val expanded = HashSet<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = tr("Tất cả thay đổi")
        actionBar?.hide()
        groups = Changelog.grouped(runCatching { Changelog.load(this) }.getOrDefault(emptyList()))
        val saved = savedInstanceState?.getStringArrayList("expanded")
        if (saved != null) expanded.addAll(saved) else groups.firstOrNull()?.let { expanded.add(it.first) }

        val root = FrameLayout(this)
        root.setBackgroundColor(bg())
        val scroll = ScrollView(this).apply { isFillViewport = true }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(8), dp(16), dp(24))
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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList("expanded", ArrayList(expanded))
    }

    private fun dark(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun bg() = if (dark()) 0xFF000000.toInt() else 0xFFF2F2F7.toInt()
    private fun card() = if (dark()) 0xFF1C1C1E.toInt() else Color.WHITE
    private fun ink() = if (dark()) Color.WHITE else 0xFF111114.toInt()
    private fun muted() = if (dark()) 0xFF98989F.toInt() else 0xFF6C6C70.toInt()
    private fun line() = if (dark()) 0xFF38383A.toInt() else 0xFFE5E5EA.toInt()
    private fun accent() = 0xFF4C84FF.toInt()
    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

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
            text = tr("Tất cả thay đổi")
            textSize = 34f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(ink())
            setPadding(dp(4), dp(4), 0, dp(8))
        })
        for ((version, entries) in groups) {
            val open = version in expanded
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = GradientDrawable().apply {
                    setColor(card())
                    cornerRadius = dp(20).toFloat()
                }
                clipToOutline = true
            }
            val date = entries.firstOrNull { it.date.isNotEmpty() }?.date.orEmpty()
            box.addView(LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                minimumHeight = dp(58)
                setPadding(dp(16), dp(10), dp(16), dp(10))
                isClickable = true
                setOnClickListener {
                    if (!expanded.remove(version)) expanded.add(version)
                    render()
                }
                addView(TextView(this@ChangelogActivity).apply {
                    text = if (date.isEmpty()) version else version + "  \u00B7  " + date
                    textSize = 17f
                    setTypeface(typeface, Typeface.BOLD)
                    setTextColor(ink())
                }, LinearLayout.LayoutParams(0, -2, 1f))
                addView(TextView(this@ChangelogActivity).apply {
                    text = entries.size.toString() + "  " + (if (open) "\u25BE" else "\u25B8")
                    textSize = 15f
                    setTextColor(muted())
                })
            }, LinearLayout.LayoutParams(-1, -2))
            if (open) {
                for (entry in entries) {
                    box.addView(View(this).apply { setBackgroundColor(line()) },
                        LinearLayout.LayoutParams(-1, 1).apply { leftMargin = dp(16) })
                    box.addView(TextView(this).apply {
                        text = entry.text
                        textSize = 15f
                        setTextColor(ink())
                        setPadding(dp(16), dp(10), dp(16), dp(10))
                    }, LinearLayout.LayoutParams(-1, -2))
                }
            }
            content.addView(box, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) })
        }
        content.addView(TextView(this).apply {
            text = "${getString(vn.tkey.R.string.about_version)} ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE}) · ${BuildConfig.SOURCE_REVISION}"
            textSize = 13f
            setTextColor(muted())
            gravity = Gravity.CENTER
            setPadding(0, dp(18), 0, dp(4))
        }, LinearLayout.LayoutParams(-1, -2))
    }
}
