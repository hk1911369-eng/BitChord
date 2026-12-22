# JMT Music — Product Research and Transformation Plan

**Status:** Research baseline and phased implementation plan  
**Base:** BitChord fork; preserve upstream GPL-3.0 notices, attribution, and third-party licences.

## Product direction

JMT Music should become an original, Android-first music experience. Learn from competitors' product mechanics, not their proprietary code, logos, trade dress, or pixel-identical screens. Do not promise access to another service's catalogue, APIs, recommendations, or premium-only capabilities unless the integration is permitted and technically verified.

## Competitive feature map

| Product | Distinctive product strengths worth studying | JMT adaptation |
|---|---|---|
| Spotify | Discover Weekly-style discovery, Daily Mixes, radio/autoplay, collaborative playlists, social listening, Blend-like taste overlap, cross-device handoff, queue controls, DJ-style mixes | Transparent discovery lanes, explainable taste profiles, collaborative sessions, blend playlists, persistent queue and handoff |
| YouTube Music | Official audio plus videos, live versions, covers, remixes, user uploads, audio/video switch, contextual mixes, YouTube account/library continuity | Version-aware track pages, live/cover/remix grouping, audio/video mode where source permits, source-aware search |
| Apple Music | Editorial curation, artist pages, album credits, lyrics, Lossless and Spatial Audio, library-first experience, Replay summaries | Editorial shelves, credits and liner notes, clear quality badges, annual listening recap |
| Deezer | Flow continuous personalized stream, mood/genre controls, SongCatcher identification, lyric translation, shared taste mixes and quizzes | Mood-aware radio, taste sliders, song identification entry point, translation-ready lyrics and shared mixes |
| TIDAL | Hi-res FLAC, artist-focused editorial, credits, DJ integrations and immersive formats (availability varies) | Bitrate/codec transparency, artist/producer credits, robust external-DJ/export hooks where licensing allows |
| Qobuz | Hi-res FLAC, human-written editorial, album reviews, artist/label following, synced lyrics and translations, detailed audio metadata | Editorial discovery, follow artists/labels, technical track details, lyrics translations |
| Amazon Music | Alexa/device ecosystem, HD/Ultra HD and spatial catalogue, household plans and voice-led playback | Voice/search intents, output-device routing and audio-quality-aware playback |
| SoundCloud | Independent uploads, emerging artists, remixes, DJ sets, creator-to-listener culture | Independent-source discovery and source attribution; never misrepresent upload rights |
| Bandcamp | Direct artist support, purchases and ownership-oriented fan relationships | Clear artist support links and purchase destinations rather than pretending streams equal ownership |
| Pandora | Radio-first stations and thumbs-based preference feedback (regional availability varies) | Simple station controls and explicit positive/negative feedback signals |

## Feature inventory and priority

### Foundation — preserve and polish
- Search, browse, artist/album/playlist pages, local library and downloads.
- Background playback, media session, queue, shuffle/repeat, sleep timer and playback speed.
- Lyrics, animated artwork, favourites, history and scrobbling.
- Crossfade, Automix, equalizer, audio output routing and source selection.
- Spotify playlist import/integration and YouTube Music source support already present in the inherited codebase; verify current behaviour rather than rebuilding it.

### Discovery — build in deliberate increments
1. **Taste model:** explicit likes/dislikes, skips, replays, completion, saves, follows and user-selected moods/genres. Keep user controls and a reset/export path.
2. **Discovery shelves:** new releases, similar artists, deep cuts, forgotten favourites, local library rediscovery, regional scenes and editorial picks.
3. **Continuous radio:** seed from a track, artist, album, playlist, mood or genre; diversity controls; avoid-repeat memory; queue preview.
4. **Weekly discovery:** a periodically refreshed, explainable set of unfamiliar tracks; separate known favourites from new candidates.
5. **Collaborative listening:** shared queue, invite links, group taste blend and session host controls.
6. **Version intelligence:** group studio/live/acoustic/remix/cover/clean/explicit variants; let users choose a preferred version.
7. **Listening insights:** weekly/monthly/yearly recaps, top artists/albums/genres, listening streaks and privacy-aware share cards.

### Listening experience
- Word- and line-synced lyrics, translation when a reliable provider exists, and credits.
- Audio/video switching only when the selected source actually supplies both.
- Hi-res/lossless badges only when stream metadata confirms the actual delivered format.
- Queue preview, reorder/remove/undo, autoplay controls, gapless playback and crossfade.
- Output-device picker, cast/remote playback where supported, Android Auto, widgets and Wear OS.
- Offline downloads with clear source, format, storage and rights information.

## Liquid-glass design direction

Use a restrained, performance-aware glass language rather than applying blur to every component:
- Artwork-led ambient background with a darkened/blurred backdrop behind Now Playing.
- Floating translucent player controls, bottom navigation and sheets with subtle borders and specular highlights.
- Layer hierarchy: artwork/background → tinted glass panels → solid high-contrast text and controls.
- Dynamic accent derived from album artwork, constrained by contrast checks.
- Light and dark glass variants; preserve a conventional high-contrast fallback.
- Motion should communicate depth and transitions, not delay core playback actions.
- Reduce blur, transparency and motion under battery/performance constraints or accessibility settings.
- Avoid low-contrast text on busy artwork; glass is decoration, not a substitute for readable surfaces.

## Implementation phases

1. **Brand baseline:** app display name, launcher identity, app metadata and documentation. Keep package/application ID stable initially so existing installs can update.
2. **Glass theme:** add a user-selectable JMT Glass appearance alongside System/Light/Dark; wire persistence, settings UI, theme palette, surfaces and player overlays. Test Android API 26 fallback and API 31+ blur.
3. **Navigation/player redesign:** refine Home, Search, Library, Now Playing, queue and artist/album details with a consistent component system.
4. **Discovery intelligence:** instrument reliable local listening events, build deterministic recommendation baselines, then evaluate ranking quality before introducing ML.
5. **Social/editorial/insights:** collaborative listening, editorial metadata, recap and creator support.
6. **Verification:** compile phone/TV/Wear targets where supported, run unit tests, check accessibility/contrast, battery, memory, playback regressions and licensing.

## Engineering guardrails

- Work on a feature branch and submit a reviewable PR; do not commit to `main`.
- Keep applicationId `com.music.bitchord` during the first rebrand phase to avoid breaking upgrade continuity. A package migration is a separate release decision.
- Keep upstream GPL-3.0 notices and all bundled third-party attributions intact.
- Do not scrape private APIs, bypass subscription controls, or redistribute copyrighted catalogues.
- Recommendations must be measurable and controllable; never claim an algorithm is personalized before it uses a user's own signals.
- Maintain offline playback and core player responsiveness when discovery services are unavailable.

## Research references

- Tom's Guide, *Best music streaming services available right now* (2026): https://www.tomsguide.com/buying-guide/best-music-streaming-services
- TechRadar, *The best music streaming services* (2026): https://www.techradar.com/audio/audio-streaming/the-best-music-streaming-services
- Deezer Universal Registration Document 2024, product features (Flow, Shaker, SongCatcher, lyrics): https://www.deezer-investors.com/wp-content/uploads/2025/05/1.-Deezer-URD-2024-final.pdf
- What Hi-Fi, Qobuz mobile redesign and synchronized lyrics (2026): https://www.whathifi.com/streaming-entertainment/music-streaming/qobuzs-redesigned-mobile-app-has-a-new-feature-that-should-settle-arguments-once-and-for-all
- The Verge, music streaming service comparison: https://www.theverge.com/22910685/music-listening-service-spotify-apple-youtube-amazon
- Design Monks, Liquid Glass UI patterns: https://www.designmonks.co/blog/liquid-glass-ui
- Clay, glassmorphism implementation practices: https://clay.global/blog/glassmorphism-ui

This is a research baseline, not a claim that every feature is implemented. Feature availability, regional rights, provider APIs and pricing must be rechecked before integration.
