package vn.tkey.ime

// Chuyen tu TKey (tuannvbg/TKey, GPL-3.0), dua tren Vikey cua Tony Dinh.

import android.content.Context
import java.text.Normalizer

/**
 * Thanh ngu, tuc ngu va cum hay dung cho o goi y cum: sau mot hoac vai tu vua go, thanh goi y
 * hien phan con lai cua mot cum bat dau bang chung ("mua" -> "dam tham lau").
 * Danh sach nam trong assets/Idioms.txt, cum hay gap dung truoc.
 */
object Idioms {
    @Volatile private var list: List<List<String>> = emptyList()
    @Volatile private var loaded = false

    /** Cum rieng cua nguoi dung; dung truoc cum co san. */
    @Volatile private var user: List<List<String>> = emptyList()
    @Volatile private var userLoaded = false
    private const val USER_FILE = "user_idioms"
    private const val USER_KEY = "list"
    const val MIN_WORDS = 2
    const val MAX_WORDS = 12

    /** Lam sach mot cum nguoi dung nhap: tra ve null neu khong du 2 den 12 tu. */
    fun cleanPhrase(text: String): String? {
        val clean = norm(text)
        if (clean.isEmpty() || clean.length > 160) return null
        val count = clean.split(' ').size
        return if (count in MIN_WORDS..MAX_WORDS) clean else null
    }

    /** Dung cho kiem thu. */
    fun setUser(phrases: List<List<String>>) {
        user = phrases
        userLoaded = true
    }

    fun loadUser(context: Context) {
        if (userLoaded) return
        synchronized(this) {
            if (userLoaded) return
            user = userPhrases(context).map { it.split(' ') }
            userLoaded = true
        }
    }

    fun userPhrases(context: Context): List<String> =
        (context.getSharedPreferences(USER_FILE, Context.MODE_PRIVATE).getString(USER_KEY, "") ?: "")
            .lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toList()

    private fun saveUser(context: Context, phrases: List<String>) {
        context.getSharedPreferences(USER_FILE, Context.MODE_PRIVATE).edit()
            .putString(USER_KEY, phrases.joinToString("\n")).apply()
        user = phrases.map { it.split(' ') }
        userLoaded = true
    }

    /** Them mot cum; tra ve false neu khong hop le hoac da co. */
    fun addUser(context: Context, text: String): Boolean {
        val clean = cleanPhrase(text) ?: return false
        val now = userPhrases(context)
        if (clean in now) return false
        saveUser(context, listOf(clean) + now)
        return true
    }

    fun removeUser(context: Context, phrase: String) {
        saveUser(context, userPhrases(context).filter { it != phrase })
    }

    /** Tu dau cum ma bat dau qua nhieu cum thi qua pho bien de goi y ("mot", "an"), tru khi da go hai tu. */
    const val COMMON_START = 5

    /** Gioi han rong hon cho thanh goi y, vi danh sach da xep cum hay dung truoc. */
    const val UI_COMMON = 500

    fun norm(s: String): String =
        Normalizer.normalize(s, Normalizer.Form.NFC).lowercase().trim().replace(Regex("\\s+"), " ")

    /** Dung cho kiem thu: nap danh sach co san. */
    fun set(phrases: List<List<String>>) {
        list = phrases
        loaded = true
    }

    fun load(context: Context) {
        if (loaded) return
        synchronized(this) {
            if (loaded) return
            list = try {
                context.assets.open("Idioms.txt").bufferedReader(Charsets.UTF_8).useLines { lines ->
                    lines.map { norm(it) }
                        .filter { it.isNotEmpty() && !it.startsWith("#") }
                        .map { it.split(' ') }
                        .toList()
                }
            } catch (e: Exception) {
                emptyList()
            }
            loaded = true
        }
    }

    /** Phan con lai cua toi da [limit] cum bat dau bang cac tu vua go (khop dai nhat truoc, toi da 3 tu). */
    fun rest(typed: List<String>, limit: Int, cap: Int = COMMON_START): List<String> = match(typed, limit, cap).second

    /** Nhu [rest], kem so tu da go khop voi cum (0 neu khong co cum nao). */
    fun match(typed: List<String>, limit: Int, cap: Int = COMMON_START): Pair<Int, List<String>> {
        for (k in minOf(3, typed.size) downTo 1) {
            val tail = typed.takeLast(k)
            val hits = (user.asSequence() + list.asSequence()).filter { it.size > k && it.subList(0, k) == tail }.toList()
            if (hits.isEmpty()) continue
            if (k == 1 && hits.size > cap) return 0 to emptyList()
            return k to hits.map { it.drop(k).joinToString(" ") }.distinct().take(limit)
        }
        return 0 to emptyList()
    }
}
