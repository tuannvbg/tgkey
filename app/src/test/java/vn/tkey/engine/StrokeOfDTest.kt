package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class StrokeOfDTest {

    private fun typed(keys: String): String {
        val e = VietnameseEngine(Method.TELEX, englishDetection = true, freeMarks = true)
        var out = ""
        for (c in keys) out = e.feed(c)
        return out
    }

    @Test
    fun aShortWordWithAStrokeOfDStaysVietnamese() {
        assertEquals("\u0111k", typed("ddk"))
        assertEquals("\u0111c", typed("ddc"))
        assertEquals("\u0111t", typed("ddt"))
    }
}
