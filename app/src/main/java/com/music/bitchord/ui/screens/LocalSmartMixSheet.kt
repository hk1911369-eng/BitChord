package com.music.bitchord.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import coil3.compose.AsyncImage
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.R
import com.music.bitchord.data.LocalSmartMix
import com.music.bitchord.data.OfflinePlaylists
import com.music.bitchord.data.model.QueueEntryIdentity
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.model.UiState
import com.music.bitchord.data.model.durationMillis
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.settings.LocalSmartMixSettings
import com.music.bitchord.data.stats.ListeningStats
import com.music.bitchord.data.stats.LocalTrackSignal
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Offline composer for the Local Music folder. The caller owns permission
 * requests and queue mutations so this sheet cannot silently change playback.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocalSmartMixSheet(
    pageState: UiState<List<Song>>?,
    permissionGranted: Boolean,
    queueAvailable: Boolean,
    queueAllowed: Boolean,
    undoAvailable: Boolean,
    onDismiss: () -> Unit,
    onRequestPermission: () -> Unit,
    onRetry: () -> Unit,
    onQueue: suspend (List<Song>, playNext: Boolean) -> Boolean,
    onPlayMix: suspend (List<Song>) -> Boolean,
    onUndo: suspend () -> Boolean,
) {
    val storedSettings by AppSettings.localSmartMixSettings.collectAsStateWithLifecycle()
    val likedUris by OfflinePlaylists.liked.collectAsStateWithLifecycle()
    var settings by remember(storedSettings) { mutableStateOf(storedSettings) }
    var signals by remember { mutableStateOf<Map<String, LocalTrackSignal>?>(null) }
    var historyError by remember { mutableStateOf(false) }
    var retryRevision by remember { mutableIntStateOf(0) }
    var sourceRevision by remember { mutableIntStateOf(0) }
    var mix by remember { mutableStateOf<LocalSmartMix.Mix?>(null) }
    var mixCandidates by remember { mutableStateOf<List<LocalSmartMix.Candidate>?>(null) }
    var mixSourceRevision by remember { mutableIntStateOf(-1) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val queueAdded = stringResource(R.string.smart_mix_queue_added)
    val queueAddFailed = stringResource(R.string.smart_mix_queue_add_failed)
    val playStarted = stringResource(R.string.smart_mix_play_started)
    val playFailed = stringResource(R.string.smart_mix_play_failed)
    val undoSuccess = stringResource(R.string.smart_mix_undo_success)
    val undoFailed = stringResource(R.string.smart_mix_undo_failed)
    val songs = (pageState as? UiState.Success)?.data.orEmpty()

    LaunchedEffect(permissionGranted, pageState, retryRevision) {
        sourceRevision++
        if (!permissionGranted || pageState !is UiState.Success) {
            signals = null
            historyError = false
            return@LaunchedEffect
        }
        signals = null
        historyError = false
        try {
            signals = ListeningStats.localTrackSignals()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            historyError = true
        }
    }

    val candidates = remember(songs, signals, likedUris) {
        signals?.let { buildLocalSmartMixCandidates(songs, it, likedUris) }.orEmpty()
    }
    // A preview is valid only for the exact local-library/history snapshot that produced it.
    // This prevents queue actions from using stale tracks after a library or signal refresh.
    val currentMix = mix.takeIf {
        isLocalSmartMixPreviewCurrent(mixCandidates, candidates, mixSourceRevision, sourceRevision)
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    fun saveSettings(next: LocalSmartMixSettings) {
        settings = next.sanitized()
        AppSettings.setLocalSmartMixSettings(settings)
        message = null
    }

    fun generate() {
        val request = LocalSmartMix.Request(
            targetDurationMs = settings.targetDurationMinutes * 60_000L,
            intent = settings.intent,
            nowEpochMs = System.currentTimeMillis(),
            maxTracks = settings.maxTracks,
            maxPerArtist = settings.maxPerArtist,
            allowExplicit = settings.allowExplicit,
        )
        mixCandidates = candidates.toList()
        mixSourceRevision = sourceRevision
        mix = LocalSmartMix.compose(candidates, request)
        message = null
    }

    suspend fun performAction(
        action: suspend () -> Boolean,
        successMessage: String,
        failureMessage: String,
    ) {
        busy = true
        message = null
        try {
            message = if (action()) successMessage else failureMessage
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            message = failureMessage
        } finally {
            busy = false
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.smart_mix), style = MaterialTheme.typography.headlineSmall)
                    Text(
                        stringResource(R.string.smart_mix_local_only),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.close))
                }
            }

            when {
                !permissionGranted -> {
                    Text(stringResource(R.string.smart_mix_permission_required))
                    Button(onClick = onRequestPermission, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.smart_mix_grant_permission))
                    }
                }
                pageState == null || pageState is UiState.Loading -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator()
                        Text(stringResource(R.string.smart_mix_loading), modifier = Modifier.padding(start = 12.dp))
                    }
                }
                pageState is UiState.Error -> {
                    Text(pageState.message, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = onRetry) { Text(stringResource(R.string.smart_mix_retry)) }
                }
                songs.isEmpty() -> {
                    Text(stringResource(R.string.smart_mix_empty_library))
                    TextButton(onClick = onRetry) { Text(stringResource(R.string.smart_mix_retry)) }
                }
                historyError -> {
                    Text(stringResource(R.string.smart_mix_history_error), color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = { retryRevision++ }) { Text(stringResource(R.string.smart_mix_retry)) }
                }
                signals == null -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator()
                        Text(stringResource(R.string.smart_mix_loading), modifier = Modifier.padding(start = 12.dp))
                    }
                }
                else -> {
                    Text(stringResource(R.string.smart_mix_intent), style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LocalSmartMix.Intent.entries.forEach { intent ->
                            FilterChip(
                                selected = settings.intent == intent,
                                onClick = { saveSettings(settings.copy(intent = intent)) },
                                label = {
                                    Text(
                                        stringResource(
                                            when (intent) {
                                                LocalSmartMix.Intent.COMFORT -> R.string.smart_mix_comfort
                                                LocalSmartMix.Intent.DISCOVER -> R.string.smart_mix_discover
                                                LocalSmartMix.Intent.BALANCED -> R.string.smart_mix_balanced
                                            },
                                        ),
                                    )
                                },
                            )
                        }
                    }

                    Text(
                        stringResource(R.string.smart_mix_duration, settings.targetDurationMinutes),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Slider(
                        value = settings.targetDurationMinutes.toFloat(),
                        onValueChange = {
                            settings = settings.copy(targetDurationMinutes = (it / 15f).roundToInt() * 15)
                        },
                        onValueChangeFinished = { AppSettings.setLocalSmartMixSettings(settings.sanitized()) },
                        valueRange = LocalSmartMixSettings.MIN_DURATION_MINUTES.toFloat()..LocalSmartMixSettings.MAX_DURATION_MINUTES.toFloat(),
                        steps = 10,
                    )

                    Text(
                        stringResource(R.string.smart_mix_max_tracks, settings.maxTracks),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Slider(
                        value = settings.maxTracks.toFloat(),
                        onValueChange = {
                            settings = settings.copy(maxTracks = (it / 5f).roundToInt() * 5)
                        },
                        onValueChangeFinished = { AppSettings.setLocalSmartMixSettings(settings.sanitized()) },
                        valueRange = LocalSmartMixSettings.MIN_TRACKS.toFloat()..LocalSmartMixSettings.MAX_TRACKS.toFloat(),
                        steps = 10,
                    )

                    Text(stringResource(R.string.smart_mix_artist_diversity), style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        (1..LocalSmartMixSettings.MAX_PER_ARTIST).forEach { count ->
                            FilterChip(
                                selected = settings.maxPerArtist == count,
                                onClick = { saveSettings(settings.copy(maxPerArtist = count)) },
                                label = { Text(count.toString()) },
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = settings.allowExplicit,
                            onCheckedChange = { saveSettings(settings.copy(allowExplicit = it)) },
                        )
                        Text(stringResource(R.string.smart_mix_allow_explicit))
                    }

                    Button(
                        onClick = ::generate,
                        enabled = candidates.isNotEmpty() && !busy,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(stringResource(if (currentMix == null) R.string.smart_mix_generate else R.string.smart_mix_regenerate))
                    }

                    currentMix?.let { current ->
                        HorizontalDivider()
                        Text(
                            stringResource(R.string.smart_mix_preview, current.selections.size, current.totalDurationMs / 60_000L),
                            style = MaterialTheme.typography.titleMedium,
                        )
                        if (current.selections.isEmpty()) {
                            Text(stringResource(R.string.smart_mix_no_eligible))
                        } else {
                            current.selections.forEach { selection ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    AsyncImage(
                                        model = selection.song.thumbnailUrl,
                                        contentDescription = selection.song.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(RoundedCornerShape(10.dp)),
                                    )
                                    Column(Modifier.weight(1f)) {
                                        Text(selection.song.title, style = MaterialTheme.typography.bodyLarge)
                                        Text(
                                            selection.song.artist,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                        Text(
                                            localSmartMixReason(selection.reason),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            mix = removeLocalSmartMixSelection(current, selection)
                                        },
                                    ) {
                                        Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.smart_mix_remove_track))
                                    }
                                }
                            }
                            if (!queueAllowed) {
                                Text(
                                    stringResource(R.string.smart_mix_queue_private),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            } else if (queueAvailable) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Button(
                                        onClick = {
                                            scope.launch {
                                                performAction({ onQueue(current.songs, false) }, queueAdded, queueAddFailed)
                                            }
                                        },
                                        enabled = !busy,
                                        modifier = Modifier.weight(1f),
                                    ) { Text(stringResource(R.string.smart_mix_add_to_queue)) }
                                    OutlinedButton(
                                        onClick = {
                                            scope.launch {
                                                performAction({ onQueue(current.songs, true) }, queueAdded, queueAddFailed)
                                            }
                                        },
                                        enabled = !busy,
                                        modifier = Modifier.weight(1f),
                                    ) { Text(stringResource(R.string.smart_mix_play_next)) }
                                }
                            } else {
                                Button(
                                    onClick = {
                                        scope.launch {
                                            performAction({ onPlayMix(current.songs) }, playStarted, playFailed)
                                        }
                                    },
                                    enabled = !busy,
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text(stringResource(R.string.smart_mix_play_now)) }
                            }

                            if (undoAvailable && queueAllowed) {
                                TextButton(
                                    onClick = {
                                        scope.launch {
                                            performAction(onUndo, undoSuccess, undoFailed)
                                        }
                                    },
                                    enabled = !busy,
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text(stringResource(R.string.smart_mix_undo)) }
                            }
                        }
                    }
                    message?.let { Text(it, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
            }
            Spacer(Modifier.height(4.dp))
        }
    }
}

/** Whether a preview still describes the exact local candidate snapshot on screen. */
internal fun isLocalSmartMixPreviewCurrent(
    previewCandidates: List<LocalSmartMix.Candidate>?,
    currentCandidates: List<LocalSmartMix.Candidate>,
    previewRevision: Int,
    currentRevision: Int,
): Boolean = previewCandidates != null &&
    previewCandidates == currentCandidates && previewRevision == currentRevision

/** Pure adapter from device-local library/history/likes into the selection engine. */
internal fun buildLocalSmartMixCandidates(
    songs: List<Song>,
    signals: Map<String, LocalTrackSignal>,
    likedUris: Set<String>,
): List<LocalSmartMix.Candidate> = songs.map { song ->
    val signal = signals[song.videoId]
    LocalSmartMix.Candidate(
        song = song,
        durationMs = song.durationMillis(),
        playCount = signal?.playCount ?: 0,
        lastPlayedAtMs = signal?.lastPlayedAtMs,
        liked = song.localUri?.let { it in likedUris } == true,
    )
}

/** The exact new queue occurrences, not a media-id-only guess, for safe undo. */
internal fun smartMixQueueEntryIdentities(songs: List<Song>): List<QueueEntryIdentity> {
    val occurrences = mutableMapOf<Pair<String, String?>, Int>()
    return songs.map { song ->
        val key = song.videoId to song.queueEntryId
        val occurrence = occurrences[key] ?: 0
        occurrences[key] = occurrence + 1
        QueueEntryIdentity(song.videoId, song.queueEntryId, occurrence)
    }
}

/** Remove one preview row by local-file identity, not a possibly shared media ID. */
internal fun removeLocalSmartMixSelection(
    mix: LocalSmartMix.Mix,
    selection: LocalSmartMix.Selection,
): LocalSmartMix.Mix {
    val localUri = selection.song.localUri ?: return mix
    return mix.copy(
        selections = mix.selections.filterNot { it.song.localUri == localUri },
        totalDurationMs = (mix.totalDurationMs - selection.durationMs).coerceAtLeast(0L),
    )
}

@Composable
private fun localSmartMixReason(reason: String): String = stringResource(
    when (reason) {
        "From an artist you selected" -> R.string.smart_mix_reason_artist
        "Because you liked it" -> R.string.smart_mix_reason_liked
        "New to your listening history" -> R.string.smart_mix_reason_new
        "A track you have not played yet" -> R.string.smart_mix_reason_unplayed
        "A track worth rediscovering" -> R.string.smart_mix_reason_rediscover
        "A track you have played before" -> R.string.smart_mix_reason_played
        else -> R.string.smart_mix_reason_library
    },
)
