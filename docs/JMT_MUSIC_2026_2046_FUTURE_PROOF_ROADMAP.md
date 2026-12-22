# JMT Music — 2026–2046 Future-Proof Product and Architecture Research

**Research date:** 23 December 2026  
**Repository:** `hk1911369-eng/BitChord`  
**Product:** JMT Music, an additive fork of BitChord  
**Planning horizon:** 2026–2046  
**Status:** Research-backed direction, not a claim that planned features exist.

## Executive thesis

Do not try to predict one winning music interface for 2046. Build a durable personal music system whose library, taste, playback state and user choices survive changes in streaming providers, codecs, devices, AI models and interaction styles.

JMT's defensible product position is the combination of:

1. **One coherent library:** local files, permitted online sources and user-owned servers, with clear provenance and no provider required for local playback.
2. **Listener agency:** recommendations can be explained, tuned, reset, exported and disabled; no opaque algorithm owns the listener's taste.
3. **Playback truth:** the app reports only capabilities and output states it can actually verify.
4. **Continuity:** queue, playlists, history, metadata and preferences survive process death, device changes and provider failure.
5. **Privacy by default:** local processing first; external AI, scrobbling, analytics and cross-device sharing are explicit opt-ins.
6. **A simple surface over a deep system:** ordinary listening remains one-tap; advanced tools are progressive and contextual.

A twenty-year roadmap should therefore prioritize **stable abstractions and portable data**, not hard-code speculative hardware or AI features into the core.

## 1. What current evidence says

### 1.1 Discovery is moving from passive personalization to user-steered intent

Spotify's 2025 Prompted Playlist announcement describes natural-language playlist requests that use listening history and world context; its January 2026 discovery update describes text/voice DJ requests and more direct access from Home. This is a meaningful direction, but JMT should not copy a cloud-only, subscription-gated implementation.

**JMT implication:** expose a listener intent model first: duration, energy, familiarity, novelty, genre/artist exclusions, language, explicit-content policy, and source constraints. Translate natural language into this structured request only when a model is available. Keep deterministic local composition as the fallback and make every result editable.

Sources:
- https://newsroom.spotify.com/2025-12-10/spotify-prompted-playlists-algorithm-gustav-soderstrom/
- https://newsroom.spotify.com/2026-01-28/music-discovery-features/
- https://www.spotify.com/uk/safetyandprivacy/understanding-recommendations/

### 1.2 On-device AI is real, but not universal

Android ML Kit GenAI uses Gemini Nano through AICore for on-device tasks. Google's documentation describes local processing, offline operation and no per-request cloud inference cost, while also documenting device/model constraints and the need for hybrid inference when the task exceeds local capability.

**JMT implication:** AI must be an optional capability adapter, never a mandatory app dependency. The app must work without Gemini Nano, network access, model download, or a compatible NPU. Use small, bounded tools: interpret a request, search the local index, propose a playlist, explain a result. Do not give an agent unrestricted access to playback, files, accounts or network actions. Mutations require preview, confirmation and undo.

Sources:
- https://developers.google.com/ml-kit/genai
- https://developers.google.com/ml-kit/genai/agent/android
- https://developer.android.com/ai/adk

### 1.3 Shared and accessible audio is becoming a platform capability

Bluetooth LE Audio adds broadcast audio. Auracast can let compatible receivers join an audio broadcast, including public venue and assistive-listening scenarios. Android's support is expanding, but Google's own device guidance makes clear that phone and receiver compatibility both matter.

**JMT implication:** model audio output as a route/capability, not a fixed Bluetooth toggle. Long term, JMT may help users discover or initiate compatible shared broadcasts, but should not implement proprietary radio behavior or claim support without Android/OEM APIs and real-device tests.

Sources:
- https://www.bluetooth.com/learn-about-bluetooth/feature-enhancements/le-audio/
- https://www.bluetooth.com/media/le-audio/le-audio-faqs/
- https://blog.google/products-and-platforms/platforms/android/le-audio-auracast-support/

### 1.4 Spatial audio and head tracking must be negotiated, not marketed as universal

Android exposes Spatializer capability and state APIs. Whether spatialization works depends on the device implementation, current route, enabled system state, supported track parameters and (for head tracking) compatible headset sensors.

**JMT implication:** add an output-capability inspector only after the ordinary playback path is stable. The UI should distinguish source format, decoder output, app DSP, system spatialization, route and endpoint. Never label ordinary stereo as native immersive audio.

Sources:
- https://developer.android.com/media/grow/spatial-audio
- https://developer.android.com/reference/android/media/Spatializer
- https://source.android.com/docs/core/audio/implement-spatial-audio

### 1.5 Music identity and credits need richer data than title + artist

MusicBrainz provides linked entities for artists, recordings, releases, release groups, works, labels, places and identifiers such as ISRC and ISWC. Industry standards distinguish the recording from the musical work: ISRC identifies a recording; ISWC identifies a composition. DDEX RIN can carry contributor roles and recording-production information, but DDEX says an implementation licence is required.

**JMT implication:** avoid collapsing a song, recording, album release and file into one Song row. Preserve source IDs and local file IDs separately; merge only when confidence is high or the user confirms. Use open metadata sources and public identifiers where permitted. Do not adopt a licensed DDEX message standard without a legal/licensing review.

Sources:
- https://musicbrainz.org/doc/MusicBrainz_API
- https://musicbrainz.org/doc/Fingerprinting
- https://www.iso.org/standard/64817.html
- https://www.iswc.org/iswc
- https://kb.ddex.net/implementing-each-standard/recording-information-notification-%28rin%29/rin-faq/

### 1.6 Provenance and AI disclosure are becoming machine-readable

C2PA's music guidance covers AI disclosure, credits and production history. Its specification describes tamper-evident provenance, but explicitly does not determine copyright ownership, licensing, artistic merit or legal eligibility.

**JMT implication:** in the future, JMT can display verified provenance when it exists and clearly label missing or unverifiable data. Never infer that a track is licensed, human-made or copyright-safe merely because a provenance manifest exists—or infer that it is AI-generated because no manifest exists.

Sources:
- https://spec.c2pa.org/specifications/specifications/2.4/music/guidance_applying_content_credential_music_assets.html
- https://spec.c2pa.org/specifications/specifications/2.5/specs/C2PA_Specification
- https://c2pa.org/faqs/

### 1.7 Offline-first is a strategic advantage, not a legacy mode

Strong Android local-player competitors demonstrate that users value fast local libraries, correct album-artist/disc metadata, SD-card support, gapless playback, persistent queues, ReplayGain, Android Auto and private offline operation. Hybrid players demonstrate demand for combining local files and personal servers. These are proven user needs; they should precede speculative AI features.

**JMT implication:** preserve local playback as a first-class mode with no account requirement. Make remote providers optional adapters. Build incremental scans, stable library identity, resilient playlists, download visibility, backup/export and graceful operation when every remote source is unavailable.

Sources:
- https://f-droid.org/packages/org.oxycblt.auxio/
- https://github.com/OxygenCobalt/Auxio
- https://play.google.com/store/apps/details?id=app.symfonik.music.player
- https://symfonium.app/

### 1.8 Bangladesh and emerging-market constraints matter

A 2025 GSMA Bangladesh study reported near-universal 4G population coverage but materially lower mobile internet use and average data traffic than peer markets. BBS-reported 2026 statistics show mobile phones remain the dominant access path. The implication is not to assume every listener has expensive headphones, unlimited data or reliable connectivity.

**JMT implication:** optimize for modest storage, battery, RAM and data budgets; make download quality and cache use explicit; allow discovery and library management to work offline; keep app language and music metadata Unicode-safe; support Bangla and transliteration search as a deliberate product capability. Treat network speed as variable, not as a constant.

Sources:
- https://www.gsma.com/newsroom/press-release/high-spectrum-fees-risk-slowing-bangladeshs-digital-future-new-gsma-study-finds/
- https://www.gsma.com/connectivity-for-good/spectrum/wp-content/uploads/2025/09/090925-Spectrum-pricing-in-Bangladesh.pdf
- https://www.bssnews.net/special-stories/435476
- https://developer.android.com/guide/topics/resources/internationalization

## 2. Twenty-year horizon: confidence tiers

These are product-planning horizons, not predictions that a specific device or standard will dominate.

| Horizon | Direction | Confidence | JMT response |
|---|---|---:|---|
| 2026–2029 | Natural-language discovery, local AI, richer recommendation controls | High | Structured intent model, local-first recommender, optional AI adapter |
| 2026–2030 | LE Audio/Auracast and broader assistive/shared listening | High | Route capability model; support only through public platform APIs |
| 2026–2032 | Spatial audio and head-tracked listening on supported routes | High | Capability detection and truthful quality diagnostics |
| 2027–2035 | Better semantic music search, embeddings and multimodal discovery | Medium-high | Provider-neutral metadata index; local search first; embeddings replaceable |
| 2027–2035 | Provenance and AI-origin signals in music assets | Medium-high | Optional C2PA/provenance reader; distinguish verified from unknown |
| 2030–2040 | More ambient, wearable, automotive and multi-device listening | Medium | Headless playback domain, device-aware queue/session sync, accessibility |
| 2030–2046 | Generative music, personalized edits/remixes and interactive audio | Medium-low | Treat as licensed, user-directed creation tools; preserve source and rights lineage |
| 2035–2046 | New codecs, neural rendering, immersive environments and novel interfaces | Speculative | Pluggable codec/output/rendering boundaries; do not hard-code assumptions |

The robust investment is not “build a holographic music player.” It is to make the library, playback and user intent independent of today's screen, codec, provider and model.

## 3. Product architecture that can survive platform change

### A. Canonical music identity graph

Keep separate entities for:
- **MusicWork:** composition identity, writers/composers and work identifiers where available.
- **Recording:** a specific performance/mix/master; ISRC and MusicBrainz Recording ID when available.
- **Release:** album/single/EP/edition, release date, label, track/disc ordering and release identifiers.
- **Artist / Contributor:** stable identity, display names, aliases and role-based credits.
- **MediaAsset:** local file, cached download, provider stream or remote server resource.
- **ProviderReference:** source-specific IDs, URLs and availability state.

Use confidence-scored matching. Never assume identical title + artist means identical recording. Preserve remaster, live, acoustic, radio edit, remix, clean/explicit and alternate-language relationships.

### B. Provider-neutral playback boundary

Use a narrow playback contract with source adapters. A provider supplies a playable item and capabilities; the playback layer owns queue semantics, session state, route changes, errors and recovery. Local files must remain playable when remote adapters fail or are removed.

Provider adapters must be isolated by permissions, authentication scope, terms-of-service review, rate limits and failure handling. No private API scraping, DRM circumvention, credential harvesting or provider lock-in.

### C. Durable offline library and portability

- Stable internal IDs independent of file paths and provider IDs.
- Incremental and cancellable scans; SD-card/removable-volume awareness.
- Persistent queue and playback position with process-death recovery.
- Export/import for playlists, preferences, library metadata and user-created mixes.
- Backup/restore with clear inclusion/exclusion rules; never silently back up credentials or protected downloads.
- Conflict-aware sync if multi-device support is added; keep offline edits and explain conflicts.
- Cache/download manager with storage budgets, network policy, integrity checks and explicit cleanup.

### D. Listener-controlled recommendation system

Build in layers:
1. Deterministic local signals and transparent rules.
2. User-editable controls: more/less familiar, more/less adventurous, artist/genre/language exclusions, popularity/diversity, explicit policy and duration.
3. Explanations tied to the actual ranking signals.
4. Optional local embeddings or audio features.
5. Optional cloud/collaborative signals only with consent and a clear privacy explanation.

Evaluate more than click-through: novelty, diversity, completion, repeat fatigue, artist concentration, skipped tracks, user edits, trust and perceived control. Include a reset and “why this?” affordance. Avoid inferring sensitive traits from listening history.

Research: https://research-portal.uu.nl/en/publications/user-driven-fairness-in-music-recommendations-effects-on-experien/ and https://www.sciencedirect.com/science/article/pii/S1574013724000029

### E. Capability-based audio output

Represent capabilities dynamically:
- Decoder and container support.
- Source codec, sample rate, bit depth and channel count.
- App DSP state, resampling and normalization.
- Android audio output path and observable mixer attributes.
- Bluetooth codec/LE Audio route, USB DAC and wired output where exposed.
- Spatializer availability/enabled/canBeSpatialized state.
- Offload eligibility and gapless constraints.
- Battery/thermal trade-offs.

The UI must say “reported by source,” “decoded as,” “processed by app,” “system route reports,” or “not observable” rather than presenting one unqualified “Hi-Res” badge. Android Media3 documents offload preferences and gapless constraints; offload can trade away speed changes or other processing.

Sources:
- https://developer.android.com/reference/androidx/media3/common/TrackSelectionParameters.AudioOffloadPreferences
- https://developer.android.com/media/optimize/audio-focus
- https://developer.android.com/media/media3/session/background-playback

### F. Optional intelligence layer

AI may:
- Convert “play 40 minutes of Bengali rock, mostly familiar but include a few discoveries” into a structured mix request.
- Search local metadata and explain matches.
- Suggest duplicate/alternate recording groupings for user approval.
- Generate playlist names or summaries.
- Help troubleshoot playback using redacted diagnostics.

AI must not:
- Upload listening history or local files without consent.
- silently delete, move or edit music files.
- silently change provider/account settings.
- claim legal rights, authorship or provenance without verified evidence.
- become the only way to search or play music.

Use a capability interface so Gemini Nano, another local model, a cloud model or no model can be selected without changing the domain core. Bound tool permissions, set time/resource budgets and require confirmation for irreversible actions.

### G. Accessibility and context

Treat captions/lyrics, scalable text, TalkBack semantics, reduced motion, color contrast, hearing-assist compatibility, language selection and safe car interaction as core requirements. Context-aware suggestions must be explainable and opt-in; do not assume location, activity, emotion or health state from sensor data.

## 4. Prioritized roadmap

### P0 — Finish the foundation already in progress

1. Verify Smart Mix's exact-head Android unit tests, app dev APK and TV dev APK.
2. Integrate Smart Mix into a simple listener-facing Compose flow and playback queue only after the engine is verified.
3. Add empty, loading, permission-denied and no-eligible-track states.
4. Persist the user's chosen mix and allow edit/regenerate/undo.
5. Test process recreation and offline operation; do not claim device validation until performed.

### P1 — Make the library dependable and portable

1. Audit inherited library, queue, downloads, source adapters and playback resumption before rewriting anything.
2. Add stable internal media identity and source-reference mapping.
3. Improve Unicode-aware search, Bangla/English mixed queries and optional transliteration matching.
4. Add robust metadata preservation: album artist, multiple artists, composer, disc/track numbers, original dates and recording version.
5. Add user-visible backup/export/import and cache/storage controls.

### P2 — Build a genuinely controllable discovery system

1. Add taste controls and per-track “more/less like this.”
2. Add daily/weekly mixes, rediscovery and artist/album exploration.
3. Explain recommendations and allow users to inspect and reset local signals.
4. Add local semantic search only after the metadata index is correct and measured.
5. Make collaborative recommendations optional; avoid requiring a social graph.

### P3 — Audio and device intelligence

1. Create an output capability inspector and honest quality diagnostics.
2. Validate gapless, crossfade, offload, USB and Bluetooth behavior on a device matrix.
3. Add spatial-audio awareness using Android capability APIs.
4. Add Auracast/shared-audio affordances only where OS/OEM APIs and hardware support exist.
5. Extend Android Auto, TV and Wear OS experiences without forking core queue semantics.

### P4 — Provenance, creator context and responsible AI

1. Display richer credits and work/recording/release relationships.
2. Read public provenance/Content Credentials when present; show verification status and limitations.
3. Add optional on-device prompt-to-mix and library Q&A.
4. Add cloud intelligence only as a separately consented provider.
5. Evaluate legal, licensing, model safety, data retention and regional availability before any generative remix feature.

### P5 — Long-horizon experiments

Only pursue after P0–P4 are reliable:
- Adaptive spatial scenes and head-tracked playback.
- Shared listening and synchronized personal queues across devices.
- Ambient or wearable interfaces.
- User-directed generative arrangements/remixes with provenance and rights controls.
- New codec/rendering adapters as standards mature.

## 5. GO/NO-GO rules for future features

Every substantial feature needs:
- A user problem and a simpler non-AI fallback.
- Exact supported Android/API/device matrix.
- Data sources, permission scope and privacy impact.
- Licensing, copyright, provider terms and attribution review.
- Offline and degraded-network behavior.
- Accessibility and low-resource-device behavior.
- Unit, integration and device verification appropriate to the claim.
- Rollback, migration and export strategy.
- Evidence tied to the exact candidate SHA.

**Automatic NO-GO:** required paid API without approval; private/undocumented provider API dependency; DRM bypass; user data uploaded without informed consent; unsupported audio-quality claims; destructive AI action without confirmation; loss of local library/queue data; or a feature that silently degrades inherited playback.

## 6. What not to build yet

- A mandatory cloud AI subscription.
- A custom codec or DSP engine before auditing the inherited Media3/USB paths.
- A proprietary social network before core listening and queue reliability.
- Blockchain/NFT ownership features; a token does not establish copyright.
- Automatic emotion/activity inference from private sensor data.
- Always-on location-aware listening.
- A “2046 interface” based on speculative hardware.
- A proprietary music metadata database when stable identifiers and interoperable sources are available.

## 7. Research limitations

- A twenty-year technology forecast is inherently uncertain. The 2035–2046 rows are scenario planning, not promises.
- Vendor feature announcements establish product direction, not universal availability.
- Android capability APIs do not prove physical output quality or user-perceived audio quality.
- Public identifiers and provenance manifests do not prove rights ownership or licensing.
- Competitor feature lists are useful for product comparison, not independent proof of implementation quality.
- This document does not authorize new paid services, provider integrations, code reuse, signing, release, merge or distribution.

## Research references

- Android Media3 and playback: https://developer.android.com/media/media3
- Android app quality: https://developer.android.com/docs/quality-guidelines/core-app-quality
- Android Auto recommendations: https://developer.android.com/design/ui/cars/guides/app-types/provide-recommendations
- Android backup: https://developer.android.com/identity/data/autobackup
- Android internationalization: https://developer.android.com/guide/topics/resources/internationalization
- Bluetooth LE Audio: https://www.bluetooth.com/learn-about-bluetooth/feature-enhancements/le-audio/
- MusicBrainz API: https://musicbrainz.org/doc/MusicBrainz_API
- C2PA music guidance: https://spec.c2pa.org/specifications/specifications/2.4/music/guidance_applying_content_credential_music_assets.html
- EU AI Act Article 50: https://eur-lex.europa.eu/legal-content/EN/TXT/?uri=CELEX:32024R1689


## 8. Community signal check (anecdotal, not representative)

Recent Android music-player discussions on Reddit repeatedly surface a small set of practical expectations:
- **Simple, responsive navigation** matters as much as feature count. Some users prefer the fluidity and low-friction gestures of a focused player over a highly configurable interface.
- **Offline reliability and library organization** remain core reasons people choose local players. Users mention playlists, large libraries, shuffle quality, tag handling and local file compatibility.
- **Lyrics are a meaningful differentiator**, but users report trade-offs between strong automatic synced-lyrics retrieval and otherwise polished local-player UX.
- **Storage/cache transparency matters.** Anecdotal reports describe unexpectedly large app storage and cached tracks that are not reliably playable offline. This reinforces the need for visible cache accounting, integrity checks and a clear distinction between a downloaded file and a temporary cache.
- **Customization has two sides:** enthusiasts value advanced EQ, folder views, server integrations and extensive configuration; ordinary listeners can find crowded controls and complex navigation overwhelming.

These threads are small, self-selected samples. They are useful for identifying recurring friction, not for estimating market share or claiming consensus. JMT should validate these themes with structured user testing rather than treating Reddit votes as product requirements.

Discussion samples:
- https://www.reddit.com/r/androidapps/comments/1os98cl/best_offline_music_player/
- https://www.reddit.com/r/androidapps/comments/1s8axhm/whats_the_best_free_music_player/
- https://www.reddit.com/r/androidapps/comments/1mylbah/what_app_do_you_recommend_to_listen_to_music_with/
- https://www.reddit.com/r/Symfonium/comments/1w6di4i/poweramp_vs_symfonium/
- https://www.reddit.com/r/androidapps/comments/1wr8ffd/local_mp3_players_always_have_downsides/

