package com.example.waterintake

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.waterintake.presentation.navigation.AppNavigationHost
import com.example.waterintake.presentation.theme.AppTheme
import com.example.waterintake.presentation.theme.LocalToggleTheme
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.KoinContext

import waterintake.composeapp.generated.resources.Res
import waterintake.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    val systemDarkTheme = isSystemInDarkTheme()

    // Track if user has manually overridden the theme
    var userThemeOverride by remember { mutableStateOf<Boolean?>(null) }

    // Use user override if set, otherwise follow system
    val isDarkTheme = userThemeOverride ?: systemDarkTheme

    val toggleTheme: () -> Unit = {
        userThemeOverride = !isDarkTheme
    }

    // KoinContext provides LocalKoinApplication to the Compose tree.
    // Required on iOS (koin-android handles this automatically on Android via the Activity).
    KoinContext {
        CompositionLocalProvider(LocalToggleTheme provides toggleTheme) {
            AppTheme(darkTheme = isDarkTheme, animateColors = false) {
                AppNavigationHost()
            }
        }
    }
}