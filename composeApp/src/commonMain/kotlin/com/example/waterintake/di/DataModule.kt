package com.example.waterintake.di

import org.koin.dsl.module

/**
 * Data module containing repository implementations and data sources.
 */
val dataModule = module {
    // Repository implementations will be registered here as features are built
    // e.g., single<CircleRepository> { CircleRepositoryImpl(get(), get()) }
}