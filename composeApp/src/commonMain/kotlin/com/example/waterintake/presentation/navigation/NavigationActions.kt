package com.example.waterintake.presentation.navigation

import androidx.navigation.NavHostController

/**
 * Centralized navigation actions for type-safe navigation.
 * Provides convenient methods for common navigation patterns.
 */
class NavigationActions(private val navController: NavHostController) {

    fun navigateToHome() {
        navController.navigate(Routes.Home) {
            popUpTo(Routes.Splash) { inclusive = true }
        }
    }

    fun navigateToLogIntake() {
        navController.navigate(Routes.LogIntake)
    }

    fun navigateToHistory() {
        navController.navigate(Routes.History)
    }

    fun navigateToDetail(entryId: Long) {
        navController.navigate(Routes.Detail(entryId))
    }

    fun navigateToSettings() {
        navController.navigate(Routes.Settings)
    }

    fun navigateBack(): Boolean = navController.popBackStack()
}
