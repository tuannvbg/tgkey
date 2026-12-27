package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EmojiCoreTest {

    private val sample = listOf(
        "\uD83D\uDE00\t0\t1.0\tgrinning face\tmặt cười toe toét\tface|grin\tmặt|cười",
        "\u2764\uFE0F\t7\t0.6\tred heart\ttrái tim đỏ\tlove|heart\tyêu|tim",
        "\uD83C\uDF5C\t3\t0.6\tsteaming bowl\tbát mì nóng\tnoodle|ramen\tphở|bún",
        "\uD83D\uDC31\t2\t0.6\tcat face\tmặt mèo\tcat|pet\tmèo",
        "\uD83C\uDDFB\uD83C\uDDF3\t8\t0.0\tflag: Vietnam\tcờ: Việt Nam\tflag\tcờ"
    )
    private val items = EmojiCore.parse(sample)
    private val extra = EmojiCore.parseExtra(listOf("haha\t\uD83D\uDE00 \uD83D\uDC31", "yêu\t\u2764\uFE0F"))

    private fun find(q: String) = EmojiCore.search(items, extra, q).map { it.char }

    @Test fun boDauVaChuHoa() {
        assertEquals("cuoi", EmojiCore.fold("Cười"))
        assertEquals("dep", EmojiCore.fold("Đẹp"))
    }

    @Test fun docDuLieu() {
        assertEquals(5, items.size)
        assertEquals(7, items[1].group)
    }

    @Test fun timTiengViet() {
        assertEquals("\uD83D\uDE00", find("cười").first())
        assertEquals("\u2764\uFE0F", find("yêu").first())
        assertEquals("\uD83C\uDF5C", find("phở").first())
        assertEquals("\uD83D\uDC31", find("mèo").first())
    }

    @Test fun timKhongDau() {
        assertEquals("\u2764\uFE0F", find("yeu").first())
        assertEquals("\uD83C\uDF5C", find("pho").first())
        assertEquals("\uD83C\uDDFB\uD83C\uDDF3", find("viet nam").first())
    }

    @Test fun timTiengAnh() {
        assertEquals("\u2764\uFE0F", find("love").first())
        assertEquals("\uD83D\uDC31", find("cat").first())
        assertEquals("\uD83C\uDF5C", find("noodle").first())
    }

    @Test fun timTheoTienTo() {
        assertTrue("\uD83D\uDE00" in find("grin"))
        assertTrue("\uD83D\uDC31" in find("me"))
    }

    @Test fun moiTuPhaiKhop() {
        assertTrue(find("mèo love").isEmpty())
        assertEquals(listOf("\uD83D\uDC31"), find("mặt mèo"))
    }

    @Test fun cumTuHayGoLenDau() {
        assertEquals(listOf("\uD83D\uDE00", "\uD83D\uDC31"), find("haha").take(2))
    }

    @Test fun khongCoKetQua() {
        assertTrue(find("xyzxyz").isEmpty())
        assertTrue(find("   ").isEmpty())
    }
}
