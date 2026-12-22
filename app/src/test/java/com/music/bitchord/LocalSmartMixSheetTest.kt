package com.music.bitchord.ui.screens

import com.music.bitchord.data.model.QueueEntryIdentity
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.stats.LocalTrackSignal
import org.junit.Assert.assertEquals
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
}
