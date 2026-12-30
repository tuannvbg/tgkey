#!/usr/bin/env python3
# Them tu cong nghe/hien dai con thieu vao assets/words_en.txt (diem 10), khong de len tu da co.
import os, sys
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
EN = os.path.join(ROOT, "app/src/main/assets/words_en.txt")
EX = os.path.join(ROOT, "tools/extra_en_words.txt")
if not (os.path.exists(EN) and os.path.exists(EX)):
    sys.exit("thieu words_en.txt hoac tools/extra_en_words.txt")
have = set()
for line in open(EN, encoding="utf-8"):
    if line.strip() and not line.startswith("#"):
        have.add(line.split("\t")[0].strip().lower())
new = [w.strip().lower() for w in open(EX, encoding="utf-8") if w.strip() and not w.startswith("#")]
new = [w for w in new if w not in have]
if not new:
    print("Khong co tu moi (tat ca da co)."); sys.exit(0)
with open(EN, "a", encoding="utf-8") as f:
    f.write("# Bo sung tay: tu cong nghe va tu hien dai (diem 10)\n")
    for w in new: f.write("%s\t10\n" % w)
print("Da them %d tu: %s" % (len(new), ", ".join(new[:15]) + (" ..." if len(new) > 15 else "")))
