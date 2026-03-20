package com.workshop.basics.utils

import com.workshop.basics.ui.utils.formatSessionTime
import com.workshop.basics.ui.utils.getInitials
import kotlin.test.Test
import kotlin.test.assertEquals

class UtilsTest {

    @Test
    fun testGetInitials() {
        assertEquals("VM", getInitials("Vivek", "Modi"))
        assertEquals("V", getInitials("Vivek", null))
        assertEquals("V", getInitials("Vivek", ""))
        assertEquals("V", getInitials("Vivek", " "))

        assertEquals("M", getInitials(null, "Modi"))
        assertEquals("M", getInitials("", "Modi"))
        assertEquals("M", getInitials(" ", "Modi"))
    }
    @Test
    fun testFormatSessionTime() {
        assertEquals("00:00", formatSessionTime(0))
        assertEquals("00:09", formatSessionTime(9))
        assertEquals("00:59", formatSessionTime(59))
        assertEquals("01:00", formatSessionTime(60))
        assertEquals("02:05", formatSessionTime(125))
        assertEquals("59:59", formatSessionTime(3599))
        assertEquals("01:00:00", formatSessionTime(3600))
        assertEquals("01:01:05", formatSessionTime(3665))
        assertEquals("10:00:00", formatSessionTime(36000))
    }

}