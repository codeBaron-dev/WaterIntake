package com.example.waterintake.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.waterintake.presentation.screens.detail.DetailScreen
import com.example.waterintake.presentation.screens.history.HistoryScreen
import com.example.waterintake.presentation.screens.home.HomeScreen
import com.example.waterintake.presentation.screens.logintake.LogIntakeScreen
import com.example.waterintake.presentation.screens.settings.SettingsScreen
import com.example.waterintake.presentation.screens.splash.SplashScreen


private const val TRANSITION_DURATION = 300

@Composable
fun AppNavigationHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: Routes = Routes.Splash
) {
    val navigationActions = remember(navController) { NavigationActions(navController) }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(TRANSITION_DURATION)) +
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(TRANSITION_DURATION)
                    )
        },
        exitTransition = {
            fadeOut(animationSpec = tween(TRANSITION_DURATION)) +
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(TRANSITION_DURATION)
                    )
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(TRANSITION_DURATION)) +
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(TRANSITION_DURATION)
                    )
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(TRANSITION_DURATION)) +
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(TRANSITION_DURATION)
                    )
        }
    ) {
        // Splash Screen
        composable<Routes.Splash> {
            SplashScreen(
                onNavigateToHome = navigationActions::navigateToHome
            )
        }

        // Main Navigation Graph
        navigation<Routes.MainGraph>(startDestination = Routes.Home) {

            composable<Routes.Home> {
                HomeScreen(
                    onNavigateToLogIntake = navigationActions::navigateToLogIntake,
                    onNavigateToHistory = navigationActions::navigateToHistory,
                    onNavigateToSettings = navigationActions::navigateToSettings
                )
            }

            composable<Routes.LogIntake> {
                LogIntakeScreen(
                    onNavigateBack = { navigationActions.navigateBack() }
                )
            }

            composable<Routes.History> {
                HistoryScreen(
                    onNavigateToDetail = navigationActions::navigateToDetail,
                    onNavigateBack = { navigationActions.navigateBack() }
                )
            }

            composable<Routes.Detail> { backStackEntry ->
                val route = backStackEntry.toRoute<Routes.Detail>()
                DetailScreen(
                    entryId = route.entryId,
                    onNavigateBack = { navigationActions.navigateBack() }
                )
            }

            composable<Routes.Settings> {
                SettingsScreen(
                    onNavigateBack = { navigationActions.navigateBack() }
                )
            }
        }
    }
}
