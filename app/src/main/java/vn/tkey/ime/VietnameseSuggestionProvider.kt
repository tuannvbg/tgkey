package vn.tkey.ime

import android.content.Context
import java.text.Normalizer

/**
 * Tu dien don gian cho goi y tu.
 *
 * Danh sach tu nam trong assets/words_vi.txt, moi dong mot tu, sap xep theo
 * thu tu alphabet. Tan suat hoc duoc luu trong SharedPreferences nen khong mat
 * khi tat may.
 *
 * Thiet ke nay du de thay bang tu dien lon hon: chi can doi ham load().
 */
class VietnameseSuggestionProvider(context: Context) {

    private val prefs = context.getSharedPreferences("tkey_learned", Context.MODE_PRIVATE)

    private val words: List<String> by lazy {
        context.assets.open("words_vi.txt").bufferedReader(Charsets.UTF_8)
            .readLines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()
            .sorted()
    }

    /** Tra ve toi da [limit] tu bat dau bang [prefix], uu tien tu da hoc. */
    fun suggest(prefix: String, limit: Int = 3): List<String> {
        val key = normalize(prefix)
        if (key.isEmpty()) return emptyList()
        val matches = ArrayList<String>(16)
        for (word in words) {
            val plain = normalize(word)
            if (plain.startsWith(key)) {
                matches.add(word)
                if (matches.size >= 200) break
            }
        }
        return matches
            .sortedWith(compareByDescending<String> { weight(it) }.thenBy { it.length })
            .take(limit)
    }

    /** Goi y theo tu vua go xong, dung khi nguoi dung bam dau cach. */
    fun nextWord(previous: String, limit: Int = 3): List<String> {
        val counts = prefs.all.entries
            .filter { it.key.startsWith("pair:") && it.value is Int }
            .filter { it.key.removePrefix("pair:").startsWith(normalize(previous) + " ") }
            .sortedByDescending { it.value as Int }
            .map { it.key.removePrefix("pair:").substringAfter(' ') }
            .distinct()
            .take(limit)
        return counts
    }

    /** Tu da co trong tu dien chua, xet ca dang co dau va khong dau. */
    fun contains(word: String): Boolean {
        val key = normalize(word)
        return words.any { normalize(it) == key }
    }

    /** Cac tu cung phan goc khi bo dau: "nguoi" -> ["người"]. */
    fun sameBase(word: String): List<String> {
        val key = normalize(word)
        return words.filter { normalize(it) == key }.take(8)
    }

    /** Cac tu chi khac mot ky tu so voi [word]. */
    fun nearMisses(word: String, maxDistance: Int = 1): List<String> {
        if (maxDistance < 1) return emptyList()
        val key = normalize(word)
        return words.asSequence()
            .filter { kotlin.math.abs(it.length - word.length) <= 1 }
            .filter { normalize(it) != key }
            .filter { vn.tkey.ime.VietnameseSpellCorrector.withinDistanceOne(normalize(it), key) }
            .take(8)
            .toList()
    }

    fun learn(word: String) {
        if (word.isBlank()) return
        val key = "word:" + normalize(word)
        val count = prefs.getInt(key, 0)
        prefs.edit().putInt(key, count + 1).apply()
    }

    fun learnPair(previous: String?, next: String) {
        if (previous.isNullOrBlank() || next.isBlank()) return
        val key = "pair:" + normalize(previous) + " " + normalize(next)
        prefs.edit().putInt(key, prefs.getInt(key, 0) + 1).apply()
    }

    private fun weight(word: String): Int = prefs.getInt("word:" + normalize(word), 0)

    private fun normalize(text: String): String {
        val nfd = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in '\u0300'..'\u036f') sb.append(c)
        return Normalizer.normalize(sb.toString(), Normalizer.Form.NFC)
    }
}
