#!/usr/bin/env python3
"""Chay bo ca CSV bang Python, doi chieu voi ban tham chieu vn_engine.py.

Moi dong co ba cot kiem tra:
    expected      - chuoi ket qua
    expectedTone  - vi tri dat dau thanh (0-based), "-" neu khong co
    undoSteps     - so lan bam lui de tu dang go ve rong
    undoText      - chuoi trang thai sau tung lan lui, ngan cach bang "|"
    validate/english - hai cong tac cua bo may

Cach dung:
    python3 run_tests.py            # chay tat ca
    python3 run_tests.py -v         # in tung ca
"""
import csv
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from vn_engine import tone_position, type_text, undo_depth, undo_sequence

CSV_PATH = Path(__file__).parent / "testcases.csv"


def as_bool(value: str) -> bool:
    return value.strip().lower() in ("true", "1", "yes", "")


def main() -> int:
    verbose = "-v" in sys.argv
    with open(CSV_PATH, encoding="utf-8") as f:
        cases = list(csv.DictReader(f))

    failures = []
    for case in cases:
        validate = as_bool(case.get("validate", "true"))
        english = as_bool(case.get("english", "true"))
        got = type_text(case["method"], case["keys"], validate=validate, english=english)
        problems = []
        if got != case["expected"]:
            problems.append(f"chu: {got!r} != {case['expected']!r}")

        expected_tone = case.get("expectedTone", "-").strip()
        if expected_tone != "-":
            actual = tone_position(case["method"], case["keys"], validate=validate, english=english)
            if actual != int(expected_tone):
                problems.append(f"vi tri dau: {actual} != {expected_tone}")

        expected_steps = case.get("undoSteps", "").strip()
        if expected_steps:
            steps = undo_depth(case["method"], case["keys"], validate=validate, english=english)
            if steps != int(expected_steps):
                problems.append(f"hoan tac: {steps} buoc != {expected_steps}")
            expected_seq = case.get("undoText", "-").strip()
            if expected_seq != "-":
                actual = undo_sequence(case["method"], case["keys"], validate=validate, english=english)
                if "|".join(actual) != expected_seq:
                    problems.append(f"chuoi hoan tac: {'|'.join(actual)!r} != {expected_seq!r}")

        ok = not problems
        if not ok:
            failures.append((case, problems))
        if verbose or not ok:
            mark = "PASS" if ok else "FAIL"
            flags = f"v={case.get('validate', 'true')} e={case.get('english', 'true')}"
            print(f"{mark} {case['id']} [{case['method']} {flags}] {case['keys']!r} "
                  f"-> {got!r} dau={case.get('expectedTone')} lui={case.get('undoSteps')}")

    total = len(cases)
    passed = total - len(failures)
    print(f"\n{passed}/{total} ca dat")
    for case, problems in failures:
        print(f"  FAIL {case['id']}: " + "; ".join(problems) + f" ({case['note']})")
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
