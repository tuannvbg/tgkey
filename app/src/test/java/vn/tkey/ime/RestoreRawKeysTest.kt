package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals

class RestoreRawKeysTest {
    @Test
    fun anInvalidWordGoesBackToTheKeys() {
        assertEquals(true, TypingRules.restoreRawKeys("tfo", "tfoz", false))
    }

    @Test
    fun aWordWithAStrokeOfDStays() {
        assertEquals(false, TypingRules.restoreRawKeys("\u0111c", "ddc", false))
        assertEquals(false, TypingRules.restoreRawKeys("\u0110t", "DDt", false))
    }

    @Test
    fun aValidWordOrTheSameKeysStay() {
        assertEquals(false, TypingRules.restoreRawKeys("t\u00f4", "too", true))
        assertEquals(false, TypingRules.restoreRawKeys("abc", "abc", false))
    }
}
