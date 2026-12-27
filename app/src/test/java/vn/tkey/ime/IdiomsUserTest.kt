package vn.tkey.ime

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class IdiomsUserTest {

    @After fun reset() {
        Idioms.set(emptyList())
        Idioms.setUser(emptyList())
    }

    @Test fun lamSachCum() {
        assertEquals("mưa dầm thấm lâu", Idioms.cleanPhrase("  Mưa  dầm thấm lâu "))
        assertNull(Idioms.cleanPhrase("mưa"))
        assertNull(Idioms.cleanPhrase((1..13).joinToString(" ") { "a" }))
        assertEquals("a b", Idioms.cleanPhrase("A B"))
    }

    @Test fun cumRiengDungTruoc() {
        Idioms.set(listOf(listOf("mưa", "dầm")))
        Idioms.setUser(listOf(listOf("mưa", "to", "gió", "lớn")))
        assertEquals(1 to listOf("to gió lớn", "dầm"), Idioms.match(listOf("mưa"), 2))
    }
}
