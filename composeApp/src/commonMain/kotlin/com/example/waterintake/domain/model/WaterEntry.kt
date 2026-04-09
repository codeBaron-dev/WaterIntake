package com.example.waterintake.domain.model

data class WaterEntry(
    val id: Long = 0L,
    val volumeMl: Double,
    val timestampMs: Long
)
