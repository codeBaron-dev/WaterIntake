package com.example.waterintake.domain.util

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

object DateUtils {

    /** Milliseconds at midnight (start) for today in the device's local timezone. */
    fun startOfTodayMs(): Long {
        val tz = TimeZone.currentSystemDefault()
        val today = Clock.System.now().toLocalDateTime(tz).date
        return today.atStartOfDayIn(tz).toEpochMilliseconds()
    }

    /** Milliseconds at 23:59:59.999 today (end of today). */
    fun endOfTodayMs(): Long {
        val tz = TimeZone.currentSystemDefault()
        val today = Clock.System.now().toLocalDateTime(tz).date
        val startOfTomorrow = today.plus(1, DateTimeUnit.DAY).atStartOfDayIn(tz).toEpochMilliseconds()
        return startOfTomorrow - 1L
    }

    /** Current epoch milliseconds. */
    fun nowMs(): Long = Clock.System.now().toEpochMilliseconds()
}
