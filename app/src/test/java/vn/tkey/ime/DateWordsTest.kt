package vn.tkey.ime

import java.util.Calendar
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DateWordsTest {
    private fun sat() = Calendar.getInstance().apply { clear(); set(2027, Calendar.JANUARY, 2) }

    @Test fun homNayRaNgayDayDu() {
        assertEquals("nay (Thứ Bảy, 02/01/2027)", DateWords.offer("hôm", "nay", sat()))
    }

    @Test fun ngayMaiSangThangSau() {
        val eom = Calendar.getInstance().apply { clear(); set(2027, Calendar.JANUARY, 31) }
        assertEquals("mai (Thứ Hai, 01/02/2027)", DateWords.offer("ngày", "mai", eom))
    }

    @Test fun homQuaVaHomKia() {
        assertEquals("qua (Thứ Sáu, 01/01/2027)", DateWords.offer("hôm", "qua", sat()))
        assertEquals("kia (Thứ Năm, 31/12/2026)", DateWords.offer("Hôm", "kia", sat()))
    }

    @Test fun khongPhaiCapNgay() {
        assertNull(DateWords.offer("xin", "chào", sat()))
        assertNull(DateWords.offer(null, "nay", sat()))
        assertNull(DateWords.offer("nay", "hôm", sat()))
    }

    @Test fun gioKhongDau() {
        assertEquals(0, DateWords.offset("hom", "nay"))
        assertEquals(1, DateWords.offset("NGÀY", "MAI"))
    }
}

class HiddenWordsTest {
    @Test fun tachTheoPhayVaDong() {
        assertEquals(setOf("abc", "xau", "dm"), HiddenWords.parse("Abc, xấu\nđm;"))
    }

    @Test fun anTheoTuVaCum() {
        val set = HiddenWords.parse("xấu")
        assertTrue(HiddenWords.hides(set, "Xau"))
        assertTrue(HiddenWords.hides(set, "rất xấu"))
        assertFalse(HiddenWords.hides(set, "đẹp"))
        assertFalse(HiddenWords.hides(emptySet(), "xấu"))
    }
}
