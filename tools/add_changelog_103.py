#!/usr/bin/env python3
import os, sys, json
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
RES = os.path.join(ROOT, "app/src/main/res")
HEAD = "1.0.3 \u00b7 30/12/2026 \u00b7 "
T = json.load(open(os.path.join(os.path.dirname(os.path.abspath(__file__)), "changelog_103.json"), encoding="utf-8"))
done = skipped = 0
for d, (a, b) in T.items():
    p = os.path.join(RES, d, "changelog.txt")
    if not os.path.isfile(p):
        print("bo qua (khong co tep):", p); skipped += 1; continue
    old = open(p, encoding="utf-8").read()
    if old.startswith("1.0.3 "):
        print("da co 1.0.3:", d); skipped += 1; continue
    open(p, "w", encoding="utf-8", newline="\n").write(HEAD + a + "\n" + HEAD + b + "\n" + old)
    done += 1
print("Da them 2 dong 1.0.3 vao %d tep, bo qua %d." % (done, skipped))
