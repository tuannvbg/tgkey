package vn.tkey.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class FreeMarksEnglishOnsetTest {
    private val methods = listOf(Method.TELEX, Method.TELEX_SMART, Method.HYBRID, Method.TELEX_MS)

    @Test fun priStaysLiteralAtEveryKey() {
        for (method in methods) for (detect in listOf(false, true)) {
            val e = VietnameseEngine(method, englishDetection = detect, freeMarks = true)
            assertEquals("p", e.feed('p'))
            assertEquals("pr", e.feed('r'))
            assertEquals("pri", e.feed('i'))
            assertEquals("pri", e.wordForCommit())
            assertEquals("pri", e.rawText)
            assertEquals("pr", e.undo())
            assertEquals("pri", e.feed('i'))
        }
    }

    @Test fun englishClustersDoNotConsumeEarlyToneLetters() {
        for (method in methods) for (detect in listOf(false, true)) {
            for (raw in listOf("pri", "Pri", "PRI", "bri", "cri", "dri", "fri", "gri", "printer", "Printer")) {
                val e = VietnameseEngine(method, englishDetection = detect, freeMarks = true)
                for ((i, c) in raw.withIndex()) {
                    assertEquals(raw.take(i + 1), e.feed(c))
                }
                assertEquals(raw, e.wordForCommit())
                assertEquals(raw, e.rawText)
            }
        }
    }

    @Test fun vietnameseDeferredAndOrdinaryMarksStillWork() {
        val cases = listOf("thra" to "thả", "af" to "à", "maf" to "mà", "tris" to "trí")
        for (method in methods) for ((raw, expected) in cases) {
            val e = VietnameseEngine(method, freeMarks = true)
            for (c in raw) e.feed(c)
            assertEquals(expected, e.text)
            assertEquals(expected, e.wordForCommit())
        }
        for (method in listOf(Method.VNI, Method.HYBRID)) {
            val e = VietnameseEngine(method, freeMarks = true)
            for (c in "a2") e.feed(c)
            assertEquals("à", e.text)
        }
    }

    @Test fun disablingFreeMarksStillKeepsPri() {
        for (method in methods) {
            val e = VietnameseEngine(method, freeMarks = false)
            for (c in "pri") e.feed(c)
            assertEquals("pri", e.text)
        }
    }
}
