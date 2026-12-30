#!/usr/bin/env python3
# Trich tu dien tu TKey (Engine/AutoSwitchData.h) ra tep van ban cho TGKey.
# Nguon du lieu: FrequencyWords (Hermit Dave), OpenSubtitles 2018, CC BY-SA 4.0, qua TKey (GPL-3.0).
import re, sys, os
HDR = os.path.expanduser(os.environ.get("TKEY_HDR", "~/Vikey/Engine/AutoSwitchData.h"))
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
OUT = os.path.join(ROOT, "app/src/main/assets")
if not os.path.exists(HDR):
    sys.exit("Khong thay " + HDR)
src = open(HDR, encoding="utf-8").read()

def block(name):
    m = re.search(r"static const char " + name + r"Words\[\]\s*=(.*?);", src, re.S)
    words = "".join(re.findall(r'"((?:[^"\\]|\\.)*)"', m.group(1))).split("\\0")
    if words and words[-1] == "": words.pop()
    s = re.search(r"static const signed char " + name + r"Scores\[\d+\]\s*=\s*\{([^}]*)\}", src, re.S)
    scores = [int(x) for x in s.group(1).replace("\n", " ").split(",") if x.strip()]
    c = int(re.search(name + r"Count\s*=\s*(\d+)", src).group(1))
    if not (len(words) == len(scores) == c):
        sys.exit("%s: %d tu, %d diem, count %d" % (name, len(words), len(scores), c))
    return list(zip(words, scores))

hdr = "# Nguon: FrequencyWords (Hermit Dave), OpenSubtitles 2018, CC BY-SA 4.0, qua TKey (GPL-3.0). Diem = 10*log10(so lan tren mot trieu tu).\n"
en = [(w, s) for w, s in block("kAutoSwitchEn") if re.fullmatch(r"[a-z]{3,20}", w)]
vn = [(w, s) for w, s in block("kAutoSwitchVn") if re.fullmatch(r"[a-z]{2,20}", w)]
os.makedirs(OUT, exist_ok=True)
open(os.path.join(OUT, "words_en.txt"), "w", encoding="utf-8").write(hdr + "".join("%s\t%d\n" % x for x in en))
open(os.path.join(OUT, "words_vn.txt"), "w", encoding="utf-8").write(hdr + "".join("%s\t%d\n" % x for x in vn))
print("words_en.txt: %d tu, words_vn.txt: %d khoa Telex" % (len(en), len(vn)))
