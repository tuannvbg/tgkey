#!/data/data/com.termux/files/usr/bin/bash
set -e
cd ~/tgkey
echo "== Ap dung =="
python apply_space_label.py .
echo "== Kiem tra =="
grep -q "coerceIn(0, 2)" app/src/main/java/vn/tkey/ime/KeyboardSettings.kt
grep -q "spaceLabelSize" app/src/main/java/vn/tkey/ime/VietnameseImeService.kt
grep -q "Vietnamese\", \"Dấu cách\"" app/src/main/java/vn/tkey/ime/SettingsActivity.kt
echo "OK ca 3 file (3 kieu)"
echo "== Commit + push =="
git add -A
if git diff --cached --quiet; then
  echo "Khong co thay doi moi."
else
  git commit -m "Nhan phim cach 3 kieu: TGKey/Vietnamese/Dau cach + tu thu nho chu"
fi
git push origin dev
echo "== Xong. Mo tab Actions tren GitHub. =="
