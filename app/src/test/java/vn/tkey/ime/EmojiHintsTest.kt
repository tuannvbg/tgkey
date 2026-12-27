package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class EmojiHintsTest {

    @Test fun tuHayGoOChat() {
        assertEquals("\uD83D\uDC4C", EmojiHints.lookup("ok"))
        assertNotNull(EmojiHints.lookup("nhà"))
    }

    @Test fun cumTuGoKhongDauVanRaEmoji() {
        assertNotNull(EmojiHints.lookup("cảm ơn"))
        assertNotNull(EmojiHints.lookup("cam on"))
        assertNotNull(EmojiHints.lookup("viet nam"))
    }

    @Test fun tuDonKhongDauKhongRaEmoji() {
        assertNull(EmojiHints.lookup("nha"))
        assertNull(EmojiHints.lookup("mua"))
        assertNull(EmojiHints.lookup("com"))
        assertNull(EmojiHints.lookup("the"))
    }
}
