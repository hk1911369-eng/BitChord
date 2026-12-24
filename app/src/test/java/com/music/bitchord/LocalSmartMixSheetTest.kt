package com.music.bitchord.ui.screens

import com.music.bitchord.data.LocalSmartMix
import com.music.bitchord.data.model.QueueEntryIdentity
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.stats.LocalTrackSignal
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalSmartMixSheetTest {
    private fun song(id: String, uri: String, entryId: String? = null) = Song(
        videoId = id,
        title = "Track $id",
        artist = "Artist",
        thumbnailUrl = null,
        durationText = "3:00",
        localUri = uri,
        queueEntryId = entryId,
    )

    @Test
    fun mapsDeviceHistoryAndLikedStateToTheMatchingLocalTrack() {
        val local = song("local-id", "content://music/local-id")
        val candidates = buildLocalSmartMixCandidates(
            songs = listOf(local),
            signals = mapOf("local-id" to LocalTrackSignal(playCount = 7, lastPlayedAtMs = 1234L)),
            likedUris = setOf("content://music/local-id"),
        )

        val candidate = candidates.single()
        assertEquals(7, candidate.playCount)
        assertEquals(1234L, candidate.lastPlayedAtMs)
        assertTrue(candidate.liked)
        assertEquals("content://music/local-id", candidate.song.localUri)
    }

    @Test
    fun queueUndoTargetsExactOccurrencesRatherThanOnlyMediaIds() {
        val first = song("same-track", "content://music/same-track", "queue-entry-one")
        val second = song("same-track", "content://music/same-track", "queue-entry-two")

        val identities = smartMixQueueEntryIdentities(listOf(first, second))

        assertEquals(
            listOf(
                QueueEntryIdentity("same-track", "queue-entry-one", 0),
                QueueEntryIdentity("same-track", "queue-entry-two", 0),
            ),
            identities,
        )
    }

    @Test
    fun absentHistoryDoesNotInventPlayCountsOrTimestamps() {
        val candidate = buildLocalSmartMixCandidates(
            songs = listOf(song("new", "content://music/new")),
            signals = emptyMap(),
            likedUris = emptySet(),
        ).single()

        assertEquals(0, candidate.playCount)
        assertEquals(null, candidate.lastPlayedAtMs)
        assertEquals(false, candidate.liked)
    }

    @Test
    fun duplicateMediaIdsWithoutQueueEntryIdsUseDistinctOccurrences() {
        val identities = smartMixQueueEntryIdentities(
            listOf(
                song("same-track", "content://music/copy-one"),
                song("same-track", "content://music/copy-two"),
            ),
        )

        assertEquals(0, identities[0].occurrence)
        assertEquals(1, identities[1].occurrence)
    }

    @Test
    fun removingPreviewTrackUsesLocalFileIdentityWhenMediaIdIsShared() {
        val first = LocalSmartMix.Selection(
            song("shared-media-id", "content://music/copy-one"),
            reason = "first",
            durationMs = 180_000L,
        )
        val second = LocalSmartMix.Selection(
            song("shared-media-id", "content://music/copy-two"),
            reason = "second",
            durationMs = 240_000L,
        )
        val mix = LocalSmartMix.Mix(listOf(first, second), totalDurationMs = 420_000L)

        val updated = removeLocalSmartMixSelection(mix, first)

        assertEquals(listOf(second), updated.selections)
        assertEquals(240_000L, updated.totalDurationMs)
    }

    @Test
    fun previewSnapshotBecomesStaleWhenLibraryOrLocalSignalsChange() {
        val local = song("local-id", "content://music/local-id")
        val original = buildLocalSmartMixCandidates(
            songs = listOf(local),
            signals = mapOf("local-id" to LocalTrackSignal(playCount = 2, lastPlayedAtMs = 100L)),
            likedUris = emptySet(),
        )
        val unchanged = buildLocalSmartMixCandidates(
            songs = listOf(local),
            signals = mapOf("local-id" to LocalTrackSignal(playCount = 2, lastPlayedAtMs = 100L)),
            likedUris = emptySet(),
        )
        val changedHistory = buildLocalSmartMixCandidates(
            songs = listOf(local),
            signals = mapOf("local-id" to LocalTrackSignal(playCount = 3, lastPlayedAtMs = 200L)),
            likedUris = emptySet(),
        )

        assertTrue(isLocalSmartMixPreviewCurrent(original, unchanged, previewRevision = 4, currentRevision = 4))
        assertFalse(isLocalSmartMixPreviewCurrent(original, changedHistory, previewRevision = 4, currentRevision = 4))
        assertFalse(isLocalSmartMixPreviewCurrent(original, unchanged, previewRevision = 4, currentRevision = 5))
    }
}
