package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ThemeScheduleTest {
    private fun m(h: Int, min: Int = 0) = h * 60 + min

    @Test fun khoangQuaNuaDem() {
        val from = m(19); val to = m(6)
        assertTrue(ThemeSchedule.isNight(m(23), from, to))
        assertTrue(ThemeSchedule.isNight(m(0), from, to))
        assertTrue(ThemeSchedule.isNight(m(5, 59), from, to))
        assertFalse(ThemeSchedule.isNight(m(6), from, to))
        assertFalse(ThemeSchedule.isNight(m(12), from, to))
        assertTrue(ThemeSchedule.isNight(m(19), from, to))
        assertFalse(ThemeSchedule.isNight(m(18, 59), from, to))
    }

    @Test fun khoangTrongNgay() {
        assertTrue(ThemeSchedule.isNight(m(13), m(12), m(14)))
        assertFalse(ThemeSchedule.isNight(m(14), m(12), m(14)))
    }

    @Test fun haiMocBangNhauLaTat() {
        assertFalse(ThemeSchedule.isNight(m(3), m(7), m(7)))
    }

    @Test fun dinhDangGio() {
        assertEquals("19:05", ThemeSchedule.clock(m(19, 5)))
        assertEquals("06:00", ThemeSchedule.clock(ThemeSchedule.DEFAULT_TO))
    }
}
