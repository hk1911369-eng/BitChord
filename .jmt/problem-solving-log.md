# JMT Music — Problem-Solving and Learning Log

Append incidents; do not rewrite history. Never include secrets, tokens, private listening history or personal account data.

## Record template

### [INCIDENT-ID] Short title
- Date (UTC):
- Related task / branch / commit / PR:
- Severity and user impact:
- Environment (device/API/build variant/provider):
- Reproduction steps:
- Expected:
- Actual:
- Evidence links (redacted):
- Hypotheses and falsifying experiments:
- Root cause: confirmed / unknown (explain):
- Failed attempts and why they failed:
- Fix and regression test:
- Verification (exact commands, SHA, results):
- Reusable lesson (scope + confidence):
- Remaining limitations:

## Incidents

### INC-2026-12-22-EIRS-001 — Workflow invoked a CLI option before the checker implemented it
- Date (UTC): 2026-12-22
- Related task / branch / commit / PR: JMT-MUSIC-EIRS-FOUNDATION-001; feat/jmt-music-eirs-continuity; failing PR merge candidate included commit c8d593193633018832d62bbc07d77be349348bcc; PR #2.
- Severity and user impact: Low; CI validation failed, no app/runtime behavior or user data affected.
- Environment (device/API/build variant/provider): GitHub Actions, ubuntu-latest, Python 3.12.
- Reproduction steps: Run the JMT Music EIRS workflow on the PR merge candidate that contains the workflow step invoking scripts/jmt_eirs.py --verify-live while the checked-out checker still only accepts --check.
- Expected: EIRS validation, tests and evidence verification complete successfully.
- Actual: argparse exited with code 2: unrecognized arguments: --verify-live. Earlier validation and all three then-existing unit tests passed.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/actions/runs/51121732286
- Hypotheses and falsifying experiments: Inspected the exact failed job log and workflow/checker versions. The failure was not a Python runtime/network error; the CLI parser did not define the flag.
- Root cause: confirmed. The workflow file was committed before the checker implementation that introduced --verify-live. The intermediate PR merge candidate therefore paired a new workflow contract with the old CLI.
- Failed attempts and why they failed: The workflow-first multi-file update created a temporary incompatible state; rerunning without changing the commit could not fix it.
- Fix and regression test: Added --verify-live and its GitHub Actions API verification implementation, then added the live-evidence step to the workflow. The later EIRS run passed all validation, unit-test and live-evidence steps: https://github.com/hk1911369-eng/BitChord/actions/runs/51122131812
- Verification (exact commands, SHA, results): JMT Music EIRS workflow run 51122131812; SHA 23e8ea4b8277c2f611da3db5851935d54351dd9c; structural validation passed, unit tests passed, live evidence verification passed.
- Reusable lesson (scope + confidence): For coordinated code/CI contract changes, commit and test the implementation and CLI first; update the workflow invocation last. Do not expose a new CI command until the checked-in program accepts it. Scope: all repository CI workflows. Confidence: high.
- Remaining limitations: This incident concerns only EIRS CI orchestration; it does not validate Android playback, device output or production behavior.

### INC-2026-12-22-EIRS-002 — Anonymous GitHub Actions evidence requests hit API rate limits
- Date (UTC): 2026-12-22
- Related task / branch / commit / PR: JMT-MUSIC-EIRS-FOUNDATION-001; feat/jmt-music-eirs-continuity; failing head c87a7299039089405f3970f3406cac2460fbfeb8; PR #2.
- Severity and user impact: Low; CI evidence verification failed, with no application/runtime or user-data impact.
- Environment (device/API/build variant/provider): GitHub Actions; public GitHub REST API.
- Reproduction steps: Run --verify-live against two valid GitHub Actions evidence records without an Authorization header.
- Expected: The verifier fetches each run and checks repository, SHA and conclusion.
- Actual: Both requests returned HTTP 403 rate limit exceeded. Structural validation and EIRS unit tests passed.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/actions/runs/51122555907
- Hypotheses and falsifying experiments: Inspected job logs; both independent run lookups failed with the same anonymous API rate-limit response, not a missing run or SHA mismatch.
- Root cause: confirmed. The verifier used unauthenticated requests; GitHub's unauthenticated REST quota was exhausted for the runner's shared egress IP.
- Failed attempts and why they failed: Retrying anonymous requests cannot reliably restore quota and would leave CI nondeterministic.
- Fix and regression test: Use the workflow-provided GITHUB_TOKEN as GH_TOKEN, add only actions: read permission, and test both authenticated-header and no-token local behavior.
- Verification (exact commands, SHA, results): EIRS workflow run 51122827581 passed on SHA 2d6a4766975cc4c85b96d1aeea4bd9ccb7fec383; structural validation, unit tests and authenticated live verification of both ledger records completed successfully: https://github.com/hk1911369-eng/BitChord/actions/runs/51122827581.
- Reusable lesson (scope + confidence): CI automation that calls GitHub REST endpoints should use the workflow's least-privilege GITHUB_TOKEN and only the required read permission; do not rely on anonymous rate limits. Scope: GitHub Actions integrations. Confidence: high.
- Remaining limitations: Local execution without a token remains subject to anonymous public API rate limits.

### INC-2026-12-23-SMART-MIX-001 — Cross-module local URI smart-cast compilation failure
- Date (UTC): 2026-12-22
- Related task / branch / commit / PR: JMT-MUSIC-LOCAL-SMART-MIX-001; feat/local-smart-mix-composer; failing candidate SHA 62723f8c7061564550b8f78f495b40c60fcf5057; correction commit 1cd830527c498348e238b66fea5d0f2985b7e62a; PR #3.
- Severity and user impact: Low; Android and TV candidate builds failed before release, with no runtime or user-data impact.
- Environment (device/API/build variant/provider): GitHub Actions, ubuntu-latest, JDK 17, DevDebug Android and TV compilation.
- Reproduction steps: Run the Check workflow's `./gradlew testDevDebugUnitTest` against failing SHA 62723f8c7061564550b8f78f495b40c60fcf5057.
- Expected: Kotlin compilation completes and the Android unit-test task executes.
- Actual: `:app:compileDevDebugKotlin` and `:tv:compileDevDebugKotlin` fail at LocalSmartMix.kt:74 with "Smart cast to 'CharSequence' is impossible, because 'localUri' is a public API property declared in different module." The unit tests did not reach execution; the dev APK step was skipped.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/actions/runs/51130152939
- Hypotheses and falsifying experiments: The compiler diagnostic identifies the nullable property read twice across a module boundary. This is not a test assertion failure or dependency-resolution failure.
- Root cause: confirmed. Kotlin cannot smart-cast the public API property after a null check because its getter is not guaranteed stable across module boundaries.
- Failed attempts and why they failed: No workaround or retry was applied to the failing SHA; rerunning the same source would reproduce the same compiler diagnostic.
- Fix and regression test: Snapshot `song.localUri` into a local immutable variable before checking null and blankness. Committed as 1cd830527c498348e238b66fea5d0f2985b7e62a. No test was weakened or removed. Verification on the corrected SHA is still running; do not mark this incident fully resolved until Android tests and relevant builds complete.
- Verification (exact commands, SHA, results): Failing run 51130152939 on 62723f8c7061564550b8f78f495b40c60fcf5057; compile failure confirmed. Corrected SHA 1cd830527c498348e238b66fea5d0f2985b7e62a: EIRS run 51131348279 passed; Go build/vet/test passed in Check run 51131348261; Android Tests step and TV dev APK build were still in progress at last poll.
- Reusable lesson (scope + confidence): When a nullable public API property from another module must be checked and then used, snapshot it into a local val before the null/blank checks to provide a stable smart-cast target. Scope: Kotlin multiplatform/module-boundary code. Confidence: high for this compiler pattern; promote to the lesson index only after the corrected build verifies.
- Remaining limitations: The separate Discover explanation regression test has not yet been executed because the original candidate failed compilation. No phone UI, playback integration, device listening or physical audio validation has been performed.

### INC-2026-12-23-SMART-MIX-002 — Discover explanation mislabels a previously played track
- Date (UTC): 2026-12-23
- Related task / branch / commit / PR: JMT-MUSIC-LOCAL-SMART-MIX-001; feat/local-smart-mix-composer; PR #3; correction commit 8183c8c84e646be028f7af86aa323de40aa1bd3a.
- Severity and user impact: Low; Smart Mix could show a misleading explanation for a locally available track. No playback, account or user-data behavior is affected.
- Environment (device/API/build variant/provider): Kotlin source and Android unit-test suite; DevDebug CI.
- Reproduction steps: Compose a DISCOVER mix containing a candidate with playCount = 0 and a non-null lastPlayedAtMs within the rediscovery window; inspect its Selection.reason.
- Expected: The reason identifies prior listening, not a never-heard track.
- Actual: Source inspection showed the first Discover explanation branch checked playCount <= 0 but ignored lastPlayedAtMs, so it returned "New to your listening history" for a candidate with a prior-play timestamp.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/pull/3 and source/test readback on commit 8183c8c84e646be028f7af86aa323de40aa1bd3a.
- Hypotheses and falsifying experiments: The test-only regression was already present. Earlier CI candidates were cancelled before its assertion result was observed; no failed assertion output is available. The defect is established by direct control-flow inspection, not by a claimed red-test run.
- Root cause: confirmed in source logic. The Discover explanation predicate was weaker than the engine's neverPlayed predicate, which requires both zero plays and a null last-played timestamp.
- Failed attempts and why they failed: No algorithm rewrite was needed. The earlier test run did not complete; do not represent it as a reproduced failing test.
- Fix and regression test: Require lastPlayedAtMs == null before returning "New to your listening history"; treat a non-null lastPlayedAtMs as evidence of prior listening unless the rediscovery reason takes precedence. Existing regression test zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard remains intact. Fix committed as 8183c8c84e646be028f7af86aa323de40aa1bd3a.
- Verification (exact commands, SHA, results): Source readback passed on SHA 8183c8c84e646be028f7af86aa323de40aa1bd3a. EIRS run 51132708973 passed; Go build/vet/test passed in Check run 51132708846. Android Tests and TV dev APK build were still in progress at last poll; no Android unit-test or TV build success is claimed.
- Reusable lesson (scope + confidence): Keep explanation predicates aligned with the domain predicates used by ranking/eligibility; when multiple signals define a state, do not classify from one signal alone. Confidence: provisional until the regression test executes successfully. Do not promote to .jmt/lessons.json yet.
- Remaining limitations: Android regression result and APK builds pending; no UI/queue integration, device test, listening journey or physical audio validation.


## Smart Mix engine close-out — 23 December 2026

This close-out supersedes the pending-verification statements in incidents INC-2026-12-23-SMART-MIX-001 and INC-2026-12-23-SMART-MIX-002. The historical incident descriptions above are retained unchanged.

- Exact verified PR #3 head: `db8c0cf020fbc54c9e40f8dea549dbb8a940a482`.
- EIRS run `51135986818` completed successfully: capsule/evidence/lesson validation, EIRS unit tests, lesson retrieval and live evidence verification all passed.
- Check run `51135986775` completed successfully: Android `testDevDebugUnitTest`, Android `assembleDevDebug`, Go `go build ./...`, `go vet ./...` and `go test ./...` passed. Android dev APK artifact `17581641098` was uploaded with SHA-256 `e4b31309c2bb06bb1779586ab1372a316245294c816ce683ddfe7bf7eb77de34`.
- TV run `51135986918` completed successfully and uploaded TV dev APK artifact `17578774247` with SHA-256 `345fbbfbb047b5daea75faaa50ac6fd1997b82f32f9cb5ce657129017cee89df`.
- The Android unit-test job passed after the immutable `localUri` snapshot correction, so the cross-module Kotlin smart-cast correction is CI-verified. The Android test suite also passed with `zeroPlayCountWithLastPlayedTimestampIsNotDescribedAsUnheard` present, so the Discover explanation correction is CI-verified. The test was not observed failing on a prior run; the source-level cause was established by inspection.
- Evidence records added to `.jmt/evidence-ledger.json`: `EVD-SMART-MIX-ENGINE-EIRS-001`, `EVD-SMART-MIX-ENGINE-ANDROID-001`, `EVD-SMART-MIX-ENGINE-TV-001`.
- The engine task capsule is marked `ci-verified` and closed at its defined engine scope. This does not close PR #3 or authorize merging.
- No real-device install, phone/TV UI inspection, queue integration, lifecycle journey, listening journey or physical audio validation was performed. Smart Mix remains an engine foundation, not a user-facing completed feature.
- No new general lesson is promoted: the existing lesson index contains only two CI-process lessons, neither of which generalizes to these domain/code corrections without more evidence.

### INC-2026-12-23-SMART-MIX-UI-001 — Compose sheet compilation failed on Material3 opt-in and missing size import
- Date (UTC): 2026-12-23
- Related task / branch / commit / PR: `JMT-MUSIC-LOCAL-SMART-MIX-UI-001`; `feat/local-smart-mix-ui-queue`; failing head `70369311a9bc2c07dab16fd9e16f3e0eba5c3f07`; PR #7. Candidate correction commit: `a4aa1bd2a3475cbe237296e2307ad34e58937ca1`.
- Severity and user impact: Low; CI could not compile the new Smart Mix UI, so no dev APK was produced. No release, runtime or user-data impact.
- Environment (device/API/build variant/provider): GitHub Actions, Ubuntu 26.04, JDK 17, Android DevDebug and Android TV DevDebug.
- Reproduction steps: Run PR #7 Check workflow run `51147163827` (Android job `157957798096`) and TV workflow run `51147164127` (Android TV job `157957798007`) on failing head `70369311a9bc2c07dab16fd9e16f3e0eba5c3f07`.
- Expected: `LocalSmartMixSheet.kt` compiles for both app and TV variants; Android unit tests and APK build proceed.
- Actual: Android `:app:compileDevDebugKotlin` and TV `:tv:compileDevDebugKotlin` both failed. Compiler diagnostics reported experimental Material3 API use at lines 111, 132 and 134, and unresolved `size` at line 285. Android test task did not reach test execution; both APK build/upload steps were skipped.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/actions/runs/51147163827 and https://github.com/hk1911369-eng/BitChord/actions/runs/51147164127
- Hypotheses and falsifying experiments: The exact Kotlin diagnostics point to a missing `ExperimentalMaterial3Api` opt-in for the bottom-sheet API and a missing `androidx.compose.foundation.layout.size` import. The same source file is compiled by both app and TV variants, explaining the shared failure.
- Root cause: confirmed by compiler diagnostics and source inspection. `LocalSmartMixSheet.kt` used Material3 APIs requiring opt-in without annotating the composable, and called `Modifier.size` without importing the extension.
- Failed attempts and why they failed: No retry was performed on the unchanged failing SHA; rerunning it would reproduce the same compile failure.
- Fix and regression test: On candidate commit `a4aa1bd2a3475cbe237296e2307ad34e58937ca1`, added the `ExperimentalMaterial3Api` import and function-level `@OptIn(ExperimentalMaterial3Api::class)`, and imported `androidx.compose.foundation.layout.size`. Verification is pending; no passing result is claimed yet.
- Verification (exact commands, SHA, results): Failed Android Check run `51147163827` and TV run `51147164127` on `70369311a9bc2c07dab16fd9e16f3e0eba5c3f07`. Correction commit `a4aa1bd2a3475cbe237296e2307ad34e58937ca1` has not yet been verified by CI.
- Reusable lesson (scope + confidence): Pending successful verification. Do not promote a lesson until the corrected app and TV compilation both pass.
- Remaining limitations: Physical-device testing, process-recreation testing, accessibility review and a real listening journey remain outstanding.
