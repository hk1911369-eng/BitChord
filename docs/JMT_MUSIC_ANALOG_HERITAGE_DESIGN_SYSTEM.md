# JMT Music — Analog Heritage Brand & Experience System

**Direction:** Analog Heritage × Modern Hi‑Fi  
**Brand line:** Analog Soul. Digital Freedom.  
**Status:** Design specification; not yet implemented or visually/device validated.

## 1. Brand thesis

JMT Music is a modern listening platform whose visual and interaction language is rooted in the physical history of recorded sound: gramophones, acoustic instruments, shellac and vinyl records, tape machines, cassette players, shortwave radios, and classic hi-fi equipment.

The product must feel like a carefully made listening instrument, not a novelty retro skin. Historical references inform shape, material, sound feedback, typography and motion. Modern Android usability, accessibility, speed and reliability remain non-negotiable.

## 2. Logo concept and JMT meaning

The owner-supplied reference is a rough black, hand-drawn waveform on muted sage. Preserve its recognizable silhouette and expressive ink energy; do not replace it with a generic equalizer, music note, vinyl disc or unrelated monogram.

The mark's meaning is **three equal voices becoming one continuous signal**:
- Jayed, Mohammad and Talha have equal visual dignity.
- Explore three balanced rhythmic/stroke groups within the waveform's existing twin-rise / central-valley composition.
- The three groups must read as one coherent sound mark, not three detached logos.
- Do not force literal J, M and T letterforms into the symbol.
- Do not assign unequal size, color, hierarchy or ownership to any founder.

Refinement rules:
- Preserve an organic, hand-inked edge; remove accidental background noise, border, compression artefacts and uneven pixel contamination.
- Rebuild as a clean vector master with optical corrections, not a crude auto-trace. Retain intentional stroke variation while removing isolated specks and accidental tangles.
- Establish a strong silhouette at 16–24 dp and a more detailed master for large use.
- Primary lockup: black mark on muted sage; reverse lockup: warm ivory mark on deep charcoal; one-color variants for monochrome launcher/notification contexts.
- The square sage reference is a presentation/brand tile, not automatically the foreground asset for every adaptive icon. Separate foreground, background, monochrome and notification assets must respect Android safe zones and contrast.
- Do not claim the actual logo asset is finalized until the original source image has been vectorized, previewed at target sizes and approved.

## 3. Historical design vocabulary

| Source | Borrow | Avoid |
|---|---|---|
| Gramophone / acoustic horn | Expansive sound, curved flares, sculptural silhouette | Literal horn buttons everywhere |
| Musical instruments (strings, keys, brass) | Craft, tuning, measured detail, material honesty | Decorative instrument clip-art |
| Shellac / vinyl records | Concentric grooves, rotation, tactile collection | Making every screen a spinning disc |
| Reel-to-reel and cassette decks | Transport controls, reels, calibrated meters | Fake mechanical controls that obscure actions |
| Vintage radios | Tuning scales, station discovery, warm dial lighting | Confusing analog-only navigation |
| Classic hi-fi receivers | Precision, restrained metal accents, VU meters | False audio-quality claims or clutter |

## 4. Design tokens

Initial direction, to be calibrated with contrast and device previews:
- **Sage:** muted, greyed botanical green; identity color, not a full-screen tint on every surface.
- **Ink:** near-black for the logo and primary text on light surfaces.
- **Ivory:** warm off-white for light-mode canvas and cards.
- **Charcoal:** deep neutral for dark-mode canvas.
- **Aged brass:** sparing accent for selected controls and fine details; never the only state indicator.
- **Walnut:** optional material cue in artwork frames or hero surfaces, not a repeating background texture.

Use real color tokens with light/dark semantic roles. Meet WCAG contrast targets where applicable; never sacrifice text legibility to preserve the palette. No heavy skeuomorphic shadows, noisy textures or permanent grain overlays.

Typography: a restrained editorial serif for selected display moments (album/artist/editorial headings) paired with a highly legible sans-serif for navigation, metadata, controls and long-form content. Do not use decorative serif for small labels.

## 5. App experience

### Home — The listening room
- Clear entry points to Home, Search, Library and Now Playing.
- Album art and listener's own collection take priority over ornamental chrome.
- Curated rows for recent listening, albums, artists, playlists, local files, downloads and online discovery.
- Smart Mix remains an additive capability, not a replacement for ordinary library browsing.
- Loading, empty, offline and error states receive the same visual care as populated states.

### Now Playing — The signature instrument
- Strong album-art stage with an optional restrained vinyl/record-inspired motion treatment.
- Track, artist, source and playback state remain immediately readable.
- Play/pause, seek, previous/next, queue, shuffle and repeat remain conventional, accessible controls.
- A subtle waveform motif may echo the JMT mark; animation is restrained and respects reduced-motion settings.
- Optional VU/level visualization must be clearly identified as visualization, not proof of bit-perfect output or DAC performance.
- No fake tonearm interaction unless it provides a real, discoverable playback action.

### Library — The record collection
- Fast local-first browsing for songs, albums, artists, folders, playlists and downloads.
- Clear distinction between local/offline content and online sources.
- Preserve existing sort, filter, selection, scan, metadata and folder behaviors.

### Sound Studio — Precision without deception
- Equalizer and supported audio controls presented as a precise instrument panel.
- Show only capabilities actually supported by the current device, route and playback path.
- Clearly distinguish source metadata, decoder/DSP state and physical output evidence.
- Never advertise lossless, hi-res or bit-perfect output based only on a file label or UI setting.

### Discovery — The radio dial
- Online catalogues, stations, recommendations and Smart Mix use a tuning/discovery metaphor without hiding search or source attribution.
- Preserve provider terms, authorized access and fallback behavior.

## 6. Motion and interaction

- Record rotation is slow and optional; stop or reduce it under reduced-motion settings and when not useful.
- Tape/reel motion is reserved for deliberate transitions or recording-inspired views, not constant background animation.
- VU meters respond only to actual playback signal data available to the app; otherwise show a static decorative meter only if clearly non-informational.
- Controls have modern touch targets, clear pressed/selected/focused states, semantics and keyboard/TalkBack support.
- Motion must not delay playback controls, scrolling, search or navigation.

## 7. Platform expression

- **Android phone:** complete experience, responsive layouts, adaptive icons and monochrome icon support.
- **Android Auto:** glanceable, driver-safe controls; no decorative vintage interaction that adds distraction.
- **Android TV:** readable at distance, focus-first navigation, remote-control affordances and a brand-consistent banner.
- **Wear OS:** compact, high-contrast playback controls and a simplified waveform/mark.
- Each platform gets purpose-built assets from the same master identity; do not stretch a phone screenshot into TV/watch artwork.

## 8. Implementation sequence

1. Approve this design direction and the three-equal-voices logo interpretation.
2. Acquire the original logo image bytes; trace and refine a vector master; produce small-size, reverse and monochrome proofs.
3. Create design tokens, typography, icon rules, component states and a screen-level prototype.
4. Prototype Now Playing first, then Home and Library; review at phone sizes, light/dark themes and large font scale.
5. Implement in the existing Compose architecture without replacing the playback engine or removing inherited behavior.
6. Extend to Auto, TV and Wear OS using platform-specific layouts and assets.
7. Replace every active user-facing brand surface only after an asset inventory and reference audit.
8. Run the GO/NO-GO gate on the exact candidate SHA. Keep the release NO-GO until applicable automated, human and device evidence exists.

## 9. Non-goals and guardrails

- No imitation of another music service's proprietary branding or UI assets.
- No removal or degradation of existing playback, downloads, library, integrations, lyrics, scrobbling or platform support.
- No package ID change: retain `com.music.bitchord`.
- No signing-key, update-continuity, DRM, private API, provider-auth or production configuration changes.
- No new paid API, service or dependency without owner approval.
- No claim that a mockup, source inspection or CI pass proves device rendering, accessibility, audio fidelity or listening quality.

## 10. Acceptance criteria for this design phase

- The brand thesis, founder equality, logo meaning and historical reference system are explicit.
- The logo source and unresolved asset dependency are honestly documented.
- Light/dark, typography, color, motion, accessibility and platform rules are defined.
- Home, Now Playing, Library and Sound Studio have clear design intent.
- Implementation is sequenced to protect inherited behavior and avoid mixing unrelated Liquid Glass changes.
- The next implementation task is a logo/vector proof and Now Playing prototype, not a broad unreviewed code rewrite.
