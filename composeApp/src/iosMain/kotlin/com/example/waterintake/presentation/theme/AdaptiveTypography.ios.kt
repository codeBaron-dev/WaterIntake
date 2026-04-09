package com.example.waterintake.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import platform.UIKit.UIScreen

/**
 * iOS implementation - returns COMPACT for phones, MEDIUM for tablets
 */
@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun currentTypographyScale(): TypographyScale {
    val scale = remember {
        try {
            val screenWidthPoints = UIScreen.mainScreen.bounds.useContents { size.width }
            when {
                screenWidthPoints < 600.0 -> TypographyScale.COMPACT
                screenWidthPoints < 840.0 -> TypographyScale.MEDIUM
                else -> TypographyScale.EXPANDED
            }
        } catch (e: Exception) {
            // Fallback to COMPACT if there's any issue accessing UIScreen
            TypographyScale.COMPACT
        }
    }
    return scale
}
