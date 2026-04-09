package com.example.waterintake.di

import com.example.waterintake.data.local.database.AppDatabase
import com.example.waterintake.data.local.database.dao.WaterEntryDao
import com.example.waterintake.data.local.datastore.PreferencesDataStore
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.Settings
import org.koin.dsl.module

/**
 * Database module containing Room database, DAO, and Settings configurations.
 * Platform-specific database builder is provided via expect/actual pattern.
 */
val databaseModule = module {

    single<ObservableSettings> { 
        val settings = Settings()
        settings as? ObservableSettings
            ?: throw IllegalStateException("Settings implementation does not support observation")
    }

    // Preferences DataStore wrapper for typed access
    single { PreferencesDataStore(get()) }

    // Room DAOs — AppDatabase is provided by platform-specific modules
    single<WaterEntryDao> { get<AppDatabase>().waterEntryDao() }
}
