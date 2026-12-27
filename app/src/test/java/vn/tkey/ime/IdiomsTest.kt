package vn.tkey.ime

import org.junit.After
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class IdiomsTest {

    private fun phrases(vararg p: String) = Idioms.set(p.map { it.split(' ') })

    @After fun reset() = Idioms.set(emptyList())

    @Test fun phanConLaiSauTuDau() {
        phrases("mưa dầm thấm lâu", "mưa thuận gió hòa")
        assertEquals(listOf("dầm thấm lâu", "thuận gió hòa"), Idioms.rest(listOf("mưa"), 2))
        assertEquals(listOf("dầm thấm lâu"), Idioms.rest(listOf("mưa"), 1))
    }

    @Test fun haiTuThuHepKetQua() {
        phrases("mưa dầm thấm lâu", "mưa thuận gió hòa")
        assertEquals(listOf("thấm lâu"), Idioms.rest(listOf("trời", "mưa", "dầm"), 2))
    }

    @Test fun tuDauQuaPhoBienThiKhongGoiY() {
        phrases("ăn a b", "ăn c d", "ăn e f", "ăn g h", "ăn i j", "ăn k l")
        assertTrue(Idioms.rest(listOf("ăn"), 1).isEmpty())
        assertEquals(listOf("b"), Idioms.rest(listOf("ăn", "a"), 1))
    }

    @Test fun cumDaHetThiKhongGoiY() {
        phrases("mưa dầm")
        assertTrue(Idioms.rest(listOf("mưa", "dầm"), 1).isEmpty())
    }

    @Test fun matchChoBietSoTuKhop() {
        phrases("có chí thì nên", "có làm mới có ăn")
        assertEquals(2 to listOf("thì nên"), Idioms.match(listOf("có", "chí"), 1))
        assertEquals(1, Idioms.match(listOf("có"), 2).first)
        assertEquals(0 to emptyList<String>(), Idioms.match(listOf("xin"), 1))
    }

    @Test fun chuanHoaChu() {
        assertEquals("mưa dầm thấm lâu", Idioms.norm("  Mưa  DẦM thấm lâu "))
    }
}
