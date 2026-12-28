package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Core Gordi Vibe AI Bright Blue & White Palette (no dark backgrounds)
val RoyalSapphire = Color(0xFF0A58F6)
val ElectricAzure = Color(0xFF287BFF)
val BrightSkyCyan = Color(0xFF47B8FF)
val DeepRoyalInk = Color(0xFF0C1E42)
val SlateBlueText = Color(0xFF4E6284)
val MutedSteel = Color(0xFF7B8EAA)

val IceWhiteBg = Color(0xFFF5F9FF)
val SoftCloudBg = Color(0xFFEDF4FF)
val PureWhite = Color(0xFFFFFFFF)
val SoftBlueTint = Color(0xFFE5F0FF)
val SoftBlueTintStrong = Color(0xFFD2E5FF)
val CrispBorderBlue = Color(0xFFD8E6FA)
val DividerBlue = Color(0xFFE7EFFA)

// Accent tints for style badges & status pills (still airy and light!)
val RoyalGoldAccent = Color(0xFFD98A08)
val RoyalGoldContainer = Color(0xFFFFF5E0)
val TraditionalTeal = Color(0xFF0A8F82)
val TraditionalTealContainer = Color(0xFFE3F9F6)
val StudioViolet = Color(0xFF4D5DF9)
val StudioVioletContainer = Color(0xFFECEEFF)
val SuccessGreen = Color(0xFF138A52)
val SuccessGreenContainer = Color(0xFFE6F7EF)
val WarningAmber = Color(0xFFB4690E)
val WarningAmberContainer = Color(0xFFFFF4E0)
val ErrorRose = Color(0xFFC9344B)
val ErrorRoseContainer = Color(0xFFFFECEF)

// Reusable Glossy Blue-and-White Gradients
val HeroSapphireGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF0A58F6), Color(0xFF2382FF), Color(0xFF4AC3FF))
)

val ButtonGlossGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF0A58F6), Color(0xFF2F88FF))
)

val ScreenWashGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFFEBF3FF), Color(0xFFF6FAFF), Color(0xFFFFFFFF))
)

val SoftCardShimmerGradient = Brush.linearGradient(
    colors = listOf(Color(0xFFFFFFFF), Color(0xFFF2F7FF), Color(0xFFE6F1FF))
)
