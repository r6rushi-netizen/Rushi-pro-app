package com.rushikesh.rushiproplus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand Colors
val DarkNavy = Color(0xFF0D1117)
val DarkNavySurface = Color(0xFF161B22)
val DarkNavyCard = Color(0xFF21262D)
val ElectricBlue = Color(0xFF2F81F7)
val ElectricBlueVariant = Color(0xFF1F6FEB)
val AccentGreen = Color(0xFF238636)
val AccentGreenVariant = Color(0xFF2EA043)
val WhatsAppGreen = Color(0xFF25D366)
val TextPrimary = Color(0xFFE6EDF3)
val TextSecondary = Color(0xFF8B949E)
val BorderColor = Color(0xFF30363D)
val ErrorRed = Color(0xFFF85149)

private val RushiDarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueVariant,
    onPrimaryContainer = TextPrimary,
    secondary = AccentGreen,
    onSecondary = Color.White,
    secondaryContainer = AccentGreenVariant,
    onSecondaryContainer = TextPrimary,
    tertiary = WhatsAppGreen,
    onTertiary = Color.White,
    background = DarkNavy,
    onBackground = TextPrimary,
    surface = DarkNavySurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkNavyCard,
    onSurfaceVariant = TextSecondary,
    outline = BorderColor,
    error = ErrorRed,
    onError = Color.White,
)

@Composable
fun RushiProPlusTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = RushiDarkColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
