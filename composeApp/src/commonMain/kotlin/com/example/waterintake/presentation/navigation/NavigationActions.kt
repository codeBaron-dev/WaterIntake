package com.example.waterintake.presentation.navigation

import androidx.navigation.NavHostController

/**
 * Centralized navigation actions for type-safe navigation.
 * Provides convenient methods for common navigation patterns.
 */
class NavigationActions(private val navController: NavHostController) {

    // Main navigation
    fun navigateToHome() {
        navController.navigate(Routes.Home) {
            popUpTo(Routes.Splash) { inclusive = true }
        }
    }

    fun navigateToDetail(intakeId: String) {
        navController.navigate(Routes.Details)
    }

    fun navigateToSettings() {
        navController.navigate(Routes.Settings)
    }

    // Utility
    fun navigateBack(): Boolean {
        return navController.popBackStack()
    }
}
