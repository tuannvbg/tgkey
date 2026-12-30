package vn.tkey.ime

import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.graphics.Paint
import java.util.Calendar
import java.util.Locale
import vn.tkey.R

/** What the user picked for festive days (the same preference file as the rest of the keyboard). */
object FestPrefs {
    private const val MODE = "fest_mode"
    private const val STYLE = "fest_fireworks"
    private const val ON_PREFIX = "fest_on_"
    private const val EMOJI = "fest_emoji"
    private const val DISMISS = "fest_dismiss"

    /** One emoji per everyday wish, in the order of the `fest_daily` string. */
    val DAILY_EMOJI: List<String> = listOf(
        "\uD83C\uDF1E", "\uD83D\uDE0A", "\uD83D\uDD4A\uFE0F", "\uD83C\uDF3C", "\uD83C\uDF40", "\uD83D\uDC9A",
        "\uD83D\uDCAA", "\uD83D\uDC63", "\uD83D\uDC4F", "\uD83C\uDF3F", "\uD83C\uDF05", "\u2728",
    )

    /** The top effect: 0 by festival day, 1 off, 2 snow, 3 confetti, 4 blossoms, 5 fireworks. */
    const val MODE_AUTO = 0
    const val MODE_OFF = 1
    const val MODE_SNOW = 2
    const val MODE_CONFETTI = 3
    const val MODE_BLOSSOM = 4
    const val MODE_FIREWORKS = 5

    private fun prefs(c: Context): SharedPreferences =
        c.applicationContext.getSharedPreferences(KeyboardSettings.FILE, Context.MODE_PRIVATE)

    fun mode(c: Context): Int = prefs(c).getInt(MODE, MODE_AUTO).coerceIn(0, 5)
    fun setMode(c: Context, value: Int) = prefs(c).edit().putInt(MODE, value.coerceIn(0, 5)).apply()

    fun style(c: Context): Int = prefs(c).getInt(STYLE, 0).coerceIn(0, 5)
    fun setStyle(c: Context, value: Int) = prefs(c).edit().putInt(STYLE, value.coerceIn(0, 5)).apply()

    fun isOn(c: Context, id: String): Boolean = prefs(c).getBoolean(ON_PREFIX + id, true)
    fun setOn(c: Context, id: String, on: Boolean) = prefs(c).edit().putBoolean(ON_PREFIX + id, on).apply()

    fun emojiOn(c: Context): Boolean = prefs(c).getBoolean(EMOJI, true)
    fun setEmojiOn(c: Context, on: Boolean) = prefs(c).edit().putBoolean(EMOJI, on).apply()

    private fun dayId(now: Calendar): Int = now.get(Calendar.YEAR) * 1000 + now.get(Calendar.DAY_OF_YEAR)

    private fun dismissedToday(c: Context, id: String, now: Calendar): Boolean =
        prefs(c).getString(DISMISS, "") == "$id:${dayId(now)}"

    /** Turns the effect of the festival off for the rest of today (it comes back tomorrow). */
    fun dismissToday(c: Context, id: String) =
        prefs(c).edit().putString(DISMISS, "$id:${dayId(Calendar.getInstance())}").apply()

    /** The festival whose effect shows today under "By festival day" (null: none, another mode, or turned off for today). */
    fun todayFestival(c: Context, now: Calendar = Calendar.getInstance()): String? {
        if (mode(c) != MODE_AUTO) return null
        val id = Festivals.active(now, off(c)) ?: return null
        return if (dismissedToday(c, id, now)) null else id
    }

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
        val m = mode(c)
        val active = todayFestival(c)
        val near = if (Festivals.nearNewYear(Calendar.getInstance())) 1 else 0
        return "$m|${style(c)}|${active ?: "-"}|${language(c)}|${emojiOn(c)}|$near"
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

    private fun stringIn(c: Context, lang: String?, id: Int): String {
        val base = c.applicationContext
        val conf = Configuration(base.resources.configuration)
        if (lang != null) conf.setLocale(Locale.forLanguageTag(lang))
        return base.createConfigurationContext(conf).getString(id)
    }

    /** The everyday wishes in the language (English where the phone cannot draw its letters), each with its emoji when that is on,
     *  in a new random order every time the keyboard is built. The effect shows them one after another. */
    fun dailyWishes(c: Context): List<String> {
        val lang = language(c)
        var words = stringIn(c, lang, R.string.fest_daily).split("|").map { it.trim() }
        if (words.size != DAILY_EMOJI.size || words.any { !canDraw(it) }) {
            words = stringIn(c, "en", R.string.fest_daily).split("|").map { it.trim() }
        }
        val withEmoji = emojiOn(c)
        val probe = Paint()
        val out = words.mapIndexed { i, w ->
            val e = DAILY_EMOJI.getOrNull(i)
            if (withEmoji && e != null && probe.hasGlyph(e)) "$w $e" else w
        }
        return out.shuffled()
    }

    /** Sets up [view] for today. Returns true when there is an effect to show. */
    fun configure(view: FestiveView, c: Context, onLight: Boolean, accent: Int = 0): Boolean {
        val now = Calendar.getInstance()
        val m = mode(c)
        val style = style(c)
        val lang = language(c)
        val active = todayFestival(c, now)
        val festival = Festivals.byId(active)
        view.onLight = onLight
        view.accent = accent
        view.season = when (m) {
            MODE_AUTO -> if (festival != null) FireworksStyles.resolve(festival.season, style, festival.shapesOK) else FestSeason.NONE
            MODE_SNOW -> FestSeason.SNOW
            MODE_CONFETTI -> FestSeason.CONFETTI
            MODE_BLOSSOM -> FestSeason.BLOSSOM
            MODE_FIREWORKS -> FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, style, true)
            else -> FestSeason.NONE
        }
        // A festival's own greeting only on its days; a chosen effect shows everyday wishes (the new year's greeting near the new year).
        val textKey = when {
            m == MODE_AUTO -> active
            m == MODE_FIREWORKS && Festivals.nearNewYear(now) -> "newyear"
            else -> null
        }
        if (textKey != null) {
            val list = Festivals.greetingList(textKey, lang) { t -> canDraw(t) }
            view.greetingList = list
            view.greeting = list?.firstOrNull()
            view.bigText = if (Festivals.byId(textKey)?.showYear == true) Festivals.yearText(textKey, now) else null
        } else if (view.season != FestSeason.NONE) {
            val list = dailyWishes(c)
            view.greetingList = list
            view.greeting = list.firstOrNull()
            view.bigText = null
        } else {
            view.greetingList = null
            view.greeting = null
            view.bigText = null
        }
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
