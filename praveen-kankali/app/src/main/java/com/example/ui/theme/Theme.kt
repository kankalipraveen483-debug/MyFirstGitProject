package com.example.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.core.view.WindowCompat

private val PortfolioDarkColorScheme = darkColorScheme(
    primary = CyberCyan,
    onPrimary = ObsidianVoid,
    primaryContainer = DeepGlassSurface,
    onPrimaryContainer = CyberCyanSoft,
    secondary = NeonPurple,
    onSecondary = TextPrimary,
    secondaryContainer = ElevatedGlassSurface,
    onSecondaryContainer = NeonPurpleSoft,
    tertiary = ElectricBlue,
    onTertiary = TextPrimary,
    tertiaryContainer = MidnightIndigo,
    onTertiaryContainer = ElectricBlueBright,
    background = ObsidianVoid,
    onBackground = TextPrimary,
    surface = MidnightIndigo,
    onSurface = TextPrimary,
    surfaceVariant = DeepGlassSurface,
    onSurfaceVariant = TextSecondary,
    outline = GlassBorderLight,
    outlineVariant = GlassBorderGlow,
    error = RoseError,
    onError = TextPrimary
)

val PortfolioShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun PortfolioTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = false
                    isAppearanceLightNavigationBars = false
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = PortfolioDarkColorScheme,
        typography = PortfolioTypography,
        shapes = PortfolioShapes,
        content = content
    )
}
