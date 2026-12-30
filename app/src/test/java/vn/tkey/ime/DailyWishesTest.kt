package vn.tkey.ime

import java.util.Calendar
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DailyWishesTest {

    private fun day(y: Int, m: Int, d: Int): Calendar = Calendar.getInstance().apply { clear(); set(y, m - 1, d, 12, 0, 0) }

    @Test
    fun newYearGreetingOnlyAroundTheNewYear() {
        assertTrue(Festivals.nearNewYear(day(2026, 12, 29)))
        assertTrue(Festivals.nearNewYear(day(2026, 12, 31)))
        assertTrue(Festivals.nearNewYear(day(2027, 1, 1)))
        assertTrue(Festivals.nearNewYear(day(2027, 1, 2)))
        assertFalse(Festivals.nearNewYear(day(2026, 12, 28)))
        assertFalse(Festivals.nearNewYear(day(2027, 1, 3)))
        assertFalse(Festivals.nearNewYear(day(2027, 7, 1)))
    }

    @Test
    fun everyDailyWishHasAnEmoji() {
        assertEquals(12, FestPrefs.DAILY_EMOJI.size)
        assertEquals(12, FestPrefs.DAILY_EMOJI.toSet().size)
    }
}
