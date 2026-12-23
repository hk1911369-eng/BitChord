# JMT Music — Product Expectations and Durable Requirements

**Canonical repository:** https://github.com/hk1911369-eng/JMT-Music  
**Product:** JMT Music, an additive fork of BitChord  
**Status:** Authoritative product-direction document; planned capabilities are not claims of implementation.

This document consolidates owner-established expectations and the researched product direction into a durable repository record. It is intentionally explicit about the difference between requirements, research-derived opportunities, inherited capabilities that must be audited, and features actually verified.

## 1. Product mission

Build JMT Music into a reliable, polished, listener-first Android music application that unifies excellent online discovery/listening with excellent local-library and offline playback. It should feel like one coherent music system, not a collection of unrelated provider screens.

The ambition is to combine the strongest useful ideas from Spotify, YouTube Music, Apple Music, TIDAL, Qobuz, Deezer and other relevant services, alongside excellent open-source Android players such as Pixel Player/PixelPlayerOSS, Auxio and Finamp. Learn from their mechanics and UX; do not blindly copy their feature count, proprietary assets, private APIs, code or branding.

The product must be genuinely useful to an ordinary listener while retaining discoverable advanced controls for enthusiasts.

## 2. Non-negotiable product principles

1. **Additive, not destructive:** preserve and improve inherited BitChord capabilities. Do not silently remove, degrade or strand working features during rebranding, redesign or refactoring.
2. **Local-first resilience:** local music playback must remain usable without an account, internet connection or online provider.
3. **One coherent library:** make local files, permitted online sources and optional user-owned servers feel consistent while showing where each item comes from.
4. **Listener agency:** recommendations, history, personalization and social features must be explainable, controllable, resettable and disableable.
5. **Playback truth:** show only audio format, quality, codec, sample rate, bit depth, spatial or bit-perfect claims that the app can actually substantiate.
6. **Simple surface, deep capability:** keep primary navigation small; progressively disclose advanced features instead of turning Home into a control panel.
7. **Privacy by default:** do not transmit private listening history or personal data to external services without clear disclosure and consent.
8. **No forced AI or paid dependency:** core listening must never depend on an AI model, paid API, paid service or cloud connection. AI is optional and must fail gracefully.
9. **Reliable state:** queues, playlists, downloads, preferences and playback state should survive expected lifecycle events and recover cleanly.
10. **Evidence before claims:** source presence is not feature completion; tests, device checks and real user journeys must be recorded separately.

## 3. Product identity, design and user experience

### 3.1 Brand and compatibility
- The app is JMT Music, not a chemistry-only or generic BitChord-branded product.
- Preserve application/package ID `com.music.bitchord` for upgrade continuity unless the owner separately authorizes a migration.
- Preserve upstream attribution, GPL-3.0 obligations and third-party license notices.
- Do not copy competitor logos, proprietary assets or branding.

### 3.2 Genuine optical Liquid Glass
The owner explicitly rejected treating ordinary blur or translucent cards as Liquid Glass. A blur-only surface is not sufficient.

The Android implementation should use an original optical material inspired by publicly documented Liquid Glass principles, with:
- Real backdrop sampling rather than a static tinted panel.
- Edge bending/refraction and controlled displacement.
- Restrained chromatic dispersion where appropriate.
- Directional specular highlights, rim lighting/reflections and depth separation.
- Responsive interaction and coherent transitions.
- Appropriate contrast, legibility and material variants.
- Accessibility overrides and performance fallbacks.
- Honest fallback on unsupported Android versions; never label blur-only rendering as full optical glass.

Use glass selectively on functional floating/navigation surfaces. Do not put glass on every card or stack glass over glass. Verify on real hardware with moving, colorful content behind the surface. Apple's native renderer is proprietary to Apple platforms; JMT's Android work must be described as an original Android implementation, not Apple's native renderer or pixel-identical parity.

### 3.3 Primary information architecture
Keep the main navigation familiar and restrained:
- **Home:** continue listening, immediate play, personal radio/mixes and a small amount of useful discovery.
- **Search:** one search experience for tracks, artists, albums, playlists, lyrics and available sources; filters remain secondary.
- **Library:** liked songs, playlists, albums, artists, downloads, history and local files.
- **Now Playing:** always reachable from the mini-player; clear access to artwork, transport, queue, lyrics, output/quality and track details.

Do not create a separate top-level tab for every feature. Preserve existing routes and advanced capabilities when improving navigation.

### 3.4 Home and Now Playing
Home should quickly answer:
- What can I play immediately?
- What fits my taste right now?
- What is new or worth exploring?

Avoid a wall of algorithmic carousels. Allow users to hide/reorder where appropriate and explain why recommendations appear.

Now Playing should prioritize listening:
- Large, obvious play/pause and next controls.
- Readable track and artist identity; artwork as a visual anchor.
- Accessible queue, lyrics, output, quality, credits and related music.
- Consistent mini-player while browsing.
- Queue gestures must have visible alternatives and undo; gestures must not be the only way to act.

### 3.5 Onboarding and localization
- Do not block playback or require account linking during onboarding.
- Optional taste selection should be skippable and editable later.
- Support localization and robust search for relevant languages, including Bangla where technically and linguistically validated.
- Respect system font scale, contrast, reduced transparency and reduced motion.

## 4. Core listening and library requirements

These are target capabilities and preservation/audit requirements, not assertions that every item is currently implemented or verified.

### 4.1 Playback
- Reliable online and local playback.
- Background playback, media session, notification and lock-screen controls.
- Headset, Bluetooth, audio focus, call interruption and route-change handling.
- Play/pause, seek, next/previous, shuffle, repeat, autoplay and queue editing.
- Persistent queue and restoration after process death/restart where appropriate.
- Gapless playback and configurable crossfade/transition behavior.
- Playback speed and sleep timer.
- Stable playback through navigation, screen lock, network changes and provider failures.

### 4.2 Local library and offline
- Local scanning, browsing and metadata editing/handling.
- Correct artist vs album-artist grouping, multi-artist credits, album/disc/track ordering, dates and folder context.
- Large-library responsiveness; incremental and recoverable scans.
- Local playlists, favourites/likes, history and statistics.
- Downloads with explicit state, storage location, free-space awareness, cache visibility, duplicate handling and failure recovery.
- Offline playback and local Smart Mix without internet or sign-in.
- Backup/restore for supported user-owned library metadata, playlists and preferences, with clear scope and conflict handling.
- SD-card and removable-storage behavior where Android/device APIs permit.

### 4.3 Online discovery and sources
- Search/browse across sources the app is legally and technically permitted to support.
- Clear source/provenance indicators and honest distinction between streamed, cached, downloaded and user-owned content.
- Resilient behavior when providers are unavailable, rate-limited or unauthenticated.
- Data-saver/low-bandwidth behavior and user-visible download/stream quality controls.
- Do not assume provider availability, API permission, catalogue rights or feature parity by country, plan or account.

### 4.4 Lyrics, metadata and integrations
Audit and preserve inherited capabilities where present and legally supported:
- Lyrics providers and synchronized lyrics where available.
- Album artwork and metadata.
- Spotify/Google sign-in or provider integrations only where existing authorized APIs and terms permit.
- YouTube Music or other source integrations only where access is authorized and compliant; no private API scraping or DRM bypass.
- Discord Rich Presence, Last.fm and ListenBrainz scrobbling, subject to user consent and provider availability.
- Optional Jellyfin, Navidrome, Subsonic/Plex-style or other user-owned server adapters only after architecture, license, security and maintenance review.
- Android Auto, Android TV and Wear OS experiences where applicable.
- USB audio, output routing and specialist audio controls where supported by device and Android APIs.

These items must be audited against the actual source tree and current provider terms before being described as supported.

## 5. Audio integrity and advanced controls

- Equalizer and audio processing controls, including explicit on/off state.
- Optional ReplayGain/normalization; do not silently alter sound.
- Codec, sample rate, bit depth and stream-quality reporting only from observable, verified stages.
- Distinguish source metadata, decoder output, DSP/resampling, AudioTrack, AudioFlinger/HAL, device-reported capability and physical endpoint.
- Bit-perfect, Hi-Res, lossless, spatial and USB DAC claims require appropriate instrumentation and real supported endpoints.
- Test clipping, silence, channel mapping, seek discontinuities, gapless transitions, crossfade, latency, thermal and battery impact as relevant.
- Never infer physical output quality from a UI badge, file metadata or telemetry alone.

## 6. Discovery, personalization and Smart Mix

### 6.1 Recommendation principles
Start with a deterministic, local-first ranking baseline before introducing machine learning. Potential signals include likes, saves, playlist additions, full listens, replays, skips, explicit dislikes and hide/block feedback. Use recency, freshness, novelty and diversity without repetitive recommendations.

Explain recommendations in plain language. Provide controls such as more/less like this, don't play this artist, why am I seeing this, pause history, clear signals, reset taste, export data and disable personalization. Do not pretend a new user is personalized before sufficient signals exist.

### 6.2 Smart Mix
The current engine task is a local-only foundation. The intended user-facing experience includes:
- **Comfort:** familiar/liked listening.
- **Discover:** less familiar or less recently played listening.
- **Balanced:** a mixture.
- Local-only selection where possible, with no network dependency.
- Duration and maximum track-count controls.
- Artist diversity and duplicate/invalid-track filtering.
- Honest explanations for track selection.
- Preview before replacing the queue.
- Clear empty/no-eligible-track states.
- Listener control to edit, regenerate, undo and preserve the existing queue when appropriate.
- Persistence of relevant settings and safe restoration after process recreation.

Do not claim the engine is integrated into Home, Library or playback until the UI, queue behavior, persistence, lifecycle and tests are complete.

### 6.3 Additional discovery ideas
Research-derived opportunities, to be prioritized only after core reliability:
- One-tap radio/stations from a song, artist, album, playlist, mood or search.
- Daily/weekly mixes, new releases from followed artists and rediscovery of forgotten library tracks.
- Mood/activity and genre inclusion/exclusion controls.
- Track/version grouping (studio, live, acoustic, remix, cover, clean/explicit).
- Explore-this-track with related artists/albums, credits, genre/label context and editorial links.
- Taste Blend/shared queue, listening parties and privacy-aware recaps.
- Artist/label following, release notifications, concert and purchase links.
- Classical search by composer/work/movement/performer where metadata supports it.

These are opportunities, not owner-approved commitments to ship every item.

## 7. Intelligence and EIRS problem-solving

Apply the JMT Academy EIRS methodology to music-app engineering and troubleshooting:
- Search verified lessons before debugging.
- Create task capsules for substantial work with allowed/prohibited paths and acceptance criteria.
- Reproduce failures and preserve actual evidence.
- Form hypotheses and use falsifying experiments.
- Add regression tests before or alongside fixes.
- Record incidents, including failed attempts and confirmed/unknown root cause.
- Promote only evidence-backed reusable lessons.
- Maintain an evidence ledger tied to exact commit SHAs, environments, workflow IDs and limitations.
- Update durable handoff documents before stopping.
- Use a GO/NO-GO gate for substantial changes and releases.

The EIRS repository system is retrieval and process discipline, not model retraining or guaranteed autonomous self-improvement.

Future JMT Music intelligence may include music/library knowledge graphs, conversational "play something for..." requests, optional voice controls, audio diagnostics and explainable personalization. Keep AI optional, privacy-conscious, cost-aware and non-blocking. No weak local model should be presented as a substitute for a capable general assistant. Never require a paid API for basic music playback.

## 8. Privacy, security, legal and platform constraints

- Preserve GPL-3.0 and all upstream/third-party notices.
- No proprietary code/branding reuse, private API scraping, DRM bypass, paywall bypass, credential harvesting or unauthorized access.
- No secrets, tokens, keystores, private listening history or personal account data in repository records.
- Secure credential storage and explicit account consent.
- Validate URLs, untrusted metadata, WebView/addon boundaries, deep links and exported components.
- Minimize permissions, background work, analytics and external data sharing.
- Keep external integrations optional and isolate their failures from local playback.
- Avoid mandatory paid services/dependencies unless the owner explicitly approves.
- Preserve package ID `com.music.bitchord`, signing/update continuity and app identity unless separately authorized.
- Test phone, Android TV and Wear OS targets where changed or supported.

## 9. Competitive and open-source benchmark principles

Use competitors as sources of product mechanics, not feature-count targets:
- Spotify: discovery, mixes, queue and broad ecosystem patterns.
- YouTube Music: catalogue discovery and user library patterns, subject to lawful provider access.
- Apple Music: editorial context, library, lyrics and polished player interactions.
- TIDAL/Qobuz: transparent audio quality, credits, editorial discovery and specialist listening.
- Deezer: user-tunable Flow and low-friction feedback.
- Amazon Music: contextual track information and hands-free interaction.
- SoundCloud/Bandcamp: independent creators, remixes, artist support and provenance.
- Pandora: simple radio and positive/negative feedback.
- PixelPlayerOSS: local Smart Mix, offline playback, self-hosted sources and backup/restore.
- Auxio: library semantics, local-first performance and playback persistence.
- Finamp: user-owned servers, downloads and adaptive streaming.

Before adopting any external code or integration, inspect its license, API terms, security, maintenance and compatibility. Research references in the future-proof roadmap are supporting material, not a blanket approval to copy or integrate.

## 10. Delivery priorities

### P0 — preserve and finish the foundation
- Audit inherited functionality and establish a feature inventory.
- Complete and validate identity, accessible navigation and visual system.
- Verify core playback, queue, downloads, local library and persistence.
- Finish EIRS and CI reliability work.
- Validate optical glass on supported hardware and honest fallbacks.

### P1 — listener-visible core improvements
- Search, Now Playing, mini-player and queue usability.
- Local/offline reliability and download management.
- Lyrics and metadata correctness.
- Smart Mix UI and playback integration after engine verification.
- Data saver, quality transparency and failure states.

### P2 — distinctive discovery and intelligence
- Radio/mixes, explainable recommendations and library rediscovery.
- Optional conversational music requests and personalization controls.
- Self-hosted integrations after security and licensing review.

### P3 — specialist and ecosystem features
- Advanced audio/DAC controls, BPM/key, spatial formats where actually supported.
- Cross-device handoff, Android Auto, widgets, TV and Wear OS refinements.
- Social listening and creator-support experiences with privacy controls.

Do not let P2/P3 work displace P0 playback reliability.

## 11. Definition of done

A feature is not done merely because code exists or a branch compiles. Record separate evidence for:
1. Source implementation and code review.
2. Unit/integration tests on the exact candidate SHA.
3. UI states, persistence and lifecycle behavior.
4. Real-device checks when device behavior matters.
5. Provider/account journeys when external integrations matter.
6. Accessibility, localization and performance when relevant.
7. License/security/privacy review when relevant.
8. Limitations, rollback/recovery and handoff.

Classify each capability as **inherited/unverified**, **planned**, **in progress**, **implemented**, **CI-verified**, **device-verified** or **release-verified**. Never collapse these states into a misleading completion percentage.

## 12. Owner-confirmed engineering guardrails

- Canonical repository: `hk1911369-eng/BitChord`.
- Preserve `com.music.bitchord`.
- Preserve GPL-3.0 and upstream attribution.
- Use focused branches and PRs; do not push directly to main.
- Keep Liquid Glass/rebranding work isolated from unrelated EIRS tasks.
- Do not merge, sign, publish, deploy or distribute without explicit owner authorization.
- Never fabricate tests, screenshots, device checks, user journeys or percentages.
- Inspect live GitHub state before every continuation and follow the recorded next action.
- Keep `docs/CURRENT_WORK_STATE.md`, task capsules, incident log, lessons and evidence ledger current.

## 13. Known open decisions and uncertainty

This document deliberately does not silently decide:
- Which third-party streaming providers can legally and reliably be supported in each region.
- Which optional integrations should be retained, replaced or removed after source/API audit.
- Whether social, shared listening, voice, cloud sync or server adapters should ship, and in what order.
- Exact minimum Android versions and device performance budgets beyond current implementation constraints.
- Exact privacy defaults for optional scrobbling, analytics and cross-device sync.

Resolve these through focused research, architecture inspection and explicit owner decisions. Until then, treat them as conditional opportunities rather than release requirements.

## 14. Source of truth and maintenance

- This file is the consolidated product-expectations index.
- `docs/JMT_MUSIC_2026_2046_FUTURE_PROOF_ROADMAP.md` contains the longer research rationale and competitor/open-source comparisons.
- `docs/JMT_MUSIC_EIRS_RESUME_PROMPT.md` defines session recovery.
- `docs/JMT_MUSIC_GO_ON_PROMPT.md` is the copyable continuation prompt.
- `docs/JMT_MUSIC_GO_NO_GO_PROMPT.md` defines release/change gates.
- `docs/CURRENT_WORK_STATE.md` records the current live engineering state.
- `.jmt/` records task capsules, incidents, lessons and exact-SHA evidence.

When the owner makes a new durable product decision, update this document and the relevant task/handoff record in the same focused PR. Preserve decision history; do not rewrite uncertainty as fact.
