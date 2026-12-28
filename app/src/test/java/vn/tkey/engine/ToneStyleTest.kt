package vn.tkey.engine

import java.text.Normalizer
import org.junit.Assert.assertEquals
import org.junit.Test

class ToneStyleTest {
    private fun type(keys: String, modern: Boolean): String {
        val e = VietnameseEngine(Method.TELEX, englishDetection = false, modernTone = modern)
        var out = ""
        for (c in keys) out = e.feed(c)
        return Normalizer.normalize(out, Normalizer.Form.NFC)
    }

    @Test fun oldStyleIsDefault() {
        assertEquals("h\u00f2a", type("hoaf", false))
        assertEquals("th\u1ee7y", type("thuyr", false))
    }

    @Test fun modernStyle() {
        assertEquals("ho\u00e0", type("hoaf", true))
        assertEquals("thu\u1ef7", type("thuyr", true))
    }

    @Test fun finalConsonantSameInBoth() {
        assertEquals("ho\u00e0n", type("hoanf", false))
        assertEquals("ho\u00e0n", type("hoanf", true))
    }
}
