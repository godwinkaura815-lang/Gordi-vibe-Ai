package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ColorTertiaryContainer = androidx.compose.ui.graphics.Color(0xFFE1F5FF)

private val GordiLightColorScheme = lightColorScheme(
    primary = RoyalSapphire,
    onPrimary = PureWhite,
    primaryContainer = SoftBlueTint,
    onPrimaryContainer = DeepRoyalInk,
    secondary = ElectricAzure,
    onSecondary = PureWhite,
    secondaryContainer = SoftBlueTintStrong,
    onSecondaryContainer = DeepRoyalInk,
    tertiary = BrightSkyCyan,
    onTertiary = PureWhite,
    tertiaryContainer = ColorTertiaryContainer,
    onTertiaryContainer = DeepRoyalInk,
    background = IceWhiteBg,
    onBackground = DeepRoyalInk,
    surface = PureWhite,
    onSurface = DeepRoyalInk,
    surfaceVariant = SoftCloudBg,
    onSurfaceVariant = SlateBlueText,
    outline = CrispBorderBlue,
    outlineVariant = DividerBlue,
    error = ErrorRose,
    onError = PureWhite,
    errorContainer = ErrorRoseContainer,
    onErrorContainer = ErrorRose,
)

val GordiShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

/**
 * Always uses the bright, shiny Blue & White light palette per app branding ("No dark background").
 */
@Composable
fun GordiVibeTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = GordiLightColorScheme,
        typography = GordiTypography,
        shapes = GordiShapes,
        content = content,
    )
}
