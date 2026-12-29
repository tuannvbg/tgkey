package vn.tkey.ime

import android.content.Context
import vn.tkey.R

/** Mot dong thay doi: phien ban, ngay (co the trong) va noi dung. */
data class ChangeEntry(val version: String, val date: String, val text: String)

/**
 * Doc res/raw/changelog.txt (tieng Anh) hoac res/raw-vi/changelog.txt. Moi dong:
 * "1.0.2 · 29/12/2026 · Noi dung" hoac "1.0.2 · Noi dung". Dong moi nhat nam tren cung.
 */
object Changelog {
    private val VERSION = Regex("""\d+(\.\d+)+""")
    private val DATE = Regex("""\d{1,2}/\d{1,2}/\d{4}""")

    fun parse(raw: String): List<ChangeEntry> = raw.lineSequence()
        .map { it.trim().removePrefix("\u2022").trim() }
        .filter { it.isNotEmpty() }
        .mapNotNull { line ->
            val parts = line.split(" \u00B7 ", limit = 3)
            when {
                parts.size < 2 || !VERSION.matches(parts[0]) -> null
                parts.size == 3 && DATE.matches(parts[1]) -> ChangeEntry(parts[0], parts[1], parts[2])
                else -> ChangeEntry(parts[0], "", parts.drop(1).joinToString(" \u00B7 "))
            }
        }
        .toList()

    /** [context] phai la context da gan ngon ngu giao dien de chon dung ban dich. */
    fun load(context: Context): List<ChangeEntry> =
        context.resources.openRawResource(R.raw.changelog).bufferedReader(Charsets.UTF_8).use { parse(it.readText()) }

    fun recent(entries: List<ChangeEntry>, count: Int): List<ChangeEntry> = entries.take(count)

    /** Gom theo phien ban, giu thu tu xuat hien (moi nhat truoc). */
    fun grouped(entries: List<ChangeEntry>): List<Pair<String, List<ChangeEntry>>> {
        val order = LinkedHashMap<String, MutableList<ChangeEntry>>()
        for (entry in entries) order.getOrPut(entry.version) { ArrayList() }.add(entry)
        return order.map { it.key to it.value }
    }
}
