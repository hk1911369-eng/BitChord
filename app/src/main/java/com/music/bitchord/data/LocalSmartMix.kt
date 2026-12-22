package com.music.bitchord.data

import com.music.bitchord.data.model.Song
import kotlin.math.ln
import java.util.Locale

/**
 * Creates deterministic, local-only listening mixes from tracks already on the
 * device. This class deliberately has no repository, network, account or
 * playback dependency: callers provide the library and the local signals.
 */
object LocalSmartMix {

    enum class Intent {
        /** Lean toward liked and familiar tracks. */
        COMFORT,

        /** Surface tracks the listener has not heard, or has not heard recently. */
        DISCOVER,

        /** Balance familiar favourites with less recently heard tracks. */
        BALANCED,
    }

    data class Candidate(
        val song: Song,
        val durationMs: Long,
        val playCount: Int = 0,
        val lastPlayedAtMs: Long? = null,
        val skipCount: Int = 0,
        val liked: Boolean = false,
        val excluded: Boolean = false,
    )

    data class Request(
        val targetDurationMs: Long,
        val intent: Intent = Intent.BALANCED,
        val seedArtists: Set<String> = emptySet(),
        val nowEpochMs: Long,
        val maxTracks: Int = 40,
        val maxPerArtist: Int = 2,
        val allowExplicit: Boolean = true,
    )

    data class Selection(
        val song: Song,
        val reason: String,
        val durationMs: Long,
    )

    data class Mix(
        val selections: List<Selection>,
        val totalDurationMs: Long,
    ) {
        val songs: List<Song> get() = selections.map { it.song }
    }

    /**
     * Selects a mix without exceeding the requested duration. Identical input
     * produces identical output, making results testable and reproducible.
     */
    fun compose(candidates: List<Candidate>, request: Request): Mix {
        val target = request.targetDurationMs.coerceAtLeast(0L)
        val maxTracks = request.maxTracks.coerceAtLeast(0)
        val maxPerArtist = request.maxPerArtist.coerceAtLeast(1)
        if (target == 0L || maxTracks == 0) return Mix(emptyList(), 0L)

        val seedArtists = request.seedArtists.map(::artistKey).filter(String::isNotBlank).toSet()
        val eligible = candidates
            .asSequence()
            .filter { candidate ->
                val song = candidate.song
                val localUri = song.localUri
                localUri != null &&
                    localUri.isNotBlank() &&
                    !song.isVideo &&
                    !song.isVideoOrigin &&
                    !song.isPodcast &&
                    !candidate.excluded &&
                    candidate.durationMs > 0L &&
                    (request.allowExplicit || song.isExplicit != true)
            }
            .distinctBy { it.song.localUri ?: it.song.videoId }
            .map { candidate ->
                Scored(
                    candidate = candidate,
                    artist = artistKey(candidate.song.artists.firstOrNull()?.name ?: candidate.song.artist)
                        .ifBlank { "unknown:${candidate.song.localUri ?: candidate.song.videoId}" },
                    score = score(candidate, request, seedArtists),
                )
            }
            .toMutableList()

        val selected = ArrayList<Selection>(maxTracks)
        val artistCounts = HashMap<String, Int>()
        var totalDuration = 0L

        while (eligible.isNotEmpty() && selected.size < maxTracks) {
            val remaining = target - totalDuration
            if (remaining <= 0L) break

            val next = eligible
                .asSequence()
                .filter { it.candidate.durationMs <= remaining }
                .filter { (artistCounts[it.artist] ?: 0) < maxPerArtist }
                .maxWithOrNull(
                    compareBy<Scored> { it.score - (artistCounts[it.artist] ?: 0) * ARTIST_REPEAT_PENALTY }
                        .thenByDescending { it.candidate.song.videoId },
                ) ?: break

            eligible.remove(next)
            val candidate = next.candidate
            selected += Selection(
                song = candidate.song,
                reason = reasonFor(candidate, next.artist in seedArtists, request),
                durationMs = candidate.durationMs,
            )
            artistCounts[next.artist] = (artistCounts[next.artist] ?: 0) + 1
            totalDuration += candidate.durationMs
        }

        return Mix(selected, totalDuration)
    }

    private data class Scored(
        val candidate: Candidate,
        val artist: String,
        val score: Double,
    )

    private fun score(
        candidate: Candidate,
        request: Request,
        seedArtists: Set<String>,
    ): Double {
        val plays = candidate.playCount.coerceAtLeast(0)
        val skips = candidate.skipCount.coerceIn(0, MAX_SKIP_PENALTY_COUNT)
        val familiarity = ln(1.0 + plays)
        val ageDays = candidate.lastPlayedAtMs?.let { last ->
            ((request.nowEpochMs - last).coerceAtLeast(0L) / MILLIS_PER_DAY).toDouble()
        }
        val neverPlayed = candidate.lastPlayedAtMs == null && plays == 0
        val artistSeed = if (artistKey(candidate.song.artists.firstOrNull()?.name ?: candidate.song.artist) in seedArtists) {
            SEED_ARTIST_BONUS
        } else {
            0.0
        }
        val skipPenalty = skips * SKIP_PENALTY

        return when (request.intent) {
            Intent.COMFORT -> {
                (if (candidate.liked) LIKE_BONUS else 0.0) +
                    familiarity * COMFORT_FAMILIARITY_WEIGHT +
                    (if (ageDays != null && ageDays <= RECENT_DAYS) RECENT_COMFORT_BONUS else 0.0) +
                    artistSeed - skipPenalty
            }
            Intent.DISCOVER -> {
                (if (neverPlayed) NEW_TRACK_BONUS else NEW_TRACK_BONUS / (1.0 + plays)) +
                    (when {
                        ageDays == null -> 0.0
                        ageDays >= REDISCOVERY_DAYS -> REDISCOVERY_BONUS
                        ageDays >= STALE_DAYS -> STALE_TRACK_BONUS
                        ageDays < RECENT_DAYS -> RECENT_DISCOVERY_PENALTY
                        else -> 0.0
                    }) +
                    (if (candidate.liked) DISCOVER_LIKE_BONUS else 0.0) +
                    artistSeed - skipPenalty
            }
            Intent.BALANCED -> {
                (if (candidate.liked) LIKE_BONUS * 0.65 else 0.0) +
                    familiarity * BALANCED_FAMILIARITY_WEIGHT +
                    (if (neverPlayed) NEW_TRACK_BALANCE_BONUS else 0.0) +
                    (if (ageDays != null && ageDays >= STALE_DAYS) STALE_TRACK_BONUS else 0.0) +
                    artistSeed - skipPenalty
            }
        }
    }

    private fun reasonFor(candidate: Candidate, seededArtist: Boolean, request: Request): String = when {
        seededArtist -> "From an artist you selected"
        candidate.liked -> "Because you liked it"
        request.intent == Intent.DISCOVER && candidate.playCount <= 0 && candidate.lastPlayedAtMs == null ->
            "New to your listening history"
        candidate.playCount <= 0 && candidate.lastPlayedAtMs == null -> "A track you have not played yet"
        candidate.lastPlayedAtMs?.let { request.nowEpochMs - it >= REDISCOVERY_DAYS.toLong() * MILLIS_PER_DAY } == true ->
            "A track worth rediscovering"
        candidate.playCount > 0 || candidate.lastPlayedAtMs != null -> "A track you have played before"
        else -> "From your offline library"
    }

    private fun artistKey(name: String): String =
        name.trim()
            .lowercase(Locale.ROOT)
            .substringBefore(" feat.")
            .substringBefore(" ft.")
            .substringBefore(" & ")
            .substringBefore(",")
            .trim()

    private const val MILLIS_PER_DAY = 86_400_000L
    private const val RECENT_DAYS = 7.0
    private const val STALE_DAYS = 30.0
    private const val REDISCOVERY_DAYS = 60.0
    private const val MAX_SKIP_PENALTY_COUNT = 5
    private const val LIKE_BONUS = 3.5
    private const val DISCOVER_LIKE_BONUS = 0.25
    private const val COMFORT_FAMILIARITY_WEIGHT = 1.8
    private const val BALANCED_FAMILIARITY_WEIGHT = 0.9
    private const val RECENT_COMFORT_BONUS = 1.0
    private const val NEW_TRACK_BONUS = 3.0
    private const val NEW_TRACK_BALANCE_BONUS = 1.1
    private const val REDISCOVERY_BONUS = 1.4
    private const val STALE_TRACK_BONUS = 0.65
    private const val RECENT_DISCOVERY_PENALTY = -0.65
    private const val SEED_ARTIST_BONUS = 1.25
    private const val SKIP_PENALTY = 1.1
    private const val ARTIST_REPEAT_PENALTY = 0.7
}
