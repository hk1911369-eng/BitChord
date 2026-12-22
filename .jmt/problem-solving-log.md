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


### INC-2026-12-23-CI-001 — Android and TV Gradle jobs remain active without bounded job timeouts
- Date (UTC): 2026-12-23
- Related task / branch / commit / PR: JMT-MUSIC-CI-GRADLE-TIMEOUTS-001; chore/gradle-ci-job-timeouts; observed source candidate db8c0cf020fbc54c9e40f8dea549dbb8a940a482; Smart Mix PR #3.
- Severity and user impact: Low operational reliability impact; CI runners remain occupied and required verification is unavailable. No application/runtime or user-data impact is established.
- Environment (device/API/build variant/provider): GitHub Actions ubuntu-latest; Android Gradle unit-test job and Android TV Gradle APK-build job.
- Reproduction steps: Inspect Check run 51135986775 / Android job 157919081917 and TV run 51135986918 / Android TV job 157918927512 on exact head SHA db8c0cf020fbc54c9e40f8dea549dbb8a940a482. Repeated job inspection reports the Gradle steps still in progress and subsequent build/artifact steps pending.
- Expected: Android unit tests and TV APK build terminate with a success/failure result within a bounded CI execution window.
- Actual: Android Tests and TV Build the TV dev APK remain in progress; no artifact is listed. Job log retrieval returned BlobNotFound, so no Gradle output is available.
- Evidence links (redacted): https://github.com/hk1911369-eng/BitChord/actions/runs/51135986775 ; https://github.com/hk1911369-eng/BitChord/actions/runs/51135986918
- Hypotheses and falsifying experiments: Workflow source inspection confirms neither Gradle job declares job-level timeout-minutes. This is a concrete missing guardrail, not proof of the cause of the observed stalls. No Gradle root cause is asserted.
- Root cause: unknown. The workflow lacks an explicit finite job timeout; why these particular Gradle invocations stopped advancing cannot be established from the unavailable logs.
- Failed attempts and why they failed: Repeated job/log inspection did not yield a terminal status or decoded Gradle output; the log endpoint returned BlobNotFound. No speculative source change was made to the Smart Mix engine.
- Fix and regression test: Separate CI-hardening task adds a 45-minute job-level timeout to Android and Android TV only. No application code, test command, artifact configuration, permissions or secrets handling changes.
- Verification (exact commands, SHA, results): Source inspection on PR #3 candidate SHA db8c0cf020fbc54c9e40f8dea549dbb8a940a482; Check run 51135986775 Go build/vet/test job passed; EIRS run 51135986818 passed; Android job 157919081917 and TV job 157918927512 remained in progress at latest inspection. Timeout enforcement itself is not yet verified.
- Reusable lesson (scope + confidence): Do not infer a Gradle root cause from a stalled job without logs. Add explicit bounded job timeouts to long-running CI jobs and preserve the original task as a separate, capsule-scoped change. Scope: GitHub Actions workflow reliability. Confidence: provisional until the new workflow is exercised.
- Remaining limitations: The timeout limits runaway duration; it does not diagnose Gradle daemon, dependency-resolution, runner or test deadlocks. A 45-minute cutoff may need tuning from subsequent CI observations.
