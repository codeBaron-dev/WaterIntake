package com.example.waterintake.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.waterintake.data.local.database.entity.WaterEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterEntryDao {

    @Query("SELECT * FROM water_entries ORDER BY timestamp_ms DESC")
    fun getAllEntries(): Flow<List<WaterEntryEntity>>

    @Query("SELECT * FROM water_entries WHERE timestamp_ms BETWEEN :startMs AND :endMs ORDER BY timestamp_ms DESC")
    fun getEntriesInRange(startMs: Long, endMs: Long): Flow<List<WaterEntryEntity>>

    @Query("SELECT * FROM water_entries WHERE id = :id LIMIT 1")
    suspend fun getEntryById(id: Long): WaterEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: WaterEntryEntity): Long

    @Query("DELETE FROM water_entries WHERE id = :id")
    suspend fun deleteEntryById(id: Long)
}
