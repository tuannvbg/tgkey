package vn.tkey.ime

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Sao luu va khoi phuc ghi chu, go tat, ung dung tat bang tep JSON (dinh dang theo TKey). */
object Backup {

    class Counts(val notes: Int, val shortcuts: Int, val apps: Int)

    fun export(context: Context): String {
        val notes = Notes(context)
        val shortcuts = Shortcuts(context)
        val apps = ExcludedApps(context)

        val result = JSONObject().put("app", "tgkey").put("version", 2)
        val noteList = notes.all()
        result.put("notes", JSONArray(noteList))
        val pinnedNotes = noteList.filter { notes.isPinned(it) }
        if (pinnedNotes.isNotEmpty()) result.put("pinned", JSONArray(pinnedNotes))

        val items = shortcuts.all()
        val list = JSONArray()
        for ((key, value) in items) list.put(JSONObject().put("k", key).put("v", value))
        result.put("shortcuts", list)
        val pinnedShortcuts = items.keys.filter { shortcuts.isPinned(it) }
        if (pinnedShortcuts.isNotEmpty()) result.put("shortcutsPinned", JSONArray(pinnedShortcuts))

        val off = apps.all()
        if (off.isNotEmpty()) result.put("excludedApps", JSONArray(off.sorted()))
        return result.toString(2)
    }

    /** Gop du lieu trong [text] vao may, bo muc trung; tra ve null neu tep sai dinh dang. */
    fun import(context: Context, text: String): Counts? {
        val source = text.trim().removePrefix("\uFEFF")
        return try {
            val obj = if (source.startsWith("[")) null else JSONObject(source)
            val noteArray = if (obj == null) JSONArray(source) else obj.optJSONArray("notes")
            val shortcutArray = obj?.optJSONArray("shortcuts")
            val appArray = obj?.optJSONArray("excludedApps")
            if (noteArray == null && shortcutArray == null && appArray == null) return null

            val notes = Notes(context)
            val addedNotes = if (noteArray != null) {
                notes.merge(strings(noteArray), strings(obj?.optJSONArray("pinned")))
            } else 0

            val shortcuts = Shortcuts(context)
            val addedShortcuts = if (shortcutArray != null) {
                val map = LinkedHashMap<String, String>()
                for (i in 0 until shortcutArray.length()) {
                    val item = shortcutArray.optJSONObject(i) ?: continue
                    val key = item.optString("k", "").trim()
                    val value = item.optString("v", "").trim()
                    if (key.isNotEmpty() && value.isNotEmpty()) map[key] = value
                }
                shortcuts.merge(map, strings(obj?.optJSONArray("shortcutsPinned")))
            } else 0

            val addedApps = if (appArray != null) ExcludedApps(context).merge(strings(appArray)) else 0
            Counts(addedNotes, addedShortcuts, addedApps)
        } catch (e: Exception) {
            null
        }
    }

    private fun strings(array: JSONArray?): List<String> {
        if (array == null) return emptyList()
        return (0 until array.length()).map { array.optString(it, "").trim() }.filter { it.isNotEmpty() }
    }
}
