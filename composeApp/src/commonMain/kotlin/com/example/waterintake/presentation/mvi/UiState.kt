package com.example.waterintake.presentation.mvi

/**
 * Base interface for all UI states in the MVI architecture.
 * Each screen should have its own state class implementing this interface.
 *
 * Example:
 * ```
 * data class LoginState(
 *     val email: String = "",
 *     val password: String = "",
 *     val isLoading: Boolean = false,
 *     val error: String? = null
 * ) : UiState
 * ```
 */
interface UiState

/**
 * Common loading state wrapper that can be used across screens.
 */
sealed class LoadingState {
    data object Idle : LoadingState()
    data object Loading : LoadingState()
    data class Success<T>(val data: T) : LoadingState()
    data class Error(val message: String, val throwable: Throwable? = null) : LoadingState()
}
