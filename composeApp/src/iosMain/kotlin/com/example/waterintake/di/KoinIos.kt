package com.example.waterintake.di

import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

private var koinInitialized = false

/**
 * Initialize Koin for iOS.
 * This function is safe to call multiple times - it will only initialize once.
 */
@OptIn(ExperimentalForeignApi::class)
fun initKoinIos(): KoinApplication? {
    if (koinInitialized) {
        return null
    }
    koinInitialized = true

    return startKoin {
        modules(getCommonModules() + getIosPlatformModules())
    }
}

/**
 * Alternative function name for Swift interop.
 * Swift usage: KoinIosKt.doInitKoin()
 */
fun doInitKoin() {
    initKoinIos()
}
