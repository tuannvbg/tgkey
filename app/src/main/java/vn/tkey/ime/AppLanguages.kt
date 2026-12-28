package vn.tkey.ime

import android.content.Context

/**
 * Ngon ngu go rieng cho tung ung dung: "vi" hoac "en".
 * Luu moi dong mot ung dung, dang "ten.goi=vi". Khong co dong nghia la dung ngon ngu dang chon.
 */
class AppLanguages(context: Context) {

    private val prefs = context.getSharedPreferences("app_languages", Context.MODE_PRIVATE)

    fun all(): Map<String, String> {
        val result = LinkedHashMap<String, String>()
        for (line in (prefs.getString(KEY, "") ?: "").lineSequence()) {
            val index = line.indexOf('=')
            if (index <= 0) continue
            val pkg = line.substring(0, index).trim()
            val lang = line.substring(index + 1).trim()
            if (ExcludedApps.valid(pkg) && lang in LANGS) result[pkg] = lang
        }
        return result
    }

    fun get(pkg: String?): String? = if (pkg == null) null else all()[pkg]

    /** [lang] la "vi", "en" hoac null de xoa quy tac cua ung dung. */
    fun set(pkg: String, lang: String?) {
        val now = LinkedHashMap(all())
        if (lang != null && lang in LANGS) now[pkg] = lang else now.remove(pkg)
        save(now)
    }

    /** Them cac quy tac hop le chua co; tra ve so quy tac moi. */
    fun merge(incoming: Map<String, String>): Int {
        val now = LinkedHashMap(all())
        var added = 0
        for ((pkg, lang) in incoming) {
            val clean = pkg.trim()
            if (ExcludedApps.valid(clean) && lang in LANGS && clean !in now) {
                now[clean] = lang
                added++
            }
        }
        if (added > 0) save(now)
        return added
    }

    private fun save(map: Map<String, String>) =
        prefs.edit().putString(KEY, map.toSortedMap().entries.joinToString("\n") { it.key + "=" + it.value }).apply()

    companion object {
        private const val KEY = "list"
        private val LANGS = setOf("vi", "en")
    }
}
