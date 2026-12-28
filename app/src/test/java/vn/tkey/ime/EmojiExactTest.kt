package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class EmojiExactTest {

    private val items = EmojiCore.parse(
        listOf(
            "\uD83D\uDC3B\t2\t0.6\tbear\tgấu\tanimal\tđộng vật",
            "\uD83D\uDC3C\t2\t0.6\tpanda\tmặt gấu trúc\tanimal\tgấu trúc",
            "\uD83E\uDDF8\t5\t11.0\tteddy bear\tgấu bông\ttoy\tđồ chơi"
        )
    )

    @Test fun exactNameWithOrWithoutMarks() {
        assertEquals("\uD83D\uDC3B", EmojiCore.exact(items, emptyMap(), "gấu"))
        assertEquals("\uD83D\uDC3B", EmojiCore.exact(items, emptyMap(), "Gấu"))
        assertEquals("\uD83D\uDC3B", EmojiCore.exact(items, emptyMap(), "gau"))
    }

    @Test fun keywordOnlyMatchGivesNothing() {
        assertNull(EmojiCore.exact(items, emptyMap(), "động"))
        assertNull(EmojiCore.exact(items, emptyMap(), "g"))
    }

    @Test fun extraPhraseWins() {
        val extra = mapOf("gau" to listOf("\uD83E\uDDF8"))
        assertEquals("\uD83E\uDDF8", EmojiCore.exact(items, extra, "gấu"))
    }
}
