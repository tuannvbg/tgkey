package vn.tkey.engine

import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Bo kiem thu day du cho bon kieu go.
 *
 * Cach chay: ./gradlew test
 * Moi ca deu chay tren JVM thuan, khong can may ao Android.
 */
class FullEngineTest {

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

    // ------------------------------------------------------------------ Telex

    @Test fun telexTuThongDung() {
        val cases = mapOf(
            "vieetj" to "việt",
            "tieengs" to "tiếng",
            "truowngf" to "trường",
            "nguwowif" to "người",
            "ddaay" to "đây",
            "ddep" to "đep",
            "dduwowcj" to "được",
            "muoons" to "muốn",
            "quas" to "quá",
            "thuyr" to "thủy",
            "hoaf" to "hòa",
            "quyeenr" to "quyển",
            "gieengs" to "giếng",
            "nghieeng" to "nghiêng",
            "taw" to "tă",
            "tuw" to "tư",
            "tow" to "tơ"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.TELEX, keys), "Telex: $keys")
        }
    }

    @Test fun telexDatDauDungViTri() {
        val cases = mapOf(
            "hoaf" to "hòa",
            "khoer" to "khỏe",
            "thuyr" to "thủy",
            "quas" to "quá",
            "quyeets" to "quyết",
            "muoons" to "muốn",
            "dduwowcj" to "được",
            "taif" to "tài",
            "tuys" to "túy",
            "hoanf" to "hoàn"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.TELEX, keys), "vi tri dau: $keys")
        }
    }

    @Test fun telexChuHoa() {
        assertEquals("VIỆT", type(Method.TELEX, "VIEETJ"))
        assertEquals("Việt", type(Method.TELEX, "Vieetj"))
        assertEquals("Đ", type(Method.TELEX, "DD"))
        assertEquals("Đep", type(Method.TELEX, "DDep"))
        assertEquals("Nam", type(Method.TELEX, "Nam"))
        assertEquals("HÓA", type(Method.TELEX, "HOAS"))
    }

    @Test fun telexBamLaiVaBoDau() {
        assertEquals("as", type(Method.TELEX, "ass"))
        assertEquals("aa", type(Method.TELEX, "aaa"))
        assertEquals("\u0111d", type(Method.TELEX, "ddd"))
        assertEquals("kee", type(Method.TELEX, "keee"))
        assertEquals("keep", type(Method.TELEX, "keeep"))
    }

    @Test fun telexViTriDauHaiNguyenAm() {
        val cases = mapOf(
            "chaof" to "chào", "caof" to "cào", "mias" to "mía", "muaf" to "mùa",
            "haif" to "hài", "meof" to "mèo", "diuf" to "dìu", "giaf" to "già",
            "gif" to "gì", "hoanf" to "hoàn", "huynhf" to "huỳnh", "ngoaif" to "ngoài",
            "khoeof" to "khoèo", "quaasn" to "quấn"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.TELEX, keys), "vi tri dau: $keys")
        }
    }

    @Test fun telexDauTruocPhuAmCuoi() {
        assertEquals("hoàn", type(Method.TELEX, "hoafn"))
        assertEquals("toán", type(Method.TELEX, "toasn"))
        assertEquals("huỳnh", type(Method.TELEX, "huyfnh"))
    }

    @Test fun telexChuKy() {
        assertEquals("ký", type(Method.TELEX, "kys"))
        assertEquals("kỳ", type(Method.TELEX, "kyf"))
        assertEquals("gì", type(Method.TELEX, "gif"))
        assertEquals("quân", type(Method.TELEX, "quaan"))
        assertEquals("quỳnh", type(Method.TELEX, "quynhf"))
        assertEquals("bấc", type(Method.TELEX, "baacs"))
    }

    @Test fun telexWMocSauPhuAmCuoi() {
        assertEquals("hơn", type(Method.TELEX, "honw"))
        assertEquals("hơn", type(Method.TELEX, "hown"))
        assertEquals("trường", type(Method.TELEX, "truongwf"))
        assertEquals("two", type(Method.TELEX, "twwo"))
    }

    @Test fun telexGoLaiSauKhiGiuTiengAnh() {
        assertEquals("hơ", type(Method.TELEX, "how"))
        assertEquals("hơn", type(Method.TELEX, "hown"))
        assertEquals("how", type(Method.TELEX, "howw"))
        assertEquals("hown", type(Method.TELEX, "howwn"))
        assertEquals("hờ", type(Method.TELEX, "howf"))
        assertEquals("show", type(Method.TELEX, "show"))
        assertEquals("software", type(Method.TELEX, "software"))
    }

    @Test fun uuTienTiengViet() {
        assertEquals("cả", type(Method.TELEX, "car"))
        assertEquals("cô", type(Method.TELEX, "coo"))
        assertEquals("môn", type(Method.TELEX, "moon"))
        assertEquals("ơn", type(Method.TELEX, "own"))
        assertEquals("lát", type(Method.TELEX, "last"))
        assertEquals("car", type(Method.TELEX, "carr"))
    }

    @Test fun telexSmartChoPhepDauThanhTruoc() {
        assertEquals("tới", type(Method.TELEX_SMART, "toisw"))
        assertEquals("tới", type(Method.TELEX_SMART, "toiws"))
        assertEquals("tời", type(Method.TELEX_SMART, "toiwf"))
        assertEquals("hoàn", type(Method.TELEX_SMART, "hoafn"))
        assertEquals("cả", type(Method.TELEX_SMART, "car"))
        assertEquals("hơ", type(Method.TELEX_SMART, "how"))
        assertEquals("hơn", type(Method.TELEX, "hown"))
    }

    @Test fun telexWTrenNguyenAmPhiaTruoc() {
        val cases = mapOf(
            "oiw" to "ơi", "toiw" to "tơi", "uiw" to "ưi", "uuw" to "ưu", "muaw" to "mưa",
            "honw" to "hơn", "hown" to "hơn", "nguoiw" to "ngươi", "hoiw" to "hơi", "chuiw" to "chưi"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.TELEX, keys), "w: $keys")
        }
    }

    @Test fun telexWHaiLanRaChuW() {
        assertEquals("tư", type(Method.TELEX, "tw"))
        assertEquals("tw", type(Method.TELEX, "tww"))
        assertEquals("two", type(Method.TELEX, "twwo"))
        assertEquals("w", type(Method.TELEX, "ww"))
        assertEquals("tươ", type(Method.TELEX, "tuwow"))
    }

    @Test fun telexKhongCoNguyenAmThiGiuNguyen() {
        assertEquals("bc", type(Method.TELEX, "bc"))
        assertEquals("str", type(Method.TELEX, "str"))
    }

    // -------------------------------------------------------------------- VNI

    @Test fun vniTuThongDung() {
        val cases = mapOf(
            "vie6t5" to "việt",
            "tie6ng1" to "tiếng",
            "tru7o72ng" to "trường",
            "ngu7o72i" to "người",
            "d9e5p" to "đẹp",
            "d9u7o7c5" to "được",
            "muo6n1" to "muốn",
            "qua1" to "quá",
            "thuy3" to "thủy",
            "hoa2" to "hòa"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.VNI, keys), "VNI: $keys")
        }
    }

    @Test fun vniSoHaiLanRaSoThat() {
        assertEquals("á1", type(Method.VNI, "a11"))
        assertEquals("11", type(Method.VNI, "11"))
        assertEquals("66", type(Method.VNI, "66"))
        assertEquals("99", type(Method.VNI, "99"))
    }

    @Test fun vniChuHoa() {
        assertEquals("VIỆT", type(Method.VNI, "VIE6T5"))
        assertEquals("Đ", type(Method.VNI, "D9"))
    }

    // -------------------------------------------------- Microsoft - Windows

    @Test fun microsoftWindowsDauChu() {
        assertEquals("ă", type(Method.MICROSOFT, "a1"))
        assertEquals("â", type(Method.MICROSOFT, "a2"))
        assertEquals("ê", type(Method.MICROSOFT, "e3"))
        assertEquals("ô", type(Method.MICROSOFT, "o4"))
    }

    @Test fun microsoftWindowsDauThanh() {
        assertEquals("á", type(Method.MICROSOFT, "a8"))
        assertEquals("à", type(Method.MICROSOFT, "a5"))
        assertEquals("ả", type(Method.MICROSOFT, "a6"))
        assertEquals("ã", type(Method.MICROSOFT, "a7"))
        assertEquals("ạ", type(Method.MICROSOFT, "a9"))
    }

    @Test fun microsoftWindowsKhacVni() {
        // Cung phim 1 nhung nghia khac: VNI la sac, Windows la a trang.
        assertEquals("á", type(Method.VNI, "a1"))
        assertEquals("ă", type(Method.MICROSOFT, "a1"))
    }

    // ------------------------------------------------ Microsoft - UniKey

    @Test fun microsoftUniKeyDauThanh() {
        assertEquals("á", type(Method.MICROSOFT, "a8"))
        assertEquals("à", type(Method.MICROSOFT, "a5"))
        assertEquals("ả", type(Method.MICROSOFT, "a6"))
        assertEquals("ã", type(Method.MICROSOFT, "a7"))
        assertEquals("ạ", type(Method.MICROSOFT, "a9"))
    }

    @Test fun microsoftUniKeyDauChu() {
        assertEquals("ă", type(Method.MICROSOFT, "a1"))
        assertEquals("â", type(Method.MICROSOFT, "a2"))
        assertEquals("ê", type(Method.MICROSOFT, "e3"))
        assertEquals("ô", type(Method.MICROSOFT, "o4"))
    }

    // ---------------------------------------------------------------- Tieng Anh

    @Test fun giuNguyenTiengAnhThongDung() {
        val cases = listOf(
            "the end", "smart", "hello", "update driver", "the same", "email", "computer", "software",
            "download", "install", "server", "network", "window", "screen",
            "keyboard", "mouse", "printer", "phone", "mobile", "laptop", "tablet"
        )
        for (s in cases) assertEquals(s, type(Method.TELEX, s), "phai giu nguyen: $s")
    }

    @Test fun giuNguyenCauTiengAnhDai() {
        val sentence = "the quick brown fox jumps over the lazy dog"
        assertEquals(sentence, type(Method.TELEX, sentence))
    }

    @Test fun tiengAnhCoDauCau() {
        assertEquals("Hello, sê you!", type(Method.TELEX, "Hello, see you!"))
    }

    @Test fun tatNhanDienThiBienDoiNhuCu() {
        val engine = VietnameseEngine(Method.TELEX, validate = true, englishDetection = false)
        engine.feed('a'); engine.feed('s')
        assertEquals("á", engine.text)
    }

    @Test fun tuDienKhongChanTuTiengViet() {
        for (w in listOf("to", "an", "ba", "la", "ha", "em", "in", "so", "do", "co")) {
            assertFalse(EnglishDetector.shouldKeepRaw(w, w), "khong duoc chan: $w")
        }
        // Uu tien tuyet doi tieng Viet: am tiet hop le thi khong giu chu tieng Anh.
        assertFalse(EnglishDetector.shouldKeepRaw("as", "á"))
        assertFalse(EnglishDetector.shouldKeepRaw("too", "tô"))
        assertFalse(EnglishDetector.shouldKeepRaw("or", "ỏ"))
        assertTrue(EnglishDetector.shouldKeepRaw("smart", "smảt"))
    }

    @Test fun nhanDienKhongPhaTiengViet() {
        val cases = mapOf(
            "vieetj nam" to "việt nam",
            "tieengs" to "tiếng",
            "truowngf" to "trường",
            "nguwowif" to "người",
            "quyeenr" to "quyển",
            "VIEETJ" to "VIỆT",
            "muoons" to "muốn",
            "dduwowcj" to "được"
        )
        for ((keys, expected) in cases) {
            assertEquals(expected, type(Method.TELEX, keys), "khong duoc pha: $keys")
        }
    }

    @Test fun vniVanDungKhiBatNhanDienTiengAnh() {
        assertEquals("việt nam", type(Method.VNI, "vie6t5 nam"))
        assertEquals("trường", type(Method.VNI, "tru7o72ng"))
    }

    // ---------------------------------------------------------- Kiem tra am tiet

    @Test fun amTietHopLe() {
        val valid = listOf(
            "việt", "trường", "người", "quá", "thủy", "quyển", "nghiêng",
            "chuyện", "đẹp", "tiếng", "máy", "tính", "khoẻ", "thuở", "xoong",
            "giường", "giếng", "quyết", "chuyển", "hoặc", "huê", "quê",
            "ăn", "ông", "ương", "nghĩa", "khuyến", "nguyễn", "huyện"
        )
        for (w in valid) assertTrue(SyllableValidator.isValid(w), "phai hop le: $w")
    }

    @Test fun amTietKhongHopLe() {
        val invalid = listOf(
            "smart", "hello", "and", "as", "fjs", "ngy", "cê", "kư",
            "ghe" + "a", "qun", "xyz", "br", "cl", "str"
        )
        for (w in invalid) assertFalse(SyllableValidator.isValid(w), "phai tu choi: $w")
    }

    @Test fun luatCKGGHNGH() {
        assertTrue(SyllableValidator.isValid("ki"))
        assertFalse(SyllableValidator.isValid("ci"))
        assertTrue(SyllableValidator.isValid("cua"))
        assertTrue(SyllableValidator.isValid("ghế"))
        assertFalse(SyllableValidator.isValid("gế"))
        assertTrue(SyllableValidator.isValid("nghe"))
        assertFalse(SyllableValidator.isValid("nge"))
        assertTrue(SyllableValidator.isValid("nghĩa"))
    }

    @Test fun vanKetThucChiNhanSacHoacNang() {
        assertTrue(SyllableValidator.isValidWithTone("việt", Tone.NANG))
        assertFalse(SyllableValidator.isValidWithTone("việt", Tone.HUYEN))
        assertFalse(SyllableValidator.isValidWithTone("mát", Tone.HOI))
        assertTrue(SyllableValidator.isValidWithTone("mát", Tone.SAC))
        assertTrue(SyllableValidator.isValidWithTone("má", Tone.HUYEN))
    }

    @Test fun chapNhanVanDangGoDo() {
        for (w in listOf("vi", "viê", "tr", "ngh", "ng", "qu", "gi")) {
            assertTrue(SyllableValidator.isAcceptable(w), "van dang do: $w")
        }
        for (w in listOf("smart", "ngy", "br", "xyz")) {
            assertFalse(SyllableValidator.isAcceptable(w), "phai chan: $w")
        }
    }

    // ------------------------------------------------------------- Hoan tac

    @Test fun hoanTacTungBuoc() {
        val engine = VietnameseEngine(Method.TELEX)
        engine.feed('a'); assertEquals("a", engine.text)
        engine.feed('f'); assertEquals("à", engine.text)
        engine.feed('j'); assertEquals("ạ", engine.text)
        assertEquals("à", engine.undo())
        assertEquals("a", engine.undo())
        assertEquals("", engine.undo())
        assertNull(engine.undo())
    }

    @Test fun hoanTacSauKhiThemDauChu() {
        val engine = VietnameseEngine(Method.TELEX)
        for (k in "vieet") engine.feed(k)
        assertEquals("viêt", engine.text)
        engine.feed('j')
        assertEquals("việt", engine.text)
        assertEquals("viêt", engine.undo())
    }

    @Test fun hoanTacKhongAnMatDauChu() {
        val engine = VietnameseEngine(Method.TELEX)
        for (k in "truowng") engine.feed(k)
        assertEquals("trương", engine.text)
        engine.feed('f')
        assertEquals("trường", engine.text)
        assertEquals("trương", engine.undo())
    }

    // ------------------------------------------------------ Ranh gioi tu

    @Test fun dauCauVaKhoangTrang() {
        assertEquals("việt, nam.", type(Method.TELEX, "vieetj, nam."))
        assertEquals("á, sê!", type(Method.TELEX, "as, see!"))
    }

    @Test fun sangTuMoiThiBoDemDuocXoa() {
        val engine = VietnameseEngine(Method.TELEX)
        for (k in "as ") engine.feed(k)
        assertEquals("", engine.text)
    }

    @Test fun khongBaoGioNemLoiVoiPhimBatKy() {
        val random = Random(42)
        val alphabet = "abcdefghijklmnopqrstuvwxyz0123456789 ,.!?[]-=_"
        for (method in Method.values()) {
            val engine = VietnameseEngine(method)
            repeat(2000) {
                engine.feed(alphabet[random.nextInt(alphabet.length)])
                engine.text
            }
            engine.undo()
        }
    }

    @Test fun moiKieuGoDeuCoBangLuat() {
        for (method in Method.values()) {
            val spec = RuleTables.of(method)
            assertTrue(spec.toneKeys.isNotEmpty(), "thieu bang dau thanh: $method")
        }
    }
}
