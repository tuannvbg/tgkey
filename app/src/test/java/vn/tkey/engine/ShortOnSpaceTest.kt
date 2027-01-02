package vn.tkey.engine

import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

class ShortOnSpaceTest {
    @Before fun setup() {
        EnglishWords.load(sequenceOf("sex\t10", "see\t10", "how\t10", "test\t10"))
        EnglishWords.loadVn(sequenceOf("sex\t30"))
    }
    @After fun cleanup() {
        EnglishWords.load(emptySequence())
        EnglishWords.loadVn(emptySequence())
    }
    private fun switcher(mode: Int) = AutoSwitch().apply {
        enabled = true
        vietnameseOnSpaceMode = mode
    }
    @Test fun twoKeyVietnameseInBothExperimentalModes() {
        for (mode in 1..2) {
            for (method in listOf(Method.TELEX, Method.TELEX_SMART, Method.HYBRID, Method.TELEX_MS)) {
                assertEquals("à", switcher(mode).vietnameseFor(10000L, "af", method))
                assertEquals("À", switcher(mode).vietnameseFor(10000L, "Af", method))
            }
            for (method in listOf(Method.VNI, Method.HYBRID)) {
                assertEquals("à", switcher(mode).vietnameseFor(10000L, "a2", method))
                assertEquals("À", switcher(mode).vietnameseFor(10000L, "A2", method))
            }
        }
    }
    @Test fun legacyStillRejectsTwoKeys() {
        assertNull(switcher(0).vietnameseFor(10000L, "af", Method.TELEX))
        assertNull(switcher(0).vietnameseFor(10000L, "a2", Method.VNI))
    }
    @Test fun twoKeysMustTransformIntoValidVietnamese() {
        for (mode in 1..2) {
            for (w in listOf("a", "ab", "12", "a!"))
                assertNull(switcher(mode).vietnameseFor(10000L, w, Method.TELEX))
            assertNull(switcher(mode).vietnameseFor(10000L, "af", Method.VNI))
            assertNull(switcher(mode).vietnameseFor(10000L, "a2", Method.TELEX))
        }
    }
    @Test fun twoKeyEnglishPriorityRemainsDictionaryBased() {
        EnglishWords.load(sequenceOf("af\t10", "as\t10", "or\t10"))
        assertNull(switcher(1).vietnameseFor(10000L, "af", Method.TELEX))
        assertEquals("à", switcher(2).vietnameseFor(10000L, "af", Method.TELEX))
        for (w in listOf("as", "or"))
            assertNull(switcher(1).vietnameseFor(10000L, w, Method.TELEX))
    }
    @Test fun twoKeysRespectParentPauseAndDictionaryLoading() {
        for (mode in 1..2) {
            val s = switcher(mode)
            s.enabled = false
            assertNull(s.vietnameseFor(10000L, "af", Method.TELEX))
            s.enabled = true
            s.manual(10000L)
            assertNull(s.vietnameseFor(10001L, "af", Method.TELEX))
            assertEquals("à", s.vietnameseFor(15000L, "af", Method.TELEX))
        }
        EnglishWords.load(emptySequence())
        assertNull(switcher(1).vietnameseFor(10000L, "a2", Method.VNI))
        assertEquals("à", switcher(2).vietnameseFor(10000L, "a2", Method.VNI))
    }

    @Test fun defaultsToLegacy() {
        val s = AutoSwitch().apply { enabled = true }
        assertEquals(0, s.vietnameseOnSpaceMode)
        assertNull(s.vietnameseFor(10000L, "maf", Method.TELEX))
    }
    @Test fun shortVietnameseInBothExperimentalModes() {
        for (mode in 1..2) {
            assertEquals("mà", switcher(mode).vietnameseFor(10000L, "maf", Method.TELEX))
            assertEquals("Mà", switcher(mode).vietnameseFor(10000L, "Maf", Method.TELEX))
        }
    }
    @Test fun englishPriorityIgnoresVietnameseFrequencyBias() {
        assertFalse(EnglishWords.contains("sex"))
        assertTrue(EnglishWords.containsEnglish("sex"))
        for (w in listOf("sex", "SEX", "see", "how", "test"))
            assertNull(switcher(1).vietnameseFor(10000L, w, Method.TELEX))
    }
    @Test fun vietnamesePriorityUsesSelectedMethod() {
        assertEquals("sẽ", switcher(2).vietnameseFor(10000L, "sex", Method.TELEX))
        assertEquals("SẼ", switcher(2).vietnameseFor(10000L, "SEX", Method.TELEX))
        assertEquals("sẽ", switcher(2).vietnameseFor(10000L, "se4", Method.VNI))
        assertNull(switcher(2).vietnameseFor(10000L, "sex", Method.VNI))
    }
    @Test fun disabledAndPauseStillApply() {
        for (mode in 1..2) {
            val s = switcher(mode)
            s.enabled = false
            assertNull(s.vietnameseFor(10000L, "maf", Method.TELEX))
            s.enabled = true
            s.manual(10000L)
            assertNull(s.vietnameseFor(10001L, "maf", Method.TELEX))
            assertEquals("mà", s.vietnameseFor(15000L, "maf", Method.TELEX))
        }
    }
    @Test fun rejectsInvalidInput() {
        for (mode in 0..2) for (w in listOf("a", "xyz", "ma.f"))
            assertNull(switcher(mode).vietnameseFor(10000L, w, Method.TELEX))
    }
    @Test fun unloadedEnglishDictionaryFailsClosedOnlyForEnglishPriority() {
        EnglishWords.load(emptySequence())
        assertNull(switcher(1).vietnameseFor(10000L, "maf", Method.TELEX))
        assertEquals("mà", switcher(2).vietnameseFor(10000L, "maf", Method.TELEX))
    }
}
