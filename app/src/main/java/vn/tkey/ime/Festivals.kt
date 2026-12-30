package vn.tkey.ime

import java.util.Calendar

/** The look of the festive band: a particle effect or one of the fireworks styles. */
enum class FestSeason { NONE, SNOW, FIREWORKS, BLOSSOM, CONFETTI, FIREWORKS_GRAND, FIREWORKS_TKEY, FIREWORKS_SHAPES, FIREWORKS_TYPING }

/** One festival of the year: when it is (solar month 0-11 and day, or the lunar date), the effect it turns on and its look. */
class Festival(
    val id: String,
    val season: FestSeason,
    val tone: Int = 0,          // 1: gold, red and white sparks
    val shapeTheme: Int = 0,    // 1: Tet shapes (apricot and peach blossom, the zodiac)
    val showYear: Boolean = false,
    val wishes: Boolean = false,
    val shapesOK: Boolean = false,   // heart, star and flower fireworks may be used (festive days only; never a solemn day)
    val matches: (month: Int, day: Int, lunar: IntArray) -> Boolean,
)

/** The festivals the keyboard knows. The first one that matches today (and is not turned off) wins, so a specific day goes before a whole month. */
object Festivals {
    val all: List<Festival> = listOf(
        Festival("army", FestSeason.FIREWORKS_TKEY, tone = 1) { m, d, _ -> m == 11 && d == 22 },
        Festival("christmas", FestSeason.SNOW, wishes = true) { m, d, _ -> m == 11 && d in 20..26 },
        Festival("newyear", FestSeason.FIREWORKS_TKEY, tone = 1, showYear = true, wishes = true, shapesOK = true) { m, d, _ -> (m == 11 && d >= 29) || (m == 0 && d <= 2) },
        Festival("tet", FestSeason.FIREWORKS_TKEY, tone = 1, shapeTheme = 1, showYear = true, wishes = true, shapesOK = true) { _, _, l -> (l[1] == 1 && l[0] in 1..3) || (l[1] == 12 && l[0] >= 29) },
        Festival("valentine", FestSeason.FIREWORKS_SHAPES, shapesOK = true) { m, d, _ -> m == 1 && d == 14 },
        Festival("womens_day", FestSeason.FIREWORKS_SHAPES, shapesOK = true) { m, d, _ -> m == 2 && d == 8 },
        Festival("hungking", FestSeason.FIREWORKS_TKEY, tone = 1) { _, _, l -> l[1] == 3 && l[0] == 10 },
        Festival("liberation", FestSeason.FIREWORKS_TKEY, tone = 1) { m, d, _ -> m == 3 && d == 30 },
        Festival("labour", FestSeason.CONFETTI) { m, d, _ -> m == 4 && d == 1 },
        Festival("children", FestSeason.CONFETTI) { m, d, _ -> m == 5 && d == 1 },
        Festival("vuvan", FestSeason.BLOSSOM) { _, _, l -> l[1] == 7 && l[0] == 15 },
        Festival("martyrs", FestSeason.BLOSSOM) { m, d, _ -> m == 6 && d == 27 },
        Festival("nationalday", FestSeason.FIREWORKS_TKEY, tone = 1) { m, d, _ -> m == 8 && d == 2 },
        Festival("midautumn", FestSeason.BLOSSOM) { _, _, l -> l[1] == 8 && l[0] == 15 },
        Festival("vnwomen", FestSeason.BLOSSOM) { m, d, _ -> m == 9 && d == 20 },
        Festival("teachers", FestSeason.BLOSSOM) { m, d, _ -> m == 10 && d == 20 },
        Festival("culture", FestSeason.BLOSSOM) { m, d, _ -> m == 10 && d == 24 },
        Festival("spring", FestSeason.BLOSSOM) { m, _, _ -> m == 2 },
    )

    fun byId(id: String?): Festival? = all.firstOrNull { it.id == id }

    /** True from 29 December to 2 January: the new year's greeting and the year in sparks belong on the keyboard then. */
    fun nearNewYear(c: Calendar): Boolean {
        val m = c.get(Calendar.MONTH)
        val d = c.get(Calendar.DAY_OF_MONTH)
        return (m == 11 && d >= 29) || (m == 0 && d <= 2)
    }

    /** The festival of the day (solar and lunar), or null. [off] holds the ids the user turned off. */
    fun active(c: Calendar, off: Set<String> = emptySet()): String? {
        val m = c.get(Calendar.MONTH)
        val d = c.get(Calendar.DAY_OF_MONTH)
        val y = c.get(Calendar.YEAR)
        val lunar = LunarCalendar.convertSolar2Lunar(d, m + 1, y)
        for (f in all) if (f.id !in off && f.matches(m, d, lunar)) return f.id
        return null
    }

    /** The year shown in sparks: the coming solar year for the new year, the lunar new year's year for Tet. */
    fun yearText(id: String, c: Calendar): String? = when (id) {
        "newyear" -> (if (c.get(Calendar.MONTH) == 11) c.get(Calendar.YEAR) + 1 else c.get(Calendar.YEAR)).toString()
        "tet" -> {
            val l = LunarCalendar.convertSolar2Lunar(c.get(Calendar.DAY_OF_MONTH), c.get(Calendar.MONTH) + 1, c.get(Calendar.YEAR))
            (if (l[1] == 12) l[2] + 1 else l[2]).toString()
        }
        else -> null
    }

    /** The zodiac animal of a lunar year (2027 is the goat). */
    fun zodiacEmoji(year: Int): String =
        listOf("\uD83D\uDC00", "\uD83D\uDC02", "\uD83D\uDC05", "\uD83D\uDC07", "\uD83D\uDC09", "\uD83D\uDC0D",
            "\uD83D\uDC0E", "\uD83D\uDC10", "\uD83D\uDC12", "\uD83D\uDC13", "\uD83D\uDC15", "\uD83D\uDC16")[((year - 4) % 12 + 12) % 12]

    fun greeting(id: String, lang: String): String? = FestivalTexts.greeting(id, lang)

    /** The greeting first, then the wishes when the festival has them. [canDraw] tells whether this phone's fonts have the letters. */
    fun greetingList(id: String, lang: String, canDraw: (String) -> Boolean = { true }): List<String>? {
        val first = greeting(id, lang) ?: return null
        val use = if (canDraw(first)) lang else "en"
        val main = greeting(id, use) ?: return null
        val out = ArrayList<String>()
        out.add(main)
        if (byId(id)?.wishes == true) {
            if (id == "tet" && use == "vi") { out.add("V\u1EA1n s\u1EF1 nh\u01B0 \u00FD"); out.add("An khang th\u1ECBnh v\u01B0\u1EE3ng") }
            FestivalTexts.wishes(use)?.let { out.addAll(it) }
        }
        return out
    }
}

/** The fireworks style the user picked for festive days. */
object FireworksStyles {
    const val RANDOM = 5
    val ids = listOf(0, 1, 2, 3, 4, 5)

    fun season(id: Int): FestSeason = when (id) {
        1 -> FestSeason.FIREWORKS
        2 -> FestSeason.FIREWORKS_GRAND
        3 -> FestSeason.FIREWORKS_SHAPES
        4 -> FestSeason.FIREWORKS_TYPING
        else -> FestSeason.FIREWORKS_TKEY
    }

    /** The calendar asks for the festival fireworks (the TKey style is that marker): give the style the user picked. */
    fun resolve(s: FestSeason, style: Int, shapesOK: Boolean = true, random: Int = (0..4).random()): FestSeason {
        if (s != FestSeason.FIREWORKS_TKEY) return s
        val r = if (style == RANDOM) season(random) else season(style)
        // hearts and stars do not belong on a solemn day: it gets the TKey fireworks instead
        return if (r == FestSeason.FIREWORKS_SHAPES && !shapesOK) FestSeason.FIREWORKS_TKEY else r
    }
}
