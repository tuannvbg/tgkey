package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class FreeMarksNeedVowelTest {

    private fun typed(keys: String): String {
        val e = VietnameseEngine(Method.TELEX, englishDetection = false, freeMarks = true)
        var out = ""
        for (c in keys) out = e.feed(c)
        return out
    }

    @Test
    fun aToneKeyBeforeAnyVowelStaysALetter() {
        assertEquals("fo", typed("fo"))
        assertEquals("for", typed("for"))
        assertEquals("tfo", typed("tfo"))
    }

    @Test
    fun aToneKeyAfterAVowelIsStillKept() {
        assertEquals("tr\u01b0\u1eddng", typed("truongfw"))
    }
}
