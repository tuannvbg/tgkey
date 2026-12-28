#!/usr/bin/env python3
"""Sinh tu dien cho ban phim tu danh sach tu tieng Viet cong khai.

Nguon: duyet/vietnamese-wordlist (Viet22K.txt), giay phep GPL-2.0 (danh sach goc cua Ho Ngoc Duc).
Tai ve, loc lay am tiet don, kiem tra hop le, roi ghi ra assets/words_vi.txt.

Cach dung:
    python3 generate_dictionary.py
    python3 generate_dictionary.py --source Viet74K.txt   # dung file da tai
"""
import argparse
import sys
import unicodedata
import urllib.request
from pathlib import Path

URLS = [
    "https://vietnamese-wordlist.duyet.net/Viet22K.txt",
    "https://raw.githubusercontent.com/duyet/vietnamese-wordlist/master/Viet22K.txt",
]

TONE_MARKS = set("\u0300\u0301\u0309\u0303\u0323")
OUT = Path(__file__).parent / "app/src/main/assets/words_vi.txt"


def strip_tone(word: str) -> str:
    nfd = unicodedata.normalize("NFD", word)
    out = "".join(c for c in nfd if c not in TONE_MARKS)
    return unicodedata.normalize("NFC", out)


def load_lines(source: Path) -> list[str]:
    if source:
        return source.read_text(encoding="utf-8", errors="ignore").splitlines()
    last_error = None
    for url in URLS:
        try:
            with urllib.request.urlopen(url, timeout=30) as response:
                return response.read().decode("utf-8", errors="ignore").splitlines()
        except Exception as error:  # mang loi, thu URL tiep theo
            last_error = error
    raise SystemExit(f"Khong tai duoc danh sach tu: {last_error}")


def is_single_syllable(line: str) -> bool:
    word = line.strip()
    if not word or " " in word or "-" in word:
        return False
    if not all(c.isalpha() for c in word):
        return False
    return 1 < len(word) <= 7


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--source", type=Path, default=None)
    parser.add_argument("--out", type=Path, default=OUT)
    args = parser.parse_args()

    lines = load_lines(args.source)
    words = set()
    for line in lines:
        if not is_single_syllable(line):
            continue
        word = unicodedata.normalize("NFC", line.strip().lower())
        words.add(word)

    # Giu lai ca tu khong dau de goi y khi nguoi dung chua go dau.
    ordered = sorted(words, key=lambda w: (strip_tone(w), w))
    args.out.parent.mkdir(parents=True, exist_ok=True)
    args.out.write_text("\n".join(ordered) + "\n", encoding="utf-8")
    print(f"Da ghi {len(ordered)} tu vao {args.out}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
