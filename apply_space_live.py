#!/usr/bin/env python3
# Vá: đổi nhãn phím cách cập nhật ngay, không cần mở lại bàn phím
import sys, pathlib
ROOT = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
PKG = ROOT / "app/src/main/java/vn/tkey/ime"
vs = PKG / "VietnameseImeService.kt"
s = vs.read_text(encoding="utf-8")

if "spaceLabelWatcher" in s:
    print("Da co watcher, bo qua")
    sys.exit(0)

field_anchor = "    private val settings by lazy { KeyboardSettings(this) }"
if field_anchor not in s:
    sys.exit("LOI: khong thay dong 'settings by lazy' trong VietnameseImeService.kt")
field = field_anchor + (
    "\n\n"
    "    private var spaceLabelWatched = false\n"
    "    private val spaceLabelWatcher =\n"
    "        android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->\n"
    "            if (key == \"space_label\") setInputView(onCreateInputView())\n"
    "        }\n"
)
s = s.replace(field_anchor, field, 1)

view_anchor = "    override fun onCreateInputView(): View {"
if view_anchor not in s:
    sys.exit("LOI: khong thay 'override fun onCreateInputView(): View {' trong VietnameseImeService.kt")
reg = view_anchor + (
    "\n"
    "        if (!spaceLabelWatched) {\n"
    "            getSharedPreferences(KeyboardSettings.FILE, MODE_PRIVATE)\n"
    "                .registerOnSharedPreferenceChangeListener(spaceLabelWatcher)\n"
    "            spaceLabelWatched = true\n"
    "        }\n"
)
s = s.replace(view_anchor, reg, 1)
vs.write_text(s, encoding="utf-8")
print("Da va: nhan phim cach cap nhat ngay")
