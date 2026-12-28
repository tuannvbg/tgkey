package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals

class TrKeyTest {
    @Test
    fun namesAreStableMd5Prefixes() {
        assertEquals("tr_9026a724b04f", TrKey.of("Sửa"))
        assertEquals("tr_cce7dada4351", TrKey.of("Cỡ phím: {0}%"))
        assertEquals("tr_acf62e8103a1", TrKey.of("Đã xoá {0} mục (giữ các mục đã ghim)."))
    }
}
