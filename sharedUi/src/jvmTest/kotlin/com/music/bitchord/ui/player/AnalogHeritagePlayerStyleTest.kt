package com.music.bitchord.ui.player

import androidx.compose.ui.graphics.luminance
import kotlin.test.Test
import kotlin.test.assertTrue

class AnalogHeritagePlayerStyleTest {
    @Test
    fun primaryPlayerAccentsRemainReadableOnCharcoal() {
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Ivory, AnalogHeritagePlayerStyle.Charcoal) >= 7f)
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Brass, AnalogHeritagePlayerStyle.Charcoal) >= 4.5f)
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Sage, AnalogHeritagePlayerStyle.Charcoal) >= 3f)
    }

    private fun contrastRatio(foreground: androidx.compose.ui.graphics.Color, background: androidx.compose.ui.graphics.Color): Float {
        val lighter = maxOf(foreground.luminance(), background.luminance())
        val darker = minOf(foreground.luminance(), background.luminance())
        return (lighter + 0.05f) / (darker + 0.05f)
    }
}
