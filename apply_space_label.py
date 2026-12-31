#!/usr/bin/env python3
# Ap dung: nhan phim cach TGKey / theo ngon ngu
import sys, pathlib

ROOT = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
PKG = ROOT / "app/src/main/java/vn/tkey/ime"

def read(p):
    return p.read_text(encoding="utf-8")

def write(p, s):
    p.write_text(s, encoding="utf-8")

changed = []

# 1) KeyboardSettings.kt
ks = PKG / "KeyboardSettings.kt"
s = read(ks)
if "var spaceLabel: Int" in s:
    print("KeyboardSettings: da co spaceLabel, bo qua")
else:
    anchor = "    companion object {"
    if anchor not in s:
        sys.exit("LOI: khong tim thay 'companion object {' trong KeyboardSettings.kt")
    block = (
        "    /** Nhan phim cach: 0 TGKey (mac dinh), 1 TGKey va English theo ngon ngu. */\n"
        "    var spaceLabel: Int\n"
        "        get() = prefs.getInt(\"space_label\", 0).coerceIn(0, 1)\n"
        "        set(value) = prefs.edit().putInt(\"space_label\", value.coerceIn(0, 1)).apply()\n\n"
    )
    s = s.replace(anchor, block + anchor, 1)
    write(ks, s)
    changed.append("KeyboardSettings.kt")

# 2) SettingsActivity.kt
sa = PKG / "SettingsActivity.kt"
s = read(sa)
if 'tr("Nh\u00e3n ph\u00edm c\u00e1ch")' in s:
    print("SettingsActivity: da co hang chon, bo qua")
else:
    anchor = '            row(\n                tr("Giao di\u1ec7n thanh g\u1ee3i \u00fd"),'
    if anchor not in s:
        sys.exit("LOI: khong tim thay hang 'Giao dien thanh goi y' trong SettingsActivity.kt")
    block = (
        '            row(\n'
        '                tr("Nh\u00e3n ph\u00edm c\u00e1ch"),\n'
        '                tr("TGKey: ph\u00edm c\u00e1ch lu\u00f4n ghi TGKey. Theo ng\u00f4n ng\u1eef: ghi TGKey khi g\u00f5 ti\u1ebfng Vi\u1ec7t v\u00e0 English khi g\u00f5 ti\u1ebfng Anh."),\n'
        '                linkText(if (settings.spaceLabel == 1) tr("Theo ng\u00f4n ng\u1eef") else "TGKey")\n'
        '            ) {\n'
        '                AlertDialog.Builder(this)\n'
        '                    .setTitle(tr("Nh\u00e3n ph\u00edm c\u00e1ch"))\n'
        '                    .setSingleChoiceItems(arrayOf(tr("TGKey (m\u1eb7c \u0111\u1ecbnh)"), tr("Theo ng\u00f4n ng\u1eef: TGKey v\u00e0 English")), settings.spaceLabel) { d, which ->\n'
        '                        settings.spaceLabel = which\n'
        '                        d.dismiss()\n'
        '                        render()\n'
        '                    }\n'
        '                    .show()\n'
        '            },\n'
    )
    s = s.replace(anchor, block + anchor, 1)
    write(sa, s)
    changed.append("SettingsActivity.kt")

# 3) VietnameseImeService.kt
vs = PKG / "VietnameseImeService.kt"
s = read(vs)
if "private fun spaceKeyLabel()" in s:
    print("VietnameseImeService: da co spaceKeyLabel, bo qua")
else:
    anchor = "    private fun openSettingsScreen() {"
    if anchor not in s:
        sys.exit("LOI: khong tim thay 'openSettingsScreen' trong VietnameseImeService.kt")
    fn = (
        "    /** Nhan phim cach: luon TGKey, hoac doi TGKey/English theo ngon ngu dang go. */\n"
        "    private fun spaceKeyLabel(): String =\n"
        "        if (settings.spaceLabel == 0) \"TGKey\"\n"
        "        else if (effectiveEnglish) \"English\" else \"TGKey\"\n\n"
    )
    s = s.replace(anchor, fn + anchor, 1)
    old = 'addKey(bottom, makeKey(localized(R.string.key_space), size = 15f) { put(\' \') }, if (settings.bottomEmoji) 3.2f else 4.2f)'
    new = 'addKey(bottom, makeKey(spaceKeyLabel(), size = 15f) { put(\' \') }, if (settings.bottomEmoji) 3.2f else 4.2f)'
    if old not in s:
        sys.exit("LOI: khong tim thay dong phim cach cu trong VietnameseImeService.kt")
    s = s.replace(old, new, 1)
    write(vs, s)
    changed.append("VietnameseImeService.kt")

print("Da sua:", ", ".join(changed) if changed else "khong co gi")
