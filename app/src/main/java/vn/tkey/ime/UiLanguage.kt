package vn.tkey.ime

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/** Ngon ngu giao dien: 15 ngon ngu nhu TKey; "system" la theo may. */
object UiLanguage {
    const val SYSTEM = "system"

    /** Ma ngon ngu va ten viet bang chinh ngon ngu do. */
    val ALL: List<Pair<String, String>> = listOf(
        "vi" to "Ti\u1EBFng Vi\u1EC7t",
        "en" to "English",
        "be" to "\u0411\u0435\u043B\u0430\u0440\u0443\u0441\u043A\u0430\u044F",
        "cs" to "\u010Ce\u0161tina",
        "de" to "Deutsch",
        "es" to "Espa\u00F1ol",
        "fr" to "Fran\u00E7ais",
        "hi" to "\u0939\u093F\u0928\u094D\u0926\u0940",
        "id" to "Bahasa Indonesia",
        "ja" to "\u65E5\u672C\u8A9E",
        "km" to "\u1797\u17B6\u179F\u17B6\u1781\u17D2\u1798\u17C2\u179A",
        "ko" to "\uD55C\uAD6D\uC5B4",
        "lo" to "\u0EA5\u0EB2\u0EA7",
        "ms" to "Bahasa Melayu",
        "pl" to "Polski",
        "pt" to "Portugu\u00EAs",
        "ru" to "\u0420\u0443\u0441\u0441\u043A\u0438\u0439",
        "ta" to "\u0BA4\u0BAE\u0BBF\u0BB4\u0BCD",
        "th" to "\u0E44\u0E17\u0E22",
        "uk" to "\u0423\u043A\u0440\u0430\u0457\u043D\u0441\u044C\u043A\u0430",
        "zh" to "\u4E2D\u6587",
        "zh-TW" to "\u7E41\u9AD4\u4E2D\u6587"
    )

    fun nameOf(code: String): String = ALL.firstOrNull { it.first == code }?.second ?: code

    /** Bao ngu canh bang ngon ngu da chon; dung trong attachBaseContext cua man hinh va ban phim. */
    fun wrap(base: Context): Context {
        val code = KeyboardSettings(base).uiLanguage
        if (code == SYSTEM || ALL.none { it.first == code }) return base
        val config = Configuration(base.resources.configuration)
        config.setLocale(Locale.forLanguageTag(code))
        return base.createConfigurationContext(config)
    }
}
