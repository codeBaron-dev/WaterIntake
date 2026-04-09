package com.example.waterintake.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf

/**
 * Enum representing the three typography scale categories
 */
enum class TypographyScale {
    COMPACT,    // Phones - smallest font sizes
    MEDIUM,     // Small tablets, foldables - medium font sizes
    EXPANDED    // Large tablets, desktops - largest font sizes
}

/**
 * CompositionLocal to provide current typography scale throughout the app
 */
val LocalTypographyScale = compositionLocalOf { TypographyScale.COMPACT }

/**
 * Determines the appropriate typography scale based on screen width.
 * Uses standard breakpoints: < 600dp = Compact, 600-840dp = Medium, > 840dp = Expanded
 */
@Composable
expect fun currentTypographyScale(): TypographyScale

/**
 * Provider composable that makes typography scale available to children
 */
@Composable
fun ProvideAdaptiveTypography(
    content: @Composable () -> Unit
) {
    val typographyScale = currentTypographyScale()

    CompositionLocalProvider(LocalTypographyScale provides typographyScale) {
        content()
    }
}
