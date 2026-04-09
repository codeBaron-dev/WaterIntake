package com.example.waterintake.di

import org.koin.dsl.module

/**
 * Domain module containing use cases for the mobile application.
 * These are mobile-specific use cases that may differ from server-side use cases.
 */
val domainModule = module {
    // Use cases will be registered here as features are built
    // e.g., factory { CreateCircleUseCase(get()) }
}