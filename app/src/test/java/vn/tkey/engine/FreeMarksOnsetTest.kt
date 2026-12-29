package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class FreeMarksOnsetTest {

    private fun typed(keys: String): String {
        val e = VietnameseEngine(Method.TELEX, englishDetection = false, freeMarks = true)
        var out = ""
        for (c in keys) out = e.feed(c)
        return out
    }

    @Test
    fun aToneKeyAfterAnInitialWaitsForTheVowelAEOrI() {
        assertEquals("th\u1ea3", typed("thra"))
        assertEquals("th\u1ebb", typed("thre"))
        assertEquals("th\u1ec9", typed("thri"))
    }

    @Test
    fun otherVowelsLeaveTheKeysAsTyped() {
        assertEquals("thro", typed("thro"))
        assertEquals("thfo", typed("thfo"))
    }

    @Test
    fun aToneKeyWithNoInitialStaysALetter() {
        assertEquals("fo", typed("fo"))
        assertEquals("for", typed("for"))
    }

    @Test
    fun aToneKeyAfterAVowelIsStillKept() {
        assertEquals("tr\u01b0\u1eddng", typed("truongfw"))
    }
}
