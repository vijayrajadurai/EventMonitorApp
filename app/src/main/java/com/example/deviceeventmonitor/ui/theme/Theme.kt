package com.example.deviceeventmonitor.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF1A7F54),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD9F2E3),
    onPrimaryContainer = Color(0xFF126B45),
    secondaryContainer = Color(0xFFF2F2F2),
    onSecondaryContainer = Color(0xFF1A1A1A),
    tertiaryContainer = Color(0xFFFCE4D6),
    onTertiaryContainer = Color(0xFF7A3E12),
    errorContainer = Color(0xFFFFDCDC),
    onErrorContainer = Color(0xFFB3201F),
    background = Color(0xFFFCFCFC),
    onBackground = Color(0xFF111111),
    surface = Color(0xFFFCFCFC),
    onSurface = Color(0xFF111111),
    onSurfaceVariant = Color(0xFF5C5C5C),
    outlineVariant = Color(0xFFE4E4E4),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF5FD39B),
    onPrimary = Color(0xFF003823),
    primaryContainer = Color(0xFF12402B),
    onPrimaryContainer = Color(0xFF9BE8C0),
    secondaryContainer = Color(0xFF2C2C2C),
    onSecondaryContainer = Color(0xFFEDEDED),
    tertiaryContainer = Color(0xFF4F2C12),
    onTertiaryContainer = Color(0xFFFFC9A3),
    errorContainer = Color(0xFF5A1B1B),
    onErrorContainer = Color(0xFFFFB9B6),
    background = Color(0xFF121212),
    onBackground = Color(0xFFEDEDED),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFEDEDED),
    onSurfaceVariant = Color(0xFFADADAD),
    outlineVariant = Color(0xFF343434),
)

@Composable
fun DeviceEventMonitorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content,
    )
}
