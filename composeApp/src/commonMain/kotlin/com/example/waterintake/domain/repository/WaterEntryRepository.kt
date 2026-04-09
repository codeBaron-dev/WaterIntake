package com.example.waterintake.domain.repository

import com.example.waterintake.domain.model.WaterEntry
import kotlinx.coroutines.flow.Flow

interface WaterEntryRepository {
    fun getAllEntries(): Flow<List<WaterEntry>>
    fun getEntriesInRange(startMs: Long, endMs: Long): Flow<List<WaterEntry>>
    suspend fun getEntryById(id: Long): WaterEntry?
    suspend fun addEntry(volumeMl: Double, timestampMs: Long): Long
    suspend fun deleteEntry(id: Long)
}
