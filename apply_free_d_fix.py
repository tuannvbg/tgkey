#!/usr/bin/env python3
# Fix: free d must not turn "drop" into "đrop" (dropdown -> dropddown)
import sys, pathlib
ROOT = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
f = ROOT / "app/src/main/java/vn/tkey/engine/VietnameseEngine.kt"
s = f.read_text(encoding="utf-8")

old = "if (idx == 0) { forceAccept = true; return true }"
new = 'if (idx == 0 && bases.getOrNull(1)?.let { it in "aeiouy\\u01B0" } == true) { forceAccept = true; return true }'

if new in s:
    print("Da va roi, bo qua")
    sys.exit(0)
if s.count(old) != 1:
    sys.exit("LOI: khong tim thay dung 1 dong neo trong VietnameseEngine.kt (tim thay %d)" % s.count(old))
f.write_text(s.replace(old, new, 1), encoding="utf-8")
print("Da va applyFreeD: chi lay d dau tu khi chu thu hai la nguyen am")
