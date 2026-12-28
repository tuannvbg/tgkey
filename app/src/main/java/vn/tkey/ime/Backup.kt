package vn.tkey.ime

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Sao luu va khoi phuc ghi chu, go tat, ung dung tat bang tep JSON (dinh dang theo TKey). */
object Backup {

    class Counts(val notes: Int, val shortcuts: Int, val apps: Int, val words: Int = 0, val emoji: Int = 0, val idioms: Int = 0)

    fun export(context: Context, withNotes: Boolean = true, withShortcuts: Boolean = true, withLearned: Boolean = true): String {
        val result = JSONObject().put("app", "tgkey").put("version", 3)

        if (withNotes) {
            val notes = Notes(context)
            val noteList = notes.all()
            result.put("notes", JSONArray(noteList))
            val pinnedNotes = noteList.filter { notes.isPinned(it) }
            if (pinnedNotes.isNotEmpty()) result.put("pinned", JSONArray(pinnedNotes))
        }

        if (withShortcuts) {
            val shortcuts = Shortcuts(context)
            val items = shortcuts.all()
            val list = JSONArray()
            for ((key, value) in items) list.put(JSONObject().put("k", key).put("v", value))
            result.put("shortcuts", list)
            val pinnedShortcuts = items.keys.filter { shortcuts.isPinned(it) }
            if (pinnedShortcuts.isNotEmpty()) result.put("shortcutsPinned", JSONArray(pinnedShortcuts))

            val off = ExcludedApps(context).all()
            if (off.isNotEmpty()) result.put("excludedApps", JSONArray(off.sorted()))
            val langs = AppLanguages(context).all()
            if (langs.isNotEmpty()) {
                val map = JSONObject()
                for ((pkg, lang) in langs) map.put(pkg, lang)
                result.put("appLanguages", map)
            }
        }

        if (withLearned) {
            val words = JSONArray()
            for ((word, count) in VietnameseSuggestionProvider(context).learnedList()) {
                words.put(JSONObject().put("w", word).put("n", count))
            }
            result.put("words", words)
            val emoji = JSONArray()
            for ((key, value) in UserEmoji.all(context)) emoji.put(JSONObject().put("k", key).put("v", value))
            result.put("emoji", emoji)
            result.put("idioms", JSONArray(Idioms.userPhrases(context)))
        }
        return result.toString(2)
    }

    /** Gop du lieu trong [text] vao may, bo muc trung; tra ve null neu tep sai dinh dang. */
    fun import(context: Context, text: String, withNotes: Boolean = true, withShortcuts: Boolean = true, withLearned: Boolean = true): Counts? {
        val source = text.trim().removePrefix("\uFEFF")
        return try {
            val obj = if (source.startsWith("[")) null else JSONObject(source)
            val noteArray = if (!withNotes) null else if (obj == null) JSONArray(source) else obj.optJSONArray("notes")
            val shortcutArray = if (withShortcuts) obj?.optJSONArray("shortcuts") else null
            val appArray = if (withShortcuts) obj?.optJSONArray("excludedApps") else null
            val langObject = if (withShortcuts) obj?.optJSONObject("appLanguages") else null
            val wordArray = if (withLearned) obj?.optJSONArray("words") else null
            val emojiArray = if (withLearned) obj?.optJSONArray("emoji") else null
            val idiomArray = if (withLearned) obj?.optJSONArray("idioms") else null
            if (noteArray == null && shortcutArray == null && appArray == null && langObject == null &&
                wordArray == null && emojiArray == null && idiomArray == null
            ) return null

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

            var addedApps = if (appArray != null) ExcludedApps(context).merge(strings(appArray)) else 0
            if (langObject != null) {
                val incoming = LinkedHashMap<String, String>()
                for (key in langObject.keys()) incoming[key] = langObject.optString(key, "")
                addedApps += AppLanguages(context).merge(incoming)
            }

            val addedWords = if (wordArray != null) {
                val items = ArrayList<Pair<String, Int>>()
                for (i in 0 until wordArray.length()) {
                    val item = wordArray.optJSONObject(i) ?: continue
                    val word = item.optString("w", "").trim()
                    if (word.isNotEmpty()) items.add(word to item.optInt("n", 1).coerceAtLeast(1))
                }
                VietnameseSuggestionProvider(context).importLearned(items)
            } else 0

            val addedEmoji = if (emojiArray != null) {
                val map = LinkedHashMap<String, String>()
                for (i in 0 until emojiArray.length()) {
                    val item = emojiArray.optJSONObject(i) ?: continue
                    val key = item.optString("k", "").trim()
                    val value = item.optString("v", "").trim()
                    if (key.isNotEmpty() && value.isNotEmpty()) map[key] = value
                }
                UserEmoji.merge(context, map)
            } else 0

            val addedIdioms = if (idiomArray != null) {
                var added = 0
                for (phrase in strings(idiomArray)) if (Idioms.addUser(context, phrase)) added++
                added
            } else 0

            Counts(addedNotes, addedShortcuts, addedApps, addedWords, addedEmoji, addedIdioms)
        } catch (e: Exception) {
            null
        }
    }

    private fun strings(array: JSONArray?): List<String> {
        if (array == null) return emptyList()
        return (0 until array.length()).map { array.optString(it, "").trim() }.filter { it.isNotEmpty() }
    }
}
