package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class MicrosoftTest {

    private fun type(keys: String, autoMarks: Boolean = false): String {
        val engine = VietnameseEngine(Method.MICROSOFT, autoMarks = autoMarks)
        var committed = ""
        var shown = ""
        for (k in keys) {
            val out = engine.feed(k)
            if (!k.isLetterOrDigit() && k != '[' && k != ']') { committed += out; shown = committed } else shown = committed + out
        }
        return shown
    }

    @Test fun chuCaiCoDau() {
        assertEquals("ă", type("a1"))
        assertEquals("â", type("a2"))
        assertEquals("ê", type("e3"))
        assertEquals("ô", type("o4"))
        assertEquals("ơ", type("]"))
        assertEquals("ư", type("["))
        assertEquals("đ", type("d0"))
    }

    @Test fun dauThanh() {
        assertEquals("má", type("ma8"))
        assertEquals("mà", type("ma5"))
        assertEquals("mả", type("ma6"))
        assertEquals("mã", type("ma7"))
        assertEquals("mạ", type("ma9"))
    }

    @Test fun cauDai() {
        assertEquals("tiếng", type("tie38ng"))
        assertEquals("Việt Nam", type("Vie39t Nam"))
        assertEquals("đường", type("d0[]ng5"))
        assertEquals("Cảm ơn", type("Ca6m ]n"))
        assertEquals("Chúc mừng năm mới", type("Chuc8 m[ng5 na1m m]i8"))
    }

    @Test fun soVanLaSo() {
        assertEquals("2024 iPhone15 A02", type("2024 iPhone15 A02"))
    }

    @Test fun tuDongDongMuVoiMicrosoft() {
        assertEquals("tiếng Việt", type("tieng8 Viet9", autoMarks = true))
        assertEquals("Yêu thương", type("Yeu th[]ng", autoMarks = true))
    }
}
