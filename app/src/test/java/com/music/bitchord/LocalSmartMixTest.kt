package com.music.bitchord

import com.music.bitchord.data.LocalSmartMix
import com.music.bitchord.data.model.Song
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalSmartMixTest {

    private val now = 1_800_000_000_000L

    private fun candidate(
        id: String,
        title: String = id,
        artist: String = "Artist $id",
        durationMs: Long = 180_000L,
        uri: String? = "content://music/$id",
        playCount: Int = 0,
        lastPlayedAtMs: Long? = null,
        skipCount: Int = 0,
        liked: Boolean = false,
        excluded: Boolean = false,
        isVideo: Boolean = false,
        isVideoOrigin: Boolean = false,
        isPodcast: Boolean = false,
        isExplicit: Boolean? = false,
    ) = LocalSmartMix.Candidate(
        song = Song(
            videoId = id,
            title = title,
            artist = artist,
            thumbnailUrl = null,
            localUri = uri,
            isVideo = isVideo,
            isVideoOrigin = isVideoOrigin,
            isPodcast = isPodcast,
            isExplicit = isExplicit,
        ),
        durationMs = durationMs,
        playCount = playCount,
        lastPlayedAtMs = lastPlayedAtMs,
        skipCount = skipCount,
        liked = liked,
        excluded = excluded,
    )

    private fun request(
        durationMs: Long = 600_000L,
        intent: LocalSmartMix.Intent = LocalSmartMix.Intent.BALANCED,
        maxTracks: Int = 40,
        maxPerArtist: Int = 2,
        allowExplicit: Boolean = true,
    ) = LocalSmartMix.Request(
        targetDurationMs = durationMs,
        intent = intent,
        nowEpochMs = now,
        maxTracks = maxTracks,
        maxPerArtist = maxPerArtist,
        allowExplicit = allowExplicit,
    )

    @Test
    fun onlyEligibleLocalMusicIsSelected() {
        val candidates = listOf(
            candidate("local"),
            candidate("remote", uri = null),
            candidate("video", isVideo = true),
            candidate("video-origin", isVideoOrigin = true),
            candidate("podcast", isPodcast = true),
            candidate("excluded", excluded = true),
            candidate("zero-duration", durationMs = 0L),
            candidate("explicit", isExplicit = true),
        )

        val result = LocalSmartMix.compose(candidates, request(allowExplicit = false))

        assertEquals(listOf("local"), result.songs.map { it.videoId })
    }

    @Test
    fun duplicateLocalUriIsSelectedOnlyOnce() {
        val first = candidate("first", uri = "content://same-file")
        val duplicate = candidate("duplicate", uri = "content://same-file", liked = true)

        val result = LocalSmartMix.compose(listOf(first, duplicate), request())

        assertEquals(1, result.selections.size)
        assertEquals("first", result.songs.single().videoId)
    }

    @Test
    fun comfortIntentPrefersLikedFamiliarTracks() {
        val unfamiliar = candidate("new", playCount = 0)
        val familiar = candidate("favourite", playCount = 18, liked = true, lastPlayedAtMs = now - 2_000L)

        val result = LocalSmartMix.compose(
            listOf(unfamiliar, familiar),
            request(durationMs = 180_000L, intent = LocalSmartMix.Intent.COMFORT),
        )

        assertEquals("favourite", result.songs.single().videoId)
        assertEquals("Because you liked it", result.selections.single().reason)
    }

    @Test
    fun missingTimestampDoesNotMislabelAPlayedTrackAsUnheard() {
        val played = candidate("played", playCount = 3, lastPlayedAtMs = null)

        val result = LocalSmartMix.compose(
            listOf(played),
            request(durationMs = 180_000L, intent = LocalSmartMix.Intent.COMFORT),
        )

        assertEquals("A track you have played before", result.selections.single().reason)
    }

    @Test
    fun discoverIntentPrefersNeverPlayedOverRecentlyRepeatedTracks() {
        val familiar = candidate("repeated", playCount = 30, lastPlayedAtMs = now - 1_000L)
        val undiscovered = candidate("unheard")

        val result = LocalSmartMix.compose(
            listOf(familiar, undiscovered),
            request(durationMs = 180_000L, intent = LocalSmartMix.Intent.DISCOVER),
        )

        assertEquals("unheard", result.songs.single().videoId)
        assertEquals("New to your listening history", result.selections.single().reason)
    }

    @Test
    fun artistDiversityLimitIsRespected() {
        val candidates = listOf(
            candidate("a1", artist = "Same Artist"),
            candidate("a2", artist = "Same Artist"),
            candidate("a3", artist = "Same Artist"),
            candidate("b1", artist = "Another Artist"),
        )

        val result = LocalSmartMix.compose(
            candidates,
            request(durationMs = 720_000L, maxPerArtist = 1),
        )

        assertEquals(2, result.selections.size)
        assertEquals(2, result.songs.map { it.artist }.distinct().size)
    }

    @Test
    fun missingArtistTagsDoNotCollapseTheWholeLibraryIntoOneArtist() {
        val candidates = listOf(
            candidate("untagged-1", artist = ""),
            candidate("untagged-2", artist = ""),
            candidate("untagged-3", artist = ""),
        )

        val result = LocalSmartMix.compose(
            candidates,
            request(durationMs = 540_000L, maxPerArtist = 1),
        )

        assertEquals(3, result.selections.size)
    }

    @Test
    fun totalDurationNeverExceedsRequestedDuration() {
        val result = LocalSmartMix.compose(
            listOf(
                candidate("long", durationMs = 400_000L),
                candidate("short-a", durationMs = 180_000L),
                candidate("short-b", durationMs = 180_000L),
            ),
            request(durationMs = 360_000L),
        )

        assertEquals(360_000L, result.totalDurationMs)
        assertTrue(result.totalDurationMs <= 360_000L)
        assertEquals(listOf("short-a", "short-b"), result.songs.map { it.videoId })
    }

    @Test
    fun maxTrackCountIsRespected() {
        val result = LocalSmartMix.compose(
            (1..10).map { candidate("track-$it", artist = "Artist $it") },
            request(durationMs = 3_600_000L, maxTracks = 3),
        )

        assertEquals(3, result.selections.size)
    }

    @Test
    fun identicalInputsProduceIdenticalMixes() {
        val candidates = listOf(
            candidate("one", playCount = 4),
            candidate("two", playCount = 8, liked = true),
            candidate("three", lastPlayedAtMs = now - 90L * 86_400_000L),
            candidate("four", artist = "Other"),
        )

        val first = LocalSmartMix.compose(candidates, request())
        val second = LocalSmartMix.compose(candidates, request())

        assertEquals(first.songs.map { it.videoId }, second.songs.map { it.videoId })
        assertEquals(first.totalDurationMs, second.totalDurationMs)
        assertEquals(first.selections.map { it.reason }, second.selections.map { it.reason })
    }

    @Test
    fun zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard() {
        val result = LocalSmartMix.compose(
            listOf(candidate("played-before", playCount = 0, lastPlayedAtMs = now - 86_400_000L)),
            request(durationMs = 180_000L, intent = LocalSmartMix.Intent.DISCOVER),
        )

        assertEquals("A track you have played before", result.selections.single().reason)
    }

    @Test
    fun emptyLibraryReturnsAnEmptyMix() {
        val result = LocalSmartMix.compose(emptyList(), request())

        assertTrue(result.selections.isEmpty())
        assertEquals(0L, result.totalDurationMs)
    }
}
