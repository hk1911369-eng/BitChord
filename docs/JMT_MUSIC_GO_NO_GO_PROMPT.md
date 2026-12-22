# JMT Music — GO / NO-GO Release and Change Gate

Use before merging a substantial change, shipping an APK, publishing a release or declaring JMT Music ready. Each pass requires current evidence tied to the exact candidate commit.

## Mission
Evaluate whether the candidate build is safe, functional, legally compliant, usable and supportable. Report **GO**, **CONDITIONAL GO** or **NO-GO** with evidence and unresolved risks. Missing evidence is not a pass.

## Gate 0 — Candidate identity and scope
- Confirm repository, target/candidate branches, exact 40-character SHA, PR, base SHA and changed paths.
- Confirm no unrelated work, secrets, signing material or accidental upstream changes.
- Confirm GPL-3.0 compliance, upstream notices/attribution and dependency licenses.
- Confirm package/application ID and signing/update continuity. Never change com.music.bitchord casually.
- Confirm authorized scope and rollback/recovery.

Fail if candidate identity is ambiguous, source provenance unclear, secrets exposed or unrelated high-risk changes are mixed in.

## Gate 1 — Core listening experience
Verify supported variants: cold start, navigation, search, browse, album/artist/playlist details; play/pause/seek/next/previous; queue edits, shuffle/repeat/autoplay; background playback, notification/media session, lock screen, headset/Bluetooth controls; audio focus, calls, route changes and process recreation; downloads, local library and offline behavior; lyrics/provider fallback, accounts, source configuration, integrations/scrobbling; Android Auto, TV and Wear OS where applicable.

Preserve inherited behavior. Mark each journey pass/fail/not tested with evidence. Source inspection is not a user journey.

## Gate 2 — Audio correctness and honesty
- Verify formats, decoder behavior, resampling/DSP, sample rate and bit depth at each observable stage.
- Distinguish source metadata, decoder output, internal processing, AudioTrack, AudioFlinger/HAL, advertised device capability and physical DAC/endpoint.
- Verify bit-perfect claims only with suitable instrumentation and a real supported endpoint.
- Test clipping, silence, channel mapping, seek discontinuities, gapless/crossfade, latency and thermal/battery effects where relevant.
- Never infer physical output quality from an in-app label or telemetry alone.

Fail if UI or marketing overstates lossless/hi-res/bit-perfect behavior beyond measured evidence.

## Gate 3 — Reliability, security and privacy
Exercise account transitions, session expiry, credential storage, backup/restore, deep links and exported components. Review WebView/addon/module boundaries, network security, cleartext policy, certificate handling, URL validation and untrusted content. Check local files, downloads, logs, analytics and crash reports for private data or credentials. Check permissions, background work, lifecycle, race conditions, memory leaks, ANRs and crash paths. No DRM bypass, private API scraping, credential harvesting or unauthorized access.

Fail if unresolved critical/high security or privacy defects exist or credentials/secrets are exposed.

## Gate 4 — UI, accessibility and performance
Inspect real rendered screens at phone sizes, font scales, themes and supported Android API levels. Check touch targets, semantics, TalkBack, keyboard/focus, contrast, reduced motion, localization and empty/loading/error states. Measure cold start, scrolling, player responsiveness, memory, battery and network use on representative hardware. For optical-glass work, verify actual refraction/backdrop sampling and graceful fallback on-device; blur alone is not optical refraction.

Fail if core flows are inaccessible, materially broken or performance regressions unexplained.

## Gate 5 — Automated evidence and continuity
Run applicable checks on the exact candidate SHA:
- python3 scripts/jmt_eirs.py --check
- python3 scripts/jmt_eirs.py --verify-live
- python3 -m unittest discover -s tests -p 'test_jmt_eirs.py' -v
- ./gradlew testDevDebugUnitTest
- ./gradlew assembleDevDebug
- relevant desktop/shared, TV and Wear OS tasks where changed
- backend go test ./..., go vet ./... and go build ./... if backend files changed
- dependency/license/security review for dependency changes

Before debugging, search the verified lesson index: python3 scripts/jmt_eirs.py --search-lessons "symptom component". Do not blindly apply old lessons; inspect their evidence and scope.

Capture workflow run IDs, job/check IDs, exact SHA, result and limitations. The EIRS verifier checks GitHub Actions run ID, repository, exact SHA and conclusion. It does not prove test quality, app behavior, device output or accessibility. A run on a different SHA does not verify this candidate.

## Gate 6 — Human and device sign-off
A human reviewer inspects the complete diff and critical journeys. Real-device checks cover target hardware and Android versions. Provider-dependent flows are tested with authorized accounts. Record untested areas and why. Do not fabricate screenshots, accounts, logs or device results.

## Decision rules
- **NO-GO:** critical/high defect; failed required tests; unresolved data loss, security/privacy, playback or update/signing regression; missing candidate identity; licensing issue; unsupported claims.
- **CONDITIONAL GO:** no known critical blocker, but bounded non-critical gaps remain with owner, mitigation and deadline. Not suitable for public release if a required gate is missing.
- **GO:** applicable gates pass on exact candidate SHA, human review is complete, required device/provider journeys are verified, and limitations accepted by owner.

## Required report
1. Decision and candidate SHA.
2. Gates passed/failed/not tested.
3. Exact workflow/test evidence and dates.
4. Defects ranked by severity.
5. Known limitations and unsupported claims.
6. Rollback plan.
7. One next action.

Never merge, sign, publish, deploy or distribute solely because this prompt says GO. Obtain the owner's explicit authorization for the consequential action.
