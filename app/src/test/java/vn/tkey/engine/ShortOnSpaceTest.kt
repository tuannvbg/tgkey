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
    private fun switcher(experiment: Boolean = true) = AutoSwitch().apply {
        enabled = true
        shortVietnameseOnSpace = experiment
    }
    @Test fun legacyRejectsThreeKeys() {
        assertNull(switcher(false).vietnameseFor(10000L, "maf", Method.TELEX))
    }
    @Test fun experimentAllowsThreeKeys() {
        assertEquals("mà", switcher().vietnameseFor(10000L, "maf", Method.TELEX))
        assertEquals("Mà", switcher().vietnameseFor(10000L, "Maf", Method.TELEX))
    }
    @Test fun englishWinsDespiteVietnameseBias() {
        assertFalse(EnglishWords.contains("sex"))
        assertTrue(EnglishWords.containsEnglish("sex"))
        for (w in listOf("sex", "SEX", "see", "how", "test"))
            assertNull(switcher().vietnameseFor(10000L, w, Method.TELEX))
    }
    @Test fun disabledAndPauseStillApply() {
        val s = switcher()
        s.enabled = false
        assertNull(s.vietnameseFor(10000L, "maf", Method.TELEX))
        s.enabled = true
        s.manual(10000L)
        assertNull(s.vietnameseFor(10001L, "maf", Method.TELEX))
        assertEquals("mà", s.vietnameseFor(15000L, "maf", Method.TELEX))
    }
    @Test fun invalidOrUnloadedStaysEnglish() {
        for (w in listOf("a", "xyz", "ma.f"))
            assertNull(switcher().vietnameseFor(10000L, w, Method.TELEX))
        EnglishWords.load(emptySequence())
        assertNull(switcher().vietnameseFor(10000L, "maf", Method.TELEX))
    }
}
