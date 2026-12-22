# JMT Music — Competitive Research, UX Principles, and Product Roadmap

**Status:** Expanded research baseline and implementation contract  
**Base:** BitChord fork. Preserve all upstream functionality, GPL-3.0 notices, attribution, and third-party licences.

## 1. Product thesis

JMT Music should feel like one coherent, premium music companion — not a settings-heavy collection of unrelated features. It should be immediately usable by someone who only wants to press Play, while deeper controls remain available when needed.

**Non-negotiable rule: additive development.** No existing playback, source, library, download, lyric, audio, integration, TV, Wear OS, or accessibility feature may be removed or silently degraded to make room for new features. Before implementing a new capability, audit the inherited code and reuse/extend an existing implementation where possible.

Study competitors' product mechanics and user value. Do not copy proprietary source code, branding, artwork, trade dress, private APIs, paid catalogues, or subscription entitlements. Integrations must use permitted APIs and respect the user's existing access.

## 2. Competitive research: what is worth learning

### Spotify
- Made For You mixes use listening, sharing, saves, skips, and signals from listeners with similar taste. Discover Weekly, Release Radar, On Repeat/Repeat Rewind, and Daylist provide different discovery intents and refresh rhythms.
- DJ supports text/voice requests to change the listening mood; Prompted Playlist turns natural-language intent into an editable playlist.
- Blend, Jam, collaborative playlists, queue control, and cross-device continuity turn music into a social and continuous activity.
- **JMT adaptation:** a simple "Play something for me" entry point; explainable daily/weekly mixes; New Releases from followed artists; rediscovery of saved-but-forgotten tracks; optional shared queue and taste blend.
- Sources: Spotify playlist personalization (https://support.spotify.com/uk/article/find-playlists/); DJ (https://support.spotify.com/us/article/dj/); 2026 discovery controls (https://newsroom.spotify.com/2026-01-28/music-discovery-features/).

### YouTube Music
- Samples offers a vertical preview feed and previews from artist, album, playlist, and mix pages.
- Ask Music accepts natural-language or voice requests to create radio mixes/playlists, discover artists, and explore music/podcast topics; availability is membership/region dependent.
- Its breadth of official recordings, live versions, covers, remixes, and DJ sets is a differentiator, as is audio/video context.
- **JMT adaptation:** optional preview cards (never autoplay with sound unexpectedly); group alternate versions; make source and version clear; "More like this" from the current track; voice/text request composer where a permitted model/provider is configured.
- Sources: Samples help (https://support.google.com/youtubemusic/answer/13468882); Ask Music help (https://support.google.com/youtubemusic/answer/17090260); 2026 product announcement (https://blog.youtube/news-and-events/made-on-youtube-music-new-discovery-features/).

### Apple Music
- Discovery Station, personalized picks, artist/album recommendations, editorial radio, and artist notifications.
- AutoMix creates DJ-like transitions; lyrics include timed highlighting, translations, and pronunciations on supported tracks; Sing adds vocal controls.
- Lossless/Hi-Res Lossless, Spatial Audio, Music Haptics, concert discovery, and a distinct classical-music discovery/search model.
- **JMT adaptation:** polished transitions; synchronized lyric focus and optional translations; verified quality indicators; artist-follow notifications; contextual credits and concert links; classical metadata only when source data supports it.
- Sources: Apple Music features (https://www.apple.com/apple-music/); App Store feature summary (https://apps.apple.com/us/app/apple-music/id1108187390).

### Deezer
- Flow is an endless personalized soundtrack; Flow Tuner lets listeners include/exclude genres and subgenres.
- SongCatcher identifies music; Shaker/taste-sharing features make it easier to compare and share taste; lyrics and translation support deeper listening.
- Deezer's 2026 Flow Tuner announcement emphasizes user control over genre/subgenre inputs and excludes AI-generated tracks from Flow under its stated policy.
- **JMT adaptation:** one-tap endless radio; simple genre/mood chips; "less like this" and "more like this" feedback; optional music identification; clear preference reset.
- Source: Deezer Flow Tuner (https://newsroom-deezer.com/2026/02/deezer-launches-flow-tuner-personalized-recommendations/).

### Qobuz
- Editorially led discovery; artist/album/label context; detailed credits and technical file information.
- 2026 mobile update introduced a redesigned player, synchronized real-time lyrics and translations, an Explore section for similar artists/albums/radio/playlists/label/genre, and swipe-based queue management.
- **JMT adaptation:** a compact "Explore this track" panel; clear songwriter/producer/performer credits; lyric translation when licensed/available; swipe queue actions with undo; show actual stream codec/bit depth/sample rate rather than marketing labels.
- Sources: Qobuz player/lyrics announcement (https://www.qobuz.com/us-en/magazine/story/2026/07/23/qobuz-unveils-a-new-player-and-real-time-lyrics/); Qobuz community release (https://community.qobuz.com/press-en/qobuz-unveils-a-new-player-and-real-time-lyrics).

### TIDAL
- HiRes FLAC up to 24-bit/192 kHz (where available), standard lossless FLAC, lower-data modes, and DJ integrations with selected partner software/hardware.
- **JMT adaptation:** quality badge derived from the actual decoded stream; data-saver mode; optional BPM/key metadata and DJ export only when source metadata and rights allow.
- Sources: TIDAL quality guide (https://support.tidal.com/hc/en-us/articles/17412130162961-HiRes-FLAC-audio); DJ integrations (https://tidal.com/djs).

### Amazon Music
- X-Ray exposes credits, related playlists, and track/artist facts during playback.
- Alexa+ supports natural-language music requests, recommendations, playlist creation, and iterative refinement; synced lyrics are available on supported songs.
- **JMT adaptation:** "About this track" with verified credits/facts; voice search and queue requests; optional hands-free controls; never invent credits or trivia when metadata is missing.
- Sources: Amazon X-Ray FAQ (https://artists.amazonmusic.com/faqs); Alexa+ in app (https://digprjsurvey.amazon.com/csad/help/node/TfGX7vQtmLvNuMbILD); lyrics help (https://digprjsurvey.amazon.com/csad/help/node/T7Vr52cJWK0sj67dLP).

### SoundCloud
- Track/artist/search-based Stations create a long stream of related music; strong independent creator, remix, DJ-set, and emerging-scene discovery.
- **JMT adaptation:** source-aware independent discovery and a "start a station" action from tracks/search; distinguish official releases from user uploads and remixes.
- Source: SoundCloud Stations (https://help.soundcloud.com/hc/en-us/articles/115003565208-Stations-and-how-they-work).

### Bandcamp
- Purchase-owned collections, wishlists, artist following, artist messages, listening parties, reviews, and artist/merch discovery.
- **JMT adaptation:** artist support and purchase links; follow artist/label; release notifications; never imply a stream is an owned download.
- Source: Bandcamp for Fans (https://bandcamp.com/fans).

### Pandora
- Radio-first discovery and simple thumbs-up/down feedback are useful patterns even where availability is region-limited.
- **JMT adaptation:** a low-friction station mode and clear feedback controls rather than a complicated preference editor.

## 3. JMT experience architecture: simple on the surface

### Primary navigation
Keep the top-level structure small and familiar:
1. **Home** — continue listening, one-tap personal radio, recent activity, a few curated discovery rows.
2. **Search** — one search field for songs, artists, albums, playlists, lyrics, and available sources; filters stay secondary.
3. **Library** — liked songs, playlists, albums, artists, downloads, history, and local files.
4. **Now Playing** — always reachable from the mini-player; artwork, transport, queue, lyrics, and track details are organized as clear sections.

Do not add a separate tab for every feature. Put advanced tools in contextual menus, a player detail sheet, or settings. Keep the existing navigation and routes intact while improving labels and grouping.

### Home should answer three questions
- "What can I play immediately?" — Continue Listening and one-tap Play.
- "What fits my taste right now?" — one personal mix/radio card and a small number of mood/genre shortcuts.
- "What is new or worth exploring?" — releases from followed artists and a restrained discovery shelf.

Avoid a wall of 20 algorithmic carousels. Personalize the order; allow hide/reorder; explain why an item appears.

### Now Playing should prioritize listening
- Primary play/pause and next controls remain obvious and large.
- Artwork is the visual anchor; title and artist stay readable.
- Queue, lyrics, output, quality, credits, and recommendations are accessible through clear tabs/sections or a single "More" area.
- The mini-player remains consistent while browsing.
- Queue gestures always have visible alternatives and undo; never make swipe the only way to perform an action.

### Progressive disclosure
- Default view: familiar controls, no technical jargon.
- Expanded view: queue, lyrics, output, audio quality, credits, and related music.
- Advanced settings: equalizer, bit-perfect/DAC, codecs, crossfade, normalization, source selection, and developer diagnostics.
- Keep existing power-user capabilities; relocate only if necessary and preserve direct access for current users.

### Onboarding
Ask only for a few optional taste signals (favorite artists/genres/moods). Do not block playback or require account linking. Recommendations improve from actual listens and explicit feedback over time. Offer a skip button and let users change these choices later.

## 4. Liquid Glass: what it actually means

Apple's public guidance describes a dynamic functional material for navigation and controls, not simply a blur overlay:
- A distinct floating controls/navigation layer over the content layer.
- Background content remains visible and can scroll beneath the glass.
- Optical edge bending/refraction, highlights, reflections, light/color adaptation, depth, and responsive interaction.
- Regular and Clear variants have different use cases; Clear is best over rich media and may need localized dimming for contrast.
- Use it selectively. Do not put glass on every card or stack glass panels on glass panels. Keep content surfaces conventional.
- Adapt to accessibility settings: reduced transparency, increased contrast, reduced motion; maintain legible controls and predictable hit targets.

**Platform honesty:** Apple's native Liquid Glass renderer is a proprietary Apple-platform capability. Android cannot call Apple's SwiftUI/UIKit implementation. JMT Android therefore needs its own original AGSL/RuntimeShader optical material inspired by Apple's published principles — not a claim that it is literally Apple's system renderer.

### JMT Optical Glass implementation requirements
1. Render the real backdrop, not a static tint-only panel.
2. Use a rounded-surface signed-distance field to compute edge normals and a curved refraction profile.
3. Displace backdrop samples at the rim and corners; add restrained chromatic dispersion only at high-curvature edges.
4. Add directional specular highlights, inner rim, ambient color pickup, and a physically separated shadow.
5. Support Clear (media-first) and Regular (legibility-first) variants without mixing them on one surface.
6. Make press/drag response deform or shift the optical surface subtly; morph related controls during transitions.
7. Use the optical shader on a few key functional elements: bottom navigation, floating mini-player/transport, and transient menus/sheets. Do not glassify every content card.
8. Use API 33+ AGSL for full refraction; older devices get an honest solid/material fallback, not a blur-only mode labeled as full optical glass.
9. Provide a performance fallback and accessibility overrides. Default to optical refraction on supported devices; do not silently enable the frost-only mode.
10. Test on real Android hardware with colorful moving artwork behind the glass, not only on a static dark screen.

**Current branch change:** the existing lens pipeline was tuned to increase refraction height/displacement, preserve more backdrop detail, reduce opaque tint, strengthen the specular rim/shadow, and require API 33+ for the full optical treatment. This is an implementation step, not yet proof of visual parity; it requires build and on-device validation.

Apple reference material:
- Liquid Glass overview: https://developer.apple.com/documentation/TechnologyOverviews/liquid-glass
- Custom Liquid Glass effects: https://developer.apple.com/documentation/SwiftUI/Applying-Liquid-Glass-to-custom-views
- Human Interface Guidelines — Materials: https://developer.apple.com/design/human-interface-guidelines/materials
- WWDC25, Meet Liquid Glass: https://developer.apple.com/videos/play/wwdc2025/219/

## 5. Feature roadmap (additive; audit before building)

### P0 — preserve and finish the foundation
- Verify every inherited feature remains present and functional after rebrand and theme work.
- Complete JMT name, icon/branding, visual system, and accessible navigation.
- Optical Glass variants and responsive player/navigation.
- Search quality, persistent mini-player, queue management and reliable playback.

### P1 — listener-visible improvements
- Personal radio from a song/artist/album/playlist/mood.
- Daily Mix-style listening lanes, weekly discovery, new releases from followed artists, and forgotten-library rediscovery.
- "More like this", "Less like this", "Don't play this artist", and "Why am I seeing this?" controls.
- Track version grouping: studio/live/acoustic/remix/cover/clean/explicit.
- Track Explore: related songs/albums/artists, genre/label context, credits and editorial links.
- Synchronized lyrics, translations where available, and a compact karaoke mode.
- Swipe-to-reorder/remove queue with undo; persistent and customizable mini-player shortcuts.
- Verified audio quality, codec, sample rate and bit depth; data saver and download storage controls.

### P2 — distinctive JMT intelligence and community
- Conversational "Play something for..." prompt, text first and voice optional; requests create a playable mix, not a technical chat page.
- Mood/activity radio with genre inclusion/exclusion controls.
- Samples-style short previews with explicit tap-to-play, save, and open-full-track actions.
- Taste Blend and shared listening queue with invite links and host controls.
- Artist/label following, release notifications, concert links, and artist support/purchase links.
- Listening recap (weekly/monthly/yearly) with privacy-aware share cards.
- Listening-party mode and optional social listening, with privacy controls.

### P3 — specialist features, still easy to reach
- Advanced equalizer, output routing, USB DAC/bit-perfect controls, BPM/key, DJ integrations, spatial formats when actually supported.
- Classical music search by composer/work/movement/performer where metadata supports it.
- Voice assistant and hands-free queue control.
- Cross-device handoff, Android Auto, widgets, Wear OS and TV refinements.

## 6. Recommendation system: build it honestly

Start with a deterministic, local-first ranking baseline before ML:
- Positive signals: likes, saves, playlist adds, full listens, replays, follows.
- Negative/weak signals: quick skips, repeated skips, explicit dislikes, hide artist/track.
- Context: recent listening, time-of-day only if user consents, selected mood/genre, source availability, language/region if user chooses.
- Candidate pools: followed artists/new releases, similar artists, collaborative-filter candidates where enough consented data exists, library rediscovery, editorial picks, source-provided radio.
- Ranking: relevance + freshness + novelty + diversity - repetition - explicit negative feedback.
- Explain recommendations in plain language ("Because you saved X" / "New from an artist you follow").
- New-user cold start: optional taste selection plus popular/editorial seeds; never pretend it is personalized.
- Give controls to pause history, clear signals, reset taste, export data, and turn personalization off.
- Do not send raw listening history to external services without clear disclosure and consent.

## 7. Engineering and compatibility guardrails

- Use focused feature branches and reviewable PRs; never commit directly to `main`.
- Keep applicationId `com.music.bitchord` until a separately planned migration; changing it would break normal in-place updates.
- Keep GPL-3.0 and all bundled dependency notices/attributions intact.
- No private API scraping, DRM bypass, paywall bypass, or redistribution of copyrighted catalogue content.
- Do not claim Hi-Res/Lossless/Spatial playback unless the actual stream and output path support it.
- No recommendation, social, or AI feature may block basic local playback.
- Avoid introducing a required paid API. AI/voice features should be optional and degrade gracefully.
- Build and test phone, TV, and Wear OS targets; verify playback, downloads, lyrics, queue, Bluetooth/USB audio, accessibility, battery, and memory.
- Do not mark a feature complete until its UI, state, persistence, failure states, and tests are verified.

## 8. Research references and feature availability caveat

Competitor features vary by country, plan, device, catalogue rights, and rollout. Research was conducted against official product/help pages where possible. This is a strategic feature map, not a claim that JMT can reproduce proprietary catalogues or subscription entitlements.


## 9. Open-source Android player benchmark

The mainstream services are not the only standard. Local-first and self-hosted players expose the parts of music playback that a streaming subscription cannot solve: ownership of the library, metadata correctness, offline reliability, user-controlled storage and playback that remains useful without an account.

### PixelPlayerOSS

The active open-source successor to PixelPlayer is built with Kotlin, Jetpack Compose, Media3/ExoPlayer, FFmpeg, Room, Hilt, DataStore and WorkManager. Its published feature set includes local scanning, common audio formats, gapless playback, crossfade and custom transitions, queue controls, smart playlists from local history, lyrics, listening statistics, optional Jellyfin/Navidrome/Subsonic streaming, offline downloads, backup/restore and an offline Smart Mix composer that accepts a mix description, adjustable energy and duration, and preview.

**JMT adaptation:** make local playback a first-class experience, not a fallback screen. Build a local Smart Mix that works without network access, supports intent, duration and an energy target only when measured audio features are available, and lets listeners preview before replacing the queue; preserve playlists, likes, lyrics, stats and playback state in backup/restore; add self-hosted streaming only as an optional source; make downloads and cache behavior inspectable.

Reference: https://github.com/PixelPlayerHQ/PixelPlayerOSS and https://f-droid.org/packages/com.lostf1sh.pixelplayeross/

### Auxio

Auxio prioritizes a fast, opinionated offline library experience. Its documented features include Media3 playback, careful artist/album-artist grouping, disc and track metadata, SD-card-aware folders, playback-state persistence, gapless playback, ReplayGain, Android Auto, widgets and privacy-focused local operation.

**JMT adaptation:** prioritize correct library semantics over decorative features. Preserve album artist, track/disc number, original date and folder context; make scans incremental and recoverable; keep the library responsive with large collections; support ReplayGain without forcing it on listeners.

Reference: https://github.com/OxygenCobalt/Auxio

### Finamp

Finamp is a client for a user's own Jellyfin music server. It combines streaming and offline downloads with gapless playback, transcoding for constrained networks, dynamic artwork colors, lyrics, ReplayGain, Android Auto/CarPlay and optional AudioMuse-based sonic analysis.

**JMT adaptation:** support user-owned libraries and optional self-hosted sources; offer adaptive stream quality where the server supports it; make offline downloads explicit and durable; use analysis only when the user opts in and the data source is clear.

Reference: https://github.com/finamp-app/finamp

### Linthra and other offline-first clients

Linthra demonstrates a useful separation: the app works as a local offline player without an account, while Jellyfin, Navidrome/Subsonic and Plex connections are optional. Its feature set includes local browsing, playlists, favourites, queue controls, background playback and downloads from connected servers.

**JMT adaptation:** local music must never be gated behind sign-in or a cloud connection. Self-hosted providers should be modular and optional, with provider failure isolated from local playback.

Reference: https://f-droid.org/packages/io.github.thezupzup.linthra/

### Hybrid-client experiments

Projects such as YumaPlayer illustrate the appeal of combining YouTube Music library access, Spotify-oriented discovery, local files, FLAC streaming and automix in one client. Treat these as product/architecture experiments, not as permission to reuse code or rely on undocumented/private interfaces. Every source must be reviewed for license, API terms, authentication safety, availability and maintenance risk before adoption.

Reference: https://github.com/MuwMx/YumaPlayer

### Cross-player conclusions

| Capability | JMT product requirement |
|---|---|
| Local-first playback | Fully usable without account, internet or provider availability |
| Library correctness | Stable identities, album artist, multi-artist credits, track/disc order, folder and SD-card handling |
| Offline mix generation | Local Smart Mix with Comfort, Discover and Balanced intents; no network dependency |
| Playback reliability | Gapless, crossfade, queue recovery, process-death restore, headset and background controls |
| Audio integrity | ReplayGain/normalization as opt-in processing; transparent codec/rate/bit-depth reporting; no unsupported bit-perfect claims |
| Storage | Download manager, cache visibility, free-space awareness, duplicate handling and backup/restore |
| Self-hosted sources | Optional Jellyfin/Navidrome/Subsonic/Plex-style adapters; never required for local playback |
| Privacy | Local history by default; clear consent before scrobbling, analytics or external recommendation processing |

Do not add every feature to the default interface. Keep the main listener flow simple and expose specialist controls progressively. The differentiator should be that online discovery, owned music and offline listening feel like one library with transparent source and quality information.
