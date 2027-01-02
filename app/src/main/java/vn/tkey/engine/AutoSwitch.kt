package vn.tkey.engine

// Y tuong tu chuyen Anh/Viet theo TKey (tuannvbg/TKey, GPL-3.0), dua tren Vikey cua Tony Dinh (GPL-3.0).
// Viet lai bang Kotlin thuan cho TGKey: khong C++/JNI, khong mo hinh .bin.

/**
 * Quyet dinh khi nao tu chuyen giua tieng Viet (VI) va tieng Anh (EN).
 *
 * Nguyen tac: [enabled] tat thi khong ham nao tra ve ket qua chuyen, nen ngon ngu chi doi khi
 * nguoi dung cham VI/EN, theo quy tac ung dung hoac o web. Lop nay khong phu thuoc Android.
 */
class AutoSwitch(private val pauseMs: Long = 5000L) {

    /** Cong tac "Tu chuyen Anh/Viet" trong Cai dat. */
    var enabled = false
    /** 0: legacy; 1: prefer English; 2: prefer Vietnamese. Space gating is in the IME. */
    var vietnameseOnSpaceMode = 0


    /** Sau khi nguoi dung cham VI/EN, tam dung tu chuyen [pauseMs] mili giay. */
    var pauseAfterManual = true

    private var pausedUntil = 0L

    /** Goi khi nguoi dung doi ngon ngu bang tay (hoac hoan tac mot lan tu chuyen). */
    fun manual(now: Long) {
        if (pauseAfterManual) pausedUntil = now + pauseMs
    }

    private fun active(now: Long): Boolean = enabled && now >= pausedUntil

    /**
     * VI sang EN: mot tu vua go xong ma bo may da giu nguyen vi la tieng Anh ([heldEnglish]).
     * Tu co bam dau doi (ww, ss...) hoac chua ky tu ngoai ASCII khong tinh la bang chung.
     */
    fun toEnglish(now: Long, heldEnglish: Boolean, undoUsed: Boolean, raw: String): Boolean {
        if (!active(now) || !heldEnglish || undoUsed) return false
        val letters = raw.filter { it.isLetter() }
        return letters.length >= MIN_ENGLISH_LETTERS && letters.all { it.code < 128 }
    }

    /**
     * EN sang VI: [raw] la tu vua go xong o che do EN. Tra ve chu tieng Viet neu cac phim do
     * go ra mot am tiet hop le co dau va khong phai tu tieng Anh thong dung; nguoc lai tra ve null.
     */
    fun vietnameseFor(now: Long, raw: String, method: Method): String? {
        val mode = vietnameseOnSpaceMode.takeIf { it in 0..2 } ?: 0
        val minimum = if (mode != 0) 2 else MIN_VIETNAMESE_KEYS
        if (!active(now) || raw.length < minimum) return null
        if (raw.any { it.code >= 128 || !it.isLetterOrDigit() }) return null
        if (mode == 1) {
            if (EnglishWords.size == 0) return null
            if (raw.equals("sex", ignoreCase = true) || EnglishWords.containsEnglish(raw)) return null
        }
        if (mode != 2 && (EnglishDetector.isCommonEnglish(raw) || EnglishWords.contains(raw))) return null
        val engine = VietnameseEngine(method, englishDetection = mode != 2)
        for (c in raw) engine.feed(c)
        val text = engine.text
        if (engine.englishHeld || text.isEmpty() || text.equals(raw, ignoreCase = true)) return null
        if (!SyllableValidator.isValid(text)) return null
        return text
    }
    /**
     * Goi y tren thanh goi y khi dang o EN (theo TKey: goi y luon hien, khong xet thoi gian tam dung).
     * Chi tra ve khi cong tac Tu chuyen dang bat; tat thi luon null.
     */
    fun suggestionFor(raw: String, method: Method): String? {
        val legacy = vietnameseOnSpaceMode == 0
        val minimum = if (legacy) 2 else MIN_SUGGEST_KEYS
        if (!enabled || raw.length < minimum) return null
        if (raw.any { it.code >= 128 || !it.isLetterOrDigit() }) return null
        if (!legacy && (EnglishDetector.isCommonEnglish(raw) || EnglishWords.contains(raw))) return null
        val engine = VietnameseEngine(method, englishDetection = !legacy)
        for (c in raw) engine.feed(c)
        val text = engine.text
        if (engine.englishHeld || text.isEmpty() || text.equals(raw, ignoreCase = true)) return null
        if (!SyllableValidator.isValid(text)) return null
        return text
    }
    /**
     * VI sang EN theo tu dien: tu vua go xong ([raw] la cac phim, [shown] la chu dang hien) co trong
     * tu dien tieng Anh ma khong doc ra am tiet tieng Viet hop le. Tieng Viet van duoc uu tien:
     * "tin", "ban" hay "how" (ra "ho") khong bi chuyen. Dung cho tu khong bi Telex doi chu nhu tablet.
     */
    fun toEnglishWord(now: Long, raw: String, shown: String, undoUsed: Boolean): Boolean {
        if (!active(now) || undoUsed) return false
        if (raw.length < MIN_ENGLISH_LETTERS || raw.any { it.code >= 128 || !it.isLetter() }) return false
        if (!EnglishWords.contains(raw)) return false
        if (SyllableValidator.isValid(raw) || SyllableValidator.isValid(shown)) return false
        return true
    }



    companion object {
        /** Tu tieng Anh can it nhat chung nay chu cai moi tinh la bang chung. */
        const val MIN_ENGLISH_LETTERS = 3

        /** Tu go o che do EN can it nhat chung nay phim moi duoc xet chuyen ve VI. */
        const val MIN_VIETNAMESE_KEYS = 4
        const val MIN_SUGGEST_KEYS = 3
    }
}
