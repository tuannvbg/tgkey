#!/usr/bin/env python3
# Nang cap nhan phim cach len 3 kieu: TGKey/English, Vietnamese/English, dau cach/English
import sys, pathlib

ROOT = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
PKG = ROOT / "app/src/main/java/vn/tkey/ime"

def read(p): return p.read_text(encoding="utf-8")
def write(p, s): p.write_text(s, encoding="utf-8")
changed = []

# ---------- 1) KeyboardSettings.kt ----------
ks = PKG / "KeyboardSettings.kt"
s = read(ks)

old_ks = (
    "    /** Nhan phim cach: 0 TGKey (mac dinh), 1 TGKey va English theo ngon ngu. */\n"
    "    var spaceLabel: Int\n"
    "        get() = prefs.getInt(\"space_label\", 0).coerceIn(0, 1)\n"
    "        set(value) = prefs.edit().putInt(\"space_label\", value.coerceIn(0, 1)).apply()\n"
)
new_ks = (
    "    /** Nhan phim cach: 0 TGKey/English (mac dinh), 1 Vietnamese/English, 2 dau cach/English. */\n"
    "    var spaceLabel: Int\n"
    "        get() = prefs.getInt(\"space_label\", 0).coerceIn(0, 2)\n"
    "        set(value) = prefs.edit().putInt(\"space_label\", value.coerceIn(0, 2)).apply()\n"
)
if "coerceIn(0, 2)\n" in s and "Vietnamese/English" in s:
    print("KeyboardSettings: da la 3 kieu, bo qua")
elif old_ks in s:
    s = s.replace(old_ks, new_ks, 1); write(ks, s); changed.append("KeyboardSettings.kt (nang cap)")
elif "var spaceLabel: Int" in s:
    # co nhung khac dang: thay khoi tu dong comment den het setter
    import re
    s = re.sub(r"    /\*\* Nhan phim cach.*?set\(value\) = prefs\.edit\(\)\.putInt\(\"space_label\"[^\n]*\n",
               new_ks, s, count=1, flags=re.S)
    write(ks, s); changed.append("KeyboardSettings.kt (viet lai)")
else:
    anchor = "    companion object {"
    if anchor not in s: sys.exit("LOI: khong thay 'companion object {' trong KeyboardSettings.kt")
    s = s.replace(anchor, new_ks + "\n" + anchor, 1); write(ks, s); changed.append("KeyboardSettings.kt")

# ---------- 2) SettingsActivity.kt ----------
sa = PKG / "SettingsActivity.kt"
s = read(sa)

new_row = (
    '            row(\n'
    '                tr("Nh\u00e3n ph\u00edm c\u00e1ch"),\n'
    '                tr("TGKey: ph\u00edm c\u00e1ch ghi TGKey khi g\u00f5 ti\u1ebfng Vi\u1ec7t, English khi g\u00f5 ti\u1ebfng Anh. Vietnamese: ghi Vietnamese/English. D\u1ea5u c\u00e1ch: ghi ch\u1eef d\u1ea5u c\u00e1ch theo ng\u00f4n ng\u1eef giao di\u1ec7n."),\n'
    '                linkText(arrayOf("TGKey", "Vietnamese", "D\u1ea5u c\u00e1ch")[settings.spaceLabel])\n'
    '            ) {\n'
    '                AlertDialog.Builder(this)\n'
    '                    .setTitle(tr("Nh\u00e3n ph\u00edm c\u00e1ch"))\n'
    '                    .setSingleChoiceItems(arrayOf(tr("TGKey v\u00e0 English (m\u1eb7c \u0111\u1ecbnh)"), tr("Vietnamese v\u00e0 English"), tr("D\u1ea5u c\u00e1ch v\u00e0 English")), settings.spaceLabel) { d, which ->\n'
    '                        settings.spaceLabel = which\n'
    '                        d.dismiss()\n'
    '                        render()\n'
    '                    }\n'
    '                    .show()\n'
    '            },\n'
)
old_row = (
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
if "arrayOf(\"TGKey\", \"Vietnamese\", \"D\u1ea5u c\u00e1ch\")" in s:
    print("SettingsActivity: da la 3 kieu, bo qua")
elif old_row in s:
    s = s.replace(old_row, new_row, 1); write(sa, s); changed.append("SettingsActivity.kt (nang cap)")
elif 'tr("Nh\u00e3n ph\u00edm c\u00e1ch")' in s:
    import re
    s = re.sub(r"            row\(\n                tr\(\"Nh\u00e3n ph\u00edm c\u00e1ch\"\).*?\n            \},\n",
               new_row, s, count=1, flags=re.S)
    write(sa, s); changed.append("SettingsActivity.kt (viet lai)")
else:
    anchor = '            row(\n                tr("Giao di\u1ec7n thanh g\u1ee3i \u00fd"),'
    if anchor not in s: sys.exit("LOI: khong thay hang 'Giao dien thanh goi y' trong SettingsActivity.kt")
    s = s.replace(anchor, new_row + anchor, 1); write(sa, s); changed.append("SettingsActivity.kt")

# ---------- 3) VietnameseImeService.kt ----------
vs = PKG / "VietnameseImeService.kt"
s = read(vs)

new_fn = (
    "    /** Nhan phim cach theo 3 kieu: TGKey/English, Vietnamese/English, dau cach/English. */\n"
    "    private fun spaceKeyLabel(): String = when (settings.spaceLabel) {\n"
    "        1 -> if (effectiveEnglish) \"English\" else \"Vietnamese\"\n"
    "        2 -> if (effectiveEnglish) \"English\" else localized(R.string.key_space)\n"
    "        else -> if (effectiveEnglish) \"English\" else \"TGKey\"\n"
    "    }\n\n"
    "    /** Co chu tu thu nho khi nhan dai de khong bi cat. */\n"
    "    private fun spaceLabelSize(): Float {\n"
    "        val n = spaceKeyLabel().length\n"
    "        return when {\n"
    "            n > 10 -> 11f\n"
    "            n > 7 -> 12f\n"
    "            else -> 15f\n"
    "        }\n"
    "    }\n"
)
old_fn = (
    "    /** Nhan phim cach: luon TGKey, hoac doi TGKey/English theo ngon ngu dang go. */\n"
    "    private fun spaceKeyLabel(): String =\n"
    "        if (settings.spaceLabel == 0) \"TGKey\"\n"
    "        else if (effectiveEnglish) \"English\" else \"TGKey\"\n"
)

if "private fun spaceLabelSize()" in s:
    print("VietnameseImeService: da la 3 kieu, bo qua")
elif old_fn in s:
    s = s.replace(old_fn, new_fn, 1); changed.append("VietnameseImeService.kt (nang cap fn)")
elif "private fun spaceKeyLabel()" in s:
    import re
    s = re.sub(r"    /\*\* Nhan phim cach.*?private fun spaceKeyLabel\(\)[^\n]*\n(?:        [^\n]*\n)+",
               new_fn, s, count=1)
    changed.append("VietnameseImeService.kt (viet lai fn)")
else:
    anchor = "    private fun openSettingsScreen() {"
    if anchor not in s: sys.exit("LOI: khong thay 'openSettingsScreen' trong VietnameseImeService.kt")
    s = s.replace(anchor, new_fn + "\n" + anchor, 1); changed.append("VietnameseImeService.kt (chen fn)")

# thay co chu phim cach
s = s.replace("makeKey(spaceKeyLabel(), size = 15f)", "makeKey(spaceKeyLabel(), size = spaceLabelSize())", 1)
write(vs, s)

print("Da sua:", ", ".join(changed) if changed else "khong co gi (da 3 kieu)")
