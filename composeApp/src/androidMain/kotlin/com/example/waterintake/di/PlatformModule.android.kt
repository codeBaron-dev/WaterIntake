package com.example.waterintake.di

import com.example.waterintake.data.local.database.AppDatabase
import com.example.waterintake.data.local.database.getDatabaseBuilder
import com.example.waterintake.data.local.database.getRoomDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Android-specific Koin module providing platform dependencies.
 */
val androidPlatformModule = module {
    single<AppDatabase> { getRoomDatabase(getDatabaseBuilder(androidContext())) }
}

/**
 * Returns all Android platform-specific modules.
 */
fun getAndroidPlatformModules(): List<Module> = listOf(
    androidPlatformModule
)
