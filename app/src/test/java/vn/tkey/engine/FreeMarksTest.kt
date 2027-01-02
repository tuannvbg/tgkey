package vn.tkey.engine

import org.junit.Assert.assertEquals
import org.junit.Test

/** Free marks: a tone, a circumflex, a horn or the stroke of d may be typed late. */
class FreeMarksTest {

    private fun typed(keys: String, method: Method = Method.TELEX, free: Boolean = true): String {
        val engine = VietnameseEngine(method, freeMarks = free)
        for (c in keys) engine.feed(c)
        return engine.text
    }

    @Test
    fun circumflexAfterConsonant() {
        assertEquals("th\u00f4ng", typed("thongo"))
        assertEquals("th\u00e2n", typed("thana"))
        assertEquals("th\u00eam", typed("theme"))
    }

    @Test
    fun hornAfterConsonant() {
        assertEquals("th\u01b0\u01a1ng", typed("thuongw"))
    }

    @Test
    fun strokeOfD() {
        assertEquals("\u0111ang", typed("dangd"))
        assertEquals("\u0111i", typed("did"))
        assertEquals("\u0111\u1eb9p", typed("depdj"))
    }

    @Test
    fun theSameKeyAgainTakesTheMarkOff() {
        assertEquals("thongo", typed("thongoo"))
        assertEquals("dang", typed("dangdd"))
    }

    @Test
    fun onlyAValidSyllableTakesTheMark() {
        assertEquals("hoaa", typed("hoaa"))
    }

    @Test
    fun validVietnameseWinsOtherwiseEnglishStaysWhole() {
        // Keep the existing Vietnamese-first policy; disabling free marks does not disable Telex.
        assertEquals("t\u00e9t", typed("test", free = false))
        assertEquals("perplexity", typed("perplexity", free = false))
        assertEquals("dropdown", typed("dropdown", free = false))
        assertEquals("download", typed("download", free = false))
    }

    @Test
    fun withoutFreeMarksTheKeysStayLetters() {
        assertEquals("thongo", typed("thongo", free = false))
        assertEquals("dangd", typed("dangd", free = false))
    }

    @Test
    fun aToneOnTheStandaloneUHorn() {
        assertEquals("t\u1ef1", typed("twj"))
        assertEquals("t\u1ee9", typed("tws"))
        assertEquals("t\u1eeb", typed("twf"))
        assertEquals("t\u1eed", typed("twr"))
        assertEquals("t\u1eef", typed("twx"))
        assertEquals("t\u1ef1", typed("tuwj"))
    }

    @Test
    fun theSecondWAfterTheStandaloneUHornStaysALetter() {
        assertEquals("tw", typed("tww"))
    }

    @Test
    fun strokeOfDAtTheStartOfAnUnfinishedWord() {
        assertEquals("\u0111uoc", typed("duocd"))
        assertEquals("\u0111\u01b0\u01a1c", typed("duocdw"))
        assertEquals("\u0111\u01b0\u1ee3c", typed("duocdwj"))
        assertEquals("\u0110\u01b0\u1ee3c", typed("DuocDWJ"))
    }

    @Test
    fun strokeOfDStillWorksOnAFinishedWord() {
        assertEquals("\u0111i", typed("did"))
        assertEquals("\u0111ang", typed("dangd"))
        assertEquals("duocd", typed("duocd", free = false))
    }
}
