package vn.tkey.ime

import android.content.Context
import android.graphics.Paint
import android.os.Build
import java.text.Normalizer

/** Mot emoji kem ten va tu khoa tieng Anh, tieng Viet. */
class EmojiItem(
    val char: String,
    val group: Int,
    val nameEn: String,
    val nameVi: String,
    keywordsEn: List<String>,
    keywordsVi: List<String>
) {
    internal val nameWords: List<List<String>> =
        listOf(nameVi, nameEn).filter { it.isNotBlank() }.map { EmojiCore.fold(it).split(' ') }

    internal val names: List<String> = nameWords.map { it.joinToString(" ") }

    internal val keywords: List<String> =
        (keywordsVi + keywordsEn).filter { it.isNotBlank() }.map { EmojiCore.fold(it) }

    internal val keywordWords: List<List<String>> = keywords.map { it.split(' ') }
}

/** Phan khong phu thuoc Android: doc du lieu va tim kiem. Kiem thu duoc bang JVM thuan. */
object EmojiCore {

    /** Thu tu nhom giong emoji-test.txt cua Unicode (bo nhom Component). */
    val GROUP_NAMES_VI = listOf(
        "Mặt cười & cảm xúc", "Con người", "Động vật & thiên nhiên", "Đồ ăn & thức uống",
        "Du lịch & địa điểm", "Hoạt động", "Đồ vật", "Ký hiệu", "Cờ"
    )

    val GROUP_ICONS = listOf(
        "\uD83D\uDE00", "\uD83D\uDC4B", "\uD83D\uDC3B", "\uD83C\uDF54",
        "\u2708\uFE0F", "\u26BD", "\uD83D\uDCA1", "\u2764\uFE0F", "\uD83C\uDFC1"
    )

    /** Bo dau, doi d, chu thuong: "Cười" va "cuoi" giong nhau khi tim. */
    fun fold(s: String): String {
        val nfd = Normalizer.normalize(s, Normalizer.Form.NFD)
        val sb = StringBuilder(nfd.length)
        for (c in nfd) {
            when {
                Character.getType(c) == Character.NON_SPACING_MARK.toInt() -> {}
                c == '\u0111' || c == '\u0110' -> sb.append('d')
                else -> sb.append(c.lowercaseChar())
            }
        }
        return sb.toString().trim()
    }

    /** emoji TAB nhom TAB phienban TAB ten_en TAB ten_vi TAB tukhoa_en TAB tukhoa_vi (tu khoa cach nhau bang |). */
    fun parse(lines: List<String>): List<EmojiItem> {
        val out = ArrayList<EmojiItem>(lines.size)
        for (line in lines) {
            if (line.isBlank() || line.startsWith("#")) continue
            val c = line.split('\t')
            if (c.size < 5) continue
            val group = c[1].trim().toIntOrNull() ?: continue
            out.add(
                EmojiItem(
                    char = c[0],
                    group = group,
                    nameEn = c[3],
                    nameVi = c[4],
                    keywordsEn = c.getOrElse(5) { "" }.split('|'),
                    keywordsVi = c.getOrElse(6) { "" }.split('|')
                )
            )
        }
        return out
    }

    /** phrase TAB emoji emoji ... : cac tu hay go o chat, tim la ra ngay. */
    fun parseExtra(lines: List<String>): Map<String, List<String>> {
        val out = LinkedHashMap<String, List<String>>()
        for (line in lines) {
            if (line.isBlank() || line.startsWith("#")) continue
            val c = line.split('\t')
            if (c.size < 2) continue
            val list = c[1].trim().split(' ').filter { it.isNotEmpty() }
            if (list.isNotEmpty()) out[fold(c[0])] = list
        }
        return out
    }

    /**
     * Emoji khop dung ten (vi hoac en) hoac cum go tat cua mot tu, de goi y o thu ba.
     * Tra ve null neu khong co ket qua dung ten; khong dung tu khoa de tranh goi y nham.
     */
    fun exact(items: List<EmojiItem>, extra: Map<String, List<String>>, word: String): String? {
        val q = fold(word).replace(Regex("\\s+"), " ")
        if (q.length < 2) return null
        for (ch in extra[q].orEmpty()) {
            val found = items.firstOrNull { it.char == ch }
            if (found != null) return found.char
        }
        return items.firstOrNull { q in it.names }?.char
    }

    private fun score(item: EmojiItem, tokens: List<String>): Int {
        var total = 0
        for (t in tokens) {
            var best = 0
            for (i in item.names.indices) {
                val name = item.names[i]
                val words = item.nameWords[i]
                best = when {
                    name == t -> maxOf(best, 8)
                    t in words -> maxOf(best, 6)
                    words.any { it.startsWith(t) } -> maxOf(best, 4)
                    name.contains(t) -> maxOf(best, 1)
                    else -> best
                }
            }
            for (i in item.keywords.indices) {
                val kw = item.keywords[i]
                val words = item.keywordWords[i]
                best = when {
                    kw == t -> maxOf(best, 5)
                    t in words -> maxOf(best, 3)
                    words.any { it.startsWith(t) } -> maxOf(best, 2)
                    else -> best
                }
            }
            if (best == 0) return 0
            total += best
        }
        return total
    }

    /**
     * Tim emoji theo ten, tu khoa tieng Anh va tieng Viet (co dau hay khong dau).
     * Moi tu trong cau tim deu phai khop. Cum tu hay go (haha, yêu, cảm ơn...) len dau.
     */
    fun search(
        items: List<EmojiItem>,
        extra: Map<String, List<String>>,
        query: String,
        limit: Int = 60
    ): List<EmojiItem> {
        val q = fold(query).replace(Regex("\\s+"), " ")
        if (q.isEmpty()) return emptyList()
        val tokens = q.split(' ').filter { it.isNotEmpty() }

        val result = ArrayList<EmojiItem>()
        val seen = HashSet<String>()

        for (ch in extra[q].orEmpty()) {
            val found = items.firstOrNull { it.char == ch } ?: continue
            if (seen.add(found.char)) result.add(found)
        }

        class Hit(val score: Int, val index: Int, val item: EmojiItem)

        val hits = ArrayList<Hit>()
        for ((index, item) in items.withIndex()) {
            val s = score(item, tokens)
            if (s > 0) hits.add(Hit(s, index, item))
        }
        hits.sortWith(compareByDescending<Hit> { it.score }.thenBy { it.index })
        for (h in hits) {
            if (result.size >= limit) break
            if (seen.add(h.item.char)) result.add(h.item)
        }
        return result
    }
}

/** Du lieu emoji nap tu assets, chi giu emoji ma phong chu cua may ve duoc. */
object EmojiStore {
    @Volatile var items: List<EmojiItem> = emptyList()
        private set

    @Volatile var extra: Map<String, List<String>> = emptyMap()
        private set

    @Volatile var ready = false
        private set

    private fun readLines(context: Context, name: String): List<String> = try {
        context.assets.open(name).bufferedReader(Charsets.UTF_8).use { it.readLines() }
    } catch (e: Exception) {
        emptyList()
    }

    fun load(context: Context) {
        if (ready) return
        synchronized(this) {
            if (ready) return
            val all = EmojiCore.parse(readLines(context, "emoji.tsv"))
            val paint = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) Paint() else null
            items = if (paint == null) all else all.filter { paint.hasGlyph(it.char) }
            extra = EmojiCore.parseExtra(readLines(context, "emoji_extra.tsv"))
            ready = true
        }
    }
}

/** Emoji dung gan day, luu trong SharedPreferences. */
class EmojiRecents(context: Context) {
    private val prefs = context.getSharedPreferences("tgkey_emoji", Context.MODE_PRIVATE)

    fun list(): List<String> =
        (prefs.getString("recent", "") ?: "").split('\n').filter { it.isNotEmpty() }

    fun add(emoji: String) {
        val l = ArrayList(list())
        l.remove(emoji)
        l.add(0, emoji)
        prefs.edit().putString("recent", l.take(32).joinToString("\n")).apply()
    }
}
