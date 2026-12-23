package com.music.bitchord.data.stats

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ListeningStatsSmartMixTest {
    @Test
    fun mergesPlayCountsAndLatestTimestampAcrossDeviceOwnedBuckets() {
        val buckets = listOf(
            StoredBucket(
                month = "2026-01",
                tracks = listOf(TrackEntry(id = "local-track", plays = 2, last = 100L)),
            ),
            StoredBucket(
                month = "2026-02",
                tracks = listOf(TrackEntry(id = "local-track", plays = 3, last = 250L)),
            ),
        )

        val signal = mergeLocalTrackSignals(buckets).getValue("local-track")

        assertEquals(5, signal.playCount)
        assertEquals(250L, signal.lastPlayedAtMs)
    }

    @Test
    fun missingTimestampRemainsUnknownInsteadOfBeingInvented() {
        val signal = mergeLocalTrackSignals(
            listOf(StoredBucket(month = "2026-03", tracks = listOf(TrackEntry(id = "never-played", plays = 0)))),
        ).getValue("never-played")

        assertEquals(0, signal.playCount)
        assertNull(signal.lastPlayedAtMs)
    }

    @Test
    fun unrelatedTrackSignalsRemainSeparate() {
        val signals = mergeLocalTrackSignals(
            listOf(
                StoredBucket(
                    month = "2026-04",
                    tracks = listOf(
                        TrackEntry(id = "one", plays = 1, last = 10L),
                        TrackEntry(id = "two", plays = 4, last = 20L),
                    ),
                ),
            ),
        )

        assertEquals(setOf("one", "two"), signals.keys)
        assertEquals(1, signals.getValue("one").playCount)
        assertEquals(4, signals.getValue("two").playCount)
    }
}
