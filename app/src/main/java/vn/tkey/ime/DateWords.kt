package vn.tkey.ime

import java.util.Calendar

/**
 * Goi y ngay thang: go "hom nay", "ngay mai", "hom qua"... thi dai goi y dua ra ngay day du ("nay (Thu Bay, 02/01/2027)").
 * Chi la chuoi vao, chuoi ra nen kiem thu duoc khong can dien thoai.
 */
object DateWords {
    private val DAYS = arrayOf("Chủ nhật", "Thứ Hai", "Thứ Ba", "Thứ Tư", "Thứ Năm", "Thứ Sáu", "Thứ Bảy")

    /** Lech ngay so voi hom nay cho cap tu (tu truoc, tu dang go), hoac null neu khong phai cap ngay. */
    fun offset(previous: String?, word: String): Int? {
        if (previous.isNullOrBlank() || word.isBlank()) return null
        return when (EmojiCore.fold(previous) + " " + EmojiCore.fold(word)) {
            "hom nay" -> 0
            "hom qua" -> -1
            "hom kia" -> -2
            "ngay mai" -> 1
            "ngay kia" -> 2
            else -> null
        }
    }

    fun format(offset: Int, today: Calendar = Calendar.getInstance()): String {
        val cal = today.clone() as Calendar
        cal.add(Calendar.DAY_OF_MONTH, offset)
        val day = DAYS[cal.get(Calendar.DAY_OF_WEEK) - 1]
        return String.format(
            java.util.Locale.ROOT, "(%s, %02d/%02d/%04d)", day,
            cal.get(Calendar.DAY_OF_MONTH), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR)
        )
    }

    /** Cum de tha vao dai goi y: tu dang go cong ngay, hoac null. */
    fun offer(previous: String?, word: String, today: Calendar = Calendar.getInstance()): String? =
        offset(previous, word)?.let { "$word ${format(it, today)}" }
}
