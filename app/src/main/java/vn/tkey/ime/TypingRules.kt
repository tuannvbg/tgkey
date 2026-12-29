package vn.tkey.ime

/**
 * Small, testable rules shared by the keyboard service.
 *
 * Kept free of Android types so the unit tests can run on the JVM.
 */
object TypingRules {

    /** True when the next letter should start a new sentence. */
    fun startsSentence(before: String?): Boolean {
        val text = before.orEmpty()
        if (text.isEmpty()) return true
        if (text.last() == '\n') return true
        return text.last().isWhitespace() && text.trimEnd().lastOrNull()?.let { it in ".!?\u2026\n" } == true
    }

    /** True when the field asks for capital letters (any of the CAP_CHARACTERS, CAP_WORDS, CAP_SENTENCES flags). */
    fun fieldAllowsCaps(inputType: Int): Boolean = (inputType and 0x7000) != 0

    /** True when this letter must be typed in upper case. */
    fun capitalize(enabled: Boolean, wordEmpty: Boolean, letter: Char, before: String?): Boolean =
        enabled && wordEmpty && letter.isLetter() && startsSentence(before)

    /** True when a finished word that is not a Vietnamese syllable goes back to the keys as typed. A word with a stroke of d (dc typed as dd then c) was typed on purpose and stays. */
    fun restoreRawKeys(word: String, raw: String, acceptable: Boolean): Boolean =
        raw.isNotEmpty() && raw != word && !acceptable && word.none { it == '\u0111' || it == '\u0110' }

    /** True when a space press should replace the previous space with ". ". */
    fun doubleSpacePeriod(enabled: Boolean, wordEmpty: Boolean, key: Char, before: String?): Boolean =
        enabled && wordEmpty && key == ' ' && before == " "
}
