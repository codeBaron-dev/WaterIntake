package com.example.waterintake.di

import io.ktor.client.engine.*
import io.ktor.client.engine.darwin.*
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * iOS-specific Koin module providing platform dependencies.
 */
@ExperimentalForeignApi
val iosPlatformModule = module {
    // Room Database
    // e.g., single<CirclDatabase> { getRoomDatabase(getDatabaseBuilder()) }
}

/**
 * Returns all iOS platform-specific modules.
 */
@ExperimentalForeignApi
fun getIosPlatformModules(): List<Module> = listOf(
    iosPlatformModule
)
