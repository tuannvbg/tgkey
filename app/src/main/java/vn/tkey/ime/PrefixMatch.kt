package vn.tkey.ime

import java.text.Normalizer

/**
 * Prefix matching that respects the marks the user already typed.
 *
 * A typed letter without a mark matches any variant ("chan" matches chân, chăng).
 * A typed shape mark (â, ă, ê, ô, ơ, ư) or tone mark must match the candidate,
 * so "chân" no longer suggests "chăng".
 */
object PrefixMatch {

    private const val CIRCUMFLEX = '\u0302'
    private const val BREVE = '\u0306'
    private const val HORN = '\u031B'
    private val shapes = setOf(CIRCUMFLEX, BREVE, HORN)
    private val tones = setOf('\u0300', '\u0301', '\u0309', '\u0303', '\u0323')

    private class Letter(val base: Char, val shape: Char?, val tone: Char?)

    private fun split(c: Char): Letter {
        val nfd = Normalizer.normalize(c.toString(), Normalizer.Form.NFD)
        var shape: Char? = null
        var tone: Char? = null
        for (i in 1 until nfd.length) {
            val m = nfd[i]
            if (m in shapes) shape = m else if (m in tones) tone = m
        }
        return Letter(nfd[0], shape, tone)
    }

    /** True when [candidate] starts with [typed], honouring typed marks. */
    fun matches(candidate: String, typed: String): Boolean {
        val cand = Normalizer.normalize(candidate.lowercase(), Normalizer.Form.NFC)
        val want = Normalizer.normalize(typed.lowercase(), Normalizer.Form.NFC)
        if (cand.length < want.length) return false
        for (i in want.indices) {
            val t = want[i]
            val c = cand[i]
            if (t == c) continue
            if (t == '\u0111' || c == '\u0111') return false
            val a = split(t)
            val b = split(c)
            if (a.base != b.base) return false
            if (a.shape != null && a.shape != b.shape) return false
            if (a.tone != null && a.tone != b.tone) return false
        }
        return true
    }
}
