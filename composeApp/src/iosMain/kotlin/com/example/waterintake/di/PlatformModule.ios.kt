package com.example.waterintake.di

import com.example.waterintake.data.local.database.AppDatabase
import com.example.waterintake.data.local.database.getDatabaseBuilder
import com.example.waterintake.data.local.database.getRoomDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * iOS-specific Koin module providing platform dependencies.
 */
@ExperimentalForeignApi
val iosPlatformModule = module {
    single<AppDatabase> { getRoomDatabase(getDatabaseBuilder()) }
}

/**
 * Returns all iOS platform-specific modules.
 */
@ExperimentalForeignApi
fun getIosPlatformModules(): List<Module> = listOf(
    iosPlatformModule
)
