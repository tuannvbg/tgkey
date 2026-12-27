package vn.tkey.ime

import android.content.Context
import vn.tkey.engine.Method

/**
 * Cau hinh cua ban phim, luu bang SharedPreferences.
 *
 * Moi thay doi trong man hinh Cai dat duoc doc lai moi khi bat dau mot o nhap moi,
 * nen khong can khoi dong lai ban phim.
 */
class KeyboardSettings(context: Context) {

    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    /** Ma giao dien (xem [Themes]); ma cu BLUE/SYSTEM/LIGHT/DARK van doc duoc. */
    var themeId: String
        get() = Themes.byId(prefs.getString("keyboard_theme", null) ?: "system").id
        set(value) = prefs.edit().putString("keyboard_theme", value).apply()

    var method: Method
        get() = runCatching {
            // Kieu Microsoft cu tung tach hai muc; gop ve mot.
            val saved = (prefs.getString(KEY_METHOD, null) ?: "").replace("MICROSOFT_WINDOWS", "MICROSOFT")
                .replace("MICROSOFT_UNIKEY", "MICROSOFT")
            Method.valueOf(saved)
        }.getOrDefault(Method.TELEX)
        set(value) = prefs.edit().putString(KEY_METHOD, value.name).apply()

    /** Bat nhan dien tieng Anh de khong ep dau tieng Viet. */
    var englishDetection: Boolean
        get() = prefs.getBoolean(KEY_ENGLISH, true)
        set(value) = prefs.edit().putBoolean(KEY_ENGLISH, value).apply()

    /** Bat kiem tra am tiet tieng Viet truoc khi hien thi. */
    var validation: Boolean
        get() = prefs.getBoolean(KEY_VALIDATE, true)
        set(value) = prefs.edit().putBoolean(KEY_VALIDATE, value).apply()

    var vibrate: Boolean
        get() = prefs.getBoolean(KEY_VIBRATE, true)
        set(value) = prefs.edit().putBoolean(KEY_VIBRATE, value).apply()

    /** Hang so phia tren cac chu cai. */
    var numberRow: Boolean
        get() = prefs.getBoolean(KEY_NUMBER_ROW, true)
        set(value) = prefs.edit().putBoolean(KEY_NUMBER_ROW, value).apply()

    /** Hang phim lap trinh: Esc, Tab, Ctrl, mui ten, / - |. */
    var devRow: Boolean
        get() = prefs.getBoolean(KEY_DEV_ROW, false)
        set(value) = prefs.edit().putBoolean(KEY_DEV_ROW, value).apply()

    var upperCase: Boolean
        get() = prefs.getBoolean(KEY_UPPER, false)
        set(value) = prefs.edit().putBoolean(KEY_UPPER, value).apply()

    companion object {
        const val FILE = "tkey_settings"
        const val KEY_METHOD = "method"
        const val KEY_ENGLISH = "english"
        const val KEY_VALIDATE = "validate"
        const val KEY_VIBRATE = "vibrate"
        const val KEY_UPPER = "upper"
        const val KEY_NUMBER_ROW = "number_row"
        const val KEY_DEV_ROW = "dev_row"
    }
}

