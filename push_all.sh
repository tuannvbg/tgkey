#!/data/data/com.termux/files/usr/bin/bash
set -e
cd ~/tgkey
echo "== Apply =="
python apply_space_live.py .
echo "== Verify =="
grep -q "spaceLabelWatcher" app/src/main/java/vn/tkey/ime/VietnameseImeService.kt
echo "OK watcher"
echo "== Commit + push =="
git add -A
if git diff --cached --quiet; then
  echo "No new changes to commit."
else
  git commit -m "Live-update spacebar label when setting changes"
fi
git push origin dev
echo "== Done. Open the Actions tab on GitHub. =="
