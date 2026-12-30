#!/usr/bin/env python3
"""Ap goi Tu chuyen Anh/Viet vao TGKey. Chay trong ~/tgkey: python3 tools/apply_autoswitch.py
Moi cho sua phai khop dung mot lan; neu khong, khong ghi gi ca."""
import re, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
IME = ROOT / "app/src/main/java/vn/tkey/ime"
ENG = ROOT / "app/src/main/java/vn/tkey/engine"

SETTINGS_VARS = """    /** Tu chuyen Anh/Viet (theo TKey). Tat thi bo may khong bao gio tu doi ngon ngu. */
    var autoSwitch: Boolean
        get() = prefs.getBoolean("auto_switch", false)
        set(value) = prefs.edit().putBoolean("auto_switch", value).apply()

    /** Sau khi cham VI/EN, tam dung tu chuyen 5 giay. */
    var autoSwitchPause: Boolean
        get() = prefs.getBoolean("auto_switch_pause", true)
        set(value) = prefs.edit().putBoolean("auto_switch_pause", value).apply()

"""

ENGINE_ADD = """

    /** True khi tu dang go dang duoc giu nguyen vi nhan ra la tieng Anh. */
    val englishHeld: Boolean get() = rawKept"""

DETECTOR_ADD = """    /** True khi [word] la mot tu tieng Anh thong dung trong danh sach. */
    fun isCommonEnglish(word: String): Boolean = stripToneAndCase(word) in ENGLISH_ONLY

"""

SERVICE_FIELDS = """    private var lastWord = ""

    // Tu chuyen Anh/Viet (theo TKey): chi chay khi cong tac bat; tat thi khong dung toi ngon ngu.
    private val autoSwitch = vn.tkey.engine.AutoSwitch()
    private val autoEnglishWord = StringBuilder()
    private var autoUndoUntil = 0L
    private var autoPrevEnglish = false
"""

SERVICE_FUNS = """    // ---------------------------------------------------------------- tu chuyen Anh/Viet (theo TKey)

    private fun autoSwitchActive(): Boolean {
        autoSwitch.enabled = settings.autoSwitch
        autoSwitch.pauseAfterManual = settings.autoSwitchPause
        if (!autoSwitch.enabled || literal || webField || excludedNow) return false
        val pkg = lastPackage
        return pkg == null || appLanguages.get(pkg) == null
    }

    private fun autoSwitchTo(english: Boolean) {
        autoPrevEnglish = effectiveEnglish
        autoUndoUntil = SystemClock.uptimeMillis() + 3000L
        effectiveEnglish = english
        ui.post { setInputView(onCreateInputView()) }
    }

    /** Che do VI: mot tu vua xong va da bi giu nguyen vi la tieng Anh thi chuyen sang EN. */
    private fun autoSwitchViWordEnd() {
        if (effectiveEnglish || !autoSwitchActive()) return
        val now = SystemClock.uptimeMillis()
        if (autoSwitch.toEnglish(now, engine.englishHeld, engine.undoUsed, engine.rawText)) autoSwitchTo(true)
    }

    /** Che do EN: gom cac phim cua tu; het tu ma la tieng Viet hop le thi sua tu do va chuyen ve VI. */
    private fun autoSwitchEnKey(c: Char) {
        if (c.isLetterOrDigit()) autoUndoUntil = 0L
        if (!effectiveEnglish || !autoSwitchActive()) {
            autoEnglishWord.setLength(0)
            return
        }
        if (c.isLetterOrDigit() && c.code < 128) {
            autoEnglishWord.append(c)
            return
        }
        val raw = autoEnglishWord.toString()
        autoEnglishWord.setLength(0)
        if (raw.isEmpty()) return
        val vi = autoSwitch.vietnameseFor(SystemClock.uptimeMillis(), raw, method) ?: return
        val ic = currentInputConnection ?: return
        if (ic.getTextBeforeCursor(raw.length, 0)?.toString() != raw) return
        ic.deleteSurroundingText(raw.length, 0)
        ic.commitText(vi, 1)
        autoSwitchTo(false)
    }

    /** Bam xoa ngay sau mot lan tu chuyen: tra ve ngon ngu cu va tam dung tu chuyen. */
    private fun autoSwitchUndo() {
        if (effectiveEnglish && autoEnglishWord.isNotEmpty()) autoEnglishWord.setLength(autoEnglishWord.length - 1)
        if (autoUndoUntil == 0L) return
        val now = SystemClock.uptimeMillis()
        val fresh = now <= autoUndoUntil
        autoUndoUntil = 0L
        if (!fresh) return
        effectiveEnglish = autoPrevEnglish
        autoSwitch.manual(now)
        ui.post { setInputView(onCreateInputView()) }
    }

"""

SETTINGS_ROWS = """            toggleRow(tr("Tự chuyển Anh/Việt"), tr("Tự chuyển sang tiếng Anh khi gõ từ tiếng Anh, và về tiếng Việt khi gõ từ tiếng Việt. Tắt: bàn phím luôn ở yên ngôn ngữ đang chọn, chỉ đổi khi bạn chạm VI/EN."), settings.autoSwitch) {
                settings.autoSwitch = it
                render()
            },
            *(if (settings.autoSwitch) arrayOf<View>(
                toggleRow(tr("Tạm dừng 5 giây"), tr("Sau khi bạn chạm VI/EN, không tự chuyển trong 5 giây."), settings.autoSwitchPause) {
                    settings.autoSwitchPause = it
                }
            ) else emptyArray<View>()),
"""


def need_one(text, needle, name):
    n = text.count(needle)
    if n != 1:
        sys.exit("DUNG: '%s' khop %d lan (can dung 1). Khong ghi gi." % (name, n))


def main():
    files = {
        "settings": IME / "KeyboardSettings.kt",
        "service": IME / "VietnameseImeService.kt",
        "activity": IME / "SettingsActivity.kt",
        "engine": ENG / "VietnameseEngine.kt",
        "detector": ENG / "EnglishDetector.kt",
    }
    text = {k: p.read_text(encoding="utf-8") for k, p in files.items()}
    if "autoSwitch" in text["service"]:
        sys.exit("Goi nay da duoc ap roi (thay autoSwitch trong VietnameseImeService.kt).")

    a = "    /** Goi y emoji tren thanh goi y. */\n"
    need_one(text["settings"], a, "KeyboardSettings: Goi y emoji")
    text["settings"] = text["settings"].replace(a, SETTINGS_VARS + a, 1)

    a = "val rawText: String get() = rawKeys.toString()"
    need_one(text["engine"], a, "VietnameseEngine: rawText")
    text["engine"] = text["engine"].replace(a, a + ENGINE_ADD, 1)

    a = "    private fun stripToneAndCase(word: String): String {"
    need_one(text["detector"], a, "EnglishDetector: stripToneAndCase")
    text["detector"] = text["detector"].replace(a, DETECTOR_ADD + a, 1)

    pat = re.compile(r"(settings\.englishDetection = it\s*\n\s*\},\s*\n)")
    if len(pat.findall(text["activity"])) != 1:
        sys.exit("DUNG: SettingsActivity: hang Nhan dien tieng Anh khong khop dung 1 lan. Khong ghi gi.")
    text["activity"] = pat.sub(lambda m: m.group(1) + SETTINGS_ROWS, text["activity"], count=1)

    s = text["service"]
    anchors = {
        "lastWord": '    private var lastWord = ""\n',
        "start": "        cursor = info?.initialSelEnd?.takeIf { it >= 0 }\n",
        "manual": "effectiveEnglish = !english",
        "resolved": "val resolved = engine.wordForCommit()",
        "enkey": "if (effectiveEnglish) {",
        "feed": "val next = engine.feed(c)",
        "back": "val oldLength = engine.text.length",
    }
    for name, a in anchors.items():
        need_one(s, a, "VietnameseImeService: " + name)
    rebuild = list(re.finditer(r"\n[ \t]*private fun rebuildEngine\(", s))
    if len(rebuild) != 1:
        sys.exit("DUNG: VietnameseImeService: rebuildEngine khop %d lan. Khong ghi gi." % len(rebuild))

    s = s.replace(anchors["lastWord"], SERVICE_FIELDS, 1)
    s = s.replace(anchors["start"], anchors["start"] + "        autoEnglishWord.setLength(0)\n        autoUndoUntil = 0L\n", 1)
    s = s.replace(anchors["manual"], anchors["manual"] + "\n            autoSwitch.manual(SystemClock.uptimeMillis())\n            autoUndoUntil = 0L", 1)
    s = s.replace(anchors["resolved"], "autoSwitchViWordEnd()\n            " + anchors["resolved"], 1)
    s = s.replace(anchors["enkey"], "autoSwitchEnKey(c)\n        " + anchors["enkey"], 1)
    s = s.replace(anchors["feed"], "autoUndoUntil = 0L\n        " + anchors["feed"], 1)
    s = s.replace(anchors["back"], "autoSwitchUndo()\n        " + anchors["back"], 1)
    m = re.search(r"\n[ \t]*private fun rebuildEngine\(", s)
    s = s[:m.start() + 1] + SERVICE_FUNS + s[m.start() + 1:]
    text["service"] = s

    backup = ROOT.parent / "tgkey-autoswitch-backup"
    backup.mkdir(exist_ok=True)
    for k, p in files.items():
        (backup / p.name).write_text(p.read_text(encoding="utf-8"), encoding="utf-8")
        p.write_text(text[k], encoding="utf-8")
    print("Da ap goi Tu chuyen Anh/Viet. Ban goc luu o " + str(backup))


if __name__ == "__main__":
    main()
