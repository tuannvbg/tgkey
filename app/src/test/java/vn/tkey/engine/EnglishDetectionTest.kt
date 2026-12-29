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
        assertEquals("the end", type(Method.TELEX, "the end"))
        assertEquals("smart", type(Method.TELEX, "smart"))
        assertEquals("hello", type(Method.TELEX, "hello"))
        assertEquals("update driver", type(Method.TELEX, "update driver"))
    }

    @Test fun uuTienTuyetDoiTiengViet() {
        assertEquals("bê", type(Method.TELEX, "bee"))
        assertEquals("bên", type(Method.TELEX, "been"))
        assertEquals("bế", type(Method.TELEX, "bees"))
        assertEquals("sê", type(Method.TELEX, "see"))
        assertEquals("tô", type(Method.TELEX, "too"))
        assertEquals("á", type(Method.TELEX, "as"))
        assertEquals("sôn", type(Method.TELEX, "soon"))
        assertEquals("bên", type(Method.TELEX_SMART, "been"))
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
        assertEquals(false, EnglishDetector.shouldKeepRaw("as", "á"))
        assertEquals(false, EnglishDetector.shouldKeepRaw("too", "tô"))
    }

    @Test fun doublePressUndoIsNotRestoredAsRawKeys() {
        val engine = VietnameseEngine(Method.TELEX)
        for (k in "tesst") engine.feed(k)
        assertEquals("test", engine.text)
        assertEquals(true, engine.undoUsed)
        val plain = VietnameseEngine(Method.TELEX)
        for (k in "test") plain.feed(k)
        assertEquals(false, plain.undoUsed)
    }

    @Test fun undoneToneKeyIsNotRebuiltFromRawKeys() {
        assertEquals("Perplexity", type(Method.TELEX, "Perrplexity"))
        assertEquals("perplexity", type(Method.TELEX, "perrplexity"))
        assertEquals("test", type(Method.TELEX, "tesst"))
    }
}
