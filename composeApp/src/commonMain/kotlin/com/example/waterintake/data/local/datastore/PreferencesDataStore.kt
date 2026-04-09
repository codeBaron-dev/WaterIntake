package com.example.waterintake.data.local.datastore

import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.coroutines.FlowSettings
import com.russhwolf.settings.coroutines.toFlowSettings
import com.russhwolf.settings.get
import com.russhwolf.settings.set
import kotlinx.coroutines.flow.Flow

/**
 * A wrapper around [ObservableSettings] that provides typed access to app preferences.
 *
 * This class provides:
 * - Type-safe getters and setters for common preference types
 * - Flow-based reactive access via [FlowSettings]
 * - Centralized preference management
 *
 * @param settings The underlying [ObservableSettings] instance (platform-specific)
 */
@OptIn(ExperimentalSettingsApi::class)
class PreferencesDataStore(
    private val settings: ObservableSettings
) {
    private val flowSettings: FlowSettings = settings.toFlowSettings()

    var userId: String?
        get() = settings[SettingsKeys.USER_ID]
        set(value) { settings[SettingsKeys.USER_ID] = value }

    // ==================== User Preferences ====================

    var themeMode: String
        get() = settings[SettingsKeys.THEME_MODE, "system"]
        set(value) { settings[SettingsKeys.THEME_MODE] = value }

    fun observeThemeMode(): Flow<String> =
        flowSettings.getStringFlow(SettingsKeys.THEME_MODE, "system")

    var language: String
        get() = settings[SettingsKeys.LANGUAGE, "en"]
        set(value) { settings[SettingsKeys.LANGUAGE] = value }

    var notificationsEnabled: Boolean
        get() = settings[SettingsKeys.NOTIFICATIONS_ENABLED, true]
        set(value) { settings[SettingsKeys.NOTIFICATIONS_ENABLED] = value }

    fun observeNotificationsEnabled(): Flow<Boolean> =
        flowSettings.getBooleanFlow(SettingsKeys.NOTIFICATIONS_ENABLED, true)

    var biometricEnabled: Boolean
        get() = settings[SettingsKeys.BIOMETRIC_ENABLED, false]
        set(value) { settings[SettingsKeys.BIOMETRIC_ENABLED] = value }

    // ==================== App State ====================

    var lastSyncTimestamp: Long
        get() = settings[SettingsKeys.LAST_SYNC_TIMESTAMP, 0L]
        set(value) { settings[SettingsKeys.LAST_SYNC_TIMESTAMP] = value }

    var appVersion: String?
        get() = settings[SettingsKeys.APP_VERSION]
        set(value) { settings[SettingsKeys.APP_VERSION] = value }

    var isFirstLaunch: Boolean
        get() = settings[SettingsKeys.FIRST_LAUNCH, true]
        set(value) { settings[SettingsKeys.FIRST_LAUNCH] = value }

    // ==================== Water Intake Settings ====================

    var dailyGoalMl: Double
        get() = settings[SettingsKeys.DAILY_GOAL_ML, 2000.0]
        set(value) { settings[SettingsKeys.DAILY_GOAL_ML] = value }

    fun observeDailyGoalMl(): Flow<Double> =
        flowSettings.getDoubleFlow(SettingsKeys.DAILY_GOAL_ML, 2000.0)

    var waterUnit: String
        get() = settings[SettingsKeys.WATER_UNIT, "ML"]
        set(value) { settings[SettingsKeys.WATER_UNIT] = value }

    fun observeWaterUnit(): Flow<String> =
        flowSettings.getStringFlow(SettingsKeys.WATER_UNIT, "ML")

    var isLargeText: Boolean
        get() = settings[SettingsKeys.LARGE_TEXT, false]
        set(value) { settings[SettingsKeys.LARGE_TEXT] = value }

    fun observeIsLargeText(): Flow<Boolean> =
        flowSettings.getBooleanFlow(SettingsKeys.LARGE_TEXT, false)

    // ==================== Utility Methods ====================

    /**
     * Clears all stored preferences.
     * Use with caution - this will reset all user settings.
     */
    fun clearAll() {
        settings.clear()
    }
}


//USAGE
/*
*  // Inject via Koin
  val preferences: PreferencesDataStore by inject()

  // Store/retrieve values
  preferences.accessToken = "your_token"
  preferences.isLoggedIn = true
  val theme = preferences.themeMode

  // Observe changes reactively
  preferences.observeThemeMode().collect { theme ->
      // React to theme changes
  }

  // Clear on logout
  preferences.clearAuthData()  */