package vn.tkey.ime

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TypingRulesTest {

    @Test
    fun capitalizesAtStartAndAfterSentenceEnd() {
        assertTrue(TypingRules.capitalize(true, true, 'h', null))
        assertTrue(TypingRules.capitalize(true, true, 'h', "Xong. "))
        assertTrue(TypingRules.capitalize(true, true, 'h', "Sao? "))
        assertTrue(TypingRules.capitalize(true, true, 'h', "Dòng một\n"))
    }

    @Test
    fun keepsLowercaseInsideSentence() {
        assertFalse(TypingRules.capitalize(true, true, 'h', "toi "))
        assertFalse(TypingRules.capitalize(true, true, 'h', "index."))
        assertFalse(TypingRules.capitalize(true, true, 'h', "x?"))
        assertFalse(TypingRules.capitalize(true, false, 'h', "Xong. "))
        assertFalse(TypingRules.capitalize(false, true, 'h', "Xong. "))
    }

    @Test
    fun doubleSpaceNeedsAnEmptyWordAndASpace() {
        assertTrue(TypingRules.doubleSpacePeriod(true, true, ' ', " "))
        assertFalse(TypingRules.doubleSpacePeriod(true, true, ' ', "a"))
        assertFalse(TypingRules.doubleSpacePeriod(true, false, ' ', " "))
        assertFalse(TypingRules.doubleSpacePeriod(false, true, ' ', " "))
        assertFalse(TypingRules.doubleSpacePeriod(true, true, 'a', " "))
    }
}
