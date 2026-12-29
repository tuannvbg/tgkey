package vn.tkey.ime

import kotlin.test.Test
import kotlin.test.assertEquals

class FieldCapsTest {
    @Test
    fun fieldsWithoutCapFlagsStayLowerCase() {
        assertEquals(false, TypingRules.fieldAllowsCaps(0x00000001))
        assertEquals(false, TypingRules.fieldAllowsCaps(0x00000021))
    }

    @Test
    fun fieldsWithCapFlagsAllowCapitals() {
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00004001))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00002001))
        assertEquals(true, TypingRules.fieldAllowsCaps(0x00001001))
    }
}
