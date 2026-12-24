package com.music.bitchord.ui.player

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.graphics.luminance
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.math.abs

class AnalogHeritagePlayerStyleTest {
    @Test
    fun primaryPlayerAccentsRemainReadableOnCharcoal() {
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Ivory, AnalogHeritagePlayerStyle.Charcoal) >= 7f)
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Brass, AnalogHeritagePlayerStyle.Charcoal) >= 4.5f)
        assertTrue(contrastRatio(AnalogHeritagePlayerStyle.Sage, AnalogHeritagePlayerStyle.Charcoal) >= 3f)
    }

    private fun assertAlphaNear(expected: Float, actual: Float) {
        assertTrue(abs(actual - expected) <= 0.002f, "Expected alpha $expected, got $actual")
    }

    private fun contrastRatio(foreground: Color, background: Color): Float {
        val lighter = maxOf(foreground.luminance(), background.luminance())
        val darker = minOf(foreground.luminance(), background.luminance())
        return (lighter + 0.05f) / (darker + 0.05f)
    }
    
    @Test
    fun slidersKeepAdaptiveChromeWhenDrawnOverArtwork() {
        val normal = analogHeritageSliderPalette(chrome = true, softened = false)
        val softened = analogHeritageSliderPalette(chrome = true, softened = true)

        assertTrue(normal.vibrant)
        assertEquals(Color(0xFFB0B0B0), normal.activeColor)
        assertAlphaNear(0.6f, normal.inactiveColor.alpha)
        assertAlphaNear(0.75f, normal.markerColor.alpha)
        assertEquals(Color(0xFFA8A8A8), softened.activeColor)
    }

    @Test
    fun slidersUseBrandBrassOnCharcoalFallback() {
        val palette = analogHeritageSliderPalette(chrome = false, softened = false)

        assertFalse(palette.vibrant)
        assertEquals(AnalogHeritagePlayerStyle.Brass, palette.activeColor)
        assertAlphaNear(0.26f, palette.inactiveColor.alpha)
        assertAlphaNear(0.5f, palette.markerColor.alpha)
    }
}
