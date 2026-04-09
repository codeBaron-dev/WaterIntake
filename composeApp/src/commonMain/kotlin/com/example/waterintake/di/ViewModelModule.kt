package com.example.waterintake.di

import com.example.waterintake.presentation.screens.splash.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * ViewModel module containing all screen ViewModels.
 * Using Koin's viewModelOf for automatic ViewModel scoping.
 */
val viewModelModule = module {

    // Splash ViewModel
    viewModelOf(::SplashViewModel)
}