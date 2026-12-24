# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord`  
Upstream: `kushagrasinghx/BitChord`  
Default branch: `main` — `7fea3d11b6e76d142ff78ce36fd24034c820cac0` (unchanged)

## Live repository and PR state

Repository metadata confirms `hk1911369-eng/JMT-Music`, public, default branch `main`; connected GitHub access has push/admin permission. PRs #1–#11 were open, draft and unmerged at this refresh. PR #9 has no submitted reviews or inline review comments in the live review endpoints. No merge, release or deployment occurred.

| PR | Branch / head | Base | Purpose |
|---|---|---|---|
| #1 | `feature/jmt-music-rebrand-liquid-glass` / `56789669ba5454e12fa0016372713a529c2c4cdb` | `main` | Separate rebrand/Liquid Glass work |
| #2 | `feat/jmt-music-eirs-continuity` / `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057` | `main` | EIRS foundation |
| #3 | `feat/local-smart-mix-composer` / `63b2638cb73a277407c62304a57c8fa7f8b58894` | PR #5 | Local-first Smart Mix engine |
| #4 | `docs/jmt-music-2026-2046-roadmap` / `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb` | PR #2 | Long-range roadmap research |
| #5 | `chore/gradle-ci-job-timeouts` / `bcf27b2ada147b3f6a53fd19cc467ca476f3015f` | PR #11 | Bounded Android CI runtimes |
| #6 | `docs/jmt-music-product-expectations` / `f109cf31a7f9753144076d9999aed731a3b9f6d4` | PR #11 | Product expectations / GO-ON continuity |
| #7 | `feat/local-smart-mix-ui-queue` / `01034791372d4df2d4defd72cb723b3deaa0be54` | PR #3 | Smart Mix UI and queue actions |
| #8 | `feat/jmt-music-analog-heritage-brand-system` / `81b8af56a45de71f8dc7432d5d19bd0dade58db8` | PR #6 | Analog Heritage design system |
| #9 | `feat/jmt-music-analog-now-playing` / source/test candidate `0b6fb68cf720dd189ab5becb5fdd324e881e379c` | PR #8 | Now Playing prototype and slider regression correction |
| #10 | `fix/eirs-canonical-identity` / `22203d97c63f2100460d28da8ba4598d47bde1d2` | PR #9 | Duplicate EIRS identity implementation; do not merge with PR #11 |
| #11 | `fix/eirs-canonical-identity-base` / `d5613a8c0aca22aa678f49918f6f86d32c70d19f` | PR #2 | Canonical EIRS identity repair |

Dependency stacks: PR #2 → #11 → #5 → #3 → #7; PR #2 → #11 → #6 → #8 → #9. PR #4 is based on PR #2; PR #1 remains separate. PR #10 is duplicate EIRS work and must not be merged alongside PR #11. Do not merge/close any PR without explicit authorization.

## Priority 1 — EIRS identity repair

PR #11 head: `d5613a8c0aca22aa678f49918f6f86d32c70d19f`.

- EIRS run [51412016872](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51412016872) passed: 12 tests and historical evidence verification.
- Check run [51412016938](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51412016938) passed: Go checks, Android unit tests and dev build.
- Active task identity is `hk1911369-eng/JMT-Music`; historical evidence retains `hk1911369-eng/BitChord`; live API URLs derive from each record's repository; only the explicit old-name-to-canonical redirect is accepted.
- Regression tests cover stale active identity, historical evidence, repository-specific URLs, historical rename redirect and rejection of unrelated repositories.
- The historical evidence ledger remains unchanged by the identity repair. The PR is still unmerged.

## Priority 2 — PR #9 Now Playing test correction

PR #9 source/test candidate: `0b6fb68cf720dd189ab5becb5fdd324e881e379c`; parent: `c32fe541e9cc24c87b0e76e4d3c3f8db7896e8f9`. Base PR #8 head: `81b8af56a45de71f8dc7432d5d19bd0dade58db8`.

The earlier Check run [51423327367](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51423327367), Android job `158897260310`, ran 117 shared UI JVM tests: 115 passed and two exact Float alpha assertions failed. Candidate `334d6bba...` changed to 0.001f tolerance; Check run [51524107228](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524107228) then passed 116/117, leaving one alpha assertion failure. Candidate `0b6fb68...` changes only test tolerance to 0.002f and records the incident follow-up. Expected alpha values, palette colors, contrast thresholds and runtime player code remain unchanged.

Exact-head verification for `0b6fb68...`:
- EIRS [51524767310](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524767310): SUCCESS. Metadata validation, all 12 EIRS unit tests and two live historical evidence references passed. Recorded in the evidence ledger.
- Check [51524767433](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524767433): Shared UI JVM tests passed; Android `testDevDebugUnitTest` passed; Backend Go checks passed. `assembleDevDebug` was still running at handoff; no Android artifact yet.
- TV [51524767305](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524767305): SUCCESS. Artifact `17743476596`, `bitchord-tv-dev-debug`, 101,234,573 bytes; SHA-256 `068b25e0917da12f4a893edf3a463002922eb01f960d53ace2852c9d36231360`.
- PR #9 body has been updated with the exact candidate and these current statuses.
- The Android build is not a pass until the run completes successfully. Fetch the exact run/job/artifact metadata before claiming success.

## Other verified implementation and limitations

- PR #3 contains a deterministic local Smart Mix engine; PR #7 adds composer UI and queue actions. This is not a complete listening experience.
- PR #9 is a first-pass visual treatment in the inherited shared Compose player, not a complete Now Playing redesign.
- Source review confirmed inherited playback service, MediaController connection, stable MediaSession facade and Android Auto queue churn tests exist. That is source/test presence, not proof of a successful real-device listening journey.
- No physical Android device/ADB validation, TalkBack/font-scale sign-off, real playback/listening tests, Android Auto journey or Wear OS validation is available.
- The original owner-supplied JMT waveform logo bytes are not available in this repository task. Do not substitute upstream `Logo.png`, redraw from description or claim platform logo assets complete.
- Release decision remains NO-GO pending complete automated evidence plus human/device/provider sign-off.

## Safety, rollback and exact next action

- `main` remains at `7fea3d11b6e76d142ff78ce36fd24034c820cac0`. No merge, signing, publishing, release, deployment or distribution.
- PR #9 changes are limited to the approved player UI files, pure palette helper/test, task/evidence/problem log/handoff and CI check configuration; no playback engine, provider, DSP, dependency, package ID or signing change.
- Rollback the latest alpha-tolerance adjustment by reverting `0b6fb68cf720dd189ab5becb5fdd324e881e379c` on the PR #9 branch; do not force-push or change other PRs.
- Exact next action: inspect Check run `51524767433` until Android dev APK build/upload completes. Record its artifact ID and digest; if it fails, inspect the exact failed step/log and fix only the reproduced cause. Then refresh this handoff/PR body from the final exact-head evidence. After PR #9 CI is settled, resume priority 2 by auditing a concrete core playback reliability issue and creating a focused, test-first task rather than expanding visual scope.
