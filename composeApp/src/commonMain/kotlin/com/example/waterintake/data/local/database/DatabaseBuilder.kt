package com.example.waterintake.data.local.database

import androidx.room.RoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

/**
 * Database name used across all platforms.
 */
internal const val DATABASE_NAME = "water_intake.db"

/**
 * Builds and configures the Room database instance.
 *
 * This function applies common configuration to the database builder:
 * - Fallback to destructive migration on downgrade (drops all tables)
 * - Sets query coroutine context to IO dispatcher for background execution
 *
 * @param builder Platform-specific RoomDatabase.Builder instance
 * @return Configured CirclDatabase instance
 */
fun getRoomDatabase(builder: RoomDatabase.Builder<AppDatabase>): AppDatabase {
    return builder
        .fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true)
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
