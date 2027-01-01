package vn.tkey.ime

/**
 * Tu an khoi goi y: nguoi dung liet ke cac tu khong muon thay, cach nhau dau phay hoac xuong dong.
 * So khop khong phan biet hoa thuong va dau. Chu dang go van hien nguyen, chi goi y bi an.
 */
object HiddenWords {
    fun parse(raw: String): Set<String> =
        raw.split(',', '\n', ';').map { EmojiCore.fold(it) }.filter { it.isNotEmpty() }.toSet()

    /** Goi y (mot tu hoac ca cum) co chua tu bi an khong. */
    fun hides(hidden: Set<String>, text: String): Boolean {
        if (hidden.isEmpty()) return false
        if (EmojiCore.fold(text) in hidden) return true
        return text.split(' ').any { it.isNotEmpty() && EmojiCore.fold(it) in hidden }
    }
}
