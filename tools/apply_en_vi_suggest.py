#!/usr/bin/env python3
# Goi y tieng Viet khi dang o EN (theo TKey: goi y luon hien, chi doi ngon ngu khi Tu chuyen bat).
import re, shutil, sys, os
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
SVC = os.path.join(ROOT, "app/src/main/java/vn/tkey/ime/VietnameseImeService.kt")
AS = os.path.join(ROOT, "app/src/main/java/vn/tkey/engine/AutoSwitch.kt")
BK = os.path.expanduser("~/tgkey-envi-backup")

def die(m):
    print("DUNG, khong sua gi:", m); sys.exit(1)

svc = open(SVC, encoding="utf-8").read()
asw = open(AS, encoding="utf-8").read()
if "enViCells" in svc or "suggestionFor" in asw:
    die("da ap goi nay roi")

def one(pattern, text, name):
    m = list(re.finditer(pattern, text, re.M))
    if len(m) != 1: die("neo '%s' khop %d cho (can 1)" % (name, len(m)))
    return m[0]

m1 = one(r"^(\s*)const val MIN_VIETNAMESE_KEYS = 4\s*$", asw, "MIN_VIETNAMESE_KEYS")
m2 = one(r"^(\s*)companion object", asw, "companion object")
sugg = '''    /**
     * Goi y tren thanh goi y khi dang o EN (theo TKey: goi y luon hien, khong xet thoi gian tam dung).
     * Chi tra ve khi cong tac Tu chuyen dang bat; tat thi luon null.
     */
    fun suggestionFor(raw: String, method: Method): String? {
        if (!enabled || raw.length < MIN_SUGGEST_KEYS) return null
        if (raw.any { it.code >= 128 || !it.isLetterOrDigit() }) return null
        if (EnglishDetector.isCommonEnglish(raw)) return null
        val engine = VietnameseEngine(method)
        for (c in raw) engine.feed(c)
        val text = engine.text
        if (engine.englishHeld || text.isEmpty() || text.equals(raw, ignoreCase = true)) return null
        if (!SyllableValidator.isValid(text)) return null
        return text
    }

'''
asw2 = asw[:m2.start()] + sugg + asw[m2.start():]
asw2 = asw2.replace(m1.group(0), m1.group(0) + "\n" + m1.group(1) + "const val MIN_SUGGEST_KEYS = 3", 1)

k = one(r"private const val KIND_PHRASE_MID\s*=\s*3", svc, "KIND_PHRASE_MID")
svc2 = svc[:k.end()] + "\nprivate const val KIND_VI = 4" + svc[k.end():]

a = one(r"^(\s*)val word = engine\.text\s*\n\s*if \(word\.isEmpty\(\)\) \{\s*\n\s*if \(!toolCells\(\) && !effectiveEnglish\) idleCells\(\)\s*\n\s*\} else \{", svc2, "updateSuggestionsCore")
ind = a.group(1)
new_head = (ind + "val word = engine.text\n" +
            ind + "if (effectiveEnglish && autoEnglishWord.isNotEmpty() && autoSwitchActive()) {\n" +
            ind + "    enViCells()\n" +
            ind + "} else if (word.isEmpty()) {\n" +
            ind + "    if (!toolCells() && !effectiveEnglish) idleCells()\n" +
            ind + "} else {")
svc2 = svc2[:a.start()] + new_head + svc2[a.end():]

p = one(r"^(\s*)val kind = pendingKind\.getOrNull\(index\) \?: KIND_WORD\s*$", svc2, "pickSuggestion kind")
pi = p.group(1)
hook = (p.group(0) + "\n" +
        pi + "if (effectiveEnglish && autoEnglishWord.isNotEmpty() && autoSwitchActive() && (kind == KIND_VI || kind == KIND_WORD)) {\n" +
        pi + "    pickEnglishCell(word, kind == KIND_VI)\n" +
        pi + "    return\n" +
        pi + "}")
svc2 = svc2[:p.start()] + hook + svc2[p.end():]

f = one(r"^(\s*)private fun autoSwitchActive\(\): Boolean \{", svc2, "autoSwitchActive")
helpers = '''    /** Che do EN, Tu chuyen bat: o dau la chu dang go, o ke la chu Viet neu cac phim go ra am tiet hop le (theo TKey). */
    private fun enViCells() {
        val raw = autoEnglishWord.toString()
        addPending(raw, KIND_WORD)
        val vi = autoSwitch.suggestionFor(raw, method) ?: return
        addPending(vi, KIND_VI)
    }

    /** Cham o goi y khi dang o EN: chu Viet thi thay chu tho va ve VI; chu goc thi giu nguyen, o lai EN. */
    private fun pickEnglishCell(word: String, vietnamese: Boolean) {
        val ic = currentInputConnection ?: return
        val raw = autoEnglishWord.toString()
        autoEnglishWord.setLength(0)
        if (ic.getTextBeforeCursor(raw.length, 0)?.toString() != raw) { updateSuggestions(); return }
        if (vietnamese) {
            ic.deleteSurroundingText(raw.length, 0)
            ic.commitText(word + " ", 1)
            lastWord = word
            resetWord()
            autoSwitchTo(false)
        } else {
            ic.commitText(" ", 1)
            lastWord = raw
            updateSuggestions()
        }
    }

'''
svc2 = svc2[:f.start()] + helpers + svc2[f.start():]

os.makedirs(BK, exist_ok=True)
shutil.copy2(SVC, os.path.join(BK, "VietnameseImeService.kt"))
shutil.copy2(AS, os.path.join(BK, "AutoSwitch.kt"))
open(SVC, "w", encoding="utf-8").write(svc2)
open(AS, "w", encoding="utf-8").write(asw2)
print("Da ap goi Goi y Viet o EN. Ban goc luu o", BK)
