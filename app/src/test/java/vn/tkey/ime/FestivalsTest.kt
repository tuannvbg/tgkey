package vn.tkey.ime

import java.util.Calendar
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FestivalsTest {

    private fun day(y: Int, m: Int, d: Int): Calendar = Calendar.getInstance().apply { clear(); set(y, m - 1, d, 12, 0, 0) }

    @Test
    fun solarFestivalsAreFound() {
        assertEquals("army", Festivals.active(day(2026, 12, 22)))
        assertEquals("christmas", Festivals.active(day(2026, 12, 25)))
        assertEquals("newyear", Festivals.active(day(2026, 12, 30)))
        assertEquals("newyear", Festivals.active(day(2027, 1, 2)))
        assertEquals("womens_day", Festivals.active(day(2027, 3, 8)))
        assertEquals("spring", Festivals.active(day(2027, 3, 15)))
        assertEquals("nationalday", Festivals.active(day(2027, 9, 2)))
    }

    @Test
    fun lunarFestivalsAreFound() {
        assertEquals("tet", Festivals.active(day(2027, 2, 6)))
        assertEquals("hungking", Festivals.active(day(2027, 4, 16)))
        assertEquals("vuvan", Festivals.active(day(2027, 8, 16)))
        assertEquals("midautumn", Festivals.active(day(2027, 9, 15)))
    }

    @Test
    fun anOrdinaryDayHasNoFestival() {
        assertNull(Festivals.active(day(2027, 6, 15)))
    }

    @Test
    fun aFestivalTurnedOffIsSkipped() {
        assertNull(Festivals.active(day(2026, 12, 30), setOf("newyear")))
    }

    @Test
    fun lunarConversionOfTet() {
        val l = LunarCalendar.convertSolar2Lunar(6, 2, 2027)
        assertEquals(1, l[0])
        assertEquals(1, l[1])
        assertEquals(2027, l[2])
    }

    @Test
    fun theYearInSparks() {
        assertEquals("2027", Festivals.yearText("newyear", day(2026, 12, 30)))
        assertEquals("2027", Festivals.yearText("tet", day(2027, 2, 6)))
        assertNull(Festivals.yearText("christmas", day(2026, 12, 25)))
    }

    @Test
    fun everyFestivalHasAGreetingInEveryLanguage() {
        for (f in Festivals.all) {
            for (lang in FestivalTexts.LANGS) {
                val text = FestivalTexts.greeting(f.id, lang)
                assertNotNull(text, f.id + " " + lang)
                assertTrue(text.isNotBlank(), f.id + " " + lang)
            }
        }
        assertEquals(22, FestivalTexts.LANGS.size)
        for (lang in FestivalTexts.LANGS) assertEquals(5, FestivalTexts.wishes(lang)?.size, lang)
    }

    @Test
    fun theGreetingListHoldsTheWishesOfAFestivalThatHasThem() {
        val list = Festivals.greetingList("newyear", "en")
        assertNotNull(list)
        assertEquals("Happy New Year", list[0])
        assertEquals(6, list.size)
        assertEquals(1, Festivals.greetingList("labour", "en")?.size)
    }

    @Test
    fun fireworksStylesFollowThePick() {
        assertEquals(FestSeason.FIREWORKS_TKEY, FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, 0))
        assertEquals(FestSeason.FIREWORKS_GRAND, FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, 2))
        assertEquals(FestSeason.SNOW, FireworksStyles.resolve(FestSeason.SNOW, 2))
        assertEquals(FestSeason.FIREWORKS_TKEY, FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, 3, shapesOK = false))
        assertEquals(FestSeason.FIREWORKS_SHAPES, FireworksStyles.resolve(FestSeason.FIREWORKS_TKEY, FireworksStyles.RANDOM, true, random = 3))
    }
}
