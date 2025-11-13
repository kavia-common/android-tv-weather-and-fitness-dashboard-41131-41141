package org.example.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * PUBLIC_INTERFACE
 * TvAppTheme applies Material 3 theming with TV-focused colors and typography.
 *
 * @param useDarkTheme Optional override to force dark or light theme. Defaults to system setting.
 * @param content Composable content that will inherit the theme.
 */
@Composable
fun TvAppTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (useDarkTheme) TvColors.dark() else TvColors.light()

    MaterialTheme(
        colorScheme = colors,
        typography = TvTypography.material3,
        content = content
    )
}
