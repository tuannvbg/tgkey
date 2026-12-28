package vn.tkey.ime

import android.content.Context
import java.security.MessageDigest
import java.util.Locale
import vn.tkey.R

/** Ten tai nguyen cua mot cau: "tr_" va 12 ky tu dau cua MD5 (UTF-8) cua chinh cau tieng Viet goc. */
object TrKey {
    fun of(text: String): String {
        val digest = MessageDigest.getInstance("MD5").digest(text.toByteArray(Charsets.UTF_8))
        return "tr_" + digest.joinToString("") { "%02x".format(it) }.substring(0, 12)
    }
}

/**
 * Dich cac cau viet thang trong ma nguon: tim cau tieng Viet goc trong tai nguyen (values/strings_tr.xml
 * la tieng Anh, values-vi la ban goc). Thieu ban dich thi giu nguyen cau goc. {0}, {1}... la cho chen gia tri.
 */
object Tr {
    private var stamp = ""
    private var wrapped: Context? = null
    private val cache = HashMap<String, String>()

    /** Cac cau da co ban dich 15 ngon ngu trong strings.xml va strings_tg.xml. */
    private val ALIAS = mapOf(
        "Kiểu gõ" to R.string.settings_method,
        "Gõ tắt" to R.string.settings_shortcuts,
        "Học gõ tiếng Việt" to R.string.learn_title,
        "Tiện ích" to R.string.settings_switches,
        "Nhận diện tiếng Anh" to R.string.settings_english,
        "Rung khi bấm phím" to R.string.settings_vibrate,
        "Ghi chú" to R.string.settings_notes,
        "Lưu" to R.string.tools_note_save,
        "Ghi chú đang trống." to R.string.tools_note_empty,
        "Theo hệ thống" to R.string.theme_system,
        "Sáng" to R.string.theme_light,
        "Tối" to R.string.theme_dark,
        "Phòng gõ thử" to R.string.room_title
    )

    @Synchronized
    fun text(context: Context, source: String): String {
        val app = context.applicationContext ?: context
        val now = KeyboardSettings(app).uiLanguage + "|" + Locale.getDefault().toLanguageTag()
        val current = wrapped
        val use: Context = if (current != null && stamp == now) current else {
            val fresh = UiLanguage.wrap(app)
            wrapped = fresh
            stamp = now
            cache.clear()
            fresh
        }
        return cache.getOrPut(source) { lookup(use, source) }
    }

    private fun lookup(context: Context, source: String): String {
        val alias = ALIAS[source]
        if (alias != null) return context.getString(alias)
        val id = context.resources.getIdentifier(TrKey.of(source), "string", context.packageName)
        return if (id != 0) context.getString(id) else source
    }

    fun format(template: String, args: Array<out Any?>): String {
        if (args.isEmpty()) return template
        return Regex("""\{(\d+)\}""").replace(template) { match ->
            val index = match.groupValues[1].toInt()
            if (index in args.indices) args[index].toString() else match.value
        }
    }
}

fun Context.tr(text: String, vararg args: Any?): String = Tr.format(Tr.text(this, text), args)
