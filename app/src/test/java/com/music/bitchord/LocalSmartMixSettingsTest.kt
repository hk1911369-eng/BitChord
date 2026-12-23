package com.music.bitchord.data.settings

import com.music.bitchord.data.LocalSmartMix
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalSmartMixSettingsTest {
    @Test
    fun settingsSurviveVersionedEncodeDecode() {
        val original = LocalSmartMixSettings(
            intent = LocalSmartMix.Intent.DISCOVER,
            targetDurationMinutes = 90,
            maxTracks = 35,
            maxPerArtist = 3,
            allowExplicit = false,
        )

        assertEquals(original, LocalSmartMixSettings.decode(original.encode()))
    }

    @Test
    fun invalidOrUnknownStoredValuesFallBackSafely() {
        assertEquals(LocalSmartMixSettings(), LocalSmartMixSettings.decode(null))
        assertEquals(LocalSmartMixSettings(), LocalSmartMixSettings.decode("unknown|format"))
        assertEquals(LocalSmartMixSettings(), LocalSmartMixSettings.decode("1|DISCOVER|not-a-number|40|2|true"))
    }

    @Test
    fun outOfRangeValuesAreClamped() {
        val decoded = LocalSmartMixSettings.decode("1|COMFORT|999|0|99|true")

        assertEquals(LocalSmartMix.Intent.COMFORT, decoded.intent)
        assertEquals(LocalSmartMixSettings.MAX_DURATION_MINUTES, decoded.targetDurationMinutes)
        assertEquals(LocalSmartMixSettings.MIN_TRACKS, decoded.maxTracks)
        assertEquals(LocalSmartMixSettings.MAX_PER_ARTIST, decoded.maxPerArtist)
    }

    @Test
    fun unknownIntentUsesBalancedDefault() {
        val decoded = LocalSmartMixSettings.decode("1|FUTURE_INTENT|60|40|2|false")

        assertEquals(LocalSmartMix.Intent.BALANCED, decoded.intent)
        assertEquals(false, decoded.allowExplicit)
    }
}
