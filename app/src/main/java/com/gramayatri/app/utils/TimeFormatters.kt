package com.gramayatri.app.utils

import java.util.concurrent.TimeUnit

object TimeFormatters {
    fun relativeTime(nowMs: Long, timeMs: Long): String {
        val diff = (nowMs - timeMs).coerceAtLeast(0L)
        val mins = TimeUnit.MILLISECONDS.toMinutes(diff)
        if (mins < 1) return "just now"
        if (mins < 60) return "${mins} mins ago"
        val hrs = TimeUnit.MILLISECONDS.toHours(diff)
        if (hrs < 24) return "${hrs} hrs ago"
        val days = TimeUnit.MILLISECONDS.toDays(diff)
        return "${days} days ago"
    }
}

