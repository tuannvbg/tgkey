package vn.tkey.ime

/** Hen gio doi giao dien: ban ngay dung giao dien da chon, trong khoang [tu, den) dung giao dien ban dem. */
object ThemeSchedule {
    const val DEFAULT_FROM = 19 * 60
    const val DEFAULT_TO = 6 * 60

    /** [minute], [from], [to] tinh bang phut tu 0 gio. Khoang co the qua nua dem (19:00 den 06:00). */
    fun isNight(minute: Int, from: Int, to: Int): Boolean = when {
        from == to -> false
        from < to -> minute in from until to
        else -> minute >= from || minute < to
    }

    fun clock(minutes: Int): String = String.format(java.util.Locale.ROOT, "%02d:%02d", minutes / 60, minutes % 60)
}
