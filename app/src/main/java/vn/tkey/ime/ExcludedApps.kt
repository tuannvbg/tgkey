package vn.tkey.ime

import android.content.Context

/**
 * Cac ung dung ma TGKey go dung phim bam: khong Telex, khong goi y (hop voi Termux, game).
 * Luu ten goi, moi dong mot ung dung.
 */
class ExcludedApps(private val context: Context) {

    private val prefs = context.getSharedPreferences("excluded_apps", Context.MODE_PRIVATE)

    fun all(): Set<String> =
        (prefs.getString(KEY, "") ?: "").lineSequence().map { it.trim() }
            .filter { valid(it) }.toCollection(LinkedHashSet())

    /** Ung dung cua chinh TGKey khong bao gio bi tat (can ban phim de nhap lieu). */
    fun has(pkg: String?): Boolean = pkg != null && pkg != context.packageName && pkg in all()

    fun set(pkg: String, on: Boolean) {
        val now = LinkedHashSet(all())
        val changed = if (on) now.add(pkg) else now.remove(pkg)
        if (changed) save(now)
    }

    /** Them cac ten hop le chua co; tra ve so ten moi. */
    fun merge(incoming: List<String>): Int {
        val now = LinkedHashSet(all())
        var added = 0
        for (pkg in incoming) {
            val clean = pkg.trim()
            if (valid(clean) && now.add(clean)) added++
        }
        if (added > 0) save(now)
        return added
    }

    private fun save(items: Set<String>) =
        prefs.edit().putString(KEY, items.sorted().joinToString("\n")).apply()

    companion object {
        private const val KEY = "list"
        private val PACKAGE = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$")

        fun valid(pkg: String): Boolean = pkg.length <= 255 && PACKAGE.matches(pkg)
    }
}
