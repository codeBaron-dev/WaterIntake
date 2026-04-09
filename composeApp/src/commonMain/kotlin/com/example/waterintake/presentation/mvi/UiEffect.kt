package com.example.waterintake.presentation.mvi

/**
 * Base interface for all UI side effects in the MVI architecture.
 * Effects are one-time events that should not be replayed on configuration changes.
 * Common uses: navigation, showing snackbars, toasts, dialogs.
 *
 * Example:
 * ```
 * sealed class LoginEffect : UiEffect {
 *     data object NavigateToHome : LoginEffect()
 *     data object NavigateToForgotPassword : LoginEffect()
 *     data class ShowSnackbar(val message: String) : LoginEffect()
 *     data class ShowError(val message: String) : LoginEffect()
 * }
 * ```
 */
interface UiEffect

/**
 * Common effects that can be reused across screens.
 */
sealed class CommonEffect : UiEffect {
    data class ShowSnackbar(val message: String) : CommonEffect()
    data class ShowToast(val message: String) : CommonEffect()
    data object NavigateBack : CommonEffect()
}
