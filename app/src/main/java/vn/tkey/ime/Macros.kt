package vn.tkey.ime

import android.content.ClipboardManager
import android.content.Context
import java.text.DateFormat
import java.util.Date
import java.util.Locale

/**
 * Bien trong van ban go tat: {date}, {time} va {clip} (noi dung vua sao chep).
 * Chi duoc dien luc go tat, khong luu vao bo nho. Ban sao chep danh dau nhay cam (trinh quan ly
 * mat khau) cho ket qua rong. Hoc tu TKey (Macros.kt).
 */
object Macros {
    fun has(s: String) = s.contains('{') && s.contains('}')

    /** vietnamese: dang go tieng Viet thi ngay gio doc kieu Viet (23/12/2026, 16:26), khong thi theo may. */
    fun expand(c: Context, s: String, vietnamese: Boolean): String {
        if (!has(s)) return s
        val loc = if (vietnamese) Locale("vi", "VN") else Locale.getDefault()
        val now = Date()
        var r = s
        if (r.contains("{date}")) r = r.replace("{date}", DateFormat.getDateInstance(DateFormat.SHORT, loc).format(now))
        if (r.contains("{time}")) r = r.replace("{time}", DateFormat.getTimeInstance(DateFormat.SHORT, loc).format(now))
        if (r.contains("{clip}")) r = r.replace("{clip}", clip(c))
        return r
    }

    private fun clip(c: Context): String {
        val cm = c.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return ""
        val d = cm.primaryClip ?: return ""
        if (d.itemCount == 0) return ""
        if (d.description?.extras?.getBoolean("android.content.extra.IS_SENSITIVE", false) == true) return ""
        return d.getItemAt(0).coerceToText(c)?.toString().orEmpty()
    }
}
