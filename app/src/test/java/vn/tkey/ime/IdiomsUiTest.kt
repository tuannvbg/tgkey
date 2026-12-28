package vn.tkey.ime

import org.junit.After
import kotlin.test.Test
import kotlin.test.assertEquals

class IdiomsUiTest {

    @After fun reset() {
        Idioms.set(emptyList())
        Idioms.setUser(emptyList())
    }

    @Test fun userPhraseThenBuiltInThenOrder() {
        Idioms.set(listOf(listOf("chân", "thành"), listOf("chân", "chính"), listOf("chân", "dài")))
        Idioms.setUser(listOf(listOf("chân", "thật")))
        assertEquals(listOf("thật", "thành"), Idioms.rest(listOf("chân"), 2, Idioms.UI_COMMON))
    }

    @Test fun commonStartStillHiddenByDefault() {
        Idioms.set((1..6).map { listOf("ăn", "x$it") })
        assertEquals(emptyList(), Idioms.rest(listOf("ăn"), 2))
        assertEquals(listOf("x1", "x2"), Idioms.rest(listOf("ăn"), 2, Idioms.UI_COMMON))
    }
}
