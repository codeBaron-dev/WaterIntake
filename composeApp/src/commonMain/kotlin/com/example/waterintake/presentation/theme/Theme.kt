package com.example.waterintake.presentation.theme

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    animateColors: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (animateColors) {
        val transition = updateTransition(targetState = darkTheme, label = "themeTransition")
        animateColorScheme(
            transition = transition,
            lightColors = lightScheme,
            darkColors = darkScheme
        )
    } else {
        if (darkTheme) darkScheme else lightScheme
    }

    CompositionLocalProvider(LocalIsDarkTheme provides darkTheme) {
        ProvideAdaptiveTypography {
            val fontSizes = AdaptiveFontSizes.Companion.fromScale(LocalTypographyScale.current)
            MaterialTheme(
                colorScheme = colorScheme,
                typography = appTypography(fontSizes),
                content = content
            )
        }
    }
}

@Composable
private fun animateColorScheme(
    transition: Transition<Boolean>,
    lightColors: ColorScheme,
    darkColors: ColorScheme
): ColorScheme {
    val spec = tween<Color>(durationMillis = 500, easing = FastOutSlowInEasing)

    val primary by transition.animateColor(label = "primary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.primary else lightColors.primary }
    val onPrimary by transition.animateColor(label = "onPrimary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onPrimary else lightColors.onPrimary }
    val primaryContainer by transition.animateColor(label = "primaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.primaryContainer else lightColors.primaryContainer }
    val onPrimaryContainer by transition.animateColor(label = "onPrimaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onPrimaryContainer else lightColors.onPrimaryContainer }
    val secondary by transition.animateColor(label = "secondary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.secondary else lightColors.secondary }
    val onSecondary by transition.animateColor(label = "onSecondary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onSecondary else lightColors.onSecondary }
    val secondaryContainer by transition.animateColor(label = "secondaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.secondaryContainer else lightColors.secondaryContainer }
    val onSecondaryContainer by transition.animateColor(label = "onSecondaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onSecondaryContainer else lightColors.onSecondaryContainer }
    val tertiary by transition.animateColor(label = "tertiary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.tertiary else lightColors.tertiary }
    val onTertiary by transition.animateColor(label = "onTertiary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onTertiary else lightColors.onTertiary }
    val tertiaryContainer by transition.animateColor(label = "tertiaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.tertiaryContainer else lightColors.tertiaryContainer }
    val onTertiaryContainer by transition.animateColor(label = "onTertiaryContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onTertiaryContainer else lightColors.onTertiaryContainer }
    val error by transition.animateColor(label = "error",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.error else lightColors.error }
    val onError by transition.animateColor(label = "onError",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onError else lightColors.onError }
    val errorContainer by transition.animateColor(label = "errorContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.errorContainer else lightColors.errorContainer }
    val onErrorContainer by transition.animateColor(label = "onErrorContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onErrorContainer else lightColors.onErrorContainer }
    val background by transition.animateColor(label = "background",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.background else lightColors.background }
    val onBackground by transition.animateColor(label = "onBackground",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onBackground else lightColors.onBackground }
    val surface by transition.animateColor(label = "surface",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surface else lightColors.surface }
    val onSurface by transition.animateColor(label = "onSurface",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onSurface else lightColors.onSurface }
    val surfaceVariant by transition.animateColor(label = "surfaceVariant",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceVariant else lightColors.surfaceVariant }
    val onSurfaceVariant by transition.animateColor(label = "onSurfaceVariant",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.onSurfaceVariant else lightColors.onSurfaceVariant }
    val outline by transition.animateColor(label = "outline",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.outline else lightColors.outline }
    val outlineVariant by transition.animateColor(label = "outlineVariant",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.outlineVariant else lightColors.outlineVariant }
    val scrim by transition.animateColor(label = "scrim",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.scrim else lightColors.scrim }
    val inverseSurface by transition.animateColor(label = "inverseSurface",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.inverseSurface else lightColors.inverseSurface }
    val inverseOnSurface by transition.animateColor(label = "inverseOnSurface",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.inverseOnSurface else lightColors.inverseOnSurface }
    val inversePrimary by transition.animateColor(label = "inversePrimary",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.inversePrimary else lightColors.inversePrimary }
    val surfaceDim by transition.animateColor(label = "surfaceDim",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceDim else lightColors.surfaceDim }
    val surfaceBright by transition.animateColor(label = "surfaceBright",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceBright else lightColors.surfaceBright }
    val surfaceContainerLowest by transition.animateColor(label = "surfaceContainerLowest",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceContainerLowest else lightColors.surfaceContainerLowest }
    val surfaceContainerLow by transition.animateColor(label = "surfaceContainerLow",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceContainerLow else lightColors.surfaceContainerLow }
    val surfaceContainer by transition.animateColor(label = "surfaceContainer",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceContainer else lightColors.surfaceContainer }
    val surfaceContainerHigh by transition.animateColor(label = "surfaceContainerHigh",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceContainerHigh else lightColors.surfaceContainerHigh }
    val surfaceContainerHighest by transition.animateColor(label = "surfaceContainerHighest",
        transitionSpec = { spec }) { isDark -> if (isDark) darkColors.surfaceContainerHighest else lightColors.surfaceContainerHighest }

    return lightColors.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        tertiary = tertiary,
        onTertiary = onTertiary,
        tertiaryContainer = tertiaryContainer,
        onTertiaryContainer = onTertiaryContainer,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = onErrorContainer,
        background = background,
        onBackground = onBackground,
        surface = surface,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
        outlineVariant = outlineVariant,
        scrim = scrim,
        inverseSurface = inverseSurface,
        inverseOnSurface = inverseOnSurface,
        inversePrimary = inversePrimary,
        surfaceDim = surfaceDim,
        surfaceBright = surfaceBright,
        surfaceContainerLowest = surfaceContainerLowest,
        surfaceContainerLow = surfaceContainerLow,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainerHigh,
        surfaceContainerHighest = surfaceContainerHighest,
    )
}
