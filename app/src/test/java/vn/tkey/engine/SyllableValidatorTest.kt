package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SyllableValidatorTest {

    private val valid = listOf(
        "việt", "trường", "người", "quá", "thủy", "quyển", "nghiêng", "khuỷu",
        "chuyện", "đẹp", "tiếng", "máy", "tính", "khoẻ", "thuở", "xoong",
        "giường", "giếng", "quyết", "chuyển", "hoặc", "huê", "quê", "ăn", "ông", "ương",
        "ký", "kỳ", "kỹ", "gì", "gìn", "quân", "quần", "quỳnh", "quý", "bấc", "bậc", "yếm"
    )

    private val invalid = listOf(
        "smart", "hello", "and", "as", "fjs", "ngy", "cê", "kư", "qun", "xyz", "cy", "gy"
    )

    @Test fun nhanDienAmTietHopLe() {
        for (w in valid) assertTrue(SyllableValidator.isValid(w), "phai hop le: $w")
    }

    @Test fun loaiAmTietKhongHopLe() {
        for (w in invalid) assertFalse(SyllableValidator.isValid(w), "phai tu choi: $w")
    }

    @Test fun luatChinhTaCKG() {
        assertTrue(SyllableValidator.isValid("ki"))
        assertFalse(SyllableValidator.isValid("ci"))
        assertTrue(SyllableValidator.isValid("cua"))
        assertTrue(SyllableValidator.isValid("ghế"))
        assertFalse(SyllableValidator.isValid("gế"))
        assertTrue(SyllableValidator.isValid("nghe"))
        assertFalse(SyllableValidator.isValid("nge"))
    }

    @Test fun vanKetThucChiNhanSacHoacNang() {
        assertTrue(SyllableValidator.isValidWithTone("việt", Tone.NANG))
        assertFalse(SyllableValidator.isValidWithTone("việt", Tone.HUYEN))
        assertFalse(SyllableValidator.isValidWithTone("mát", Tone.HOI))
        assertTrue(SyllableValidator.isValidWithTone("mát", Tone.SAC))
        assertTrue(SyllableValidator.isValidWithTone("má", Tone.HUYEN))
    }

    @Test fun chapNhanVanDangGoDo() {
        assertTrue(SyllableValidator.isAcceptable("vi"))
        assertTrue(SyllableValidator.isAcceptable("viê"))
        assertTrue(SyllableValidator.isAcceptable("tr"))
        assertFalse(SyllableValidator.isAcceptable("smart"))
        assertFalse(SyllableValidator.isAcceptable("ngy"))
    }

    @Test fun boMayKhongEpChuSai() {
        val engine = VietnameseEngine(Method.TELEX)
        for (k in "smart") engine.feed(k)
        assertTrue(engine.text == "smart")
    }
}
