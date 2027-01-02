package vn.tkey.engine

/**
 * Tu dien tieng Anh co diem tan suat (assets/words_en.txt) va cac khoa Telex tieng Viet co diem (words_vn.txt),
 * lay tu TKey. Dung lam bang chung cho Tu chuyen. Khong phu thuoc Android.
 * Du lieu: FrequencyWords (Hermit Dave), OpenSubtitles 2018, CC BY-SA 4.0.
 */
object EnglishWords {
    /** Tu tieng Anh hiem hon muc nay (khoang 0,4 lan tren mot trieu tu) khong tinh la bang chung. */
    const val MIN_EN_SCORE = -4

    /** Tieng Viet duoc uu tien: tu cung la khoa Telex tieng Viet thi phai hon han tieng Anh moi chuyen. */
    const val VI_BIAS = 5

    @Volatile private var en: Map<String, Int> = emptyMap()
    @Volatile private var vn: Map<String, Int> = emptyMap()

    val size: Int get() = en.size

    private fun parse(lines: Sequence<String>): Map<String, Int> {
        val out = HashMap<String, Int>()
        for (line in lines) {
            if (line.isBlank() || line.startsWith("#")) continue
            val tab = line.indexOf('\t')
            val w = (if (tab < 0) line else line.substring(0, tab)).trim().lowercase()
            val s = if (tab < 0) 0 else line.substring(tab + 1).trim().toIntOrNull() ?: 0
            if (w.isNotEmpty()) out[w] = s
        }
        return out
    }

    fun load(lines: Sequence<String>) { en = parse(lines) }

    fun loadVn(lines: Sequence<String>) { vn = parse(lines) }

    /** Experimental English evidence without Vietnamese frequency bias. */
    fun containsEnglish(word: String): Boolean =
        en[word.lowercase()]?.let { it >= MIN_EN_SCORE } ?: false

    fun contains(word: String): Boolean {
        val w = word.lowercase()
        val e = en[w] ?: return false
        if (e < MIN_EN_SCORE) return false
        val v = vn[w] ?: return true
        return v + VI_BIAS < e
    }
}
