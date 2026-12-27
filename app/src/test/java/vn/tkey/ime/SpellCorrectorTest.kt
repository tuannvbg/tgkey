package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SpellCorrectorTest {

    @Test fun khoangCachMot() {
        assertTrue(VietnameseSpellCorrector.withinDistanceOne("hoc", "học"))
        assertTrue(VietnameseSpellCorrector.withinDistanceOne("hocj", "hoc"))
        assertTrue(VietnameseSpellCorrector.withinDistanceOne("nguoi", "nguoi"))
        assertFalse(VietnameseSpellCorrector.withinDistanceOne("hoc", "hocjk"))
        assertFalse(VietnameseSpellCorrector.withinDistanceOne("nguoi", "nguoiii"))
        assertFalse(VietnameseSpellCorrector.withinDistanceOne("abc", "xyz"))
    }

    @Test fun chenKyTu() {
        assertTrue(VietnameseSpellCorrector.withinDistanceOne("hoc", "hocj"))
        assertTrue(VietnameseSpellCorrector.withinDistanceOne("hocj", "hoc"))
    }

    @Test fun tuDaiHonMotKyTuBiTuChoi() {
        assertFalse(VietnameseSpellCorrector.withinDistanceOne("a", "abc"))
    }
}
