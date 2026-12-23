import importlib.util
import io
import json
import tempfile
import unittest
from unittest.mock import patch
from pathlib import Path

MODULE_PATH = Path(__file__).resolve().parents[1] / "scripts" / "jmt_eirs.py"
SPEC = importlib.util.spec_from_file_location("jmt_eirs", MODULE_PATH)
jmt_eirs = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(jmt_eirs)


class EirsValidationTests(unittest.TestCase):
    def test_repository_records_and_promoted_lesson_are_valid(self):
        self.assertEqual(jmt_eirs.validate(), [])

    def test_active_capsule_rejects_former_repository_identity(self):
        capsule = json.loads(jmt_eirs.CAPSULE.read_text(encoding="utf-8"))
        capsule["repository"]["full_name"] = "hk1911369-eng/BitChord"
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "capsule.json"
            path.write_text(json.dumps(capsule), encoding="utf-8")
            with patch.object(jmt_eirs, "CAPSULE", path):
                errors = jmt_eirs.validate()
        self.assertTrue(any("repository.full_name must be hk1911369-eng/JMT-Music" in error for error in errors))

    def test_historical_bit_chord_evidence_remains_valid_without_rewriting(self):
        ledger = json.loads(jmt_eirs.LEDGER.read_text(encoding="utf-8"))
        historical = [record for record in ledger["records"] if record["repository"] == "hk1911369-eng/BitChord"]
        self.assertTrue(historical, "expected original BitChord evidence to remain in the ledger")
        self.assertTrue(all(
            record["evidence_ref"].get("url", "").startswith("https://github.com/hk1911369-eng/BitChord/actions/runs/")
            for record in historical if record["evidence_ref"].get("kind") == "github_actions_run"
        ))
        self.assertEqual(jmt_eirs.validate(), [])

    def test_github_actions_url_repository_must_match_evidence_record(self):
        ledger = json.loads(jmt_eirs.LEDGER.read_text(encoding="utf-8"))
        record = dict(ledger["records"][0])
        record["evidence_ref"] = dict(record["evidence_ref"])
        record["evidence_ref"]["url"] = (
            "https://github.com/hk1911369-eng/JMT-Music/actions/runs/"
            + record["evidence_ref"]["run_id"]
        )
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            with patch.object(jmt_eirs, "LEDGER", path):
                errors = jmt_eirs.validate()
        self.assertTrue(any("repository does not match evidence URL" in error for error in errors))

    def test_live_verifier_builds_api_url_from_record_repository(self):
        observed_at = "2026-12-20T10:00:00Z"
        record = {
            "evidence_id": "EVD-CURRENT-REPO",
            "repository": "hk1911369-eng/JMT-Music",
            "commit_sha": "c" * 40,
            "observed_at": observed_at,
            "result": "passed",
            "evidence_ref": {
                "kind": "github_actions_run",
                "run_id": "12345",
                "url": "https://github.com/hk1911369-eng/JMT-Music/actions/runs/12345"
            }
        }
        payload = {
            "head_sha": "c" * 40,
            "repository": {"full_name": "hk1911369-eng/JMT-Music"},
            "conclusion": "success",
            "updated_at": observed_at
        }
        requested_urls = []

        def fake_urlopen(request, timeout):
            requested_urls.append(request.full_url)
            return io.BytesIO(json.dumps(payload).encode("utf-8"))

        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            with patch.object(jmt_eirs, "LEDGER", path), patch.object(jmt_eirs, "urlopen", side_effect=fake_urlopen):
                failures = jmt_eirs.verify_live_evidence()

        self.assertEqual(failures, [])
        self.assertEqual(
            requested_urls,
            ["https://api.github.com/repos/hk1911369-eng/JMT-Music/actions/runs/12345"]
        )

    def test_historical_repository_redirect_to_renamed_canonical_repo_is_accepted(self):
        observed_at = "2026-12-20T10:00:00Z"
        record = {
            "evidence_id": "EVD-HISTORICAL-REPO",
            "repository": "hk1911369-eng/BitChord",
            "commit_sha": "d" * 40,
            "observed_at": observed_at,
            "result": "passed",
            "evidence_ref": {
                "kind": "github_actions_run",
                "run_id": "12346",
                "url": "https://github.com/hk1911369-eng/BitChord/actions/runs/12346"
            }
        }
        payload = {
            "head_sha": "d" * 40,
            "repository": {"full_name": "hk1911369-eng/JMT-Music"},
            "conclusion": "success",
            "updated_at": observed_at
        }
        requested_urls = []

        def fake_urlopen(request, timeout):
            requested_urls.append(request.full_url)
            return io.BytesIO(json.dumps(payload).encode("utf-8"))

        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            with patch.object(jmt_eirs, "LEDGER", path), patch.object(jmt_eirs, "urlopen", side_effect=fake_urlopen):
                failures = jmt_eirs.verify_live_evidence()

        self.assertEqual(failures, [])
        self.assertEqual(
            requested_urls,
            ["https://api.github.com/repos/hk1911369-eng/BitChord/actions/runs/12346"]
        )

    def test_live_verifier_rejects_unrelated_repository_after_redirect(self):
        observed_at = "2026-12-20T10:00:00Z"
        record = {
            "evidence_id": "EVD-UNRELATED-REPO",
            "repository": "hk1911369-eng/BitChord",
            "commit_sha": "e" * 40,
            "observed_at": observed_at,
            "result": "passed",
            "evidence_ref": {
                "kind": "github_actions_run",
                "run_id": "12347",
                "url": "https://github.com/hk1911369-eng/BitChord/actions/runs/12347"
            }
        }
        payload = {
            "head_sha": "e" * 40,
            "repository": {"full_name": "unrelated-owner/UnrelatedProject"},
            "conclusion": "success",
            "updated_at": observed_at
        }

        def fake_urlopen(request, timeout):
            return io.BytesIO(json.dumps(payload).encode("utf-8"))

        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            with patch.object(jmt_eirs, "LEDGER", path), patch.object(jmt_eirs, "urlopen", side_effect=fake_urlopen):
                failures = jmt_eirs.verify_live_evidence()

        self.assertTrue(any("run belongs to an unexpected repository" in failure for failure in failures))

    def test_duplicate_evidence_ids_are_rejected(self):
        original = jmt_eirs.LEDGER
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            record = {
                "evidence_id": "EVD-1", "claim_id": "BUILD-1", "claim_type": "build",
                "repository": "hk1911369-eng/BitChord", "commit_sha": "a" * 40,
                "branch": "test", "environment": "ci", "environment_id": "github-actions:ubuntu-latest",
                "evidence_class": "ci-tested", "observed_at": "2026-12-20T10:00:00Z",
                "result": "passed", "scope": "unit tests", "limitations": ["does not prove device behavior"],
                "verifier": "GitHub Actions",
                "evidence_ref": {"kind": "github_actions_run", "run_id": "123", "url": "https://github.com/hk1911369-eng/BitChord/actions/runs/123"}
            }
            path.write_text(json.dumps({"version": 1, "records": [record, record]}), encoding="utf-8")
            jmt_eirs.LEDGER = path
            try:
                errors = jmt_eirs.validate()
                self.assertTrue(any("duplicate evidence_id" in error for error in errors))
            finally:
                jmt_eirs.LEDGER = original

    def test_future_evidence_timestamp_is_rejected(self):
        original = jmt_eirs.LEDGER
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            record = {
                "evidence_id": "EVD-FUTURE", "claim_id": "BUILD-1", "claim_type": "build",
                "repository": "hk1911369-eng/BitChord", "commit_sha": "b" * 40,
                "branch": "test", "environment": "ci", "environment_id": "github-actions:ubuntu-latest",
                "evidence_class": "ci-tested", "observed_at": "2999-01-01T00:00:00Z",
                "result": "passed", "scope": "unit tests", "limitations": [], "verifier": "test",
                "evidence_ref": {"kind": "github_actions_run", "run_id": "123", "url": "https://github.com/hk1911369-eng/BitChord/actions/runs/123"}
            }
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            jmt_eirs.LEDGER = path
            try:
                errors = jmt_eirs.validate()
                self.assertTrue(any("in the future" in error for error in errors))
            finally:
                jmt_eirs.LEDGER = original

    def test_github_api_headers_use_scoped_token_when_available(self):
        with patch.dict("os.environ", {"GH_TOKEN": "temporary-test-token"}, clear=True):
            headers = jmt_eirs.github_api_headers()
        self.assertEqual(headers["Authorization"], "Bearer temporary-test-token")
        self.assertEqual(headers["Accept"], "application/vnd.github+json")

    def test_github_api_headers_work_without_token_for_local_public_checks(self):
        with patch.dict("os.environ", {}, clear=True):
            headers = jmt_eirs.github_api_headers()
        self.assertNotIn("Authorization", headers)

    def test_lessons_search_ranks_component_and_symptom_matches(self):
        original = jmt_eirs.LESSONS
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "lessons.json"
            path.write_text(json.dumps({"version": 1, "lessons": [
                {"lesson_id": "L-1", "title": "Audio focus recovery", "components": ["playback"],
                 "tags": ["audio-focus"], "symptoms": ["playback pauses"], "root_cause": "focus loss",
                 "lesson": "Re-request focus after interruption.", "confidence": "high",
                 "source_incident": "INC-1", "evidence_refs": ["PR#3"],
                 "verified_at": "2026-12-20T10:00:00Z"},
                {"lesson_id": "L-2", "title": "Artwork cache", "components": ["image"],
                 "tags": ["cache"], "symptoms": ["stale artwork"], "root_cause": "cache key",
                 "lesson": "Use source-qualified keys.", "confidence": "medium",
                 "source_incident": "INC-2", "evidence_refs": ["PR#4"],
                 "verified_at": "2026-12-20T10:00:00Z"}
            ]}), encoding="utf-8")
            jmt_eirs.LESSONS = path
            try:
                results = jmt_eirs.search_lessons("playback audio-focus")
                self.assertEqual([item["lesson_id"] for item in results], ["L-1"])
            finally:
                jmt_eirs.LESSONS = original


if __name__ == "__main__":
    unittest.main()
