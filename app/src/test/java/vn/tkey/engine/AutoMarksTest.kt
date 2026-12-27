package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals

class AutoMarksTest {

    private fun type(method: Method, keys: String, autoMarks: Boolean = true): String {
        val engine = VietnameseEngine(method, autoMarks = autoMarks)
        var committed = ""
        var shown = ""
        for (k in keys) {
            val out = engine.feed(k)
            if (!k.isLetterOrDigit()) { committed += out; shown = committed } else shown = committed + out
        }
        return shown
    }

    @Test fun telexTuDongDongMu() {
        assertEquals("tiếng", type(Method.TELEX, "tiengs"))
        assertEquals("việt", type(Method.TELEX, "vietj"))
        assertEquals("Việt", type(Method.TELEX, "Vietj"))
        assertEquals("yêu", type(Method.TELEX, "yeu"))
        assertEquals("rượu", type(Method.TELEX, "ruouj"))
    }

    @Test fun dauTuGoVanDuocGiu() {
        assertEquals("tiếng", type(Method.TELEX, "tieengs"))
        assertEquals("người", type(Method.TELEX, "nguwowif"))
        assertEquals("tiếng", type(Method.VNI, "tie6ng1"))
    }

    @Test fun vniTuDongDongMu() {
        assertEquals("tiếng", type(Method.VNI, "tieng1"))
        assertEquals("Việt", type(Method.VNI, "Viet5"))
        assertEquals("rượu", type(Method.VNI, "ruou5"))
    }

    @Test fun macDinhTat() {
        assertEquals("tieng", type(Method.TELEX, "tieng", autoMarks = false))
        assertEquals("tiếng", type(Method.TELEX, "tieengs", autoMarks = false))
    }
}
