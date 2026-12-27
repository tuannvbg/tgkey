package vn.tkey.ime

import android.content.Context
import android.content.SharedPreferences

/** Tap muc da ghim cua mot danh sach, luu trong SharedPreferences. */
internal class PinSet(private val prefs: SharedPreferences, private val key: String) {

    fun all(): Set<String> =
        (prefs.getString(key, "") ?: "").split(SEP).filter { it.isNotEmpty() }.toSet()

    fun has(item: String): Boolean = item in all()

    /** Dao trang thai ghim; tra ve true neu muc vua duoc ghim. */
    fun toggle(item: String): Boolean {
        val now = all().toMutableSet()
        val pinned = now.add(item)
        if (!pinned) now.remove(item)
        save(now)
        return pinned
    }

    fun drop(item: String) = save(all() - item)

    fun rename(old: String, new: String) {
        val now = all()
        if (old in now) save((now - old) + new)
    }

    fun clear() = save(emptySet())

    private fun save(items: Set<String>) =
        prefs.edit().putString(key, items.joinToString(SEP)).apply()

    companion object {
        const val SEP = "\u0001"
    }
}

/** Go tat: go [trigger] roi bam dau cach, TGKey thay bang noi dung. Moi nhat dung dau. */
class Shortcuts(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
    private val pins = PinSet(prefs, "pinned")

    init {
        if (!prefs.contains(KEY)) migrate(context)
    }

    /** Ban cu luu moi go tat thanh mot khoa rieng trong tep "shortcuts". */
    private fun migrate(context: Context) {
        val old = context.getSharedPreferences("shortcuts", Context.MODE_PRIVATE).all
            .mapNotNull { (k, v) -> (v as? String)?.let { k to it } }
        if (old.isNotEmpty()) write(old.toMap())
    }

    private fun write(items: Map<String, String>) {
        val text = items.entries.joinToString(ENTRY) { it.key + FIELD + it.value }
        prefs.edit().putString(KEY, text).apply()
    }

    fun all(): Map<String, String> {
        val result = LinkedHashMap<String, String>()
        for (entry in (prefs.getString(KEY, "") ?: "").split(ENTRY)) {
            val at = entry.indexOf(FIELD)
            if (at > 0) result[entry.substring(0, at)] = entry.substring(at + 1)
        }
        return result
    }

    fun get(trigger: String): String? = all()[trigger.lowercase()]

    /** Them moi len dau, hoac cap nhat noi dung neu tu viet tat da co. */
    fun put(trigger: String, value: String) {
        val key = trigger.trim().lowercase()
        if (key.isEmpty() || value.isEmpty()) return
        val items = all().toMutableMap()
        if (key in items) {
            items[key] = value
            write(items)
        } else {
            write(linkedMapOf(key to value) + items)
        }
    }

    fun remove(trigger: String) {
        write(all() - trigger)
        pins.drop(trigger)
    }

    fun isPinned(trigger: String): Boolean = pins.has(trigger)

    fun togglePin(trigger: String): Boolean = pins.toggle(trigger)

    /** Them cac go tat chua co (de o cuoi), ghim theo [pinned]; tra ve so muc moi. */
    fun merge(items: Map<String, String>, pinned: Collection<String>): Int {
        val now = all().toMutableMap()
        var added = 0
        for ((trigger, value) in items) {
            val key = trigger.trim().lowercase()
            if (key.isNotEmpty() && value.isNotEmpty() && key !in now) {
                now[key] = value
                added++
            }
        }
        if (added > 0) write(now)
        for (item in pinned) {
            val key = item.trim().lowercase()
            if (key in now && !pins.has(key)) pins.toggle(key)
        }
        return added
    }

    /** Xoa cac muc chua ghim; tra ve so muc da xoa. */
    fun clearUnpinned(): Int {
        val items = all()
        val keep = items.filterKeys { pins.has(it) }
        write(keep)
        return items.size - keep.size
    }

    fun asText(): String = all().entries.joinToString("\n") { "${it.key}=${it.value}" }

    /** Moi dong mot muc dang trigger=noi dung. Dong sai dinh dang bi bo qua. */
    fun replaceAll(text: String) {
        val items = LinkedHashMap<String, String>()
        for (line in text.lineSequence()) {
            val at = line.indexOf('=')
            if (at <= 0) continue
            val key = line.substring(0, at).trim().lowercase()
            val value = line.substring(at + 1).trim()
            if (key.isNotEmpty() && value.isNotEmpty()) items[key] = value
        }
        write(items)
        pins.all().filter { it !in items }.forEach { pins.drop(it) }
    }

    companion object {
        private const val FILE = "shortcuts_v2"
        private const val KEY = "list"
        private const val ENTRY = "\u0001"
        private const val FIELD = "\u0002"
    }
}

/** Ghi chu ngan, moi nhat dung dau, co the ghim. */
class Notes(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
    private val pins = PinSet(prefs, "pinned")

    /** Moi dong mot ghi chu (Cai dat sua ca danh sach bang van ban). */
    var text: String
        get() = prefs.getString(KEY, "") ?: ""
        set(value) = prefs.edit().putString(KEY, value).apply()

    fun all(): List<String> = text.lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toList()

    fun add(note: String) {
        val clean = note.replace('\n', ' ').trim()
        if (clean.isEmpty()) return
        text = (listOf(clean) + all().filterNot { it == clean }).joinToString("\n")
    }

    fun replace(old: String, new: String) {
        val clean = new.replace('\n', ' ').trim()
        if (clean.isEmpty()) return
        text = all().map { if (it == old) clean else it }.distinct().joinToString("\n")
        pins.rename(old, clean)
    }

    fun remove(note: String) {
        text = all().toMutableList().apply { remove(note) }.joinToString("\n")
        pins.drop(note)
    }

    fun isPinned(note: String): Boolean = pins.has(note)

    fun togglePin(note: String): Boolean = pins.toggle(note)

    /** Them cac ghi chu chua co (de o cuoi), ghim theo [pinned]; tra ve so ghi chu moi. */
    fun merge(items: List<String>, pinned: Collection<String>): Int {
        val now = all().toMutableList()
        var added = 0
        for (item in items) {
            val clean = item.replace('\n', ' ').trim().take(2000)
            if (clean.isNotEmpty() && clean !in now) {
                now.add(clean)
                added++
            }
        }
        if (added > 0) text = now.joinToString("\n")
        for (item in pinned) {
            if (item in now && !pins.has(item)) pins.toggle(item)
        }
        return added
    }

    fun clearUnpinned(): Int {
        val items = all()
        val keep = items.filter { pins.has(it) }
        text = keep.joinToString("\n")
        return items.size - keep.size
    }

    companion object {
        private const val FILE = "notes"
        private const val KEY = "items"
    }
}

/** Bo nho tam: cac doan da sao chep gan day, moi nhat dung dau, co the ghim. */
class Clips(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
    private val pins = PinSet(prefs, "pinned")

    fun all(): List<String> =
        (prefs.getString(KEY, "") ?: "").split(SEP).filter { it.isNotBlank() }

    fun add(text: String) {
        val clean = text.trim()
        if (clean.isEmpty() || clean.length > 2000) return
        val items = all().toMutableList()
        items.remove(clean)
        items.add(0, clean)
        var recent = 0
        val kept = items.filter { item ->
            if (pins.has(item)) true else if (recent < LIMIT) { recent++; true } else false
        }
        save(kept)
    }

    fun remove(text: String) {
        save(all().filterNot { it == text })
        pins.drop(text)
    }

    fun isPinned(text: String): Boolean = pins.has(text)

    fun togglePin(text: String): Boolean = pins.toggle(text)

    fun clearUnpinned(): Int {
        val items = all()
        val keep = items.filter { pins.has(it) }
        save(keep)
        return items.size - keep.size
    }

    private fun save(items: List<String>) =
        prefs.edit().putString(KEY, items.joinToString(SEP)).apply()

    companion object {
        private const val FILE = "clips"
        private const val KEY = "items"
        private const val SEP = "\u0001"
        private const val LIMIT = 30
    }
}
