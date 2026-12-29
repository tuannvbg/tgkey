package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class QuickKeysTest {

    private fun typed(
        keys: String,
        plus: Boolean = false,
        start: Boolean = false,
        end: Boolean = false
    ): String {
        val e = VietnameseEngine(
            Method.TELEX, englishDetection = false,
            telexPlus = plus, quickStart = start, quickEnd = end
        )
        var out = ""
        for (c in keys) out = e.feed(c)
        return out
    }

    @Test
    fun doubledKeysAtTheStartOfAWord() {
        assertEquals("chanh", typed("ccanh", plus = true))
        assertEquals("kha", typed("kka", plus = true))
        assertEquals("nga", typed("nna", plus = true))
        assertEquals("qua", typed("qqa", plus = true))
        assertEquals("thay", typed("ttay", plus = true))
    }

    @Test
    fun doubledUGivesHornedUo() {
        assertEquals("n\u01b0\u01a1c", typed("nuuc", plus = true))
        assertEquals("n\u01b0\u1edbc", typed("nuucs", plus = true))
    }

    @Test
    fun quickInitials() {
        assertEquals("qu\u00e1", typed("was", start = true))
        assertEquals("phan", typed("fan", start = true))
        assertEquals("gi\u00e1", typed("jas", start = true))
    }

    @Test
    fun quickFinals() {
        assertEquals("anh", typed("ah", end = true))
        assertEquals("ach", typed("ak", end = true))
        assertEquals("ang", typed("ag", end = true))
        assertEquals("\u1ea3nh", typed("arh", end = true))
    }

    @Test
    fun offByDefault() {
        assertEquals("cc", typed("cc"))
        assertEquals("fan", typed("fan"))
    }
}
