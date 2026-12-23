package com.music.bitchord.ui.player

import androidx.compose.ui.graphics.Color

/**
 * JMT Music's Analog Heritage × Modern Hi-Fi palette.
 *
 * These are restrained player accents, not a claim about the decoded or
 * physical audio signal. Artwork remains the hero; controls use warm, stable
 * materials rather than pretending to measure sound.
 */
internal object AnalogHeritagePlayerStyle {
    val Ivory = Color(0xFFF2EBDD)
    val Sage = Color(0xFF8D9A83)
    val Brass = Color(0xFFC5A46D)
    val Charcoal = Color(0xFF242621)
}


/** Palette selection keeps controls legible over dynamic album artwork. */
internal data class AnalogHeritageSliderPalette(
    val vibrant: Boolean,
    val activeColor: Color,
    val inactiveColor: Color,
    val markerColor: Color,
)

/** Use adaptive artwork chrome over album art; use the brand brass on charcoal. */
internal fun analogHeritageSliderPalette(chrome: Boolean, softened: Boolean): AnalogHeritageSliderPalette {
    if (chrome) {
        val ink = if (softened) Color(0xFFA8A8A8) else Color(0xFFB0B0B0)
        return AnalogHeritageSliderPalette(
            vibrant = true,
            activeColor = ink,
            inactiveColor = ink.copy(alpha = 0.6f),
            markerColor = ink.copy(alpha = 0.75f),
        )
    }
    return AnalogHeritageSliderPalette(
        vibrant = false,
        activeColor = AnalogHeritagePlayerStyle.Brass,
        inactiveColor = AnalogHeritagePlayerStyle.Ivory.copy(alpha = 0.26f),
        markerColor = AnalogHeritagePlayerStyle.Ivory.copy(alpha = 0.5f),
    )
}
