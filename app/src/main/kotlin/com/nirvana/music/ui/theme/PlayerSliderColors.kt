/**
 * Nirvana Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.nirvana.music.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SliderColors
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.nirvana.music.constants.PlayerBackgroundStyle

/**
 * Player slider color configuration for consistent styling across all slider types
 * 
 * This object provides standardized color schemes for Default, Squiggly, and Slim sliders
 * used in the music player interface, ensuring visual consistency and proper contrast.
 */
object PlayerSliderColors {

    /**
     * Standard slider colors for all slider types
     * 
     * @param activeColor Color for active track, ticks, and thumb
     * @param playerBackground The player background style
     * @param useDarkTheme Whether dark theme is being used
     * @return SliderColors configuration
     */
    @Composable
    fun getSliderColors(
        activeColor: Color,
        playerBackground: PlayerBackgroundStyle,
        useDarkTheme: Boolean
    ): SliderColors {
        val inactiveTrackColor = when (playerBackground) {
            PlayerBackgroundStyle.DEFAULT -> {
                if (useDarkTheme) {
                    Color.White.copy(alpha = 0.22f)
                } else {
                    Color.Black.copy(alpha = 0.16f)
                }
            }
            PlayerBackgroundStyle.BLUR, PlayerBackgroundStyle.GRADIENT -> {
                Color.White.copy(alpha = 0.22f)
            }
        }
        val effectiveActiveColor = when (playerBackground) {
            PlayerBackgroundStyle.BLUR, PlayerBackgroundStyle.GRADIENT -> Color.White.copy(alpha = 0.85f)
            PlayerBackgroundStyle.DEFAULT -> activeColor
        }
        
        return SliderDefaults.colors(
            activeTrackColor = effectiveActiveColor,
            activeTickColor = effectiveActiveColor,
            thumbColor = effectiveActiveColor,
            inactiveTrackColor = inactiveTrackColor,
            disabledActiveTrackColor = effectiveActiveColor.copy(alpha = 0.6f),
            disabledInactiveTrackColor = inactiveTrackColor,
            disabledThumbColor = effectiveActiveColor.copy(alpha = 0.6f)
        )
    }
}
