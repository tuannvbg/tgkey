package vn.tkey.engine

import java.text.Normalizer

/**
 * Kiem tra mot chuoi co phai am tiet tieng Viet hop le khong.
 *
 * Am tiet tieng Viet gom ba phan: thanh dieu, am dau va van. Van bat buoc phai co,
 * am dau co the vang mat. Tieng Viet dung 155 van trong chuong trinh lop 1.
 */
object SyllableValidator {

    private val TONE_MARKS = setOf('\u0300', '\u0301', '\u0309', '\u0303', '\u0323')

    /** Am dau, sap theo do dai giam dan de khop cum dai truoc. */
    private val INITIALS = listOf(
        "ngh", "ch", "gh", "gi", "kh", "ng", "nh", "ph", "qu", "th", "tr",
        "b", "c", "d", "\u0111", "g", "h", "k", "l", "m", "n", "p", "r", "s", "t", "v", "x"
    )

    /** 155 van tieng Viet, viet o dang khong dau thanh. */
    private val RHYMES = setOf(
        "a", "ac", "ach", "ai", "am", "an", "ang", "anh", "ao", "ap", "at", "au", "ay",
        "\u0103c", "\u0103m", "\u0103n", "\u0103ng", "\u0103p", "\u0103t",
        "\u00e2m", "\u00e2n", "\u00e2ng", "\u00e2p", "\u00e2t", "\u00e2u", "\u00e2y",
        "e", "ec", "em", "en", "eng", "eo", "ep", "et",
        "\u00ea", "\u00each", "\u00eam", "\u00ean", "\u00eanh", "\u00eap", "\u00eat", "\u00eau",
        "i", "ia", "ich", "im", "in", "inh", "ip", "it", "iu",
        "i\u00eac", "i\u00eam", "i\u00ean", "i\u00eang", "i\u00eap", "i\u00eat", "i\u00eau",
        "o", "oa", "oac", "oach", "oai", "oam", "oan", "oang", "oanh", "oao", "oap", "oat", "oay",
        "o\u0103c", "o\u0103m", "o\u0103n", "o\u0103ng", "o\u0103t",
        "oc", "oe", "oen", "oeo", "oet", "oi", "om", "on", "ong", "ooc", "oong", "oop", "op", "ot",
        "\u00f4", "\u00f4c", "\u00f4i", "\u00f4m", "\u00f4n", "\u00f4ng", "\u00f4p", "\u00f4t",
        "\u01a1", "\u01a1i", "\u01a1m", "\u01a1n", "\u01a1p", "\u01a1t",
        "u", "ua", "u\u00e2n", "u\u00e2t", "u\u00e2y", "uc", "u\u00ea", "ui", "um", "un", "ung",
        "u\u00f4c", "u\u00f4i", "u\u00f4m", "u\u00f4n", "u\u00f4ng", "u\u00f4t", "u\u01a1",
        "up", "ut", "uy", "uya", "uych", "uy\u00ean", "uy\u00eat", "uynh", "uyt", "uyu",
        "\u01b0", "\u01b0a", "\u01b0c", "\u01b0i", "\u01b0m", "\u01b0n", "\u01b0ng", "\u01b0t", "\u01b0u",
        "\u01b0\u01a1c", "\u01b0\u01a1i", "\u01b0\u01a1m", "\u01b0\u01a1n", "\u01b0\u01a1ng", "\u01b0\u01a1p", "\u01b0\u01a1t", "\u01b0\u01a1u",
        "y", "y\u00ean", "y\u00eat", "y\u00eau", "y\u00eam",
        "\u00e2c", "u\u00each", "u\u00eanh"
    )

    /** Van ket thuc bang cac am nay chi nhan thanh sac hoac nang. */
    private val CHECKED_CODAS = listOf("ch", "p", "t", "c")

    fun isValid(word: CharSequence): Boolean {
        val plain = stripTone(word)
        if (plain.isEmpty()) return false
        val (initial, rhyme0) = split(plain)
        if (rhyme0.isEmpty() && initial != "gi") return false
        if (rhymeCandidates(initial, rhyme0).none { it in RHYMES }) return false
        return initialCompatible(initial, rhyme0)
    }

    /**
     * Dung trong luc dang go: chap nhan van con dang do dang, mien la no la
     * phan dau cua mot van hop le. Nho vay "vi" roi "vie" roi "viee" deu qua,
     * chi khi nao chu that su sai moi chan.
     */
    fun isAcceptable(word: CharSequence): Boolean {
        if (isValid(word)) return true
        val plain = stripTone(word)
        if (plain.isEmpty()) return true
        val (initial, rhyme0) = split(plain)
        if (rhyme0.isEmpty()) return true
        if (!initialCompatible(initial, rhyme0)) return false
        return rhymeCandidates(initial, rhyme0).any { c ->
            RHYMES.any { it.length > c.length && it.startsWith(c) }
        }
    }

    /**
     * "gi" co the la phu am gi (gia, giu) hoac g + i (gi, gin, ginh).
     * "qu" + y la u + y (quy, quynh, quyet).
     */
    private fun rhymeCandidates(initial: String, rhyme0: String): List<String> = when {
        initial == "gi" -> listOf(rhyme0, "i$rhyme0")
        initial == "qu" && rhyme0.startsWith("y") -> listOf(rhyme0, "u$rhyme0")
        else -> listOf(rhyme0)
    }

    /** Kiem tra them rang buoc thanh dieu voi van ket thuc bang p, t, c, ch. */
    fun isValidWithTone(word: CharSequence, tone: Tone?): Boolean {
        if (!isValid(word)) return false
        if (tone == null) return true
        val plain = stripTone(word)
        val rhyme = split(plain).second
        val checked = CHECKED_CODAS.any { rhyme.endsWith(it) }
        if (!checked) return true
        return tone == Tone.SAC || tone == Tone.NANG
    }

    private fun initialCompatible(initial: String, rhyme: String): Boolean {
        if (rhyme.isEmpty()) return true
        val first = rhyme[0]
        val front = first == 'i' || first == 'e' || first == '\u00ea'
        return when (initial) {
            "k" -> front || first == 'y'
            "c" -> !front && first != 'y'
            "g" -> !front && first != 'y'
            "gh" -> front
            "ng" -> !front && first != 'y'
            "ngh" -> front
            "qu" -> first in "ae\u00eaioy\u01a1\u00e2\u0103"
            else -> true
        }
    }

    private fun split(plain: String): Pair<String, String> {
        for (initial in INITIALS) {
            if (plain.startsWith(initial)) return initial to plain.substring(initial.length)
        }
        return "" to plain
    }

    /** Bo dau thanh, giu dau chu (mu, trang, moc) va chu đ. */
    private fun stripTone(word: CharSequence): String {
        val nfd = Normalizer.normalize(word, Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in TONE_MARKS) sb.append(c)
        return Normalizer.normalize(sb, Normalizer.Form.NFC).lowercase()
    }
}
