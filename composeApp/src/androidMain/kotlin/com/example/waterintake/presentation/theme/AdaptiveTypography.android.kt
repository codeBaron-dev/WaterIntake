package com.example.waterintake.presentation.theme

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Android implementation using Material3 Adaptive API
 */
@Composable
actual fun currentTypographyScale(): TypographyScale {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val widthSizeClass = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass

    return when (widthSizeClass) {
        WindowWidthSizeClass.COMPACT -> TypographyScale.COMPACT
        WindowWidthSizeClass.MEDIUM -> TypographyScale.MEDIUM
        WindowWidthSizeClass.EXPANDED -> TypographyScale.EXPANDED
        else -> TypographyScale.COMPACT
    }
}
