package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals

class FieldCapsTest {
    @Test
    fun plainTextAndChatFieldsAllowCapsWithoutCapFlags() {
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00000001))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00000041))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00000051))
    }

    @Test
    fun otherFieldsWithoutCapFlagsStayLowerCase() {
        assertEquals(false, TypingRules.fieldAllowsCaps(0x00000021))
        assertEquals(false, TypingRules.fieldAllowsCaps(0x00000002))
        assertEquals(false, TypingRules.fieldAllowsCaps(0x00000003))
    }

    @Test
    fun fieldsWithCapFlagsAllowCapitals() {
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00004001))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00002001))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00001001))
    }
}
