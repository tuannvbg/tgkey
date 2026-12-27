package vn.tkey.ime

import android.content.Context

/** Emoji rieng cho tu hoac cum (toi da 3 tu) do nguoi dung chon; duoc dung truoc bang emoji co san. */
object UserEmoji {
    private const val FILE = "user_emoji"
    private const val KEY = "map"

    @Volatile private var map: Map<String, String> = emptyMap()
    @Volatile private var loaded = false

    fun key(text: String): String? {
        val clean = Idioms.norm(text)
        if (clean.isEmpty() || clean.length > 40) return null
        return if (clean.split(' ').size <= 3) clean else null
    }

    fun init(context: Context) {
        if (loaded) return
        synchronized(this) {
            if (loaded) return
            map = read(context)
            loaded = true
        }
    }

    private fun read(context: Context): Map<String, String> {
        val text = context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY, "") ?: ""
        val result = LinkedHashMap<String, String>()
        for (line in text.lineSequence()) {
            val i = line.indexOf('\t')
            if (i > 0 && i < line.length - 1) result[line.substring(0, i)] = line.substring(i + 1)
        }
        return result
    }

    private fun save(context: Context, items: Map<String, String>) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putString(KEY, items.entries.joinToString("\n") { it.key + "\t" + it.value }).apply()
        map = items
        loaded = true
    }

    fun get(phrase: String): String? = map[phrase]

    fun all(context: Context): Map<String, String> {
        init(context)
        return map
    }

    fun put(context: Context, word: String, emoji: String): Boolean {
        val k = key(word) ?: return false
        init(context)
        val next = LinkedHashMap<String, String>()
        next[k] = emoji
        for ((a, b) in map) if (a != k) next[a] = b
        save(context, next)
        return true
    }

    /** Them cac muc chua co (khong de len emoji da chon); tra ve so muc moi. */
    fun merge(context: Context, incoming: Map<String, String>): Int {
        init(context)
        val next = LinkedHashMap(map)
        var added = 0
        for ((word, emoji) in incoming) {
            val k = key(word) ?: continue
            if (k !in next) {
                next[k] = emoji
                added++
            }
        }
        if (added > 0) save(context, next)
        return added
    }

    fun remove(context: Context, word: String) {
        init(context)
        save(context, map.filterKeys { it != word })
    }
}
