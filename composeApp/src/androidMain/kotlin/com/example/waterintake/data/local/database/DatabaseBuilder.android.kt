package com.example.waterintake.data.local.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Creates an Android-specific Room database builder.
 *
 * Uses the application context to determine the database file path
 * in the app's private database directory.
 *
 * @param context Android application context
 * @return RoomDatabase.Builder configured for Android
 */
fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<AppDatabase> {
    val dbFile = context.getDatabasePath(DATABASE_NAME)
    return Room.databaseBuilder<AppDatabase>(
        context = context.applicationContext,
        name = dbFile.absolutePath
    )
}
