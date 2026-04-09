package com.example.waterintake.presentation.util

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

object DateFormatter {

    /**
     * Formats a timestamp in milliseconds into a human-readable string including the date and time.
     * Example output: "Oct 27, 2023 · 2:30 PM"
     *
     * @param timestampMs The epoch time in milliseconds to be formatted.
     * @return A formatted string representing the date and time in the system's current time zone.
     */
    fun formatTimestamp(timestampMs: Long): String {
        val instant = Instant.fromEpochMilliseconds(timestampMs)
        val dt = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val month = dt.month.name.take(3).lowercase().replaceFirstChar { it.uppercase() }
        val time = formatTime(dt.hour, dt.minute)
        return "$month ${dt.day}, ${dt.year} · $time"
    }

    fun formatDate(timestampMs: Long): String {
        val instant = Instant.fromEpochMilliseconds(timestampMs)
        val dt = instant.toLocalDateTime(TimeZone.currentSystemDefault())
        val month = dt.month.name.take(3).lowercase().replaceFirstChar { it.uppercase() }
        return "$month ${dt.day}, ${dt.year}"
    }

    /**
     * Formats the given hour and minute into a 12-hour clock format string with
     */
    private fun formatTime(hour: Int, minute: Int): String {
        val amPm = if (hour < 12) "AM" else "PM"
        val displayHour = when {
            hour == 0 -> 12
            hour > 12 -> hour - 12
            else -> hour
        }
        return "$displayHour:${minute.toString().padStart(2, '0')} $amPm"
    }
}
