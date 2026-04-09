package com.example.waterintake.presentation

import android.app.Application
import com.example.waterintake.di.getAndroidPlatformModules
import com.example.waterintake.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.logger.Level

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(
            platformModules = getAndroidPlatformModules()
        ) {
            androidLogger(Level.DEBUG)
            androidContext(this@App)
        }
    }
}