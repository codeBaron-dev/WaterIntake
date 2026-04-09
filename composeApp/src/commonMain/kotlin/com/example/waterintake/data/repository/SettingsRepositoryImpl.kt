package com.example.waterintake.data.repository

import com.example.waterintake.data.local.datastore.PreferencesDataStore
import com.example.waterintake.domain.model.WaterUnit
import com.example.waterintake.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementation of [SettingsRepository] that manages user preferences and settings.
 *
 * This class serves as a concrete implementation for handling application-specific settings,
 * leveraging [PreferencesDataStore] for persistent storage. it provides methods to get, set,
 * and observe changes for the daily water intake goal, measurement units, and UI display preferences.
 *
 * @property prefs The data store instance used for persisting and retrieving user preferences.
 */
class SettingsRepositoryImpl(
    private val prefs: PreferencesDataStore
) : SettingsRepository {

    override fun getDailyGoalMl(): Double = prefs.dailyGoalMl
    override fun setDailyGoalMl(goalMl: Double) { prefs.dailyGoalMl = goalMl }

    override fun getUnit(): WaterUnit = try {
        WaterUnit.valueOf(prefs.waterUnit)
    } catch (e: Exception) {
        WaterUnit.ML
    }

    override fun setUnit(unit: WaterUnit) { prefs.waterUnit = unit.name }

    override fun isLargeText(): Boolean = prefs.isLargeText
    override fun setLargeText(isLarge: Boolean) { prefs.isLargeText = isLarge }

    override fun observeDailyGoalMl(): Flow<Double> = prefs.observeDailyGoalMl()

    override fun observeUnit(): Flow<WaterUnit> =
        prefs.observeWaterUnit().map { unitName ->
            try {
                WaterUnit.valueOf(unitName)
            } catch (e: Exception) {
                WaterUnit.ML
            }
        }

    override fun observeIsLargeText(): Flow<Boolean> = prefs.observeIsLargeText()
}
