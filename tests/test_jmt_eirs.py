import importlib.util
import json
import tempfile
import unittest
from pathlib import Path

MODULE_PATH = Path(__file__).resolve().parents[1] / "scripts" / "jmt_eirs.py"
SPEC = importlib.util.spec_from_file_location("jmt_eirs", MODULE_PATH)
jmt_eirs = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(jmt_eirs)


class EirsValidationTests(unittest.TestCase):
    def test_repository_capsule_and_empty_ledger_are_valid(self):
        self.assertEqual(jmt_eirs.validate(), [])

    def test_duplicate_evidence_ids_are_rejected(self):
        original = jmt_eirs.LEDGER
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "ledger.json"
            record = {
                "evidence_id": "EVD-1", "claim_id": "BUILD-1", "claim_type": "build",
                "repository": "hk1911369-eng/BitChord",
                "commit_sha": "a" * 40, "branch": "test", "environment": "ci",
                "environment_id": "github-actions:ubuntu-latest", "evidence_class": "ci-tested",
                "observed_at": "2026-12-20T10:00:00Z", "result": "passed",
                "scope": "unit tests", "limitations": ["does not prove device behavior"],
                "verifier": "GitHub Actions", "record_status": "active"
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
                "repository": "hk1911369-eng/BitChord",
                "commit_sha": "b" * 40, "branch": "test", "environment": "ci",
                "environment_id": "github-actions:ubuntu-latest", "evidence_class": "ci-tested",
                "observed_at": "2999-01-01T00:00:00Z", "result": "passed",
                "scope": "unit tests", "limitations": [], "verifier": "test"
            }
            path.write_text(json.dumps({"version": 1, "records": [record]}), encoding="utf-8")
            jmt_eirs.LEDGER = path
            try:
                errors = jmt_eirs.validate()
                self.assertTrue(any("in the future" in error for error in errors))
            finally:
                jmt_eirs.LEDGER = original


if __name__ == "__main__":
    unittest.main()
