package org.example.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * PUBLIC_INTERFACE
 * TV-optimized typography using larger sizes for 10-foot viewing.
 * Uses default system fonts to avoid bundling custom fonts.
 */
object TvTypography {
    private val defaultFamily = FontFamily.SansSerif

    // Base sizes: increased ~1.5x compared to phone defaults
    private val displayLarge = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 64.sp,
        lineHeight = 72.sp,
        letterSpacing = (-0.5).sp
    )
    private val displayMedium = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 56.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp
    )
    private val displaySmall = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 48.sp,
        lineHeight = 56.sp
    )

    private val headlineLarge = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 40.sp,
        lineHeight = 48.sp
    )
    private val headlineMedium = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 32.sp,
        lineHeight = 40.sp
    )
    private val headlineSmall = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 28.sp,
        lineHeight = 36.sp
    )

    private val titleLarge = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 26.sp,
        lineHeight = 32.sp
    )
    private val titleMedium = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
        lineHeight = 30.sp
    )
    private val titleSmall = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp
    )

    private val bodyLarge = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp
    )
    private val bodyMedium = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 26.sp
    )
    private val bodySmall = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 24.sp
    )

    private val labelLarge = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp
    )
    private val labelMedium = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        lineHeight = 22.sp
    )
    private val labelSmall = TextStyle(
        fontFamily = defaultFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )

    // PUBLIC_INTERFACE
    val material3: Typography = Typography(
        displayLarge = displayLarge,
        displayMedium = displayMedium,
        displaySmall = displaySmall,
        headlineLarge = headlineLarge,
        headlineMedium = headlineMedium,
        headlineSmall = headlineSmall,
        titleLarge = titleLarge,
        titleMedium = titleMedium,
        titleSmall = titleSmall,
        bodyLarge = bodyLarge,
        bodyMedium = bodyMedium,
        bodySmall = bodySmall,
        labelLarge = labelLarge,
        labelMedium = labelMedium,
        labelSmall = labelSmall
    )
}
