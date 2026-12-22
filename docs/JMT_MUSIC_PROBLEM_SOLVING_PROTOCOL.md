# JMT Music — Problem-Solving and Learning Protocol

Adapt JMT Academy's continuity and evidence discipline to JMT Music's Android/Kotlin/Compose, desktop, TV and Wear OS codebase.

## 1. Frame the problem
Record observed and expected behavior, reproduction steps, affected module/device/API/build variant/provider, impact, redacted evidence and unknowns. A symptom is not a root cause.

## 2. Build a causal model
Trace UI → state/domain → repository/source → playback/service/platform. Map invariants, lifecycle, concurrency, caching, permissions and provider assumptions. For audio, distinguish source metadata, decoder output, DSP, AudioTrack, AudioFlinger/HAL and the physical endpoint. Rank hypotheses by evidence and design the smallest falsifying experiment.

## 3. Reproduce and test first
Add a focused regression test, observe it fail, implement the smallest reversible fix, then observe it pass. If reproduction is impossible, document why and keep the hypothesis unconfirmed. Never weaken a test to get a green build.

## 4. Verify and review
Run the narrow suite, relevant Gradle tests, ./gradlew testDevDebugUnitTest and ./gradlew assembleDevDebug as appropriate. Discover actual task names before invoking shared/desktop, TV or Wear OS tasks. Hardware-dependent behavior requires device evidence; unit tests cannot prove real playback, latency, bit-perfect output, Bluetooth/DAC behavior or OEM rendering.

## 5. Capture incidents and promote only verified lessons
Append real incidents to .jmt/problem-solving-log.md. Never rewrite failed attempts or invent a root cause. Once supported by a reproducible fix and evidence, add a record to .jmt/lessons.json with unique lesson_id, title, components, searchable tags and symptoms, confirmed root cause, actionable lesson, confidence, source incident, evidence references and timezone-aware verified_at.

Retrieve prior lessons before debugging:
- python3 scripts/jmt_eirs.py --search-lessons "playback audio focus"
- python3 scripts/jmt_eirs.py --search-lessons "lyrics provider timeout"

Search ranks title/component/tag/symptom matches before root-cause and lesson text. Empty results mean no indexed match, not proof no similar incident exists. Keep contradictory lessons visible until reconciled.

## 6. Evidence must be independently checked
Each ledger record binds a claim to commit SHA, branch, environment, observation time, scope, limitations, verifier and evidence reference. GitHub Actions evidence requires evidence_ref.kind=github_actions_run, numeric run_id and run URL. Validate with python3 scripts/jmt_eirs.py --check; verify run identity, repository, exact SHA and conclusion with python3 scripts/jmt_eirs.py --verify-live.

The GitHub Actions workflow passes its short-lived GITHUB_TOKEN as GH_TOKEN and grants only actions: read plus contents: read. Local runs without a token use anonymous public API access and may hit rate limits. Never paste tokens into the ledger or logs. Live verification checks GitHub run metadata only; it does not prove test quality, device behavior or physical audio output.

## 7. Handoff and task boundaries
Every non-trivial task gets a capsule with exact starting SHA, allowlist, denylist, acceptance criteria, risk, verification commands and recovery plan. Work on an isolated branch and focused PR. Keep docs/CURRENT_WORK_STATE.md current after milestones and blockers.

## 8. Definition of resolved
Expected behavior is specified; failure is reproduced or limitation documented; a regression check exists; relevant checks pass on exact candidate SHA; diff is reviewed; device/provider limitations are explicit. A green build alone is not product sign-off.

## Learning boundary
This is repository-backed retrieval and process improvement. It does not retrain model weights or guarantee autonomous learning. Future sessions must inspect current code and evidence rather than blindly applying old lessons.
