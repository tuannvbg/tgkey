#!/usr/bin/env python3
"""Sinh app/src/main/assets/emoji.tsv cho TGKey.

Nguon du lieu (mien phi, cua Unicode):
  - emoji-test.txt   : danh sach emoji, nhom, ten tieng Anh
  - CLDR annotations : ten va tu khoa tieng Anh (en) va tieng Viet (vi)

Cach chay (can mang):  python3 tools/gen_emoji.py
Moi dong ket qua:  emoji TAB nhom TAB phienban TAB ten_en TAB ten_vi TAB tukhoa_en TAB tukhoa_vi
Tu khoa cach nhau bang dau |
"""
import json
import re
import sys
import urllib.request
from pathlib import Path

GROUPS = [
    "Smileys & Emotion", "People & Body", "Animals & Nature", "Food & Drink",
    "Travel & Places", "Activities", "Objects", "Symbols", "Flags",
]
SKIN = {0x1F3FB, 0x1F3FC, 0x1F3FD, 0x1F3FE, 0x1F3FF}

EMOJI_TEST_URLS = [
    "https://www.unicode.org/Public/emoji/latest/emoji-test.txt",
    "https://unicode.org/Public/emoji/latest/emoji-test.txt",
]


def annotation_urls(lang):
    kinds = [
        ("cldr-annotations-full", "annotations"),
        ("cldr-annotations-derived-full", "annotationsDerived"),
    ]
    out = []
    for pkg, folder in kinds:
        out.append([
            f"https://raw.githubusercontent.com/unicode-org/cldr-json/main/cldr-json/{pkg}/{folder}/{lang}/annotations.json",
            f"https://cdn.jsdelivr.net/npm/{pkg}/{folder}/{lang}/annotations.json",
            f"https://unpkg.com/{pkg}/{folder}/{lang}/annotations.json",
        ])
    return out


def download(urls):
    last = None
    for url in urls:
        try:
            req = urllib.request.Request(url, headers={"User-Agent": "tgkey-gen"})
            with urllib.request.urlopen(req, timeout=60) as r:
                return r.read().decode("utf-8")
        except Exception as e:  # noqa: BLE001
            last = e
            print(f"  khong tai duoc {url}: {e}", file=sys.stderr)
    raise SystemExit(f"Loi: khong tai duoc tu bat ky dia chi nao ({last})")


LINE = re.compile(r"^([0-9A-Fa-f ]+?)\s*;\s*([\w-]+)\s*#\s*(\S+)\s+E([0-9.]+)\s+(.*)$")


def parse_emoji_test(text):
    """Tra ve danh sach (emoji, nhom, phienban, ten_en) theo thu tu trong tep."""
    items = []
    group = None
    for raw in text.splitlines():
        line = raw.strip()
        if line.startswith("# group:"):
            group = line.split(":", 1)[1].strip()
            continue
        if not line or line.startswith("#"):
            continue
        m = LINE.match(line)
        if not m or m.group(2) != "fully-qualified":
            continue
        if group not in GROUPS:
            continue
        cps = [int(x, 16) for x in m.group(1).split()]
        if any(cp in SKIN for cp in cps):
            continue
        char = "".join(chr(cp) for cp in cps)
        items.append((char, GROUPS.index(group), m.group(4), m.group(5).strip()))
    return items


def parse_annotations(text):
    """Tra ve {emoji: (ten, [tu khoa])} tu tep JSON cua CLDR."""
    data = json.loads(text)
    top = next(iter(data.values()))
    ann = top.get("annotations", {})
    out = {}
    for key, value in ann.items():
        tts = value.get("tts") or []
        default = value.get("default") or []
        out[key] = (tts[0] if tts else "", list(default))
    return out


def lookup(table, char):
    for key in (char, char.replace("\ufe0f", ""), char + "\ufe0f"):
        if key in table:
            return table[key]
    return ("", [])


def merge(*tables):
    out = {}
    for t in tables:
        out.update(t)
    return out


def clean(s):
    return s.replace("\t", " ").replace("\n", " ").strip()


def build(emoji_items, en_table, vi_table):
    lines = []
    vi_hit = 0
    for char, group, version, name in emoji_items:
        en_name, en_kw = lookup(en_table, char)
        vi_name, vi_kw = lookup(vi_table, char)
        en_name = en_name or name
        if vi_name or vi_kw:
            vi_hit += 1
        cells = [
            char, str(group), version, clean(en_name), clean(vi_name),
            "|".join(clean(k) for k in en_kw if k.strip()),
            "|".join(clean(k) for k in vi_kw if k.strip()),
        ]
        lines.append("\t".join(cells))
    return lines, vi_hit


def load_table(lang):
    parts = []
    for urls in annotation_urls(lang):
        print(f"Tai {lang} ...")
        parts.append(parse_annotations(download(urls)))
    return merge(parts[1], parts[0])  # ban chinh de len ban derived


def main():
    root = Path(__file__).resolve().parent.parent
    out = root / "app" / "src" / "main" / "assets" / "emoji.tsv"
    print("Tai emoji-test.txt ...")
    items = parse_emoji_test(download(EMOJI_TEST_URLS))
    en = load_table("en")
    vi = load_table("vi")
    lines, vi_hit = build(items, en, vi)
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"Xong: {len(lines)} emoji, {vi_hit} co ten tieng Viet -> {out}")
    if len(lines) < 1000 or vi_hit < 500:
        raise SystemExit("Canh bao: du lieu it bat thuong, kiem tra lai mang/nguon.")


if __name__ == "__main__":
    main()
