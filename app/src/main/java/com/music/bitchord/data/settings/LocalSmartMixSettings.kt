package com.music.bitchord.data.settings

import com.music.bitchord.data.LocalSmartMix

/**
 * Listener-owned Smart Mix preferences. The compact versioned representation
 * is stored in AppSettings' existing private SharedPreferences file.
 */
data class LocalSmartMixSettings(
    val intent: LocalSmartMix.Intent = LocalSmartMix.Intent.BALANCED,
    val targetDurationMinutes: Int = 60,
    val maxTracks: Int = 40,
    val maxPerArtist: Int = 2,
    val allowExplicit: Boolean = true,
) {
    fun sanitized(): LocalSmartMixSettings = copy(
        targetDurationMinutes = targetDurationMinutes.coerceIn(MIN_DURATION_MINUTES, MAX_DURATION_MINUTES),
        maxTracks = maxTracks.coerceIn(MIN_TRACKS, MAX_TRACKS),
        maxPerArtist = maxPerArtist.coerceIn(MIN_PER_ARTIST, MAX_PER_ARTIST),
    )

    fun encode(): String {
        val safe = sanitized()
        return listOf(
            STORAGE_VERSION,
            safe.intent.name,
            safe.targetDurationMinutes.toString(),
            safe.maxTracks.toString(),
            safe.maxPerArtist.toString(),
            safe.allowExplicit.toString(),
        ).joinToString("|")
    }

    companion object {
        const val MIN_DURATION_MINUTES = 15
        const val MAX_DURATION_MINUTES = 180
        const val MIN_TRACKS = 5
        const val MAX_TRACKS = 60
        const val MIN_PER_ARTIST = 1
        const val MAX_PER_ARTIST = 4

        private const val STORAGE_VERSION = "1"

        fun decode(raw: String?): LocalSmartMixSettings {
            if (raw.isNullOrBlank()) return LocalSmartMixSettings()
            val parts = raw.split('|')
            if (parts.size != 6 || parts[0] != STORAGE_VERSION) return LocalSmartMixSettings()
            val intent = LocalSmartMix.Intent.entries.firstOrNull { it.name == parts[1] }
                ?: LocalSmartMix.Intent.BALANCED
            val duration = parts[2].toIntOrNull() ?: return LocalSmartMixSettings()
            val tracks = parts[3].toIntOrNull() ?: return LocalSmartMixSettings()
            val perArtist = parts[4].toIntOrNull() ?: return LocalSmartMixSettings()
            val explicit = parts[5].toBooleanStrictOrNull() ?: return LocalSmartMixSettings()
            return LocalSmartMixSettings(intent, duration, tracks, perArtist, explicit).sanitized()
        }
    }
}
