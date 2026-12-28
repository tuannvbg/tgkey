#!/usr/bin/env python3
"""Sinh assets/phrases_extra.txt: tu ghep 2-3 am tiet tu danh sach cong khai (GPL-2.0).

Nguon: duyet/vietnamese-wordlist. Cach dung:
    curl -fsSL -o Viet22K.txt https://vietnamese-wordlist.duyet.net/Viet22K.txt
    curl -fsSL -o Viet74K.txt https://vietnamese-wordlist.duyet.net/Viet74K.txt
    python3 generate_phrases.py
"""
import re
import sys
import unicodedata
from pathlib import Path

ROOT = Path(__file__).parent
OUT = ROOT / "app/src/main/assets/phrases_extra.txt"
SOURCES = ["Viet22K.txt", "Viet74K.txt"]
TONES = set("\u0300\u0301\u0303\u0309\u0323")
PAT = re.compile(
    r"^(?:ngh|ng|nh|ch|gh|gi|kh|ph|qu|th|tr|[bcdđghklmnpqrstvx])?"
    r"[aăâeêioôơuưy]{1,3}(?:ch|ng|nh|[cmnpt])?$"
)


def valid(token: str) -> bool:
    nfd = unicodedata.normalize("NFD", token)
    tones = [c for c in nfd if c in TONES]
    if len(tones) > 1:
        return False
    base = unicodedata.normalize("NFC", "".join(c for c in nfd if c not in TONES))
    if not PAT.match(base):
        return False
    coda = re.search(r"(ch|ng|nh|[cmnpt])$", base)
    if coda and coda.group(1) in ("c", "ch", "p", "t") and tones and tones[0] not in ("\u0301", "\u0323"):
        return False
    return True


def main() -> int:
    seen = set()
    out = []
    for name in SOURCES:
        path = ROOT / name
        if not path.exists():
            print("Bo qua (khong thay):", name)
            continue
        for line in path.read_text(encoding="utf-8", errors="ignore").splitlines():
            parts = [unicodedata.normalize("NFC", p.lower()) for p in line.split()]
            if not 2 <= len(parts) <= 3:
                continue
            if not all(p.isalpha() and valid(p) for p in parts):
                continue
            phrase = " ".join(parts)
            if phrase not in seen:
                seen.add(phrase)
                out.append(phrase)
    if not out:
        print("Khong co cum nao: hay tai Viet22K.txt / Viet74K.txt vao thu muc nay.")
        return 1
    OUT.write_text("# tu ghep pho bien, sinh boi generate_phrases.py\n" + "\n".join(out) + "\n", encoding="utf-8")
    print("Da ghi", len(out), "cum vao", OUT)
    return 0


if __name__ == "__main__":
    sys.exit(main())
