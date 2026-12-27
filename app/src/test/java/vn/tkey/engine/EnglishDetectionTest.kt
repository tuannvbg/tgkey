package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class EnglishDetectionTest {

    private fun type(method: Method, keys: String): String {
        val engine = VietnameseEngine(method)
        var committed = ""
        var shown = ""
        for (k in keys) {
            val out = engine.feed(k)
            if (!k.isLetterOrDigit()) { committed += out; shown = committed } else shown = committed + out
        }
        return shown
    }

    @Test fun giuNguyenTuTiengAnh() {
        assertEquals("as soon", type(Method.TELEX, "as soon"))
        assertEquals("see", type(Method.TELEX, "see"))
        assertEquals("too", type(Method.TELEX, "too"))
        assertEquals("the end", type(Method.TELEX, "the end"))
        assertEquals("smart", type(Method.TELEX, "smart"))
        assertEquals("hello there", type(Method.TELEX, "hello there"))
        assertEquals("update driver", type(Method.TELEX, "update driver"))
    }

    @Test fun khongPhaTiengViet() {
        assertEquals("việt nam", type(Method.TELEX, "vieetj nam"))
        assertEquals("tiếng", type(Method.TELEX, "tieengs"))
        assertEquals("trường", type(Method.TELEX, "truowngf"))
        assertEquals("người", type(Method.TELEX, "nguwowif"))
        assertEquals("quyển", type(Method.TELEX, "quyeenr"))
        assertEquals("quá", type(Method.TELEX, "quas"))
        assertEquals("thủy", type(Method.TELEX, "thuyr"))
        assertEquals("đây", type(Method.TELEX, "ddaay"))
        assertEquals("VIỆT", type(Method.TELEX, "VIEETJ"))
        assertEquals("muốn", type(Method.TELEX, "muoons"))
    }

    @Test fun tiengVietKieuVniVanDung() {
        assertEquals("việt nam", type(Method.VNI, "vie6t5 nam"))
        assertEquals("trường", type(Method.VNI, "tru7o72ng"))
    }

    @Test fun tatNhanDienThiVanBienDoi() {
        val engine = VietnameseEngine(Method.TELEX, validate = true, englishDetection = false)
        for (k in "as") engine.feed(k)
        assertEquals("á", engine.text)
    }

    @Test fun tuDienKhongChanTuTiengViet() {
        assertEquals(false, EnglishDetector.shouldKeepRaw("to", "to"))
        assertEquals(false, EnglishDetector.shouldKeepRaw("an", "an"))
        assertEquals(false, EnglishDetector.shouldKeepRaw("ba", "ba"))
        assertEquals(true, EnglishDetector.shouldKeepRaw("as", "á"))
        assertEquals(true, EnglishDetector.shouldKeepRaw("too", "tô"))
    }
}
