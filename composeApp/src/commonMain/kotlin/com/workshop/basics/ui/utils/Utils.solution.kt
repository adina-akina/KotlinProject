package com.workshop.basics.ui.utils

fun getInitialsSolution(firstName: String?, lastName: String?): String {
    val first = firstName?.trim()?.getOrNull(0)?.uppercase() ?: ""
    val second = lastName?.trim()?.getOrNull(0)?.uppercase() ?: ""
    return "$first$second"
}

fun formatSessionTimeSolution(totalSeconds: Int): String {
    if (totalSeconds < 0) return "00:00"

    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60

    val mStr = minutes.toString().padStart(2, '0')
    val sStr = seconds.toString().padStart(2, '0')

    return if (hours > 0) {
        "$hours:$mStr:$sStr"
    } else {
        "$mStr:$sStr"
    }
}
