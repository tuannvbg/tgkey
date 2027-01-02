package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TelexMicrosoftTest {

    private fun type(keys: String): String {
        val engine = VietnameseEngine(Method.TELEX_MS)
        var committed = ""
        var shown = ""
        for (k in keys) {
            val out = engine.feed(k)
            if (!k.isLetterOrDigit() && k != '[' && k != ']') { committed += out; shown = committed } else shown = committed + out
        }
        return shown
    }

    @Test fun thuanTelex() {
        assertEquals("việt", type("vieetj"))
        assertEquals("tiếng", type("tieengs"))
        assertEquals("người", type("nguwowif"))
        assertEquals("đây", type("ddaay"))
    }

    @Test fun thuanMicrosoft() {
        assertEquals("ă", type("a1"))
        assertEquals("â", type("a2"))
        assertEquals("ê", type("e3"))
        assertEquals("ô", type("o4"))
        assertEquals("má", type("ma8"))
        assertEquals("mà", type("ma5"))
        assertEquals("mả", type("ma6"))
        assertEquals("mã", type("ma7"))
        assertEquals("mạ", type("ma9"))
        assertEquals("đ", type("d0"))
        assertEquals("ơ", type("]"))
        assertEquals("ư", type("["))
    }

    @Test fun troiHaiKieuTrongMotTu() {
        assertEquals("tiếng", type("tie3sng"))
        assertEquals("tiếng", type("tiee8ng"))
        assertEquals("đường", type("d0[]ngf"))
        assertEquals("Việt Nam", type("Vie39t Nam"))
        assertEquals("Cảm ơn", type("Carm ]n"))
    }

    @Test fun soVanLaSo() {
        assertEquals("2027", type("2027"))
    }

    @Test fun coBangLuatDayDu() {
        val spec = RuleTables.of(Method.TELEX_MS)
        assertTrue(spec.toneKeys.keys.containsAll(listOf('s', 'f', 'r', 'x', 'j', '5', '6', '7', '8', '9')))
        assertEquals(Method.TELEX_MS, spec.method)
    }
}
