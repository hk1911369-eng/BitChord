# JMT Music — GO / NO-GO Release and Change Gate

Use this prompt before merging a substantial change, shipping an APK, publishing a release or declaring JMT Music ready. A gate is not passed because a checklist was written; each pass requires current evidence tied to the candidate commit.

## Mission

Evaluate whether the exact candidate build is safe, functional, legally compliant, usable and supportable. Be skeptical. Report **GO**, **CONDITIONAL GO** or **NO-GO** with evidence and unresolved risks. Never turn missing evidence into a pass.

## Gate 0 — Candidate identity and scope

- Confirm canonical repository, target branch, candidate branch, exact 40-character SHA, PR, base SHA and changed-file list.
- Confirm no unrelated work, unreviewed generated files, secrets, signing material or accidental upstream changes.
- Confirm GPL-3.0 compliance, upstream notices/attribution and dependency licenses.
- Confirm package/application ID and signing/update continuity. Never change `com.music.bitchord` casually.
- Confirm scope is authorized and rollback/recovery is documented.

**Fail if:** candidate SHA is ambiguous, source provenance is unclear, secrets are exposed, or unrelated/high-risk changes are mixed in.

## Gate 1 — Core listening experience

Verify on supported build variants:
- cold start, navigation, search, browse, album/artist/playlist detail;
- play, pause, seek, next/previous, queue edits, shuffle/repeat, autoplay and recovery after interruption;
- background playback, notification/media session, lock screen, headset and Bluetooth controls;
- audio focus, calls, route changes, device disconnect/reconnect and process recreation;
- downloads, local library, metadata/artwork and offline behavior;
- lyrics/provider fallback, account sign-in, source configuration and source health;
- Spotify/other integrations and scrobbling where configured;
- Android Auto, TV and Wear OS where applicable.

Preserve inherited behavior. Mark each item pass/fail/not tested with evidence. A source-level assertion is not a user journey.

## Gate 2 — Audio correctness and honesty

- Verify supported formats, decoder behavior, resampling/DSP, sample rate and bit depth at each observable stage.
- Distinguish source metadata, decoder output, internal processing, AudioTrack, AudioFlinger/HAL, advertised device capabilities and physical DAC/endpoint.
- Verify bit-perfect claims only with suitable instrumentation and a real supported endpoint.
- Test clipping, silence, channel mapping, seek discontinuities, gapless/crossfade, latency and thermal/battery effects where relevant.
- Never infer physical output quality from an in-app label or telemetry alone.

**Fail if:** UI or marketing overstates lossless/hi-res/bit-perfect behavior beyond measured evidence.

## Gate 3 — Reliability, security and privacy

- Exercise account transitions, session expiry, credential storage, backup/restore, deep links and exported components.
- Review WebView/addon/module boundaries, network security, cleartext policy, certificate handling, URL validation and untrusted content.
- Check local files, downloads, logs, analytics and crash reports for private data or credentials.
- Check permissions, background work, lifecycle, race conditions, memory leaks, ANRs and crash paths.
- No DRM bypass, private API scraping, credential harvesting or unauthorized access.

**Fail if:** an unresolved critical/high security or privacy defect exists, or a user credential/secret is exposed.

## Gate 4 — UI, accessibility and performance

- Inspect real rendered screens at phone sizes, font scales, dark/light themes and supported Android API levels.
- Check touch targets, semantics, TalkBack, keyboard/focus, contrast, reduced motion, localization and empty/loading/error states.
- Measure cold start, scrolling, player responsiveness, memory, battery and network use on representative hardware.
- For optical-glass work, verify actual refraction/backdrop sampling and graceful fallback on-device. Blur alone must not be called optical refraction.

**Fail if:** core flows are inaccessible, materially broken on supported devices or performance regressions are unexplained.

## Gate 5 — Automated evidence

At minimum, run relevant checks on the exact candidate SHA:
- `python3 scripts/jmt_eirs.py --check`
- `./gradlew testDevDebugUnitTest`
- `./gradlew assembleDevDebug`
- relevant desktop/shared, TV and Wear OS tasks where changed;
- backend `go test ./...`, `go vet ./...` and `go build ./...` if backend files changed;
- dependency/license/security review for dependency changes.

Capture GitHub Actions run IDs, job/check IDs, exact SHA, result and limitations. A workflow on a different SHA does not verify this candidate.

## Gate 6 — Human and device sign-off

A human reviewer inspects the complete diff and critical journeys. Real-device checks cover actual target hardware and Android versions. Provider-dependent flows are tested with authorized accounts. Record what was not tested and why. Do not fabricate screenshots, accounts, logs or device results.

## Decision rules

- **NO-GO:** any critical/high defect; failed required tests; unresolved data loss, security/privacy, playback or update/signing regression; missing candidate identity; licensing issue; or unsupported claims.
- **CONDITIONAL GO:** no known critical blocker, but explicitly bounded non-critical gaps remain with owner, mitigation and deadline. Not suitable for public release if a required gate is missing.
- **GO:** all applicable gates pass on the exact candidate SHA, human review is complete, required device/provider journeys are verified, and limitations are accepted by the owner.

## Required report

Return:
1. decision and candidate SHA;
2. gates passed/failed/not tested;
3. exact workflow/test evidence and dates;
4. defects ranked by severity;
5. known limitations and unsupported claims;
6. rollback plan;
7. one next action.

**Never merge, sign, publish, deploy or distribute solely because this prompt says GO. Obtain the owner's explicit authorization for the consequential action.**
