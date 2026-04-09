package com.example.waterintake.di

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Main application module that aggregates all common modules.
 */
val appModule = module {
    // App-wide singletons can be registered here
    // Example:
    // single { AppPreferences(get()) }
    // single { ConnectivityManager(get()) }
}

/**
 * Returns all common modules for the mobile application.
 * Platform-specific modules should be added via [initKoin].
 */
fun getCommonModules(): List<Module> = listOf(
    appModule,
    databaseModule,
    dataModule,
    domainModule,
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