/**
 * Nirvana Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.nirvana.music.ui.theme

import android.graphics.Bitmap
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.palette.graphics.Palette
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.rememberDynamicColorScheme
import com.materialkolor.score.Score

// Default seed matches the Apple Music signature crimson-red accent
val DefaultThemeColor = AppleMusicRed

private val AppleMusicLightColorScheme = lightColorScheme(
    primary = AppleMusicRed,
    onPrimary = Color.White,
    primaryContainer = AppleMusicRedContainerLight,
    onPrimaryContainer = AppleMusicRed,
    secondary = AppleLightOnSurfaceVariant,
    onSecondary = Color.White,
    secondaryContainer = AppleLightContainerHigh,
    onSecondaryContainer = AppleLightOnSurface,
    tertiary = AppleMusicRedDark,
    onTertiary = Color.White,
    background = AppleLightBackground,
    surface = AppleLightSurface,
    surfaceVariant = AppleLightSurfaceVariant,
    surfaceContainerLowest = AppleLightContainerLowest,
    surfaceContainerLow = AppleLightContainerLow,
    surfaceContainer = AppleLightContainer,
    surfaceContainerHigh = AppleLightContainerHigh,
    surfaceContainerHighest = AppleLightContainerHighest,
    onBackground = AppleLightOnBackground,
    onSurface = AppleLightOnSurface,
    onSurfaceVariant = AppleLightOnSurfaceVariant,
    outline = AppleLightOutline,
    outlineVariant = AppleLightOutlineVariant,
)

private val AppleMusicDarkColorScheme = darkColorScheme(
    primary = AppleMusicRedDark,
    onPrimary = Color.White,
    primaryContainer = AppleMusicRedContainerDark,
    onPrimaryContainer = AppleMusicRedDark,
    secondary = MutedTextGray,
    onSecondary = Color.Black,
    secondaryContainer = GlassContainerHighest,
    onSecondaryContainer = SlateOnSurface,
    tertiary = AppleMusicRed,
    onTertiary = Color.White,
    background = SlateDarkBackground,
    surface = SlateDarkSurface,
    surfaceVariant = SlateDarkSurfaceVariant,
    surfaceContainerLowest = GlassContainerLowest,
    surfaceContainerLow = GlassContainerLow,
    surfaceContainer = GlassContainer,
    surfaceContainerHigh = GlassContainerHigh,
    surfaceContainerHighest = GlassContainerHighest,
    onBackground = SlateOnBackground,
    onSurface = SlateOnSurface,
    onSurfaceVariant = MutedTextGray,
    outline = GlassOutline,
    outlineVariant = GlassOutlineVariant,
)

@Composable
fun NirvanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = DefaultThemeColor,
    content: @Composable () -> Unit,
) {
    val isDefaultTheme = themeColor == DefaultThemeColor

    // Select the appropriate color scheme generation method
    val baseColorScheme = if (isDefaultTheme) {
        if (darkTheme) AppleMusicDarkColorScheme else AppleMusicLightColorScheme
    } else {
        // A custom seed color was chosen in Settings -> keep Material You generation
        // so user color customization still works.
        rememberDynamicColorScheme(
            seedColor = themeColor,
            isDark = darkTheme,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            style = PaletteStyle.TonalSpot
        )
    }

    // Apply pureBlack modification if needed, similar to original logic
    val colorScheme = remember(baseColorScheme, pureBlack, darkTheme) {
        if (darkTheme && pureBlack) {
            baseColorScheme.pureBlack(true)
        } else {
            baseColorScheme
        }
    }

    // Use standard MaterialTheme instead of MaterialExpressiveTheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography, // Sora + Manrope (Glass & Blur)
        shapes = AppShapes, // soft rounded corners
        content = content
    )
}

fun Bitmap.extractThemeColor(): Color {
    val colorsToPopulation = Palette.from(this)
        .maximumColorCount(8)
        .generate()
        .swatches
        .associate { it.rgb to it.population }
    val rankedColors = Score.score(colorsToPopulation)
    return Color(rankedColors.first())
}

fun Bitmap.extractGradientColors(): List<Color> {
    val extractedColors = Palette.from(this)
        .maximumColorCount(64)
        .generate()
        .swatches
        .associate { it.rgb to it.population }

    val orderedColors = Score.score(extractedColors, 2, 0xff4285f4.toInt(), true)
        .sortedByDescending { Color(it).luminance() }

    return if (orderedColors.size >= 2)
        listOf(Color(orderedColors[0]), Color(orderedColors[1]))
    else
        listOf(Color(0xFF595959), Color(0xFF0D0D0D))
}

fun ColorScheme.pureBlack(apply: Boolean) =
    if (apply) copy(
        surface = Color.Black,
        background = Color.Black
    ) else this

val ColorSaver = object : Saver<Color, Int> {
    override fun restore(value: Int): Color = Color(value)
    override fun SaverScope.save(value: Color): Int = value.toArgb()
}
