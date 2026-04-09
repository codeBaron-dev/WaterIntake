package com.example.waterintake.presentation.screens.splash

import com.example.waterintake.data.local.datastore.PreferencesDataStore
import com.example.waterintake.presentation.mvi.BaseViewModel
import com.example.waterintake.presentation.mvi.UiEffect
import com.example.waterintake.presentation.mvi.UiEvent
import com.example.waterintake.presentation.mvi.UiState
import kotlinx.coroutines.delay

// State
data class SplashState(
    val isLoading: Boolean = true
) : UiState

// Events
sealed interface SplashEvent : UiEvent {
    data object CheckAuthStatus : SplashEvent
}

// Effects
sealed interface SplashEffect : UiEffect {
    data object NavigateToHome : SplashEffect
}

class SplashViewModel(
    private val preferencesDataStore: PreferencesDataStore
) : BaseViewModel<SplashState, SplashEvent, SplashEffect>(SplashState()) {

    companion object {
        private const val SPLASH_DELAY_MS = 3000L
    }

    init {
        onEvent(SplashEvent.CheckAuthStatus)
    }

    override fun handleEvent(event: SplashEvent) {
        when (event) {
            is SplashEvent.CheckAuthStatus -> checkAuthenticationStatus()
        }
    }

    private fun checkAuthenticationStatus() {
        launch {
            // Minimum splash duration for branding
            delay(SPLASH_DELAY_MS)
            sendEffect(SplashEffect.NavigateToHome)
        }
    }
}
