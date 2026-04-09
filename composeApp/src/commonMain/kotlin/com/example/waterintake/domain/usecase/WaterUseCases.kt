package com.example.waterintake.domain.usecase

import com.example.waterintake.domain.model.ValidationResult
import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.model.WaterUnit

object WaterUseCases {

    /**
     * Sum of volumeMl for all entries whose timestamp falls within [startOfDayMs, endOfDayMs].
     * Both boundaries are computed by the caller (ViewModel) using kotlinx-datetime so this
     * function remains a pure, easily testable calculation.
     */
    fun calculateTodayTotal(
        entries: List<WaterEntry>,
        startOfDayMs: Long,
        endOfDayMs: Long
    ): Double = entries
        .filter { it.timestampMs in startOfDayMs..endOfDayMs }
        .sumOf { it.volumeMl }

    /**
     * Progress toward the daily goal, clamped to [0f, 1f].
     */
    fun calculateProgress(todayTotalMl: Double, goalMl: Double): Float {
        if (goalMl <= 0.0) return 0f
        return (todayTotalMl / goalMl).coerceIn(0.0, 1.0).toFloat()
    }

    /**
     * Validates raw user input for a water volume.
     * Input is in the display unit; the caller passes the unit so the converted ML value
     * is returned directly in the Success case.
     */
    fun validateVolume(input: String, unit: WaterUnit): ValidationResult {
        val trimmed = input.trim()
        if (trimmed.isBlank()) return ValidationResult.Error("Volume cannot be empty")
        val value = trimmed.toDoubleOrNull()
            ?: return ValidationResult.Error("Please enter a valid number")
        if (value <= 0.0) return ValidationResult.Error("Volume must be greater than 0")
        val volumeMl = value * unit.mlPerUnit
        return ValidationResult.Success(volumeMl)
    }

    /**
     * Sorts entries newest-first (descending timestamp).
     */
    fun sortEntries(entries: List<WaterEntry>): List<WaterEntry> =
        entries.sortedByDescending { it.timestampMs }
}
