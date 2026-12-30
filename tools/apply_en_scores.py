#!/usr/bin/env python3
# Tu chuyen VI->EN: dung diem tan suat cua TKey (EnglishWords co diem) va uu tien tieng Viet.
import re, sys, os, shutil
ROOT = os.path.expanduser(os.environ.get("TGKEY", "~/tgkey"))
SVC = os.path.join(ROOT, "app/src/main/java/vn/tkey/ime/VietnameseImeService.kt")
EW = os.path.join(ROOT, "app/src/main/java/vn/tkey/engine/EnglishWords.kt")
BK = os.path.expanduser("~/tgkey-enscore-backup")
def die(m):
    print("DUNG, khong sua gi:", m); sys.exit(1)
if not os.path.exists(os.path.join(ROOT, "app/src/main/assets/words_vn.txt")):
    die("chua co words_vn.txt: chay python3 tools/make_words_from_tkey.py truoc")
svc = open(SVC, encoding="utf-8").read()
ew = open(EW, encoding="utf-8").read()
if "loadVn" in ew: die("da ap goi nay roi")
pat = re.compile(r'^(\s*)try \{ applicationContext\.assets\.open\("words_en\.txt"\)\.bufferedReader\(\)\.useLines \{ vn\.tkey\.engine\.EnglishWords\.load\(it\) \} \} catch \(e: Throwable\) \{ \}\s*$', re.M)
m = list(pat.finditer(svc))
if len(m) != 1: die("neo nap words_en khop %d cho (can 1)" % len(m))
ind = m[0].group(1)
line2 = ind + 'try { applicationContext.assets.open("words_vn.txt").bufferedReader().useLines { vn.tkey.engine.EnglishWords.loadVn(it) } } catch (e: Throwable) { }'
svc2 = svc[:m[0].end()] + "\n" + line2 + svc[m[0].end():]
new_ew = """package vn.tkey.engine

/**
 * Tu dien tieng Anh co diem tan suat (assets/words_en.txt) va cac khoa Telex tieng Viet co diem (words_vn.txt),
 * lay tu TKey. Dung lam bang chung cho Tu chuyen. Khong phu thuoc Android.
 * Du lieu: FrequencyWords (Hermit Dave), OpenSubtitles 2018, CC BY-SA 4.0.
 */
object EnglishWords {
    /** Tu tieng Anh hiem hon muc nay (khoang 0,4 lan tren mot trieu tu) khong tinh la bang chung. */
    const val MIN_EN_SCORE = -4

    /** Tieng Viet duoc uu tien: tu cung la khoa Telex tieng Viet thi phai hon han tieng Anh moi chuyen. */
    const val VI_BIAS = 5

    @Volatile private var en: Map<String, Int> = emptyMap()
    @Volatile private var vn: Map<String, Int> = emptyMap()

    val size: Int get() = en.size

    private fun parse(lines: Sequence<String>): Map<String, Int> {
        val out = HashMap<String, Int>()
        for (line in lines) {
            if (line.isBlank() || line.startsWith("#")) continue
            val tab = line.indexOf('\\t')
            val w = (if (tab < 0) line else line.substring(0, tab)).trim().lowercase()
            val s = if (tab < 0) 0 else line.substring(tab + 1).trim().toIntOrNull() ?: 0
            if (w.isNotEmpty()) out[w] = s
        }
        return out
    }

    fun load(lines: Sequence<String>) { en = parse(lines) }

    fun loadVn(lines: Sequence<String>) { vn = parse(lines) }

    fun contains(word: String): Boolean {
        val w = word.lowercase()
        val e = en[w] ?: return false
        if (e < MIN_EN_SCORE) return false
        val v = vn[w] ?: return true
        return v + VI_BIAS < e
    }
}
"""
os.makedirs(BK, exist_ok=True)
shutil.copy2(SVC, os.path.join(BK, "VietnameseImeService.kt"))
shutil.copy2(EW, os.path.join(BK, "EnglishWords.kt"))
open(SVC, "w", encoding="utf-8").write(svc2)
open(EW, "w", encoding="utf-8").write(new_ew)
print("Da ap goi diem tan suat. Ban goc luu o", BK)
