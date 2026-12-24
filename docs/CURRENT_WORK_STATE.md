# JMT Music — CURRENT WORK STATE

Last refreshed: 24 December 2026 (Asia/Dhaka)  
Canonical repository: https://github.com/hk1911369-eng/JMT-Music  
Former repository name: `hk1911369-eng/BitChord`  
Upstream: `kushagrasinghx/BitChord`  
Default branch: `main` — `7fea3d11b6e76d142ff78ce36fd24034c820cac0` (unchanged)

## Live repository status

Repository metadata confirms `hk1911369-eng/JMT-Music`, public, default branch `main`, with admin/push permission through the connected primary GitHub account. All PRs below were open, draft and unmerged at this refresh; no PR reviews or inline review threads were returned for PRs #8, #9 or #11.

| PR | Branch / head | Base | Purpose |
|---|---|---|---|
| #1 | `feature/jmt-music-rebrand-liquid-glass` / `56789669ba5454e12fa0016372713a529c2c4cdb` | `main` | Separate rebrand/Liquid Glass work |
| #2 | `feat/jmt-music-eirs-continuity` / `ba15b2a0dddf0388d52ec65bf37c0d0034dfe057` | `main` | EIRS foundation |
| #3 | `feat/local-smart-mix-composer` / `63b2638cb73a277407c62304a57c8fa7f8b58894` | PR #5 branch | Local-first Smart Mix engine |
| #4 | `docs/jmt-music-2026-2046-roadmap` / `7cef6c5bab9ca0ccd5803bb21fcc8e33673a75cb` | PR #2 branch | Long-range roadmap research |
| #5 | `chore/gradle-ci-job-timeouts` / `bcf27b2ada147b3f6a53fd19cc467ca476f3015f` | PR #11 branch | Bounded Android CI runtimes |
| #6 | `docs/jmt-music-product-expectations` / `f109cf31a7f9753144076d9999aed731a3b9f6d4` | PR #11 branch | Product expectations / GO-ON |
| #7 | `feat/local-smart-mix-ui-queue` / `01034791372d4df2d4defd72cb723b3deaa0be54` | PR #3 branch | Smart Mix UI and queue actions |
| #8 | `feat/jmt-music-analog-heritage-brand-system` / `81b8af56a45de71f8dc7432d5d19bd0dade58db8` | PR #6 branch | Analog Heritage design system docs |
| #9 | `feat/jmt-music-analog-now-playing` / `334d6bba47b0b4421a8202dfaacbf80053148bbd` | PR #8 branch | Now Playing prototype + test correction |
| #10 | `fix/eirs-canonical-identity` / `22203d97c63f2100460d28da8ba4598d47bde1d2` | PR #9 branch | Duplicate EIRS identity implementation; do not merge with PR #11 |
| #11 | `fix/eirs-canonical-identity-base` / `d5613a8c0aca22aa678f49918f6f86d32c70d19f` | PR #2 branch | Canonical EIRS identity repair |

Dependency stacks: PR #2 → #11 → #5 → #3 → #7; PR #2 → #11 → #6 → #8 → #9. PR #4 is based on PR #2. PR #1 remains separate. Do not merge or close any PR without separate authorization.

## Priority 1 — EIRS identity repair

PR #11 head: `d5613a8c0aca22aa678f49918f6f86d32c70d19f`.

- EIRS run [51412016872](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51412016872): passed; 12 unit tests and historical evidence verification.
- Check run [51412016938](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51412016938): passed; Android unit tests/build and Go checks.
- Active capsule requires `hk1911369-eng/JMT-Music`; historical evidence retains `hk1911369-eng/BitChord`; live API URLs are derived from each evidence record; only the explicit rename redirect is accepted.
- The verified lesson index still contains only `LESSON-CI-CONTRACT-ORDER-001` and `LESSON-GITHUB-API-TOKEN-001`. Neither is a Compose slider lesson.
- Historical evidence ledger was not modified by the identity repair.

## Priority 2 — PR #9 Now Playing correction

Current branch head: `334d6bba47b0b4421a8202dfaacbf80053148bbd`; parent: `230e287ff9a15d62b733d54c48500f11c904c3a4`.

This session inspected the exact failed Android job from Check run [51423327367](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51423327367), job `158897260310`. The shared UI JVM suite ran 117 tests: 115 passed; two assertions failed because slider alpha values (0.75f and 0.26f) were compared with exact Float equality. The earlier Color import correction compiled; this is a separate assertion precision issue.

Correction committed on the existing PR #9 branch:
- `AnalogHeritagePlayerStyleTest.kt`: add an alpha comparison helper with 0.001f tolerance; expected values and palette colors remain unchanged.
- `.jmt/problem-solving-log.md`: append incident `INC-2026-12-24-ANALOG-SLIDER-ALPHA-ASSERTION-001`.
- `.jmt/task-capsules/JMT-MUSIC-ANALOG-NOW-PLAYING-001.json`: update exact checkpoint.

Exact-head workflow status on `334d6bba...`:
- EIRS [51524107209](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524107209): completed SUCCESS; metadata validation, all 12 EIRS tests and two live historical evidence references passed.
- Check [51524107228](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524107228): Backend Go job passed; Android job was still running `Shared UI JVM tests` at this handoff. Android unit tests and dev APK build had not started.
- TV [51524107233](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51524107233): Android TV dev APK build was still running.
- These in-progress results are not passes. Re-fetch exact-head runs and jobs before claiming completion.

Previous adjacent evidence:
- PR #8 EIRS [51421934527](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51421934527) passed; Check [51421934528](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51421934528) passed including Android unit tests and dev APK build; artifact `17701680997`.
- PR #9 previous TV run [51423327435](https://github.com/hk1911369-eng/JMT-Music/actions/runs/51423327435) passed; TV artifact `17700233470`. It is not the current head's TV verification.
- PR #7 exact-head EIRS, Check and TV runs previously passed: `51420136384`, `51420136379`, `51420136338`. Android and TV artifacts `17699273836`, `17700004347`.
- PR #6 exact-head EIRS and Check passed: `51421053883`, `51421053956`; dev artifact `17701980373`.

## Product implementation and limitations

- PR #3 contains the deterministic local Smart Mix engine; PR #7 adds composer UI and queue actions. Not a complete listening experience.
- PR #9 is a first-pass visual prototype within the inherited shared Compose player. It does not establish full Now Playing redesign or user-journey correctness.
- No physical Android device/ADB validation, TalkBack/font-scale sign-off, listening tests, playback journey, Android Auto journey or Wear OS validation is available in this session.
- The original owner-supplied JMT waveform logo bytes are not available in the current repo task. Do not substitute upstream `Logo.png`, redraw from description or claim platform logo assets complete.
- Keep release assessment NO-GO until required device/human sign-off and all product release evidence exist.

## Safety, rollback and next action

- `main` remains unchanged. No merge, signing, publishing, release, deployment or distribution occurred.
- No package ID, production signing, provider, DSP, backend, dependency or player runtime change was made in this correction.
- Rollback: revert commit `334d6bba47b0b4421a8202dfaacbf80053148bbd` on PR #9 branch if the tolerance correction is shown to be wrong; do not force-push or alter other PRs.
- Exact next action: inspect runs `51524107228` and `51524107233` for candidate `334d6bba...`. Confirm Shared UI JVM tests, Android unit tests, dev APK build and TV build. If green, record artifact IDs/checksums, update PR #9 body and this handoff. If any failure, inspect its exact log and fix only the reproduced issue.
