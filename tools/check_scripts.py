#!/usr/bin/env python3
"""Flags odd characters in res/values*/strings_tr.xml: U+FFFD, mojibake, letters of the wrong script.
Usage: python3 tools/check_scripts.py [res_dir] [--all]   (--all also checks every strings*.xml)"""
import glob, os, re, sys, unicodedata
import xml.etree.ElementTree as ET

args = [a for a in sys.argv[1:] if not a.startswith("--")]
res = args[0] if args else "app/src/main/res"
pattern = "strings*.xml" if "--all" in sys.argv else "strings_tr.xml"
if not os.path.isdir(res):
    sys.exit("FAIL: res dir not found: " + res)

LAT = {"LATIN"}
ALLOW = {
    "values-be": {"CYRILLIC"}, "values-ru": {"CYRILLIC"}, "values-uk": {"CYRILLIC"},
    "values-ja": {"CJK", "HIRAGANA", "KATAKANA"}, "values-ko": {"HANGUL", "CJK"},
    "values-zh": {"CJK"}, "values-zh-rTW": {"CJK"},
    "values-hi": {"DEVANAGARI"}, "values-ta": {"TAMIL"}, "values-th": {"THAI"},
    "values-lo": {"LAO"}, "values-km": {"KHMER"},
}
MOJI = re.compile("\u00c3[\u00a0-\u00bf]|\u00e2[\u0080\u20ac]|\u00c2[\u00a0-\u00bf]|\ufffd")

def script(ch):
    w = unicodedata.name(ch, "").split()
    if not w:
        return "UNKNOWN"
    s = w[0].split("-")[0]
    if s in ("FULLWIDTH", "HALFWIDTH") and len(w) > 1:
        s = w[1]
    return {"IDEOGRAPHIC": "CJK"}.get(s, s)

problems = []
files = sorted(glob.glob(os.path.join(res, "values*", pattern)))
for f in files:
    folder = os.path.basename(os.path.dirname(f))
    allowed = ALLOW.get(folder, set()) | LAT
    try:
        root = ET.parse(f).getroot()
    except ET.ParseError as e:
        problems.append("%s: not valid XML (%s)" % (folder, e))
        continue
    for el in root.iter("string"):
        text = "".join(el.itertext())
        name = el.get("name")
        if MOJI.search(text):
            problems.append('%s "%s": replacement or mojibake characters: %r' % (folder, name, text[:60]))
        bad = sorted({(c, script(c)) for c in text if unicodedata.category(c).startswith("L") and script(c) not in allowed})
        if bad:
            problems.append('%s "%s": letters of another script %s in %r' % (folder, name, bad[:6], text[:50]))

if problems:
    print("\n".join("FAIL: " + p for p in problems[:60]))
    print("%d problem(s) in %d files" % (len(problems), len(files)))
    sys.exit(1)
print("scripts OK (%d files)" % len(files))
