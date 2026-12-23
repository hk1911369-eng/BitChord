# JMT Music — CURRENT WORK STATE

Last refreshed: 22 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/BitChord  
Default branch: main  
Active branch: feat/jmt-music-eirs-continuity  
Task: JMT-MUSIC-EIRS-FOUNDATION-001  
PR #2: https://github.com/hk1911369-eng/BitChord/pull/2 — open, draft, unmerged.  
PR #1: https://github.com/hk1911369-eng/BitChord/pull/1 — separate Liquid Glass/rebrand work; untouched.

## Mission and boundaries
Port JMT Academy's repository-backed handoff, problem-solving, evidence and learning discipline to JMT Music. This is engineering workflow infrastructure, not a user-facing music feature or model retraining. No playback/runtime changes under this task.

## Implemented foundation
- Mandatory session-resume protocol, durable current-work handoff and task capsule with allowed/prohibited path boundaries.
- Music-specific GO/NO-GO release gate covering listening journeys, audio evidence, privacy/security, accessibility, licensing, platform support and device sign-off.
- Append-only incident log and structured, searchable lesson index.
- Evidence ledger bound to exact commit SHA and evidence references.
- Standard-library Python checker with structural validation, ranked lesson retrieval and live GitHub Actions evidence verification.
- Unit tests for malformed records, duplicate IDs, future timestamps, lesson retrieval and GitHub API authentication headers.
- GitHub Actions workflow runs EIRS checks with least-privilege permissions (contents: read, actions: read); its short-lived workflow token is passed as GH_TOKEN. No personal access token or stored secret is required.

## Confirmed incidents and lessons
1. INC-2026-12-22-EIRS-001: workflow invoked --verify-live before the checker implemented it. Exact log showed argparse rejected the option. Fixed by implementing the CLI and tests before using the command in CI. Promoted as LESSON-CI-CONTRACT-ORDER-001.
2. INC-2026-12-22-EIRS-002: anonymous GitHub REST lookups hit HTTP 403 rate limits. Fixed with the workflow-provided token and actions: read. Promoted as LESSON-GITHUB-API-TOKEN-001.

Both incidents are documented in .jmt/problem-solving-log.md. Lessons are in .jmt/lessons.json and retrievable using:
python3 scripts/jmt_eirs.py --search-lessons "CI unrecognized argument"
python3 scripts/jmt_eirs.py --search-lessons "GitHub API rate limit"

## Evidence ledger
- EVD-EIRS-001 binds the first EIRS run to SHA db3396f9f595d992ce034a6af191f8317275d423.
- EVD-EIRS-002 binds the next EIRS run to SHA 23e8ea4b8277c2f611da3db5851935d54351dd9c; that run validated the first evidence reference.
- The current EIRS run on SHA 2d6a4766975cc4c85b96d1aeea4bd9ccb7fec383 completed successfully as run 51122827581. It validated the two incident/lesson records and authenticated both evidence references.
- EIRS success proves metadata validation, EIRS tests and the evidence-verifier workflow only. It does not prove app behavior.

## Latest Android/Go verification before this handoff update
- General Check run 51122827516 on SHA 2d6a4766975cc4c85b96d1aeea4bd9ccb7fec383: Backend · Go completed successfully (go build, go vet, go test); Android unit tests were still running at last check, with dev APK build not yet started.
- Earlier runs were cancelled by newer commits; do not treat cancellation as a test failure or success.
- A new run is required for the updated final PR head after this handoff change.

## Product and safety boundaries
- No app/runtime files, playback behavior, dependencies, backend code, secrets, signing, production endpoints or deployment configuration changed.
- PR #1 remains separate and untouched.
- This system records and retrieves evidence-backed lessons; it does not retrain model weights or guarantee autonomous memory.
- No fabricated lessons or device claims. The lesson index contains only two lessons derived from actual CI logs.

## Next action
Refresh latest-head EIRS and Android/Go Check runs. If Android tests or dev APK build fail, inspect logs and classify root cause before modifying anything. Read back the final diff and keep PR #2 draft until all checks and review gates pass.


## EIRS canonical identity bridge — 24 December 2026

- New branch: `fix/eirs-canonical-identity-base`, based on PR #2 / `feat/jmt-music-eirs-continuity` at `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057`. This is a focused EIRS repair stack intended to become the base dependency for Smart Mix PR #3 and PR #7.
- Implementation and regression tests are ported from the independently verified PR #10 candidate `22203d97c63f2100460d28da8ba4598d47bde1d2`. That candidate's EIRS run `51407142101` and Check run `51407142099` both completed successfully; EIRS job `158841447876`, Android job `158841637650`, and Go job `158841638428` passed. This prior evidence is for PR #10's candidate/merge context, not this new branch.
- EIRS changes: active capsule requires `hk1911369-eng/JMT-Music`; historical evidence validates each recorded owner/name and matching URL; live API calls use the repository stored in each evidence record; only the explicit BitChord-to-JMT-Music rename redirect is accepted. Historical ledger records remain unchanged.
- Verified lesson index reviewed: `LESSON-CI-CONTRACT-ORDER-001` and `LESSON-GITHUB-API-TOKEN-001`; neither is a repository-rename lesson. Preserve implementation-before-workflow ordering and GH_TOKEN least-privilege behavior.
- The Smart Mix EIRS failure on PR #7 head `d833df7118f8d7413aa614c116e2d2ad3c478e97` is confirmed in run `51410886972`, job `158854438639`: all five evidence lookups failed because the old checker compared renamed repository responses to the old fixed repository name. This bridge must be included in PR #3/#7's base before their EIRS runs can pass.
- No app/runtime, package ID, signing, dependencies, evidence ledger, provider, DSP or playback files changed in this bridge. No tests have yet run on this new branch. PR #11 creation and PR #3 base retarget are pending.

Next action: open PR #11 against PR #2's EIRS branch, retarget PR #3 to this branch, update Smart Mix active task capsule repository identities to `hk1911369-eng/JMT-Music`, then verify EIRS on the resulting PR #3/#7 candidate SHAs. Keep all PRs draft and unmerged; no release/deployment.
