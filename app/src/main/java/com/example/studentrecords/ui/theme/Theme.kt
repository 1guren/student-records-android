package com.example.studentrecords.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Light Theme Colors
private val Primary = Color(0xFF315C9B)
private val Secondary = Color(0xFF6B8FC5)
private val Background = Color(0xFFF5F7FA)
private val Surface = Color(0xFFFFFFFF)
private val TextPrimary = Color(0xFF202124)

// Dark Theme Colors
private val DarkPrimary = Color(0xFF9DBCF0)
private val DarkSecondary = Color(0xFFB0C9EA)
private val DarkBackground = Color(0xFF121820)
private val DarkSurface = Color(0xFF1E2732)
private val DarkTextPrimary = Color(0xFFE6EAF0)

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    secondary = Secondary,
    background = Background,
    surface = Surface,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    secondary = DarkSecondary,
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = DarkTextPrimary,
    onSurface = DarkTextPrimary
)

@Composable
fun StudentRecordsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}