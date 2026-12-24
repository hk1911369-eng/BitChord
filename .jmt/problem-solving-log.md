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


### INC-2026-12-24-ANALOG-SLIDER-TEST-IMPORT-001 — Shared UI test compile failure
- Date (UTC): 2026-12-23
- Task / branch / failing candidate / PR: JMT-MUSIC-ANALOG-NOW-PLAYING-001; feat/jmt-music-analog-now-playing; 2bc95413f43bdacd7e2b14eaa30557727d981a59; PR #9.
- Evidence: Check run 51422444011, Android job 158894206560. The Shared UI JVM test step failed in :sharedUi:compileTestKotlinJvm with unresolved reference Color at AnalogHeritagePlayerStyleTest.kt lines 30 and 33.
- Root cause: the new test assertions referenced androidx.compose.ui.graphics.Color without importing the type.
- Fix: add the explicit Color import. Preserve the regression assertions; do not weaken or remove them.
- Verification: failure observed on exact candidate 2bc95413f43bdacd7e2b14eaa30557727d981a59. Corrected candidate requires fresh EIRS, sharedUi JVM, Android and TV checks.
- Reusable lesson: none promoted; this is a straightforward test-source import omission, not yet a generalizable failure pattern.


### INC-2026-12-24-ANALOG-SLIDER-ALPHA-ASSERTION-001 — Compose JVM slider palette tests failed on exact alpha equality
- Date (UTC): 2026-12-23
- Related task / branch / candidate / PR: JMT-MUSIC-ANALOG-NOW-PLAYING-001; feat/jmt-music-analog-now-playing; 230e287ff9a15d62b733d54c48500f11c904c3a4; PR #9.
- Severity and user impact: Low; automated style regression tests failed before Android unit tests and APK build could run. No runtime or user data impact established.
- Environment: GitHub Actions Ubuntu runner, JDK 17, Gradle 8.11.1, Compose JVM tests.
- Reproduction: Run `./gradlew :sharedUi:jvmTest` on candidate 230e287ff9a15d62b733d54c48500f11c904c3a4.
- Expected: All 117 shared UI JVM tests pass.
- Actual: 115 passed; two palette assertions failed at `AnalogHeritagePlayerStyleTest.kt:34` and `:44`, both checking alpha values with exact Float equality (0.75f and 0.26f). The other assertions passed.
- Evidence: https://github.com/hk1911369-eng/JMT-Music/actions/runs/51423327367 (Android job 158897260310).
- Root cause: The failing assertions use exact equality for alpha values returned by Compose Color channel representation. A representation/quantization difference is the working explanation; the exact actual values were not printed in the original failure log, so treat this as a test-precision defect pending fresh CI confirmation.
- Fix: Replace exact alpha equality with a bounded 0.001f tolerance helper; retain the same expected palette values and all assertions. Do not weaken palette or contrast behavior.
- Verification: Fresh exact-head `:sharedUi:jvmTest`, Android unit tests, dev APK build and EIRS checks required after this correction.
- Reusable lesson: none promoted until the corrected test confirms the diagnosis.
- Remaining limitations: No device rendering, accessibility or listening journey evidence.


#### Follow-up — INC-2026-12-24-ANALOG-SLIDER-ALPHA-ASSERTION-001
- Exact candidate `334d6bba47b0b4421a8202dfaacbf80053148bbd`, Check run [51524107228](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524107228), Android job `159234546499`.
- Result after the 0.001f tolerance change: 116/117 tests passed; one alpha comparison still failed at helper line 21. The failed value was not printed in the job log. The likely remaining case is 8-bit alpha quantisation at expected 0.26f (nearest 8-bit value differs by about 0.00118); this remains a hypothesis until the next run passes.
- Correction: increase only the alpha comparison tolerance to 0.002f, which covers one 8-bit alpha step. Expected alpha values, palette colors, contrast assertions and runtime implementation remain unchanged.
- Fresh exact-head EIRS, shared UI JVM, Android unit/build and TV checks required. No reusable lesson promoted until the test passes.
