package com.example.waterintake.di

import com.example.waterintake.data.local.datastore.PreferencesDataStore
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import org.koin.dsl.module

/**
 * Database module containing Room database, DAO, and Settings configurations.
 * Platform-specific database builder is provided via expect/actual pattern.
 */
val databaseModule = module {

    // Room Database
    // The actual database instance is created in platform-specific modules
    // since Room requires platform-specific context (Android Context, etc.)

    // DAOs will be provided from the database instance
    // e.g., single { get<AppDatabase>().circleDao() }

    // Multiplatform Settings (key-value storage)
    // Uses platform-appropriate storage: SharedPreferences (Android), NSUserDefaults (iOS)
    // Settings() from multiplatform-settings-no-arg returns ObservableSettings
    single<ObservableSettings> { Settings() as ObservableSettings }

    // Preferences DataStore wrapper for typed access
    single { PreferencesDataStore(get()) }
}