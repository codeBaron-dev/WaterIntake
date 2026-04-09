package com.example.waterintake.di

import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Android-specific Koin module providing platform dependencies.
 */
val androidPlatformModule = module {

}

/**
 * Returns all Android platform-specific modules.
 */
fun getAndroidPlatformModules(): List<Module> = listOf(
    androidPlatformModule
)
