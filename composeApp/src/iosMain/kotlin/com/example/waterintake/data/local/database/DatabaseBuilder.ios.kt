package com.example.waterintake.data.local.database

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import platform.Foundation.NSHomeDirectory

/**
 * Creates an iOS-specific Room database builder.
 *
 * The database file is stored in the app's Documents directory,
 * which persists across app updates and is included in iCloud backups.
 *
 * BundledSQLiteDriver is required on iOS — unlike Android, there is no
 * platform-provided SQLite driver, so Room will throw at build time without it.
 *
 * @return RoomDatabase.Builder configured for iOS
 */
fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val dbFilePath = NSHomeDirectory() + "/Documents/$DATABASE_NAME"
    return Room.databaseBuilder<AppDatabase>(
        name = dbFilePath
    ).setDriver(BundledSQLiteDriver())
}
