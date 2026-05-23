package com.rork.novary.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// NOVARY Premium Palette - Dark Mode Default
val NovaryBlack = Color(0xFF0A0A0F)
val NovarySurface = Color(0xFF12121A)
val NovaryCard = Color(0xFF1A1A24)
val NovaryElevated = Color(0xFF222230)
val NovaryBorder = Color(0xFF2A2A3A)

val NovaryPrimary = Color(0xFF3B82F6)
val NovaryPrimaryLight = Color(0xFF60A5FA)
val NovaryAccent = Color(0xFF8B5CF6)
val NovarySuccess = Color(0xFF10B981)
val NovaryWarning = Color(0xFFF59E0B)
val NovaryError = Color(0xFFEF4444)

val NovaryTextPrimary = Color(0xFFF8FAFC)
val NovaryTextSecondary = Color(0xFF94A3B8)
val NovaryTextMuted = Color(0xFF64748B)

val NovaryGradientStart = Color(0xFF3B82F6)
val NovaryGradientEnd = Color(0xFF8B5CF6)

private val DarkColorScheme = darkColorScheme(
    primary = NovaryPrimary,
    onPrimary = Color.White,
    primaryContainer = NovaryPrimary.copy(alpha = 0.15f),
    onPrimaryContainer = NovaryPrimaryLight,
    secondary = NovaryAccent,
    onSecondary = Color.White,
    secondaryContainer = NovaryAccent.copy(alpha = 0.15f),
    onSecondaryContainer = NovaryAccent,
    tertiary = NovarySuccess,
    onTertiary = Color.White,
    tertiaryContainer = NovarySuccess.copy(alpha = 0.15f),
    onTertiaryContainer = NovarySuccess,
    background = NovaryBlack,
    onBackground = NovaryTextPrimary,
    surface = NovarySurface,
    onSurface = NovaryTextPrimary,
    surfaceVariant = NovaryCard,
    onSurfaceVariant = NovaryTextSecondary,
    surfaceTint = NovaryPrimary,
    inverseSurface = NovaryTextPrimary,
    inverseOnSurface = NovaryBlack,
    error = NovaryError,
    onError = Color.White,
    errorContainer = NovaryError.copy(alpha = 0.15f),
    onErrorContainer = NovaryError,
    outline = NovaryBorder,
    outlineVariant = NovaryBorder.copy(alpha = 0.5f),
    scrim = Color.Black.copy(alpha = 0.6f)
)

private val LightColorScheme = lightColorScheme(
    primary = NovaryPrimary,
    onPrimary = Color.White,
    primaryContainer = NovaryPrimary.copy(alpha = 0.1f),
    onPrimaryContainer = Color(0xFF1E40AF),
    secondary = NovaryAccent,
    onSecondary = Color.White,
    secondaryContainer = NovaryAccent.copy(alpha = 0.1f),
    onSecondaryContainer = Color(0xFF5B21B6),
    tertiary = NovarySuccess,
    onTertiary = Color.White,
    tertiaryContainer = NovarySuccess.copy(alpha = 0.1f),
    onTertiaryContainer = Color(0xFF065F46),
    background = Color(0xFFF8FAFC),
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF475569),
    surfaceTint = NovaryPrimary,
    inverseSurface = Color(0xFF0F172A),
    inverseOnSurface = Color.White,
    error = NovaryError,
    onError = Color.White,
    errorContainer = NovaryError.copy(alpha = 0.1f),
    onErrorContainer = NovaryError,
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),
    scrim = Color.Black.copy(alpha = 0.4f)
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NovaryTypography,
        content = content
    )
}
