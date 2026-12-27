package vn.tkey.ime

import android.content.Context

/** Go tat: go [trigger] roi bam dau cach, TGKey thay bang [value]. */
class Shortcuts(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun all(): Map<String, String> =
        prefs.all.mapNotNull { (k, v) -> (v as? String)?.let { k to it } }.toMap()

    fun get(trigger: String): String? = prefs.getString(trigger.lowercase(), null)

    fun put(trigger: String, value: String) {
        val key = trigger.trim().lowercase()
        if (key.isEmpty()) return
        prefs.edit().putString(key, value).apply()
    }

    fun remove(trigger: String) = prefs.edit().remove(trigger).apply()

    fun asText(): String = all().entries.joinToString("\n") { "${it.key}=${it.value}" }

    /** Moi dong mot muc dang trigger=noi dung. Dong sai dinh dang bi bo qua. */
    fun replaceAll(text: String) {
        val edit = prefs.edit().clear()
        for (line in text.lineSequence()) {
            val at = line.indexOf('=')
            if (at <= 0) continue
            val key = line.substring(0, at).trim().lowercase()
            val value = line.substring(at + 1).trim()
            if (key.isNotEmpty() && value.isNotEmpty()) edit.putString(key, value)
        }
        edit.apply()
    }

    companion object {
        private const val FILE = "shortcuts"
    }
}

/** Ghi chu ngan: moi dong la mot ghi chu, bam de chen vao o nhap. */
class Notes(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    var text: String
        get() = prefs.getString(KEY, "") ?: ""
        set(value) = prefs.edit().putString(KEY, value).apply()

    fun all(): List<String> = text.lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toList()

    fun add(note: String) {
        val clean = note.replace('\n', ' ').trim()
        if (clean.isNotEmpty()) text = (listOf(clean) + all()).joinToString("\n")
    }

    fun remove(note: String) {
        text = all().toMutableList().apply { remove(note) }.joinToString("\n")
    }

    companion object {
        private const val FILE = "notes"
        private const val KEY = "items"
    }
}

/** Bo nho tam: cac doan da sao chep gan day, moi nhat dung dau. */
class Clips(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun all(): List<String> =
        (prefs.getString(KEY, "") ?: "").split(SEP).filter { it.isNotBlank() }

    fun add(text: String) {
        val clean = text.trim()
        if (clean.isEmpty() || clean.length > 2000) return
        val items = all().toMutableList()
        items.remove(clean)
        items.add(0, clean)
        save(items.take(LIMIT))
    }

    fun remove(text: String) = save(all().filterNot { it == text })

    fun clear() = save(emptyList())

    private fun save(items: List<String>) =
        prefs.edit().putString(KEY, items.joinToString(SEP)).apply()

    companion object {
        private const val FILE = "clips"
        private const val KEY = "items"
        private const val SEP = "\u0001"
        private const val LIMIT = 20
    }
}
