package com.pc.specly.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    background = ObsidianBlack,
    surface = CharcoalNight,
    surfaceContainer = SlateGraphite,
    surfaceContainerHigh = SlateGraphite,
    primary = PeriwinkleSky,
    primaryContainer = MidnightBlueTint,
    onPrimaryContainer = PeriwinkleSky,
    secondary = PaleSteelBlue,
    onBackground = WhisperWhite,
    onSurface = WhisperWhite,
    onSurfaceVariant = CoolSilverGray,
    outlineVariant = IronBorder,
    error = PastelCoralRed
)

private val LightColorScheme = lightColorScheme(
    background = AlabasterSnow,
    surface = PureWhite,
    surfaceContainer = SoftCloud,
    surfaceContainerHigh = SoftCloud,
    primary = CobaltBlue,
    primaryContainer = IceBlueTint,
    onPrimaryContainer = CobaltBlue,
    secondary = MutedDenim,
    onBackground = DeepInkBlack,
    onSurface = DeepInkBlack,
    onSurfaceVariant = StormGray,
    outlineVariant = MistBorder
)

@Composable
fun SpeclyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}