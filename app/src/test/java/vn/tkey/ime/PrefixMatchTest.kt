package vn.tkey.ime

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PrefixMatchTest {

    @Test
    fun typedMarkMustMatch() {
        assertFalse(PrefixMatch.matches("chăng", "chân"))
        assertFalse(PrefixMatch.matches("trăng", "Trân"))
        assertTrue(PrefixMatch.matches("chân cứng đá mềm", "Chân"))
    }

    @Test
    fun unmarkedLetterMatchesAnyVariant() {
        assertTrue(PrefixMatch.matches("chăng", "chan"))
        assertTrue(PrefixMatch.matches("chân", "chan"))
        assertTrue(PrefixMatch.matches("chấn", "chân"))
    }

    @Test
    fun toneMustMatchWhenTyped() {
        assertFalse(PrefixMatch.matches("chạn", "chán"))
        assertTrue(PrefixMatch.matches("chán", "chá"))
    }

    @Test
    fun strokedDIsKeptApart() {
        assertFalse(PrefixMatch.matches("đi", "di"))
        assertTrue(PrefixMatch.matches("đi", "đ"))
    }
}
