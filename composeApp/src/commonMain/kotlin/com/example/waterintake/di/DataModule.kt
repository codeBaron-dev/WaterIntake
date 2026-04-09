package com.example.waterintake.di

import com.example.waterintake.data.repository.SettingsRepositoryImpl
import com.example.waterintake.data.repository.WaterEntryRepositoryImpl
import com.example.waterintake.domain.repository.SettingsRepository
import com.example.waterintake.domain.repository.WaterEntryRepository
import org.koin.dsl.module

/**
 * Data module containing repository implementations and data sources.
 */
val dataModule = module {
    single<WaterEntryRepository> { WaterEntryRepositoryImpl(get()) }
    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
}
