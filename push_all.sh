#!/data/data/com.termux/files/usr/bin/bash
set -e
cd ~/tgkey
echo "== Apply =="
python apply_free_d_fix.py .
echo "== Verify =="
grep -q 'bases.getOrNull(1)' app/src/main/java/vn/tkey/engine/VietnameseEngine.kt
echo "OK"
echo "== Commit + push =="
git add -A
if git diff --cached --quiet; then
  echo "No new changes to commit."
else
  git commit -m "Fix free d turning dropdown into dropddown: require a vowel after the first d"
fi
git push origin dev
echo "== Done. Open the Actions tab on GitHub. =="
