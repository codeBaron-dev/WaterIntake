package com.example.waterintake.domain

import com.example.waterintake.domain.model.ValidationResult
import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.usecase.WaterUseCases
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class WaterUseCasesTest {

    // ── calculateTodayTotal ────────────────────────────────────────────────

    @Test
    fun `calculateTodayTotal returns 0 for empty list`() {
        val result = WaterUseCases.calculateTodayTotal(emptyList(), 0L, 1000L)
        assertEquals(0.0, result)
    }

    @Test
    fun `calculateTodayTotal sums entries within range`() {
        val entries = listOf(
            WaterEntry(id = 1, volumeMl = 250.0, timestampMs = 500L),
            WaterEntry(id = 2, volumeMl = 300.0, timestampMs = 700L)
        )
        val result = WaterUseCases.calculateTodayTotal(entries, startOfDayMs = 0L, endOfDayMs = 1000L)
        assertEquals(550.0, result)
    }

    @Test
    fun `calculateTodayTotal excludes entries outside range`() {
        val entries = listOf(
            WaterEntry(id = 1, volumeMl = 250.0, timestampMs = 500L),   // in range
            WaterEntry(id = 2, volumeMl = 300.0, timestampMs = 2000L),  // outside range
            WaterEntry(id = 3, volumeMl = 100.0, timestampMs = -100L)   // before range
        )
        val result = WaterUseCases.calculateTodayTotal(entries, startOfDayMs = 0L, endOfDayMs = 1000L)
        assertEquals(250.0, result)
    }

    @Test
    fun `calculateTodayTotal includes entries exactly on boundaries`() {
        val entries = listOf(
            WaterEntry(id = 1, volumeMl = 100.0, timestampMs = 0L),     // exactly at start
            WaterEntry(id = 2, volumeMl = 200.0, timestampMs = 1000L)   // exactly at end
        )
        val result = WaterUseCases.calculateTodayTotal(entries, startOfDayMs = 0L, endOfDayMs = 1000L)
        assertEquals(300.0, result)
    }

    // ── calculateProgress ─────────────────────────────────────────────────

    @Test
    fun `calculateProgress returns 0 when goal is 0`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 500.0, goalMl = 0.0)
        assertEquals(0f, result)
    }

    @Test
    fun `calculateProgress returns 0 when goal is negative`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 500.0, goalMl = -100.0)
        assertEquals(0f, result)
    }

    @Test
    fun `calculateProgress returns 0 when total is 0`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 0.0, goalMl = 2000.0)
        assertEquals(0f, result)
    }

    @Test
    fun `calculateProgress returns 0_5 at half goal`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 1000.0, goalMl = 2000.0)
        assertEquals(0.5f, result)
    }

    @Test
    fun `calculateProgress returns 1 at exactly goal`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 2000.0, goalMl = 2000.0)
        assertEquals(1f, result)
    }

    @Test
    fun `calculateProgress clamps to 1 when exceeding goal`() {
        val result = WaterUseCases.calculateProgress(todayTotalMl = 3000.0, goalMl = 2000.0)
        assertEquals(1f, result)
    }

    // ── validateVolume ────────────────────────────────────────────────────

    @Test
    fun `validateVolume returns Error for blank input`() {
        val result = WaterUseCases.validateVolume("   ", WaterUnit.ML)
        assertIs<ValidationResult.Error>(result)
    }

    @Test
    fun `validateVolume returns Error for empty string`() {
        val result = WaterUseCases.validateVolume("", WaterUnit.ML)
        assertIs<ValidationResult.Error>(result)
    }

    @Test
    fun `validateVolume returns Error for non-numeric input`() {
        val result = WaterUseCases.validateVolume("abc", WaterUnit.ML)
        assertIs<ValidationResult.Error>(result)
    }

    @Test
    fun `validateVolume returns Error for zero`() {
        val result = WaterUseCases.validateVolume("0", WaterUnit.ML)
        assertIs<ValidationResult.Error>(result)
    }

    @Test
    fun `validateVolume returns Error for negative value`() {
        val result = WaterUseCases.validateVolume("-100", WaterUnit.ML)
        assertIs<ValidationResult.Error>(result)
    }

    @Test
    fun `validateVolume returns Success for valid ML input`() {
        val result = WaterUseCases.validateVolume("250", WaterUnit.ML)
        assertIs<ValidationResult.Success>(result)
        assertEquals(250.0, result.volumeMl)
    }

    @Test
    fun `validateVolume converts OZ to ML correctly`() {
        val result = WaterUseCases.validateVolume("1", WaterUnit.OZ)
        assertIs<ValidationResult.Success>(result)
        assertEquals(29.5735, result.volumeMl, absoluteTolerance = 0.001)
    }

    @Test
    fun `validateVolume trims whitespace before parsing`() {
        val result = WaterUseCases.validateVolume("  300  ", WaterUnit.ML)
        assertIs<ValidationResult.Success>(result)
        assertEquals(300.0, result.volumeMl)
    }

    // ── sortEntries ───────────────────────────────────────────────────────

    @Test
    fun `sortEntries returns empty list for empty input`() {
        val result = WaterUseCases.sortEntries(emptyList())
        assertTrue(result.isEmpty())
    }

    @Test
    fun `sortEntries returns single entry unchanged`() {
        val entry = WaterEntry(id = 1, volumeMl = 250.0, timestampMs = 1000L)
        val result = WaterUseCases.sortEntries(listOf(entry))
        assertEquals(listOf(entry), result)
    }

    @Test
    fun `sortEntries orders entries newest first`() {
        val older = WaterEntry(id = 1, volumeMl = 250.0, timestampMs = 1000L)
        val newer = WaterEntry(id = 2, volumeMl = 300.0, timestampMs = 2000L)
        val result = WaterUseCases.sortEntries(listOf(older, newer))
        assertEquals(listOf(newer, older), result)
    }

    @Test
    fun `sortEntries already-sorted input stays sorted`() {
        val entries = listOf(
            WaterEntry(id = 3, volumeMl = 300.0, timestampMs = 3000L),
            WaterEntry(id = 2, volumeMl = 200.0, timestampMs = 2000L),
            WaterEntry(id = 1, volumeMl = 100.0, timestampMs = 1000L)
        )
        val result = WaterUseCases.sortEntries(entries)
        assertEquals(entries, result)
    }
}

// Helper for Double equality with tolerance
private fun assertEquals(expected: Double, actual: Double, absoluteTolerance: Double) {
    assertTrue(
        kotlin.math.abs(expected - actual) <= absoluteTolerance,
        "Expected $expected but was $actual (tolerance: $absoluteTolerance)"
    )
}
