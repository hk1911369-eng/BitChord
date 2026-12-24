# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka)
Canonical repository: https://github.com/hk1911369-eng/JMT-Music
Former repository name: hk1911369-eng/BitChord
Default branch: main
Main SHA observed at recovery: 7fea3d11b6e76d142ff78ce36fd24034c820cac0

## Current task

Task: JMT-MUSIC-EIRS-IDENTITY-001
Active branch: fix/eirs-canonical-identity-base
Base branch: feat/jmt-music-eirs-continuity
Base SHA: ba15b2a0dddf0388d52ec65bf37c0d0034dfe057
PR #11: https://github.com/hk1911369-eng/JMT-Music/pull/11 — open, draft, unmerged.
Verified implementation candidate before this handoff-only refresh: d5613a8c0aca22aa678f49918f6f86d32c70d19f.
Handoff refresh commits: b6d5672282d6aa6e6f3d98eda0ae78a9e8bceb8f (capsule), 542cb88991073ef02718a9d329c0aa3702cb792d (implementation plan); this CURRENT_WORK_STATE update is the next commit on the same branch. The refreshed branch tip must receive fresh CI before it is called verified.

## Live repository and PR recovery

- Repository metadata confirms owner/name hk1911369-eng/JMT-Music, default branch main, repository ID 1507458906, and admin/push permissions.
- main: 7fea3d11b6e76d142ff78ce36fd24034c820cac0.
- PR #2 EIRS foundation: branch feat/jmt-music-eirs-continuity at ba15b2a0dddf0388d52ec65bf37c0d0034dfe057; base main; open draft.
- PR #11 EIRS identity bridge: fix/eirs-canonical-identity-base; base PR #2; open draft. No submitted reviews or review comments were present when inspected.
- PR #5 Gradle CI timeouts: base PR #11; open draft.
- PR #3 local-first Smart Mix foundation: base PR #5; open draft.
- PR #7 Smart Mix UI/queue: base PR #3; open draft.
- PR #6 product expectations docs: base PR #11; open draft.
- PR #8 Analog Heritage design system: base PR #6; open draft.
- PR #9 Analog Heritage Now Playing prototype: base PR #8; open draft.
- PR #10 is a separate parallel EIRS identity repair based on PR #9's branch; it remains open/draft and has not been merged. PR #11 is the EIRS bridge actually used by PR #5/#3/#7 and PR #6/#8/#9.
- PR #1 rebrand/Liquid Glass work remains separate and open/draft.
- No PR has been merged during this session. Do not merge, sign, publish, deploy or distribute without separate explicit authorization.

## EIRS identity repair — implementation and evidence

The active checker now defines canonical identity as hk1911369-eng/JMT-Music, validates evidence records against their own owner/name and matching GitHub Actions URL, builds live API URLs from each record's repository, and accepts only the explicit BitChord-to-JMT-Music rename redirect. Historical evidence ledger content was not changed.

Regression coverage added for:
- Rejecting a former-name active task capsule.
- Preserving historical BitChord evidence.
- Rejecting evidence URL/repository mismatch.
- Building current-repository API URLs from each evidence record.
- Accepting the explicit rename redirect.
- Rejecting unrelated repository responses.

Verified lesson index reviewed before continuing: LESSON-CI-CONTRACT-ORDER-001 (implement CLI contract before changing workflow callers) and LESSON-GITHUB-API-TOKEN-001 (use workflow token with least-privilege actions:read). Neither lesson directly addresses repository renames; both constraints remain relevant.

Exact candidate d5613a8c0aca22aa678f49918f6f86d32c70d19f:
- EIRS run 51412016872, job 158858354327: success. Capsule/ledger/lesson validation, lesson retrieval tests and live evidence verification all passed.
- Check run 51412016938: Android job 158858352692 passed unit tests and dev APK build; Go job 158858353355 passed go build, go vet and go test.
- Both runs were checked against repository hk1911369-eng/JMT-Music and exact head SHA d5613a8c0aca22aa678f49918f6f86d32c70d19f.
- PR #11 changed paths reviewed: .jmt/task-capsule.json, new task capsule, CURRENT_WORK_STATE, resume prompt, implementation plan, scripts/jmt_eirs.py and tests/test_jmt_eirs.py. No runtime, provider, DSP, dependency, package-ID, signing or evidence-ledger changes.
- No device, listening, human UX or release verification was performed; CI does not establish those outcomes.

## Downstream candidate CI

The following exact PR heads were checked and each had successful EIRS, Check and TV workflow runs:
- PR #3 head 63b2638cb73a277407c62304a57c8fa7f8b58894: EIRS 51415146421; Check 51415146425; TV 51415146426.
- PR #7 head 01034791372d4df2d4defd72cb723b3deaa0be54: EIRS 51420136384; Check 51420136379; TV 51420136338.
These results apply to those exact heads only. Do not infer device-level Smart Mix correctness from CI.

## Historical foundation context

The EIRS foundation originally recorded the repository under its former name. Historical evidence in .jmt/evidence-ledger.json intentionally retains hk1911369-eng/BitChord and original run URLs. Do not rewrite historical repository names, SHAs, run IDs or timestamps. GitHub's rename redirect is handled explicitly by the checker.

The original foundation included a resume protocol, current-state handoff, music-specific GO/NO-GO gate, problem-solving protocol, append-only incident log, evidence ledger, structured lesson index and standard-library Python checker. The two verified lessons above arose from actual CI incidents. EIRS is repository-backed retrieval and evidence discipline; it does not retrain model weights or guarantee autonomous learning.

## Safety and product boundaries

- Preserve inherited BitChord functionality, upstream attribution and GPL-3.0 obligations.
- Preserve production application ID com.music.bitchord and development ID com.dev.bitchord.
- No production signing or release configuration changes without explicit authorization.
- No paid APIs/services/dependencies without explicit approval.
- No DRM circumvention, private API scraping, credential harvesting or authorization bypass.
- No app/runtime, playback, provider, DSP, package ID, signing, dependency, evidence-ledger or production endpoint changes in the EIRS identity task.
- All active PRs remain draft/unmerged. No release or distribution authorization has been given.

## Exact next action

Refresh live branch tip and wait for the workflow runs triggered by this handoff-only update on fix/eirs-canonical-identity-base. Verify EIRS structural validation, live evidence verification, EIRS unit tests, Android tests/dev APK build and Go checks on that exact new head SHA. If they pass, record the resulting run IDs and update the handoff. Then resume the highest-priority application task from the existing PR stack: inspect PR #3/#7 Smart Mix source and user journeys against the task capsule, not merely their green CI. Keep all PRs draft and unmerged.
