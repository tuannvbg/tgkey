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

    /** Tu doi giao dien theo gio: ban ngay dung giao dien da chon, ban dem dung [nightThemeId]. */
    var autoTheme: Boolean
        get() = prefs.getBoolean(KEY_AUTO_THEME, false)
        set(value) = prefs.edit().putBoolean(KEY_AUTO_THEME, value).apply()

    /** Gio bat dau ban dem, tinh bang phut tu 0 gio (mac dinh 19:00). */
    var autoThemeFrom: Int
        get() = prefs.getInt(KEY_AUTO_THEME_FROM, ThemeSchedule.DEFAULT_FROM).coerceIn(0, 1439)
        set(value) = prefs.edit().putInt(KEY_AUTO_THEME_FROM, value.coerceIn(0, 1439)).apply()

    /** Gio ket thuc ban dem (mac dinh 06:00). */
    var autoThemeTo: Int
        get() = prefs.getInt(KEY_AUTO_THEME_TO, ThemeSchedule.DEFAULT_TO).coerceIn(0, 1439)
        set(value) = prefs.edit().putInt(KEY_AUTO_THEME_TO, value.coerceIn(0, 1439)).apply()

    var nightThemeId: String
        get() = prefs.getString(KEY_NIGHT_THEME, "dark") ?: "dark"
        set(value) = prefs.edit().putString(KEY_NIGHT_THEME, value).apply()

    /** Giao dien dang dung luc nay: giao dien da chon, hoac giao dien ban dem khi den gio hen. */
    fun activeThemeId(now: java.util.Calendar = java.util.Calendar.getInstance()): String {
        if (!autoTheme) return themeId
        val minute = now.get(java.util.Calendar.HOUR_OF_DAY) * 60 + now.get(java.util.Calendar.MINUTE)
        return if (ThemeSchedule.isNight(minute, autoThemeFrom, autoThemeTo)) nightThemeId else themeId
    }

    /** Hien ky hieu dau nho (sac, huyen, hoi, nga, nang, xoa dau) tren cac phim Telex va VNI. */
    var toneHints: Boolean
        get() = prefs.getBoolean(KEY_TONE_HINTS, false)
        set(value) = prefs.edit().putBoolean(KEY_TONE_HINTS, value).apply()

    /** Kieu Microsoft: hai phim dau phay va dau cham thanh [ va ] (ra u, o co rau). */
    var msBrackets: Boolean
        get() = prefs.getBoolean(KEY_MS_BRACKETS, true)
        set(value) = prefs.edit().putBoolean(KEY_MS_BRACKETS, value).apply()

    /** Khi chuyen sang tieng Viet, nut VI bao "Tieng Viet" (mac dinh) hay ten kieu go (Telex + VNI...). */
    var langPillMethod: Boolean
        get() = prefs.getBoolean(KEY_LANG_PILL_METHOD, false)
        set(value) = prefs.edit().putBoolean(KEY_LANG_PILL_METHOD, value).apply()

    /** Goi y ngay thang khi go "hom nay", "ngay mai"... */
    var dateHints: Boolean
        get() = prefs.getBoolean(KEY_DATE_HINTS, true)
        set(value) = prefs.edit().putBoolean(KEY_DATE_HINTS, value).apply()

    /** Vuot trai tren phim xoa de xoa ca tu. */
    var swipeDelete: Boolean
        get() = prefs.getBoolean(KEY_SWIPE_DELETE, true)
        set(value) = prefs.edit().putBoolean(KEY_SWIPE_DELETE, value).apply()

    /** Cac tu nguoi dung khong muon thay trong goi y, cach nhau dau phay. */
    var hiddenWords: String
        get() = prefs.getString(KEY_HIDDEN_WORDS, "").orEmpty()
        set(value) = prefs.edit().putString(KEY_HIDDEN_WORDS, value).apply()

    /** Phan hoi rieng cho phim cach: 0 tat, 1 rung, 2 tieng, 3 ca hai. */
    var spaceFeedback: Int
        get() = prefs.getInt(KEY_SPACE_FEEDBACK, 0).coerceIn(0, 3)
        set(value) = prefs.edit().putInt(KEY_SPACE_FEEDBACK, value.coerceIn(0, 3)).apply()

    /** Tieng phim cach khi go tieng Viet, 0 den 11. */
    var spaceSound: Int
        get() = prefs.getInt(KEY_SPACE_SOUND, 0).coerceIn(0, SpaceFeedback.COUNT - 1)
        set(value) = prefs.edit().putInt(KEY_SPACE_SOUND, value.coerceIn(0, SpaceFeedback.COUNT - 1)).apply()

    /** Tieng phim cach khi go tieng Anh, 0 den 11. */
    var spaceSoundEn: Int
        get() = prefs.getInt(KEY_SPACE_SOUND_EN, 0).coerceIn(0, SpaceFeedback.COUNT - 1)
        set(value) = prefs.edit().putInt(KEY_SPACE_SOUND_EN, value.coerceIn(0, SpaceFeedback.COUNT - 1)).apply()

    /** Giu phim cach de di chuyen con tro (truot ngang va doc). */
    var spaceCursor: Boolean
        get() = prefs.getBoolean(KEY_SPACE_CURSOR, true)
        set(value) = prefs.edit().putBoolean(KEY_SPACE_CURSOR, value).apply()

    /** Hieu ung khi go phim: 0 tat, 1 cot nhac, 2 song, 3 guong, 4 cham sang. */
    var typingFx: Int
        get() = prefs.getInt(KEY_TYPING_FX, 0).coerceIn(0, 4)
        set(value) = prefs.edit().putInt(KEY_TYPING_FX, value.coerceIn(0, 4)).apply()

    /** Bang mau cua hieu ung khi go phim, 0 den 3. */
    var typingFxTheme: Int
        get() = prefs.getInt(KEY_TYPING_FX_THEME, 0).coerceIn(0, TypingFxView.THEME_COUNT - 1)
        set(value) = prefs.edit().putInt(KEY_TYPING_FX_THEME, value.coerceIn(0, TypingFxView.THEME_COUNT - 1)).apply()

    /** Do rung khi cham phim, 0 (nhe) den 4 (manh); 2 la mac dinh. */
    var typingFeel: Int
        get() = prefs.getInt(KEY_TYPING_FEEL, TypingFeel.DEFAULT).coerceIn(0, TypingFeel.LEVELS - 1)
        set(value) = prefs.edit().putInt(KEY_TYPING_FEEL, value.coerceIn(0, TypingFeel.LEVELS - 1)).apply()

    /** Hang so phia tren cac chu cai. */
    var numberRow: Boolean
        get() = prefs.getBoolean(KEY_NUMBER_ROW, true)
        set(value) = prefs.edit().putBoolean(KEY_NUMBER_ROW, value).apply()

    /** Hang phim lap trinh: Esc, Tab, Ctrl, mui ten, / - |. */
    var devRow: Boolean
        get() = prefs.getBoolean(KEY_DEV_ROW, false)
        set(value) = prefs.edit().putBoolean(KEY_DEV_ROW, value).apply()

    /** Che do mot tay: 0 tat, 1 ban phim o ben trai, 2 o ben phai. */
    var oneHand: Int
        get() = prefs.getInt(KEY_ONE_HAND, 0).coerceIn(0, 2)
        set(value) = prefs.edit().putInt(KEY_ONE_HAND, value).apply()

    /** Co phim theo phan tram, 80 den 130. */
    var keyScale: Int
        get() = prefs.getInt(KEY_SCALE, 100).coerceIn(80, 130)
        set(value) = prefs.edit().putInt(KEY_SCALE, value.coerceIn(80, 130)).apply()

    var englishMode: Boolean
        get() = prefs.getBoolean("english_mode", false)
        set(value) = prefs.edit().putBoolean("english_mode", value).apply()

    /** Tu chuyen Anh/Viet (theo TKey). Tat thi bo may khong bao gio tu doi ngon ngu. */
    var autoSwitch: Boolean
        get() = prefs.getBoolean("auto_switch", false)
        set(value) = prefs.edit().putBoolean("auto_switch", value).apply()

    /** Sau khi cham VI/EN, tam dung tu chuyen 5 giay. */
    /** 0: legacy, 1: prefer English, 2: prefer Vietnamese. */
    var autoSwitchOnSpaceMode: Int
        get() = prefs.getInt("auto_switch_on_space_mode", 0).coerceIn(0, 2)
        set(value) = prefs.edit().putInt("auto_switch_on_space_mode", value.coerceIn(0, 2)).apply()

    var autoSwitchPause: Boolean
        get() = prefs.getBoolean("auto_switch_pause", true)
        set(value) = prefs.edit().putBoolean("auto_switch_pause", value).apply()

    /** Goi y emoji tren thanh goi y. */
    var emojiHints: Boolean
        get() = prefs.getBoolean("emoji_hints", true)
        set(value) = prefs.edit().putBoolean("emoji_hints", value).apply()

    /** Goi y phan con lai cua thanh ngu, cum tu. */
    var phraseHints: Boolean
        get() = prefs.getBoolean("phrase_hints", true)
        set(value) = prefs.edit().putBoolean("phrase_hints", value).apply()

    /** Tu dong dong mu (thu nghiem): ie, ye, uou. */
    var autoMarks: Boolean
        get() = prefs.getBoolean("auto_marks", false)
        set(value) = prefs.edit().putBoolean("auto_marks", value).apply()

    /** Dat dau kieu moi nhu Vikey: hoa, thuy (dau o nguyen am sau). */
    var modernTone: Boolean
        get() = prefs.getBoolean("old_tone", false)
        set(value) = prefs.edit().putBoolean("old_tone", value).apply()

    /** Tu viet hoa chu dau cau. */
    var autoCapital: Boolean
        get() = prefs.getBoolean("auto_capital", true)
        set(value) = prefs.edit().putBoolean("auto_capital", value).apply()

    /** Bam dau cach hai lan ra dau cham va dau cach. */
    var doubleSpace: Boolean
        get() = prefs.getBoolean("double_space", true)
        set(value) = prefs.edit().putBoolean("double_space", value).apply()

    /** O dia chi web, email va tim kiem bat dau bang tieng Anh. */
    var webEnglish: Boolean
        get() = prefs.getBoolean("web_english", true)
        set(value) = prefs.edit().putBoolean("web_english", value).apply()

    /** Tieng click ngan theo moi phim, theo am luong he thong. */
    var keySound: Boolean
        get() = prefs.getBoolean("key_sound", true)
        set(value) = prefs.edit().putBoolean("key_sound", value).apply()

    /** Het tu ma khong phai am tiet tieng Viet thi tra lai dung cac phim da go. */
    var deleteWholeLetter: Boolean
        get() = prefs.getBoolean("delete_whole_letter", false)
        set(value) = prefs.edit().putBoolean("delete_whole_letter", value).apply()

    var freeMarks: Boolean
        get() = prefs.getBoolean("free_marks", false)
        set(value) = prefs.edit().putBoolean("free_marks", value).apply()

    var telexPlus: Boolean
        get() = prefs.getBoolean("telex_plus", false)
        set(value) = prefs.edit().putBoolean("telex_plus", value).apply()

    var quickStart: Boolean
        get() = prefs.getBoolean("quick_start", false)
        set(value) = prefs.edit().putBoolean("quick_start", value).apply()

    var quickEnd: Boolean
        get() = prefs.getBoolean("quick_end", false)
        set(value) = prefs.edit().putBoolean("quick_end", value).apply()

    var restoreInvalid: Boolean
        get() = prefs.getBoolean("restore_invalid", false)
        set(value) = prefs.edit().putBoolean("restore_invalid", value).apply()

    /** Dong nho bao kieu go tren ban phim. */
    var typingStatus: Boolean
        get() = prefs.getBoolean("typing_status", true)
        set(value) = prefs.edit().putBoolean("typing_status", value).apply()

    /** Chon kieu go thi chuyen sang tieng Viet. */
    var pickSwitchesToVi: Boolean
        get() = prefs.getBoolean("pick_switches_vi", true)
        set(value) = prefs.edit().putBoolean("pick_switches_vi", value).apply()

    /** Hoc tu ban hay go (chi luu tren may). */
    var learnWords: Boolean
        get() = prefs.getBoolean("learn_words", true)
        set(value) = prefs.edit().putBoolean("learn_words", value).apply()

    /** Ngung hoc khi ung dung yeu cau (tab an danh). */
    var respectIncognito: Boolean
        get() = prefs.getBoolean("respect_incognito", false)
        set(value) = prefs.edit().putBoolean("respect_incognito", value).apply()

    /** Van goi y o cac o ma trang web hoac ung dung yeu cau khong goi y. */
    var suggestInWeb: Boolean
        get() = prefs.getBoolean("suggest_in_web", true)
        set(value) = prefs.edit().putBoolean("suggest_in_web", value).apply()

    /** Bang emoji: 0 = to, tang theo chieu cao ban phim; 1 = kieu Vikey (3 hang, 7 cot). */
    var emojiStyle: Int
        get() = prefs.getInt("emoji_style", 0).coerceIn(0, 1)
        set(value) = prefs.edit().putInt("emoji_style", value.coerceIn(0, 1)).apply()

    /** Suggestion context: 0 = standard (keep the earlier words, also after the app resets), 1 = advanced (adds next-word pairs). */
    var suggestContext: Int
        get() = prefs.getInt("suggest_context", 1).coerceIn(0, 1)
        set(value) = prefs.edit().putInt("suggest_context", value.coerceIn(0, 1)).apply()

    /** Muc nao duoc xuat va nhap trong tep sao luu. */
    var backupNotes: Boolean
        get() = prefs.getBoolean("backup_notes", true)
        set(value) = prefs.edit().putBoolean("backup_notes", value).apply()

    var backupShortcuts: Boolean
        get() = prefs.getBoolean("backup_shortcuts", true)
        set(value) = prefs.edit().putBoolean("backup_shortcuts", value).apply()

    var backupLearned: Boolean
        get() = prefs.getBoolean("backup_learned", true)
        set(value) = prefs.edit().putBoolean("backup_learned", value).apply()

    /** Ngon ngu giao dien: ma ngon ngu hoac "system". Mac dinh tieng Viet. */
    var uiLanguage: String
        get() = prefs.getString("ui_language", "vi") ?: "vi"
        set(value) = prefs.edit().putString("ui_language", value).apply()

    var upperCase: Boolean
        get() = prefs.getBoolean(KEY_UPPER, false)
        set(value) = prefs.edit().putBoolean(KEY_UPPER, value).apply()

    /** Kieu o goi y: 0 TGKey (mac dinh), 1 TKey, 2 Laban Key. */
    var suggestStyle: Int
        get() = prefs.getInt("suggest_style", 0).coerceIn(0, 2)
        set(value) = prefs.edit().putInt("suggest_style", value.coerceIn(0, 2)).apply()

    /** Dong bao kieu go: 0 Default (luon hien), 1 TGKey (hien it giay). */
    var statusMode: Int
        get() = prefs.getInt("status_mode", 0).coerceIn(0, 1)
        set(value) = prefs.edit().putInt("status_mode", value.coerceIn(0, 1)).apply()

    /** Giao dien thanh goi y: 0 TGKey (mac dinh), 1 TKey, 2 Laban Key. */
    var barLayout: Int
        get() = prefs.getInt("bar_layout", 0).coerceIn(0, 3)
        set(value) = prefs.edit().putInt("bar_layout", value.coerceIn(0, 3)).apply()

    /** Hieu ung nut VI/EN: 0 vien thuoc bung, 1 truot chu, 2 lat, 3 mo dan, 4 tat, 5 ngau nhien. */
    var langAnim: Int
        get() = prefs.getInt("lang_anim", 0).coerceIn(0, 5)
        set(value) = prefs.edit().putInt("lang_anim", value.coerceIn(0, 5)).apply()

    /** Phim emoji canh phim cach o hang duoi: bat (mac dinh) hay tat de phim cach rong hon. */
    var bottomEmoji: Boolean
        get() = prefs.getBoolean("bottom_emoji", true)
        set(value) = prefs.edit().putBoolean("bottom_emoji", value).apply()

    /** Nhan phim cach: 0 TGKey/English (mac dinh), 1 Vietnamese/English, 2 dau cach/English. */
    var spaceLabel: Int
        get() = prefs.getInt("space_label", 0).coerceIn(0, 2)
        set(value) = prefs.edit().putInt("space_label", value.coerceIn(0, 2)).apply()

    companion object {
        const val FILE = "tkey_settings"
        const val KEY_METHOD = "method"
        const val KEY_ENGLISH = "english"
        const val KEY_VALIDATE = "validate"
        const val KEY_VIBRATE = "vibrate"
        const val KEY_TYPING_FEEL = "typing_feel"
        const val KEY_TYPING_FX = "typing_fx"
        const val KEY_SPACE_FEEDBACK = "space_feedback"
        const val KEY_SPACE_SOUND = "space_sound"
        const val KEY_SPACE_SOUND_EN = "space_sound_en"
        const val KEY_SPACE_CURSOR = "space_cursor"
        const val KEY_DATE_HINTS = "date_hints"
        const val KEY_TONE_HINTS = "tone_hints"
        const val KEY_LANG_PILL_METHOD = "lang_pill_method"
        const val KEY_MS_BRACKETS = "ms_brackets"
        const val KEY_AUTO_THEME = "auto_theme"
        const val KEY_AUTO_THEME_FROM = "auto_theme_from"
        const val KEY_AUTO_THEME_TO = "auto_theme_to"
        const val KEY_NIGHT_THEME = "night_theme"
        const val KEY_SWIPE_DELETE = "swipe_delete"
        const val KEY_HIDDEN_WORDS = "hidden_words"
        const val KEY_TYPING_FX_THEME = "typing_fx_theme"
        const val KEY_UPPER = "upper"
        const val KEY_NUMBER_ROW = "number_row"
        const val KEY_DEV_ROW = "dev_row"
        const val KEY_ONE_HAND = "one_hand"
        const val KEY_SCALE = "key_scale"
    }
}

