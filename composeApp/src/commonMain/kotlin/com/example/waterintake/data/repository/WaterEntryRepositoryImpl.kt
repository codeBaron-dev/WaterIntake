package com.example.waterintake.data.repository

import com.example.waterintake.data.local.database.dao.WaterEntryDao
import com.example.waterintake.data.local.database.entity.WaterEntryEntity
import com.example.waterintake.data.local.database.mapper.toDomain
import com.example.waterintake.domain.model.WaterEntry
import com.example.waterintake.domain.repository.WaterEntryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementation of [WaterEntryRepository] that provides access to water intake records
 * using a local [WaterEntryDao].
 *
 * This class handles the mapping between database entities and domain models,
 * ensuring that the domain layer remains decoupled from the data source.
 *
 * @property dao The Data Access Object used for performing database operations.
 */
class WaterEntryRepositoryImpl(
    private val dao: WaterEntryDao
) : WaterEntryRepository {

    override fun getAllEntries(): Flow<List<WaterEntry>> =
        dao.getAllEntries().map { list -> list.map { it.toDomain() } }

    override fun getEntriesInRange(startMs: Long, endMs: Long): Flow<List<WaterEntry>> =
        dao.getEntriesInRange(startMs, endMs).map { list -> list.map { it.toDomain() } }

    override suspend fun getEntryById(id: Long): WaterEntry? =
        dao.getEntryById(id)?.toDomain()

    override suspend fun addEntry(volumeMl: Double, timestampMs: Long): Long =
        dao.insertEntry(WaterEntryEntity(volumeMl = volumeMl, timestampMs = timestampMs))

    override suspend fun deleteEntry(id: Long) = dao.deleteEntryById(id)
}
