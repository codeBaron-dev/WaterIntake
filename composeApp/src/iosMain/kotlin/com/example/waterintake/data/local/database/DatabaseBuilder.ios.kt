package com.example.waterintake.data.local.database

import androidx.room.Room
import androidx.room.RoomDatabase
import platform.Foundation.NSHomeDirectory

/**
 * Creates an iOS-specific Room database builder.
 *
 * The database file is stored in the app's Documents directory,
 * which persists across app updates and is included in iCloud backups.
 *
 * @return RoomDatabase.Builder configured for iOS
 */
fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val dbFilePath = NSHomeDirectory() + "/Documents/$DATABASE_NAME"
    return Room.databaseBuilder<AppDatabase>(
        name = dbFilePath
    )
}
