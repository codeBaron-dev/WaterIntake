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
    data class Detail(val entryId: Long) : Routes

    @Serializable
    data object History : Routes

    @Serializable
    data object Settings : Routes

    @Serializable
    data object LogIntake : Routes
}
