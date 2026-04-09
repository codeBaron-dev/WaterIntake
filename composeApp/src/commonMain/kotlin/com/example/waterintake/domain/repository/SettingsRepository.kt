package com.example.waterintake.domain.repository

import com.example.waterintake.domain.model.WaterUnit
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getDailyGoalMl(): Double
    fun setDailyGoalMl(goalMl: Double)
    fun getUnit(): WaterUnit
    fun setUnit(unit: WaterUnit)
    fun isLargeText(): Boolean
    fun setLargeText(isLarge: Boolean)
    fun observeDailyGoalMl(): Flow<Double>
    fun observeUnit(): Flow<WaterUnit>
    fun observeIsLargeText(): Flow<Boolean>
}
