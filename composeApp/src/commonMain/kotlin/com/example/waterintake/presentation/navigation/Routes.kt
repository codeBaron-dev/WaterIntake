package com.example.waterintake.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface Routes {

    @Serializable
    data object Splash : Routes

    @Serializable
    data object MainGraph : Routes

    @Serializable
    data object Home : Routes

    @Serializable
    data object Details : Routes

    @Serializable
    data object Settings : Routes
}