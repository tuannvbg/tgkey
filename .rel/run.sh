#!/usr/bin/env bash
set -euo pipefail
cd "${REPO:-$HOME/tgkey}"

VER=$(grep -oE 'versionName = "[0-9.]+"' app/build.gradle.kts | grep -oE '[0-9.]+')
TAG="v$VER"
echo "=== TGKey $VER ($TAG) ==="

echo "[1/9] Kiem tra bat buoc"
python3 tools/check_strings.py
python3 tools/check_scripts.py
git diff --check
echo "    ca ba deu sach"

echo "[2/9] Commit tren dev neu con thay doi"
git checkout dev
git add -A
if git diff --cached --quiet; then
  echo "    khong co thay doi moi"
else
  git commit -m "Release $VER: space bar label, Dola caps, CleverType menu and text editing actions"
fi

echo "[3/9] Push dev"
git push origin dev

echo "[4/9] Doi CI xanh"
sleep 5
RID=$(gh run list --branch dev --limit 1 --json databaseId -q '.[0].databaseId')
[ -n "$RID" ] || { echo "Khong thay lan chay CI nao"; exit 1; }
gh run watch "$RID" >/dev/null || true
CON=$(gh run view "$RID" --json conclusion -q .conclusion)
[ "$CON" = "success" ] || { echo "CI ket thuc: $CON - dung lai"; exit 1; }
echo "    CI xanh (run $RID)"

echo "[5/9] Tai artifact APK"
rm -rf .art && mkdir -p .art
gh run download "$RID" -D .art
APK=$(find .art -name '*.apk' | head -1)
if [ -z "${APK:-}" ]; then
  APK=$(ls ~/storage/downloads/TGKey-v$VER.apk 2>/dev/null | head -1 || true)
fi
[ -n "${APK:-}" ] || { echo "Khong tim thay APK trong artifact"; exit 1; }
cp "$APK" "TGKey-v$VER.apk"
echo "    APK: $(ls -l TGKey-v$VER.apk | awk '{print $5}') byte"

echo "[6/9] Hop dev vao main"
git checkout main
git pull origin main
git merge --no-ff dev -m "Merge dev into main for $VER" || { echo "Xung dot khi merge - dung lai"; exit 1; }
git push origin main

echo "[7/9] Tag $TAG"
if git rev-parse "$TAG" >/dev/null 2>&1; then echo "    tag da co"; else git tag -a "$TAG" -m "TGKey $VER"; fi
git push origin "$TAG"

echo "[8/9] Dung ghi chu tu changelog"
TPL=$(gh release list --limit 30 --json tagName -q '.[].tagName' | grep -vx "$TAG" | head -1)
[ -n "$TPL" ] || { echo "Khong co release mau"; exit 1; }
gh release view "$TPL" --json body -q .body > .rel-template.md
VER="$VER" python3 - <<'PY'
import os, re
from pathlib import Path
VER = os.environ["VER"]
ORDER = ["vi","en","zh","zh-TW","ru","fr","de","uk","cs","ja","ko","km","lo","hi","ta","be","es","id","pt","pl","ms","th"]
def fname(k): return "README.md" if k=="en" else "README."+k+".md"
new={}
for k in ORDER:
    L=Path(fname(k)).read_text(encoding="utf-8").split("\n")
    idx=[i for i,l in enumerate(L) if l.startswith("## 🆕 ") and VER in l]
    if len(idx)!=1: raise SystemExit("Muc %s thieu trong %s" % (VER, fname(k)))
    b=[]
    for l in L[idx[0]+1:]:
        if l.startswith("## "): break
        if l.startswith("- "): b.append(l[2:].strip())
    if not b: raise SystemExit("Khong co gach o %s" % fname(k))
    new[k]=b
tpl=Path(".rel-template.md").read_text(encoding="utf-8")
m=re.search(r"##\s*TGKey\s+([0-9]+\.[0-9]+\.[0-9]+)", tpl)
OLD=m.group(1) if m else None
if not OLD or OLD==VER: raise SystemExit("Khong doc duoc phien ban cu tu mau")
def bump(s): return s.replace("TGKey "+OLD,"TGKey "+VER).replace(OLD,VER)
def is_label(l):
    t=l.rstrip()
    return t.startswith("### ") or (t.startswith("**") and t.endswith("**") and len(t)>4)
lines=tpl.split("\n"); out=[]; i=0; n=0
while i<len(lines):
    l=lines[i]
    if is_label(l):
        if n>=len(ORDER): raise SystemExit("Nhieu khoi hon ORDER")
        out.append(bump(l)); i+=1
        while i<len(lines) and not lines[i].startswith("- "):
            out.append(bump(lines[i])); i+=1
        while i<len(lines) and lines[i].startswith("- "): i+=1
        for x in new[ORDER[n]]: out.append("- "+x)
        n+=1
    else:
        out.append(bump(l)); i+=1
if n!=len(ORDER): raise SystemExit("Chi thay %d khoi, can %d" % (n,len(ORDER)))
Path(".rel-notes.md").write_text("\n".join(out), encoding="utf-8")
print("    ghi chu: %d ngon ngu, moi muc %s gach" % (n, sorted({len(new[k]) for k in ORDER})))
PY

echo "[9/9] Tao/cap nhat release"
if gh release view "$TAG" >/dev/null 2>&1; then
  gh release edit "$TAG" --title "TGKey $VER" --notes-file .rel-notes.md
  gh release upload "$TAG" "TGKey-v$VER.apk" --clobber
else
  gh release create "$TAG" --title "TGKey $VER" --notes-file .rel-notes.md "TGKey-v$VER.apk"
fi

echo "=== KIEM TRA ==="
gh release view "$TAG" --json tagName,name,assets -q '.tagName + " | " + .name + " | " + ([.assets[].name] | join(", "))'
printf "tai APK: "
curl -sI -L -o /dev/null -w "%{http_code}\n" "https://github.com/tuannvbg/tgkey/releases/download/$TAG/TGKey-v$VER.apk"
rm -rf .art .rel-template.md .rel-notes.md
echo "=== XONG: $TAG da phat hanh ==="
