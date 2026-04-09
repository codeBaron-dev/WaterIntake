package com.example.waterintake.data.local.database.mapper

import com.example.waterintake.data.local.database.entity.WaterEntryEntity
import com.example.waterintake.domain.model.WaterEntry

fun WaterEntryEntity.toDomain(): WaterEntry = WaterEntry(
    id = id,
    volumeMl = volumeMl,
    timestampMs = timestampMs
)

fun WaterEntry.toEntity(): WaterEntryEntity = WaterEntryEntity(
    id = id,
    volumeMl = volumeMl,
    timestampMs = timestampMs
)
