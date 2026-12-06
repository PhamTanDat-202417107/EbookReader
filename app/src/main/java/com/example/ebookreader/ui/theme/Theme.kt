package com.example.ebookreader.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class ReaderThemeMode(val label: String) {
    LIGHT("Sáng"),
    SEPIA("Sepia"),
    DARK("Tối")
}

data class ReaderColors(
    val background: Color,
    val text: Color,
    val bar: Color,
    val sheet: Color,
    val accent: Color,
    val divider: Color
)

fun readerColorsFor(mode: ReaderThemeMode): ReaderColors = when (mode) {
    ReaderThemeMode.LIGHT -> ReaderColors(
        background = ReaderLightBg,
        text = ReaderLightText,
        bar = ReaderLightBar,
        sheet = ReaderLightSheet,
        accent = AccentGreen,
        divider = AppDividerLight
    )
    ReaderThemeMode.SEPIA -> ReaderColors(
        background = ReaderSepiaBg,
        text = ReaderSepiaText,
        bar = ReaderSepiaBar,
        sheet = ReaderSepiaSheet,
        accent = AccentGreen,
        divider = AppDividerLight
    )
    ReaderThemeMode.DARK -> ReaderColors(
        background = ReaderDarkBg,
        text = ReaderDarkText,
        bar = ReaderDarkBar,
        sheet = ReaderDarkSheet,
        accent = AccentGreenDark,
        divider = AppDividerDark
    )
}

private val LightColorScheme = lightColorScheme(
    primary = AccentGreen,
    onPrimary = Color.White,
    background = AppBackgroundLight,
    onBackground = AppTextLight,
    surface = AppSurfaceLight,
    onSurface = AppTextLight,
    onSurfaceVariant = AppMutedTextLight,
    outlineVariant = AppDividerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = AccentGreenDark,
    onPrimary = Color.Black,
    background = AppBackgroundDark,
    onBackground = AppTextDark,
    surface = AppSurfaceDark,
    onSurface = AppTextDark,
    onSurfaceVariant = AppMutedTextDark,
    outlineVariant = AppDividerDark
)

@Composable
fun EbookReaderTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
