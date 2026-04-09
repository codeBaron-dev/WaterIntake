package com.example.waterintake.data.local.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_entries")
data class WaterEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "volume_ml")
    val volumeMl: Double,
    @ColumnInfo(name = "timestamp_ms")
    val timestampMs: Long
)
