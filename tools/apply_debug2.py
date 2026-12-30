#!/usr/bin/env python3
# Chan doan tam thoi (dong nhan 3 dong). Go bang: git revert --no-edit HEAD
import re, sys, os, shutil
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
SVC = os.path.join(ROOT, "app/src/main/java/vn/tkey/ime/VietnameseImeService.kt")
AS = os.path.join(ROOT, "app/src/main/java/vn/tkey/engine/AutoSwitch.kt")
BK = os.path.expanduser("~/tgkey-debug-backup2")
def die(m):
    print("DUNG, khong sua gi:", m); sys.exit(1)
svc = open(SVC, encoding="utf-8").read()
asw = open(AS, encoding="utf-8").read()
if "DEBUG-AS" in svc: die("da ap chan doan roi")
if asw.count("private fun active(now: Long): Boolean") != 1: die("khong thay active() trong AutoSwitch.kt")
pat = re.compile(r"^(\s*)private fun autoSwitchViWordEnd\(\) \{\s*\n", re.M)
m = list(pat.finditer(svc))
if len(m) != 1: die("neo autoSwitchViWordEnd khop %d cho (can 1)" % len(m))
ind = m[0].group(1) + "    "
msg = ('"raw=$dbgRaw shown=${engine.text}\\n'
       'held=${engine.englishHeld} undo=${engine.undoUsed} dict=${vn.tkey.engine.EnglishWords.contains(dbgRaw)} pz=${autoSwitch.active(dbgNow)}\\n'
       'v1=${vn.tkey.engine.SyllableValidator.isValid(dbgRaw)} v2=${vn.tkey.engine.SyllableValidator.isValid(engine.text)} '
       't1=${autoSwitch.toEnglish(dbgNow, engine.englishHeld, engine.undoUsed, dbgRaw)} t2=${autoSwitch.toEnglishWord(dbgNow, dbgRaw, engine.text, engine.undoUsed)}"')
code = (ind + "val dbgRaw = engine.rawText // DEBUG-AS\n" +
        ind + "if (dbgRaw.length >= 4) { // DEBUG-AS\n" +
        ind + "    val dbgNow = SystemClock.uptimeMillis() // DEBUG-AS\n" +
        ind + "    android.widget.Toast.makeText(this, " + msg + ", android.widget.Toast.LENGTH_LONG).show() // DEBUG-AS\n" +
        ind + "} // DEBUG-AS\n")
os.makedirs(BK, exist_ok=True)
shutil.copy2(SVC, os.path.join(BK, "VietnameseImeService.kt"))
shutil.copy2(AS, os.path.join(BK, "AutoSwitch.kt"))
open(SVC, "w", encoding="utf-8").write(svc[:m[0].end()] + code + svc[m[0].end():])
open(AS, "w", encoding="utf-8").write(asw.replace("private fun active(now: Long): Boolean", "fun active(now: Long): Boolean"))
print("Da ap chan doan (3 dong). Ban goc o", BK)
