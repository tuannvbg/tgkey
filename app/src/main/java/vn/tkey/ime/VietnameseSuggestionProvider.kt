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

    /** Cum tu va tu ghep hay dung (assets/phrases_vi.txt + phrases_extra.txt), chi dung de goi y, khong tinh vao chinh ta. */
    private val phrases: List<String> by lazy {
        val all = ArrayList<String>()
        for (name in listOf("phrases_vi.txt", "phrases_extra.txt")) {
            try {
                context.assets.open(name).bufferedReader(Charsets.UTF_8).readLines().forEach { all.add(it) }
            } catch (e: Exception) {
                // thieu tep thi bo qua
            }
        }
        all.map { it.trim() }
            .filter { it.isNotEmpty() && !it.startsWith("#") }
            .distinct()
    }

    /** Cum tu chon loc (phrases_vi.txt): xep truoc cum sinh tu dong trong phrases_extra.txt. */
    private val curatedPhrases: Set<String> by lazy {
        try {
            context.assets.open("phrases_vi.txt").bufferedReader(Charsets.UTF_8)
                .readLines()
                .map { it.trim() }
                .filter { it.isNotEmpty() && !it.startsWith("#") }
                .toHashSet()
        } catch (e: Exception) {
            emptySet()
        }
    }

    /** Tu nguoi dung da go tu hai lan tro len (luu dang goc, co dau); lam moi khi hoc hoac xoa. */
    @Volatile private var learnedCache: List<String>? = null

    private fun learnedWords(): List<String> {
        learnedCache?.let { return it }
        val result = prefs.all.entries
            .filter { it.key.startsWith("seen:") && it.value is String }
            .filter { prefs.getInt("word:" + it.key.removePrefix("seen:"), 0) >= 2 }
            .map { it.value as String }
        learnedCache = result
        return result
    }

    /** Tu da hoc, nhieu lan nhat truoc, de xem va xoa trong Cai dat. */
    fun learnedList(): List<Pair<String, Int>> =
        prefs.all.entries
            .filter { it.key.startsWith("word:") && it.value is Int }
            .map { entry ->
                val folded = entry.key.removePrefix("word:")
                (prefs.getString("seen:$folded", null) ?: folded) to (entry.value as Int)
            }
            .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })

    /** Nhap cac tu da hoc tu tep sao luu: chi them tu chua co, khong cong don. Tra ve so tu moi. */
    fun importLearned(items: List<Pair<String, Int>>): Int {
        val edit = prefs.edit()
        var added = 0
        for ((word, count) in items) {
            val folded = normalize(word)
            if (folded.isEmpty() || prefs.contains("word:$folded")) continue
            edit.putInt("word:$folded", count)
            edit.putString("seen:$folded", word.trim().lowercase())
            added++
        }
        edit.apply()
        weightsCache = null
        if (added > 0) learnedCache = null
        return added
    }

    /** Quen mot tu da hoc (va cac cap tu co no). */
    fun forget(word: String) {
        val key = normalize(word)
        val edit = prefs.edit()
        edit.remove("word:$key").remove("seen:$key")
        for (name in prefs.all.keys) {
            if (name.startsWith("pair:")) {
                val pair = name.removePrefix("pair:")
                if (pair.startsWith("$key ") || pair.endsWith(" $key")) edit.remove(name)
            }
        }
        edit.apply()
        weightsCache = null
        learnedCache = null
    }

    fun forgetAll() {
        prefs.edit().clear().apply()
        weightsCache = null
        learnedCache = null
    }

    private val curatedOrder by lazy { curatedPhrases.withIndex().associate { it.value to it.index } }

    private val foldedWords: List<String> by lazy { words.map { normalize(it) } }
    private val foldedPhrases: List<String> by lazy { phrases.map { normalize(it) } }

    /**
     * Tra ve toi da [limit] tu hoac cum bat dau bang [prefix]: tu da hoc nhieu nhat truoc,
     * roi tu khop ca dau, roi tu ngan.
     */
    fun suggest(prefix: String, limit: Int = 3): List<String> {
        val key = normalize(prefix)
        if (key.isEmpty()) return emptyList()
        val exact = prefix.lowercase()
        val weights = weights()
        class Cand(val text: String, val folded: String, val rank: Int)
        val seen = HashSet<String>()
        val found = ArrayList<Cand>()
        for (i in words.indices) {
            if (foldedWords[i].startsWith(key) && PrefixMatch.matches(words[i], prefix) && seen.add(words[i])) found.add(Cand(words[i], foldedWords[i], 0))
        }
        for (i in phrases.indices) {
            if (foldedPhrases[i].startsWith(key) && PrefixMatch.matches(phrases[i], prefix) && seen.add(phrases[i])) {
                found.add(Cand(phrases[i], foldedPhrases[i], if (phrases[i] in curatedPhrases) 0 else 1))
            }
        }
        for (w in learnedWords()) {
            val folded = normalize(w)
            if (folded.startsWith(key) && PrefixMatch.matches(w, prefix) && seen.add(w)) found.add(Cand(w, folded, 0))
        }
        return found
            .sortedWith(
                compareByDescending<Cand> { if (it.text.startsWith("$exact ") && it.text in curatedPhrases) 1 else 0 }
                    .thenBy { if (it.text.startsWith("$exact ")) curatedOrder[it.text] ?: Int.MAX_VALUE else Int.MAX_VALUE }
                    .thenByDescending { if (it.text.startsWith(exact) && it.text.length > exact.length) 1 else 0 }
                    .thenByDescending { weights[it.folded] ?: 0 }
                    .thenByDescending { if (it.text.startsWith(exact)) 1 else 0 }
                    .thenBy { it.rank }
                    .thenBy { it.text.length }
            )
            .take(limit)
            .map { it.text }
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

    /** Words that follow one or two earlier words in the phrase files, built once on a background thread. */
    private val followers = HashMap<String, HashMap<String, Int>>()
    @Volatile private var followersReady = false

    private fun foldKey(text: String): String {
        val nfd = java.text.Normalizer.normalize(text.lowercase(), java.text.Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in '\u0300'..'\u036f') sb.append(c)
        return sb.toString().replace('\u0111', 'd')
    }

    private fun buildFollowers(context: Context) {
        val map = HashMap<String, HashMap<String, Int>>()
        fun add(tokens: List<String>, weight: Int) {
            for (i in 1 until tokens.size) {
                val next = tokens[i]
                if (!next.all { it.isLetterOrDigit() }) continue
                for (n in 1..2) {
                    if (i - n < 0) continue
                    val key = tokens.subList(i - n, i).joinToString(" ") { foldKey(it) }
                    val counts = map.getOrPut(key) { HashMap() }
                    counts[next] = (counts[next] ?: 0) + weight
                }
            }
        }
        for ((name, weight) in listOf("Idioms.txt" to 3, "phrases_vi.txt" to 2, "phrases_extra.txt" to 1)) {
            try {
                context.assets.open(name).bufferedReader(Charsets.UTF_8).useLines { lines ->
                    for (line in lines) {
                        val text = line.trim().lowercase()
                        if (text.isEmpty() || text.startsWith("#")) continue
                        add(text.split(' ').filter { it.isNotEmpty() }, weight)
                    }
                }
            } catch (e: Exception) {
                // a missing file only means fewer pairs
            }
        }
        synchronized(followers) { followers.putAll(map) }
        followersReady = true
    }

    /** Next-word suggestions from the last one or two words of [previous] (pairs first, then single words). */
    fun nextAfter(previous: List<String>, limit: Int = 3): List<String> {
        if (!followersReady || previous.isEmpty()) return emptyList()
        val result = LinkedHashSet<String>()
        for (n in minOf(2, previous.size) downTo 1) {
            val key = previous.takeLast(n).joinToString(" ") { foldKey(it) }
            followers[key]?.entries?.sortedByDescending { it.value }?.forEach { result.add(it.key) }
            if (result.size >= limit) break
        }
        return result.take(limit)
    }

    init {
        Thread {
            try {
                buildFollowers(context)
            } catch (e: Throwable) {
                // next-word pairs stay off
            }
        }.start()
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
        val edit = prefs.edit().putInt(key, count + 1)
        val folded = normalize(word)
        if (count == 0) edit.putString("seen:$folded", word.trim().lowercase())
        edit.apply()
        weightsCache = null
        if (count == 1) learnedCache = null
    }

    fun learnPair(previous: String?, next: String) {
        if (previous.isNullOrBlank() || next.isBlank()) return
        val key = "pair:" + normalize(previous) + " " + normalize(next)
        prefs.edit().putInt(key, prefs.getInt(key, 0) + 1).apply()
    }

    private fun weight(word: String): Int = prefs.getInt("word:" + normalize(word), 0)

    /** Trong so cac tu da hoc, giu san trong bo nho: doc lai toan bo cai dat moi phim rat cham. */
    @Volatile private var weightsCache: Map<String, Int>? = null

    private fun weights(): Map<String, Int> {
        weightsCache?.let { return it }
        val map = HashMap<String, Int>()
        for ((name, value) in prefs.all) {
            if (name.startsWith("word:") && value is Int) map[name.removePrefix("word:")] = value
        }
        weightsCache = map
        return map
    }

    init {
        // Nap san va chuan hoa tu dien o luong nen de lan go dau tien khong bi khung.
        Thread {
            try {
                foldedWords.size
                foldedPhrases.size
                curatedPhrases.size
            } catch (e: Throwable) {
                // bo qua
            }
        }.start()
    }

    private fun normalize(text: String): String {
        val nfd = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in '\u0300'..'\u036f') sb.append(c)
        return Normalizer.normalize(sb.toString(), Normalizer.Form.NFC)
    }
}
