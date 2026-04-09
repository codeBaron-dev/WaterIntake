package com.example.waterintake.presentation.mvi

/**
 * Base interface for all UI events (user intents) in the MVI architecture.
 * Events represent user actions or system events that the ViewModel should handle.
 *
 * Example:
 * ```
 * sealed class LoginEvent : UiEvent {
 *     data class EmailChanged(val email: String) : LoginEvent()
 *     data class PasswordChanged(val password: String) : LoginEvent()
 *     data object LoginClicked : LoginEvent()
 *     data object ForgotPasswordClicked : LoginEvent()
 * }
 * ```
 */
interface UiEvent
