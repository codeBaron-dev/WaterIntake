package com.example.waterintake.di

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Returns all common modules for the mobile application.
 * Platform-specific modules should be added via [initKoin].
 */
fun getCommonModules(): List<Module> = listOf(
    databaseModule,
    dataModule,
    viewModelModule
)

/**
 * Initialize Koin for the mobile application.
 *
 * @param platformModules Platform-specific modules (Android or iOS)
 * @param appDeclaration Additional Koin configuration
 */
fun initKoin(
    platformModules: List<Module> = emptyList(),
    appDeclaration: KoinApplication.() -> Unit = {}
): KoinApplication {
    return startKoin {
        appDeclaration()
        modules(getCommonModules() + platformModules)
    }
}