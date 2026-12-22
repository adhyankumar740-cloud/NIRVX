/**
 * Nirvana Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 *
 * Apple Music-inspired palette: crisp light & true-dark surfaces
 * with signature crimson-red accent and neutral translucent overlays.
 */

package com.nirvana.music.ui.theme

import androidx.compose.ui.graphics.Color

// Apple Music signature accent
val AppleMusicRed = Color(0xFFFA243C)
val AppleMusicRedDark = Color(0xFFFF375F)
val AppleMusicRedContainerLight = Color(0x1AFA243C)
val AppleMusicRedContainerDark = Color(0x2EFF375F)

// Light mode surfaces
val AppleLightBackground = Color(0xFFFFFFFF)
val AppleLightSurface = Color(0xFFFFFFFF)
val AppleLightSurfaceVariant = Color(0xFFF2F2F7)
val AppleLightContainerLowest = Color(0xFFFFFFFF)
val AppleLightContainerLow = Color(0xFFF9F9FB)
val AppleLightContainer = Color(0xFFF2F2F7)
val AppleLightContainerHigh = Color(0xFFEBEBF0)
val AppleLightContainerHighest = Color(0xFFE5E5EA)
val AppleLightOnBackground = Color(0xFF000000)
val AppleLightOnSurface = Color(0xFF000000)
val AppleLightOnSurfaceVariant = Color(0xFF8E8E93)
val AppleLightOutline = Color(0x26000000)        // ~15% black hairline
val AppleLightOutlineVariant = Color(0x14000000) // ~8% black hairline

// Dark mode surfaces (names kept so existing code keeps compiling)
val SlateDarkBackground = Color(0xFF000000)
val SlateDarkSurface = Color(0xFF1C1C1E)
val SlateDarkSurfaceVariant = Color(0xFF2C2C2E)

val GlassContainerLowest = Color(0xFF000000)
val GlassContainerLow = Color(0xFF121214)
val GlassContainer = Color(0xFF1C1C1E)
val GlassContainerHigh = Color(0xFF242426)
val GlassContainerHighest = Color(0xFF2C2C2E)

// Legacy accent aliases mapped to Apple Music crimson palette
val NeonBluePrimary = AppleMusicRed
val NeonPurpleSecondary = Color(0xFF8E8E93)
val ElectricPinkAccent = AppleMusicRedDark
val OnAccentDark = Color(0xFFFFFFFF)

val SlateOnBackground = Color(0xFFFFFFFF)
val SlateOnSurface = Color(0xFFFFFFFF)
val MutedTextGray = Color(0xFF98989D)
val GlassOutline = Color(0x1FFFFFFF)         // 12% white hairline
val GlassOutlineVariant = Color(0x12FFFFFF)  // 7% white hairline

// Subtle neutral fills (used by existing glass helpers)
val GlassFill = Color(0x12808080)            // ~7% neutral gray (works on light & dark)
val GlassFillStrong = Color(0x24808080)      // ~14% neutral gray
val GlassSheenTop = Color(0x0AFFFFFF)
val GlassSheenBottom = Color(0x00FFFFFF)
