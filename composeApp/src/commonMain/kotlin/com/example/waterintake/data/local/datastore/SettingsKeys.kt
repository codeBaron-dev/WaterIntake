package com.example.waterintake.data.local.datastore

/**
 * Centralized storage for all Settings keys used in the application.
 * Using constants ensures type safety and prevents key duplication.
 */
object SettingsKeys {
    const val USER_ID = "user_id"

    // User Preferences
    const val THEME_MODE = "theme_mode"
    const val LANGUAGE = "language"
    const val NOTIFICATIONS_ENABLED = "notifications_enabled"
    const val BIOMETRIC_ENABLED = "biometric_enabled"

    // App State
    const val LAST_SYNC_TIMESTAMP = "last_sync_timestamp"
    const val APP_VERSION = "app_version"
    const val FIRST_LAUNCH = "first_launch"
}
