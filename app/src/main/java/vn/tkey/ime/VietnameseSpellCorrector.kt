package vn.tkey.ime

import java.text.Normalizer

/**
 * Sua loi chinh ta tieng Viet theo hai muc do.
 *
 * 1. Nguoi dung go khong dau: "nguoi" -> "người", "truong" -> "trường".
 *    Cach lam: bo het dau cua tu da go va cua tu trong tu dien, so khop phan goc.
 * 2. Nguoi dung go sai mot ky tu: "hocj" -> "học".
 *    Cach lam: tinh khoang cach sua hai chuoi, chi nhan khoang cach 1.
 *
 * Khong bao gio tu sua khi tu da go la mot tu co trong tu dien.
 * Khong bao gio tu sua tu khong phai am tiet tieng Viet hop le.
 */
class VietnameseSpellCorrector(
    private val dictionary: VietnameseSuggestionProvider
) {

    private val toneMarks = setOf('\u0300', '\u0301', '\u0309', '\u0303', '\u0323')
    private val allMarks = setOf(
        '\u0300', '\u0301', '\u0309', '\u0303', '\u0323',
        '\u0302', '\u0306', '\u031B'
    )

    /** Tra ve tu da sua, hoac null neu khong nen sua. */
    fun correct(typed: String): String? {
        if (typed.length < 2) return null
        if (dictionary.contains(typed)) return null
        if (!looksVietnamese(typed)) return null

        val plain = isUnaccented(typed)
        val candidates = if (plain) {
            dictionary.sameBase(typed)
        } else {
            dictionary.nearMisses(typed, maxDistance = 1)
        }
        if (candidates.isEmpty()) return null
        return candidates.first()
    }

    /** Tu da go co dau hay khong: "nguoi" la khong dau, "ngưởi" la co dau. */
    private fun isUnaccented(word: String): Boolean {
        val nfd = Normalizer.normalize(word.lowercase(), Normalizer.Form.NFD)
        return nfd.none { it in allMarks }
    }

    /** Chi sua khi chuoi goc co the la am tiet tieng Viet. */
    private fun looksVietnamese(word: String): Boolean {
        val stripped = toneMarks.fold(word) { acc, mark -> acc.replace(mark.toString(), "") }
        return vn.tkey.engine.SyllableValidator.isValid(stripped) ||
            vn.tkey.engine.SyllableValidator.isValid(baseForm(word))
    }

    private fun baseForm(word: String): String {
        val nfd = Normalizer.normalize(word.lowercase(), Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in allMarks) sb.append(c)
        return Normalizer.normalize(sb.toString(), Normalizer.Form.NFC).replace('đ', 'd')
    }

    companion object {
        /** Khoang cach sua, dung de loc ung vien. */
        fun withinDistanceOne(a: String, b: String): Boolean {
            if (kotlin.math.abs(a.length - b.length) > 1) return false
            if (a == b) return true
            if (a.length == b.length) {
                var diff = 0
                for (i in a.indices) if (a[i] != b[i]) diff++
                return diff <= 1
            }
            val short = if (a.length < b.length) a else b
            val long = if (a.length < b.length) b else a
            var i = 0
            var j = 0
            var skipped = false
            while (i < short.length && j < long.length) {
                if (short[i] == long[j]) { i++; j++ }
                else if (skipped) return false
                else { skipped = true; j++ }
            }
            return true
        }
    }
}
