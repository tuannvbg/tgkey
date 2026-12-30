package vn.tkey.engine

/** Tu dien tieng Anh pho bien (assets/words_en.txt) lam bang chung cho Tu chuyen VI sang EN. Khong phu thuoc Android. */
object EnglishWords {
    @Volatile private var words: Set<String> = emptySet()

    val size: Int get() = words.size

    fun load(lines: Sequence<String>) {
        val next = HashSet<String>()
        for (line in lines) {
            val w = line.trim().lowercase()
            if (w.isNotEmpty() && !w.startsWith("#")) next.add(w)
        }
        words = next
    }

    fun contains(word: String): Boolean = words.contains(word.lowercase())
}
