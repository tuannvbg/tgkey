#!/usr/bin/env python3
# Tu dien tieng Anh cho Tu chuyen VI->EN: tu co trong tu dien va khong doc ra am tiet Viet thi chuyen sang EN.
import re, shutil, sys, os
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
SVC = os.path.join(ROOT, "app/src/main/java/vn/tkey/ime/VietnameseImeService.kt")
AS = os.path.join(ROOT, "app/src/main/java/vn/tkey/engine/AutoSwitch.kt")
EW = os.path.join(ROOT, "app/src/main/java/vn/tkey/engine/EnglishWords.kt")
ASSET = os.path.join(ROOT, "app/src/main/assets/words_en.txt")
BK = os.path.expanduser("~/tgkey-enwords-backup")

def die(m):
    print("DUNG, khong sua gi:", m); sys.exit(1)

if not os.path.exists(ASSET): die("thieu app/src/main/assets/words_en.txt (giai nen goi truoc)")
svc = open(SVC, encoding="utf-8").read()
asw = open(AS, encoding="utf-8").read()
if "toEnglishWord" in asw or os.path.exists(EW):
    die("da ap goi nay roi")

def one(pattern, text, name):
    m = list(re.finditer(pattern, text, re.M))
    if len(m) != 1: die("neo '%s' khop %d cho (can 1)" % (name, len(m)))
    return m[0]

cnt = asw.count("if (EnglishDetector.isCommonEnglish(raw)) return null")
if cnt != 2: die("isCommonEnglish khop %d cho (can 2)" % cnt)
asw2 = asw.replace("if (EnglishDetector.isCommonEnglish(raw)) return null",
                   "if (EnglishDetector.isCommonEnglish(raw) || EnglishWords.contains(raw)) return null")
new_fn = '''    /**
     * VI sang EN theo tu dien: tu vua go xong ([raw] la cac phim, [shown] la chu dang hien) co trong
     * tu dien tieng Anh ma khong doc ra am tiet tieng Viet hop le. Tieng Viet van duoc uu tien:
     * "tin", "ban" hay "how" (ra "ho") khong bi chuyen. Dung cho tu khong bi Telex doi chu nhu tablet.
     */
    fun toEnglishWord(now: Long, raw: String, shown: String, undoUsed: Boolean): Boolean {
        if (!active(now) || undoUsed) return false
        if (raw.length < MIN_ENGLISH_LETTERS || raw.any { it.code >= 128 || !it.isLetter() }) return false
        if (!EnglishWords.contains(raw)) return false
        if (SyllableValidator.isValid(raw) || SyllableValidator.isValid(shown)) return false
        return true
    }

'''
m_comp = one(r"^(\s*)companion object", asw2, "companion object")
asw2 = asw2[:m_comp.start()] + new_fn + asw2[m_comp.start():]

call_pat = r"if \(autoSwitch\.toEnglish\(now, engine\.englishHeld, engine\.undoUsed, engine\.rawText\)\) autoSwitchTo\(true\)"
c = one(call_pat, svc, "goi toEnglish")
svc2 = svc[:c.start()] + ("if (autoSwitch.toEnglish(now, engine.englishHeld, engine.undoUsed, engine.rawText) ||\n" +
        "            autoSwitch.toEnglishWord(now, engine.rawText, engine.text, engine.undoUsed)) autoSwitchTo(true)") + svc[c.end():]

o = one(r"override fun onCreate\(\) \{\s*\n(\s*)super\.onCreate\(\)", svc2, "onCreate")
ind = o.group(1)
load = ("\n" + ind + "Thread {\n" +
        ind + "    try { applicationContext.assets.open(\"words_en.txt\").bufferedReader().useLines { vn.tkey.engine.EnglishWords.load(it) } } catch (e: Throwable) { }\n" +
        ind + "}.start()")
svc2 = svc2[:o.end()] + load + svc2[o.end():]

ew = '''package vn.tkey.engine

/** Tu dien tieng Anh pho bien (assets/words_en.txt) lam bang chung cho Tu chuyen VI sang EN. Khong phu thuoc Android. */
object EnglishWords {
    @Volatile private var words: Set<String> = emptySet()

    val size: Int get() = words.size

    fun load(lines: Sequence<String>) {
        val next = HashSet<String>()
        for (line in lines) {
            val w = line.trim().lowercase()
            if (w.isNotEmpty() && !w.startsWith("#")) next.add(w)
        }
        words = next
    }

    fun contains(word: String): Boolean = words.contains(word.lowercase())
}
'''
os.makedirs(BK, exist_ok=True)
shutil.copy2(SVC, os.path.join(BK, "VietnameseImeService.kt"))
shutil.copy2(AS, os.path.join(BK, "AutoSwitch.kt"))
open(SVC, "w", encoding="utf-8").write(svc2)
open(AS, "w", encoding="utf-8").write(asw2)
open(EW, "w", encoding="utf-8").write(ew)
print("Da ap goi Tu dien tieng Anh cho Tu chuyen. Ban goc luu o", BK)
