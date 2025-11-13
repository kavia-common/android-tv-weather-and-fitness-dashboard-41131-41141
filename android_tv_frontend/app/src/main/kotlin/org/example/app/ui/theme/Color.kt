package org.example.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * PUBLIC_INTERFACE
 * App color palette based on the provided style guide.
 */
object TvColors {
    // Brand and UI colors
    val Primary = Color(0xFF3B82F6) // #3b82f6
    val OnPrimaryDark = Color(0xFFFFFFFF)

    val Secondary = Color(0xFF64748B) // #64748b
    val OnSecondary = Color(0xFFFFFFFF)

    val Tertiary = Color(0xFF06B6D4) // success accent
    val OnTertiary = Color(0xFF002028)

    val Error = Color(0xFFEF4444) // hsl(0 84% 60%) approx
    val OnError = Color(0xFFFFFFFF)

    val BackgroundLight = Color(0xFFFAFAFA) // gray-50-ish
    val OnBackgroundLight = Color(0xFF111827) // text

    val SurfaceLight = BackgroundLight
    val OnSurfaceLight = OnBackgroundLight

    val BackgroundDark = Color(0xFF0B0F14)
    val OnBackgroundDark = Color(0xFFE5E7EB)

    val SurfaceDark = Color(0xFF0F141A)
    val OnSurfaceDark = OnBackgroundDark

    val Outline = Color(0xFF334155)

    // PUBLIC_INTERFACE
    fun light(): ColorScheme = lightColorScheme(
        primary = Primary,
        onPrimary = OnPrimaryDark,
        secondary = Secondary,
        onSecondary = OnSecondary,
        tertiary = Tertiary,
        onTertiary = OnTertiary,
        error = Error,
        onError = OnError,
        background = BackgroundLight,
        onBackground = OnBackgroundLight,
        surface = SurfaceLight,
        onSurface = OnSurfaceLight,
        outline = Outline
    )

    // PUBLIC_INTERFACE
    fun dark(): ColorScheme = darkColorScheme(
        primary = Primary,
        onPrimary = OnPrimaryDark,
        secondary = Secondary,
        onSecondary = OnSecondary,
        tertiary = Tertiary,
        onTertiary = OnTertiary,
        error = Error,
        onError = OnError,
        background = BackgroundDark,
        onBackground = OnBackgroundDark,
        surface = SurfaceDark,
        onSurface = OnSurfaceDark,
        outline = Outline
    )
}
