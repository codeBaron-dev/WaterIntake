package com.example.waterintake.di

import com.example.waterintake.presentation.screens.detail.DetailViewModel
import com.example.waterintake.presentation.screens.history.HistoryViewModel
import com.example.waterintake.presentation.screens.home.HomeViewModel
import com.example.waterintake.presentation.screens.logintake.LogIntakeViewModel
import com.example.waterintake.presentation.screens.settings.SettingsViewModel
import com.example.waterintake.presentation.screens.splash.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * ViewModel module containing all screen ViewModels.
 * Using Koin's viewModelOf for automatic ViewModel scoping.
 */
val viewModelModule = module {
    viewModelOf(::SplashViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::LogIntakeViewModel)
    viewModelOf(::HistoryViewModel)
    viewModelOf(::DetailViewModel)
    viewModelOf(::SettingsViewModel)
}
