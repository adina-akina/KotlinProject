package com.workshop.basics.ui.utils

fun getInitials(firstName: String?, lastName: String?): String {
    // 🧠 MISSION 1: Write a function to generate initials
    // Hint: Use firstName?.getOrNull(0) and lastName?.getOrNull(0)
    // Hint: Use .uppercase()
    // Goal: Pass the 'testGetInitials' test suite
    return ""
}

fun formatSessionTime(totalSeconds: Int): String {
    // 🧠 MISSION 2: Write a function to format seconds into "MM:SS" or "H:MM:SS"
    // Hint: Kotlin uses / for integer division and % for modulo
    // Hint: Use .toString().padStart(2, '0') for padding
    // Goal: Pass the 'testFormatSessionTime' test suite
    return "00:00"
}
