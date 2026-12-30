package vn.tkey.ime

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Paint
import java.util.Calendar
import java.util.Locale

/** What the user picked for festive days (the same preference file as the rest of the keyboard). */
object FestPrefs {
    private const val MODE = "fest_mode"
    private const val STYLE = "fest_fireworks"
    private const val ON_PREFIX = "fest_on_"
    private const val ENABLED = "fest_enabled"

    /** The top effect: 0 by festival day, 1 off, 2 snow, 3 confetti, 4 blossoms, 5 fireworks. */
    const val MODE_AUTO = 0
    const val MODE_OFF = 1
    const val MODE_SNOW = 2
    const val MODE_CONFETTI = 3
    const val MODE_BLOSSOM = 4
    const val MODE_FIREWORKS = 5

    private fun prefs(c: Context): SharedPreferences =
        c.applicationContext.getSharedPreferences(KeyboardSettings.FILE, Context.MODE_PRIVATE)

    /** The master switch of the festival band. On unless the user turned it off. */
    fun enabled(c: Context): Boolean = prefs(c).getBoolean(ENABLED, true)
    fun setEnabled(c: Context, on: Boolean) = prefs(c).edit().putBoolean(ENABLED, on).apply()

    fun mode(c: Context): Int = prefs(c).getInt(MODE, MODE_AUTO).coerceIn(0, 5)
    fun setMode(c: Context, value: Int) = prefs(c).edit().putInt(MODE, value.coerceIn(0, 5)).apply()

    fun style(c: Context): Int = prefs(c).getInt(STYLE, 0).coerceIn(0, 5)
    fun setStyle(c: Context, value: Int) = prefs(c).edit().putInt(STYLE, value.coerceIn(0, 5)).apply()

    fun isOn(c: Context, id: String): Boolean = prefs(c).getBoolean(ON_PREFIX + id, true)
    fun setOn(c: Context, id: String, on: Boolean) = prefs(c).edit().putBoolean(ON_PREFIX + id, on).apply()

    fun off(c: Context): Set<String> = Festivals.all.filter { !isOn(c, it.id) }.map { it.id }.toSet()

    /** The language code of the greetings: the interface language (or the phone's), one of [FestivalTexts.LANGS]. */
    fun language(c: Context): String {
        val saved = KeyboardSettings(c).uiLanguage
        val code = if (saved == UiLanguage.SYSTEM) systemCode() else saved
        return if (code in FestivalTexts.LANGS) code else "en"
    }

    private fun systemCode(): String {
        val l = Locale.getDefault()
        return when {
            l.language == "in" -> "id"
            l.language == "zh" && (l.country == "TW" || l.country == "HK" || l.country == "MO" || l.script == "Hant") -> "zh-TW"
            else -> l.language
        }
    }

    /** A short text that changes when the band would look different, so the keyboard knows to rebuild it. */
    fun signature(c: Context): String {
        if (!enabled(c)) return "disabled"
        val m = mode(c)
        val active = if (m == MODE_AUTO) Festivals.active(Calendar.getInstance(), off(c)) else null
        return "$m|${style(c)}|${active ?: "-"}|${language(c)}"
    }

    private fun canDraw(text: String): Boolean {
        val p = Paint()
        var i = 0
        while (i < text.length) {
            val cp = text.codePointAt(i)
            i += Character.charCount(cp)
            if (!Character.isLetter(cp)) continue
            if (!p.hasGlyph(String(Character.toChars(cp)))) return false
        }
        return true
    }

    /** Sets up [view] for today. Returns true when there is an effect to show. */
    fun configure(view: FestiveView, c: Context, onLight: Boolean): Boolean {
        if (!enabled(c)) return false
        val now = Calendar.getInstance()
        val m = mode(c)
        val style = style(c)
        val lang = language(c)
        val active = if (m == MODE_AUTO) Festivals.active(now, off(c)) else null
        val festival = Festivals.byId(active)
        view.onLight = onLight
        view.season = when (m) {
            MODE_AUTO -> if (festival != null) FireworksStyles.resolve(festival.season, style, festival.shapesOK) else FestSeason.NONE
            MODE_SNOW -> FestSeason.SNOW
            MODE_CONFETTI -> FestSeason.CONFETTI
            MODE_BLOSSOM -> FestSeason.BLOSSOM
            MODE_FIREWORKS -> FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, style, true)
            else -> FestSeason.NONE
        }
        val textKey = if (m == MODE_FIREWORKS) "newyear" else active
        val list = textKey?.let { Festivals.greetingList(it, lang) { t -> canDraw(t) } }
        view.greetingList = list
        view.greeting = list?.firstOrNull()
        view.bigText = textKey?.let { k -> if (Festivals.byId(k)?.showYear == true) Festivals.yearText(k, now) else null }
        view.tone = festival?.tone ?: 0
        view.shapeTheme = festival?.shapeTheme ?: 0
        view.zodiac = if (festival?.shapeTheme == 1) {
            Festivals.yearText("tet", now)?.toIntOrNull()?.let { Festivals.zodiacEmoji(it) }?.takeIf { Paint().hasGlyph(it) }
        } else null
        val newYearEnd = Calendar.getInstance().apply { set(now.get(Calendar.YEAR) + 1, 0, 1, 0, 0, 0); set(Calendar.MILLISECOND, 0) }
        view.countdownTo = if (textKey == "newyear" && now.get(Calendar.MONTH) == 11) newYearEnd.timeInMillis else 0L
        return view.season != FestSeason.NONE
    }
}
