package com.music.bitchord

import com.music.bitchord.ui.components.isGlassSupported
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LiquidGlassSupportTest {
    @Test
    fun fullOpticalGlassRequiresAndroid13RuntimeShaders() {
        assertFalse(isGlassSupported(30))
        assertFalse(isGlassSupported(31))
        assertFalse(isGlassSupported(32))
        assertTrue(isGlassSupported(33))
        assertTrue(isGlassSupported(34))
    }
}
