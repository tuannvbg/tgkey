package vn.tkey.engine

import java.text.Normalizer

/** Dau thanh, luu dang dau ket hop de ghep dung vi tri. */
enum class Tone(val mark: String) {
    SAC("\u0301"), HUYEN("\u0300"), HOI("\u0309"), NGA("\u0303"), NANG("\u0323")
}

/** Dau chu: mu, trang, moc. */
enum class Modifier(val mark: String) {
    CIRCUMFLEX("\u0302"), BREVE("\u0306"), HORN("\u031B")
}

enum class Method { TELEX, TELEX_SMART, VNI, MICROSOFT, HYBRID, TELEX_MS }

/**
 * Mot luat chu: bam [key] khi chu truoc co goc [onBase] thi gan [modifier].
 * onBase = null nghia la ap cho nhom nguyen am tuy y.
 */
data class LetterRule(
    val key: Char,
    val onBase: Char?,
    val modifier: Modifier
)

/** Phim go thang ra mot chu: [base] cong [modifier] (vd: 1 ra ă trong kieu Microsoft). */
data class DirectKey(val base: Char, val modifier: Modifier?)

data class MethodSpec(
    val method: Method,
    val displayName: String,
    val toneKeys: Map<Char, Tone>,
    val letterRules: List<LetterRule>,
    /** Telex: phim w dung mot minh ra u. */
    val standaloneW: Boolean = false,
    /** Telex Smart: cho phep dat dau thanh truoc phim dau chu (toisw -> tới). */
    val smart: Boolean = false,
    /** Kieu Microsoft: phim 1-4, [ va ] ra chu co dau ngay ca khi chua co chu goc. */
    val directKeys: Map<Char, DirectKey> = emptyMap()
)

object RuleTables {

    val TELEX = MethodSpec(
        method = Method.TELEX,
        displayName = "Telex",
        toneKeys = mapOf(
            's' to Tone.SAC, 'f' to Tone.HUYEN, 'r' to Tone.HOI,
            'x' to Tone.NGA, 'j' to Tone.NANG
        ),
        letterRules = listOf(
            LetterRule('a', 'a', Modifier.CIRCUMFLEX),
            LetterRule('e', 'e', Modifier.CIRCUMFLEX),
            LetterRule('o', 'o', Modifier.CIRCUMFLEX),
            LetterRule('w', 'a', Modifier.BREVE),
            LetterRule('w', 'o', Modifier.HORN),
            LetterRule('w', 'u', Modifier.HORN)
        ),
        standaloneW = true
    )

    val TELEX_SMART = TELEX.copy(
        method = Method.TELEX_SMART,
        displayName = "Telex Smart",
        smart = true
    )

    val VNI = MethodSpec(
        method = Method.VNI,
        displayName = "VNI",
        toneKeys = mapOf(
            '1' to Tone.SAC, '2' to Tone.HUYEN, '3' to Tone.HOI,
            '4' to Tone.NGA, '5' to Tone.NANG
        ),
        letterRules = listOf(
            LetterRule('6', 'a', Modifier.CIRCUMFLEX),
            LetterRule('6', 'e', Modifier.CIRCUMFLEX),
            LetterRule('6', 'o', Modifier.CIRCUMFLEX),
            LetterRule('7', 'o', Modifier.HORN),
            LetterRule('7', 'u', Modifier.HORN),
            LetterRule('8', 'a', Modifier.BREVE)
        )
    )

    /**
     * Bo cuc Vietnamese cua Windows: 1=ă 2=â 3=ê 4=ô, 5=huyền 6=hỏi 7=ngã 8=sắc 9=nặng, 0=đ, [=ư, ]=ơ.
     * Tren dien thoai: so dung dau tu van la so; a1 ra ă, d0 ra đ; phim 1-4 sau mot chu cai ra ă â ê ô.
     */
    val MICROSOFT = MethodSpec(
        method = Method.MICROSOFT,
        displayName = "Microsoft",
        toneKeys = mapOf(
            '5' to Tone.HUYEN, '6' to Tone.HOI, '7' to Tone.NGA,
            '8' to Tone.SAC, '9' to Tone.NANG
        ),
        letterRules = listOf(
            LetterRule('1', 'a', Modifier.BREVE),
            LetterRule('2', 'a', Modifier.CIRCUMFLEX),
            LetterRule('3', 'e', Modifier.CIRCUMFLEX),
            LetterRule('4', 'o', Modifier.CIRCUMFLEX)
        ),
        directKeys = mapOf(
            '1' to DirectKey('a', Modifier.BREVE),
            '2' to DirectKey('a', Modifier.CIRCUMFLEX),
            '3' to DirectKey('e', Modifier.CIRCUMFLEX),
            '4' to DirectKey('o', Modifier.CIRCUMFLEX),
            '[' to DirectKey('u', Modifier.HORN),
            ']' to DirectKey('o', Modifier.HORN)
        )
    )

    /** Lai Telex + VNI: hop ca hai bang phim, khong trung phim nao. */
    val HYBRID = MethodSpec(
        method = Method.HYBRID,
        displayName = "Telex + VNI",
        toneKeys = TELEX.toneKeys + VNI.toneKeys,
        letterRules = TELEX.letterRules + VNI.letterRules,
        standaloneW = true
    )

    /** Lai Telex + Microsoft: dau thanh bang chu nhu Telex hoac bang so 5-9 nhu Microsoft; 1-4, [ va ] cua Microsoft. */
    val TELEX_MS = MethodSpec(
        method = Method.TELEX_MS,
        displayName = "Telex + Microsoft",
        toneKeys = TELEX.toneKeys + MICROSOFT.toneKeys,
        letterRules = TELEX.letterRules + MICROSOFT.letterRules,
        standaloneW = true,
        directKeys = MICROSOFT.directKeys
    )

    val ALL = listOf(TELEX, TELEX_SMART, VNI, MICROSOFT, HYBRID, TELEX_MS)

    fun of(method: Method): MethodSpec = ALL.first { it.method == method }
}

/** Trang thai cua mot tu dang go. Bat bien: bases/mods/tone khong doi sau khi tao ban sao. */
private data class Snapshot(
    val bases: List<Char>,
    val upper: List<Boolean>,
    val mods: Map<Int, Modifier>,
    val tone: Tone?,
    val toneIndex: Int?,
    val raw: String = "",
    val kept: Boolean = false,
    val auto: Set<Int> = emptySet(),
    val pendingTone: Tone? = null,
    val pendingIndex: Int = -1
)

/**
 * Bo may go tieng Viet. Khong phu thuoc Android, kiem thu duoc bang JVM thuan.
 *
 * Cach dung:
 * ```
 * val engine = VietnameseEngine(Method.TELEX)
 * val hienThi = engine.feed('a')   // "a"
 * val sau = engine.feed('s')       // "á"
 * engine.undo()                    // "a"
 * ```
 */
class VietnameseEngine(
    method: Method,
    private val validate: Boolean = true,
    private val englishDetection: Boolean = true,
    /** Tu dong dong mu (thu nghiem): ie, ye thanh iê, yê va uou thanh ươu. */
    private val autoMarks: Boolean = false,
    /** New tone placement (as in Vikey/TKey): the mark goes on the second vowel of oa, oe, uy (hoa+f gives hoà, thuý). */
    private val modernTone: Boolean = false,
    /** Free marks: a tone key pressed too early is kept and applied once the word becomes valid. */
    private val freeMarks: Boolean = false,
    /** Doubled keys at the start of a word: cc gives ch, gg gi, kk kh, nn ng, pp ph, qq qu, tt th; uu gives uo with horns. */
    private val telexPlus: Boolean = false,
    /** Quick initials at the start of a word (Telex): f gives ph, j gives gi, w gives qu. */
    private val quickStart: Boolean = false,
    /** Quick finals after a vowel: h gives nh, k gives ch, g gives ng. */
    private val quickEnd: Boolean = false
) {

    private val spec: MethodSpec = RuleTables.of(method)

    private val bases = ArrayList<Char>()
    private val upper = ArrayList<Boolean>()
    private val mods = HashMap<Int, Modifier>()
    private var tone: Tone? = null
    private var toneIndex: Int? = null

    /** Bat khi phim vua bam la thao tac hoan tac (vd: w bam lan hai), bo qua kiem tra am tiet. */
    private var forceAccept = false

    private val history = ArrayDeque<Snapshot>()

    /** Chi so cac dau do chinh bo may tu dong dong; phim dau go sau do duoc coi la dau cua nguoi go. */
    private val auto = HashSet<Int>()

    /** Chuoi phim goc cua tu dang go, dung de nhan dien tieng Anh. */
    private val rawKeys = StringBuilder()

    /** Tu dang bi giu nguyen vi nhan ra la tieng Anh. */
    private var rawKept = false

    /** True once a quick key rewrote part of this word, so the raw keys are not English evidence. */
    private var quickUsed = false

    /** True once a double press (ss, rr, ww...) cancelled a mark in this word, so the raw keys are not the intended text. */
    var undoUsed = false
    private var freeMarkUndone = false
        private set

    /** Tone key kept because the word was not valid yet; applied once the word becomes valid. */
    private var pendingTone: Tone? = null
    private var pendingChar: Char = ' '
    private var pendingUpper = false
    private var pendingIndex = -1

    /** Set while one key press cancels a tone mark, so the extra key is dropped from [rawKeys]. */
    private var toneUndone = false

    val text: String get() = render()

    /** The keys pressed for the current word, exactly as typed. */
    val rawText: String get() = rawKeys.toString()

    /** True khi tu dang go dang duoc giu nguyen vi nhan ra la tieng Anh. */
    val englishHeld: Boolean get() = rawKept

    /** Vi tri dat dau thanh trong tu dang go, null neu khong co dau. */
    val tonePosition: Int? get() = toneIndex

    /**
     * Nap mot phim. Tra ve chuoi cua tu dang go sau khi xu ly.
     *
     * Neu [validate] bat va chu ket qua khong phai am tiet tieng Viet hop le,
     * bo may tra ve chuoi goc va chen dung phim vua bam, de khong ep ra chu sai.
     */
    fun feed(key: Char): String {
        if (!key.isLetterOrDigit() && key !in spec.directKeys) {
            val out = render() + key
            reset()
            return out
        }
        forceAccept = false
        val before = snapshot()
        history.addLast(before)
        val previousRaw = rawKeys.toString()
        rawKeys.append(key)

        if (englishDetection && rawKept && releaseEnglishHold(previousRaw, key)) {
            rawKept = false
            return render()
        }

        toneUndone = false
        // A tone key kept after a bare initial (thr) is applied only by the vowels a, e, i (thra, thre, thri); thro, thfo stay as typed.
        if (pendingTone != null && key.lowercaseChar() !in "aei" &&
            bases.take(pendingIndex.coerceAtLeast(0)).none { it in "aeiouy\u01B0" }
        ) {
            pendingTone = null
            pendingIndex = -1
        }
        val waiting = pendingTone
        if (waiting != null) removePendingLetter()
        val result = applyKey(key)
        if (waiting != null && (forceAccept || !validate || SyllableValidator.isAcceptable(result))) {
            // The mark pressed earlier now fits: put it on the finished word.
            val index = TonePlacer.place(bases, mods, modernTone)
            if (index != null) {
                tone = waiting
                toneIndex = index
                pendingTone = null
                pendingIndex = -1
                return render()
            }
            append(pendingChar, pendingUpper)
            pendingIndex = bases.lastIndex
        }
        // Double press (rr, ss...) cancels the mark: the cancelled key is not part of the intended word.
        if (toneUndone) rawKeys.setLength(rawKeys.length - 1)

        // A mark that was just accepted on purpose wins over English detection:
        // duocd must stay \u0111uoc, not fall back to the keys as typed.
        // A stroke of d (dd) was typed on purpose: dc, dk, dt stay Vietnamese even when the word is not a syllable.
        val keepRaw = englishDetection && !forceAccept && !quickUsed &&
            result.none { it == '\u0111' || it == '\u0110' } && EnglishDetector.shouldKeepRaw(
            raw = rawKeys.toString(),
            vietnamese = result,
            toneKeys = spec.toneKeys.keys,
            letterKeys = spec.letterRules.map { it.key }.toSet() + spec.directKeys.keys
        )
        val valid = forceAccept || !validate || SyllableValidator.isAcceptable(result)

        if (keepRaw) {
            rebuildFromRaw()
            pendingTone = null
            pendingIndex = -1
            rawKept = true
        } else if (!valid) {
            restore(before)
            pendingIndex = before.pendingIndex
            append(key.lowercaseChar(), key.isUpperCase())
            val waitingTone = spec.toneKeys[key.lowercaseChar()]
            // A tone key is kept only after a vowel or a Vietnamese initial; fo, for, form stay plain letters.
            if (freeMarks && waitingTone != null && canWaitForVowel()) {
                pendingTone = waitingTone
                pendingChar = key.lowercaseChar()
                pendingUpper = key.isUpperCase()
                pendingIndex = bases.lastIndex
            }
        }
        return render()
    }

    /** Go lai cac phim goc nhu tieng Viet; tra ve null neu khong ra am tiet hop le. */
    private fun vietnameseFromRaw(raw: String): VietnameseEngine? {
        val replay = VietnameseEngine(spec.method, validate, englishDetection = false, autoMarks = autoMarks, modernTone = modernTone,
            telexPlus = telexPlus, quickStart = quickStart, quickEnd = quickEnd)
        for (c in raw) replay.feed(c)
        val text = replay.render()
        if (text.isEmpty()) return null
        if (validate && !SyllableValidator.isAcceptable(text)) return null
        return replay
    }

    /**
     * Tu dang giu nguyen vi la tieng Anh, nhung phim moi cho thay day la tieng Viet:
     * - hown, howf: tu moi khong con la tu tieng Anh nua -> go lai thanh hơn, hờ.
     * - howw: bam w lan hai sau mot tu tieng Anh -> hơ.
     * Tra ve true neu da chuyen sang tieng Viet.
     */
    private fun releaseEnglishHold(previousRaw: String, key: Char): Boolean {
        if (spec.standaloneW && key.lowercaseChar() == 'w' &&
            previousRaw.lastOrNull()?.lowercaseChar() == 'w'
        ) {
            val replay = vietnameseFromRaw(previousRaw)
            if (replay != null) {
                restore(replay.snapshot())
                rawKeys.setLength(0)
                rawKeys.append(previousRaw)
                return true
            }
        }
        val raw = previousRaw + key
        val replay = vietnameseFromRaw(raw) ?: return false
        val stillEnglish = EnglishDetector.shouldKeepRaw(
            raw = raw,
            vietnamese = replay.render(),
            toneKeys = spec.toneKeys.keys,
            letterKeys = spec.letterRules.map { it.key }.toSet()
        )
        if (stillEnglish) return false
        restore(replay.snapshot())
        return true
    }

    private fun applyKey(key: Char): String {
        val low = key.lowercaseChar()
        val isUpper = key.isUpperCase()

        if ((telexPlus || quickStart || quickEnd) && applyQuickKey(low, isUpper)) {
            replaceTone()
            return render()
        }

        val pressedTone = spec.toneKeys[low]
        if (pressedTone != null) {
            applyTone(pressedTone, low, isUpper)
            return render()
        }

        if (spec.standaloneW && low == 'w') return applyW(isUpper)

        if (autoMarks && applyAutoMark(low, isUpper)) {
            replaceTone()
            return render()
        }

        if (applyLetterRule(low, isUpper)) {
            replaceTone()
            return render()
        }

        if (freeMarks && applyFreeModifier(low, isUpper)) {
            replaceTone()
            return render()
        }

        if (freeMarks && applyFreeD(low)) {
            replaceTone()
            return render()
        }

        val direct = spec.directKeys[low]
        if (direct != null && (low == '[' || low == ']' || bases.lastOrNull()?.isLetter() == true)) {
            append(direct.base, isUpper)
            direct.modifier?.let { mods[bases.lastIndex] = it }
            replaceTone()
            return render()
        }

        append(low, isUpper)
        replaceTone()
        return render()
    }

    /** Laban-style shortcuts; undone when the result would not be a Vietnamese syllable. */
    private fun applyQuickKey(low: Char, isUpper: Boolean): Boolean {
        val telex = spec.method == Method.TELEX || spec.method == Method.TELEX_SMART || spec.method == Method.HYBRID ||
            spec.method == Method.TELEX_MS
        val saved = snapshot()
        var done = false
        if (quickStart && telex && bases.isEmpty()) {
            val pair = when (low) {
                'f' -> "ph"
                'j' -> "gi"
                'w' -> "qu"
                else -> null
            }
            if (pair != null) {
                append(pair[0], isUpper)
                append(pair[1], false)
                done = true
            }
        }
        if (!done && telexPlus && telex) done = applyDoubledKey(low, isUpper)
        if (!done && quickEnd) done = applyQuickFinal(low, isUpper)
        if (!done) return false
        if (validate && !SyllableValidator.isAcceptable(render())) {
            restore(saved)
            return false
        }
        quickUsed = true
        return true
    }

    private fun applyDoubledKey(low: Char, isUpper: Boolean): Boolean {
        val last = bases.lastOrNull() ?: return false
        val idx = bases.lastIndex
        if (low == 'u' && last == 'u' && tone == null && idx !in mods) {
            if (idx > 0 && bases[idx - 1] == 'q') return false
            mods[idx] = Modifier.HORN
            append('o', isUpper)
            mods[idx + 1] = Modifier.HORN
            return true
        }
        if (bases.size == 1 && last == low && idx !in mods) {
            val second = when (low) {
                'c', 'k', 'p', 't' -> 'h'
                'g' -> 'i'
                'n' -> 'g'
                'q' -> 'u'
                else -> return false
            }
            append(second, isUpper)
            return true
        }
        return false
    }

    private fun applyQuickFinal(low: Char, isUpper: Boolean): Boolean {
        val pair = when (low) {
            'h' -> "nh"
            'k' -> "ch"
            'g' -> "ng"
            else -> return false
        }
        val last = bases.lastOrNull() ?: return false
        if (last !in "aeiouy\u01B0") return false
        append(pair[0], isUpper)
        append(pair[1], isUpper)
        return true
    }

    /**
     * Telex w: thanh ă, ơ, ư tren nguyen am phu hop, uu tien ra tieng Viet hop le.
     * 1. Luat truc tiep tren chu cuoi (aw, ow, uw, uow), neu ra am tiet dung.
     * 2. w bam lan hai ngay sau ư do chinh phim w tao ra: tra ve chu w that.
     * 3. Tim nguyen am phia truoc de them moc/trang: oiw -> ơi, uiw -> ưi, uaw -> ưa, honw -> hơn.
     * 4. Khong duoc thi w dung mot minh ra ư.
     */
    private fun applyW(isUpper: Boolean): String {
        val saved = snapshot()

        // Go w lan hai ngay sau nguyen am vua co moc/trang: huy dau, ra chu w that (howw -> how, tuww -> tuw).
        val lastIndex = bases.lastIndex
        val lastMod = mods[lastIndex]
        if (lastIndex >= 0 && (lastMod == Modifier.HORN || lastMod == Modifier.BREVE) && bases[lastIndex] in "aou") {
            mods.remove(lastIndex)
            if (bases[lastIndex] == 'o' && lastIndex > 0 && bases[lastIndex - 1] == 'u' &&
                mods[lastIndex - 1] == Modifier.HORN
            ) {
                mods.remove(lastIndex - 1)
            }
            bases.add('w')
            upper.add(isUpper)
            forceAccept = true; undoUsed = true
            // The w that was just cancelled as a mark is not part of the raw keys:
            // howw keeps one w for the rebuild, not two.
            toneUndone = true
            replaceTone()
            return render()
        }
        if (applyLetterRule('w', isUpper)) {
            replaceTone()
            if (!validate || SyllableValidator.isAcceptable(render())) return render()
            restore(saved)
        }

        if (bases.lastOrNull() == '\u01B0' && !mods.containsKey(bases.lastIndex)) {
            bases[bases.lastIndex] = 'w'
            forceAccept = true; undoUsed = true
            return render()
        }

        if (tone == null || spec.smart) {
            for (target in bases.indices.reversed()) {
                val base = bases[target]
                if (base !in "aou" || mods.containsKey(target)) continue
                val modifier = spec.letterRules
                    .firstOrNull { it.key == 'w' && it.onBase == base }?.modifier ?: continue
                mods[target] = modifier
                if (base == 'o' && target > 0 && bases[target - 1] == 'u' && !mods.containsKey(target - 1)) {
                    mods[target - 1] = Modifier.HORN
                }
                if (SyllableValidator.isValid(render())) {
                    replaceTone()
                    return render()
                }
                restore(saved)
            }
        }

        bases.add('\u01B0')
        upper.add(isUpper)
        replaceTone()
        return render()
    }

    /**
     * Tu dong dong mu: ie, ye thanh iê, yê (tieng, viec) va uou thanh ươu (ruou).
     * Dau tu dong duoc nho trong [auto]; neu nguoi go tu bam phim dau thi dau do duoc giu nguyen.
     */
    private fun applyAutoMark(low: Char, isUpper: Boolean): Boolean {
        val last = bases.lastOrNull() ?: return false
        val idx = bases.lastIndex
        if (low == 'e' && (last == 'i' || last == 'y') && !mods.containsKey(idx)) {
            append(low, isUpper)
            mods[idx + 1] = Modifier.CIRCUMFLEX
            auto.add(idx + 1)
            return true
        }
        if (low == 'u' && last == 'o' && idx >= 1 && bases[idx - 1] == 'u' &&
            !mods.containsKey(idx) && !mods.containsKey(idx - 1)
        ) {
            append(low, isUpper)
            mods[idx] = Modifier.HORN
            mods[idx - 1] = Modifier.HORN
            auto.add(idx)
            auto.add(idx - 1)
            return true
        }
        return false
    }

    /** Go them chu sau khi da co dau thanh: dat lai dau cho dung vi tri (hoafn -> hoàn). */
    private fun replaceTone() {
        if (tone == null) return
        TonePlacer.place(bases, mods, modernTone)?.let { toneIndex = it }
    }

    /** Lui dung mot buoc. Tra ve chuoi sau khi khoi phuc, hoac null neu khong con gi. */
    fun undo(): String? {
        val prev = history.removeLastOrNull() ?: return null
        restore(prev)
        rawKeys.setLength(0)
        rawKeys.append(prev.raw)
        rawKept = prev.kept
        pendingTone = prev.pendingTone
        pendingIndex = prev.pendingIndex
        prev.bases.getOrNull(pendingIndex)?.let { pendingChar = it }
        pendingUpper = prev.upper.getOrNull(pendingIndex) ?: false
        return render()
    }

    /** True when the letters before a tone key are a Vietnamese initial or already hold a vowel, so the key can wait for the rest of the word. */
    private fun canWaitForVowel(): Boolean {
        val before = bases.dropLast(1).joinToString("")
        if (before.any { it in "aeiouy\u01B0" }) return true
        // Before the first vowel, keep English clusters literal: pr + i is pri,
        // not p + a deferred r tone. Do not restrict marks after a vowel.
        if (EnglishDetector.hasImpossibleOnset(bases.joinToString(""))) return false
        return before in setOf(
            "b", "c", "d", "g", "h", "k", "l", "m", "n", "p", "q", "r", "s", "t", "v", "x", "\u0111",
            "ch", "gh", "gi", "kh", "ng", "nh", "ph", "qu", "th", "tr", "ngh"
        )
    }

    /** Drops the letter kept for a too-early tone key before retrying it. */
    private fun removePendingLetter() {
        val index = pendingIndex
        pendingIndex = -1
        if (index in bases.indices) bases.removeAt(index)
        if (index in upper.indices) upper.removeAt(index)
    }

    /** Resolves a trailing deferred tone at a word boundary without changing edit history. */
    fun wordForCommit(): String {
        val mark = pendingTone ?: return text
        if (pendingIndex < 0 || pendingIndex != bases.lastIndex) return text
        val saved = snapshot()
        val original = render()
        return try {
            bases.removeAt(bases.lastIndex)
            upper.removeAt(upper.lastIndex)
            fun applyMark(): String? {
                val index = TonePlacer.place(bases, mods, modernTone) ?: return null
                tone = mark
                toneIndex = index
                return render().takeIf { SyllableValidator.isValid(it) }
            }
            applyMark()?.let { return it }
            val u = (0 until bases.lastIndex).firstOrNull {
                bases[it] == 'u' && bases[it + 1] == 'o' && it !in mods && it + 1 !in mods
            } ?: return original
            mods[u] = Modifier.HORN
            mods[u + 1] = Modifier.HORN
            applyMark() ?: original
        } finally {
            restore(saved)
        }
    }

    fun reset() {
        freeMarkUndone = false
        pendingTone = null
        pendingIndex = -1
        bases.clear(); upper.clear(); mods.clear()
        tone = null; toneIndex = null
        history.clear()
        rawKeys.clear()
        rawKept = false
        quickUsed = false
        undoUsed = false
        auto.clear()
    }

    private fun applyTone(pressed: Tone, low: Char, isUpper: Boolean) {
        if (tone == pressed) {
            tone = null; toneIndex = null
            append(low, isUpper)
            // Telex: bam phim dau lan hai de huy dau (carr -> car), du chu khong hop le
            if (low.isLetter()) { forceAccept = true; undoUsed = true; toneUndone = true }; undoUsed = true
            return
        }
        val idx = TonePlacer.place(bases, mods, modernTone)
        if (idx == null) {
            append(low, isUpper)
        } else {
            tone = pressed
            toneIndex = idx
        }
    }

    private fun applyLetterRule(low: Char, isUpper: Boolean): Boolean {
        val last = bases.lastOrNull() ?: return false
        val idx = bases.lastIndex

        // d + d -> đ (Telex/Windows), d + 9 -> đ (VNI)
        if (low == 'd' && last == 'd') {
            if (bases[idx] == '\u0111') { append(low, isUpper); return true }
            bases[idx] = '\u0111'
            upper[idx] = upper[idx] || isUpper
            mods.remove(idx)
            return true
        }
        if ((low == '9' || (low == '0' && (spec.method == Method.MICROSOFT || spec.method == Method.TELEX_MS))) && last == 'd') {
            bases[idx] = '\u0111'
            mods.remove(idx)
            return true
        }

        val rule = spec.letterRules.firstOrNull { it.key == low && it.onBase == last }
            ?: return false

        if (mods[idx] == rule.modifier) {
            // Dau do bo may tu dong: phim nay la dau chinh nguoi go, giu nguyen, khong chen them chu.
            if (auto.remove(idx)) return true
            // Pressing the same key a third time (e e e): the mark comes off and ONE plain
            // letter stays (kee), like Unikey. The extra key is not part of the intended text.
            mods.remove(idx)
            if (low == 'w' && last == 'o' && idx > 0 && bases[idx - 1] == 'u') mods.remove(idx - 1)
            append(low, isUpper)
            if (rawKeys.isNotEmpty()) rawKeys.setLength(rawKeys.length - 1)
            forceAccept = true
            undoUsed = true
            return true
        }
        mods[idx] = rule.modifier

        // Telex: uow -> ươ, ca hai chu deu co moc
        if (low == 'w' && last == 'o' && idx > 0 && bases[idx - 1] == 'u') {
            mods[idx - 1] = Modifier.HORN
        }
        return true
    }

    /**
     * Free d: the word's first d becomes đ when d is pressed again after the word has
     * moved on (dang + d -> đang). Pressing d once more takes the stroke off again.
     */
    private fun applyFreeD(low: Char): Boolean {
        // VNI and Telex + VNI: the free stroke key is 9 (duoc + 9 -> \u0111uoc).
        val strokeKey = low == 'd' || (low == '9' && (spec.method == Method.VNI || spec.method == Method.HYBRID))
        if (!strokeKey) return false
        val idx = bases.indexOfFirst { it == 'd' || it == '\u0111' }
        if (idx < 0) return false
        if (bases[idx] == '\u0111') {
            bases[idx] = 'd'
            undoUsed = true
            return true
        }
        bases[idx] = '\u0111'
        mods.remove(idx)
        // The stroke of d at the start of a word is taken even when the rest is not a
        // word yet: duoc + d -> \u0111uoc, then w and j finish \u0111\u01b0\u1ee3c.
        val foreign = bases.any { it == 'w' || it == 'z' || it == 'f' || it == 'j' }
        if (idx == 0 && !foreign && bases.getOrNull(1)?.let { it in "aeiouy\u01B0" } == true) { forceAccept = true; return true }
        bases[idx] = 'd'
        return false
    }

    /**
     * Free marks for the letter keys (mu, trang, moc): the vowel a mark belongs to may
     * already have a consonant after it (thong + o -> thong with o circumflex, than + a ->
     * than with a circumflex). The key only becomes a mark when the result is a valid
     * syllable; otherwise it stays a plain letter. Pressing it again takes the mark off.
     */
    private fun applyFreeModifier(low: Char, isUpper: Boolean): Boolean {
        if (freeMarkUndone) return false
        if (spec.letterRules.none { it.key == low && it.onBase != null }) return false
        for (idx in bases.indices.reversed()) {
            if (idx == bases.lastIndex) continue
            val base = bases[idx]
            // VNI keys 6, 7, 8 belong to several vowels, so the rule is chosen by the vowel found.
            val rule = spec.letterRules.firstOrNull { it.key == low && it.onBase == base } ?: continue
            val paired = (low == 'w' || low == '7') && base == 'o' && idx > 0 && bases[idx - 1] == 'u'
            if (mods[idx] == rule.modifier) {
                // The same key again: the mark comes off and the key stays as a plain letter
                // (them + e = them with a circumflex, press e again = theme). Later keys of
                // this kind stay plain letters for the rest of the word.
                mods.remove(idx)
                if (paired) mods.remove(idx - 1)
                append(low, isUpper)
                if (rawKeys.isNotEmpty()) rawKeys.setLength(rawKeys.length - 1)
                freeMarkUndone = true
                forceAccept = true
                undoUsed = true
                return true
            }
            if (mods.containsKey(idx)) continue
            mods[idx] = rule.modifier
            if (paired) mods[idx - 1] = Modifier.HORN
            if (SyllableValidator.isValid(render())) return true
            mods.remove(idx)
            if (paired) mods.remove(idx - 1)
        }
        return false
    }

    /** Dung lai tu dang go bang dung cac phim goc, bo moi bien doi. */
    private fun rebuildFromRaw() {
        bases.clear(); upper.clear(); mods.clear()
        tone = null; toneIndex = null
        auto.clear()
        for (c in rawKeys) append(c.lowercaseChar(), c.isUpperCase())
    }

    private fun append(low: Char, isUpper: Boolean) {
        bases.add(low)
        upper.add(isUpper)
    }

    private fun render(): String {
        val sb = StringBuilder()
        for (i in bases.indices) {
            var s = bases[i].toString()
            if (upper[i]) s = s.uppercase()
            mods[i]?.let { s += it.mark }
            if (tone != null && toneIndex == i) s += tone!!.mark
            sb.append(Normalizer.normalize(s, Normalizer.Form.NFC))
        }
        return sb.toString()
    }

    private fun snapshot() =
        Snapshot(bases.toList(), upper.toList(), HashMap(mods), tone, toneIndex, rawKeys.toString(), rawKept, HashSet(auto), pendingTone, pendingIndex)

    private fun restore(s: Snapshot) {
        bases.clear(); bases.addAll(s.bases)
        upper.clear(); upper.addAll(s.upper)
        mods.clear(); mods.putAll(s.mods)
        tone = s.tone; toneIndex = s.toneIndex
        auto.clear(); auto.addAll(s.auto)
    }
}

/** Dat dau thanh dung vi tri trong am tiet. */
object TonePlacer {

    // u moC (U+01B0) is a vowel too: the standalone w writes it as one character, not as u + horn.
    private val VOWELS = "aeiouy\u01B0".toSet()

    private fun isOpenGlide(a: Char, b: Char): Boolean =
        (a == 'o' && (b == 'a' || b == 'e')) || (a == 'u' && b == 'y')

    fun place(bases: List<Char>, mods: Map<Int, Modifier>, modernStyle: Boolean = false): Int? {
        // qu va gi: u, i la phan cua phu am dau, khong mang dau
        val start = when {
            bases.size >= 2 && bases[0] == 'q' && bases[1] == 'u' -> 2
            bases.size >= 3 && bases[0] == 'g' && bases[1] == 'i' && bases[2] in VOWELS -> 2
            else -> 0
        }

        val vowels = bases.indices.filter { it >= start && bases[it] in VOWELS }
        if (vowels.isEmpty()) return null

        // uô, ươ: dau dat tren o
        vowels.firstOrNull { bases[it] == 'o' && mods.containsKey(it) }?.let { return it }

        // nguyen am co dau chu: a e o co mu, a trang, o u co moc
        vowels.firstOrNull { mods.containsKey(it) }?.let { return it }

        val hasFinal = vowels.last() < bases.lastIndex
        return when {
            vowels.size >= 3 -> vowels[vowels.size - 2]
            // hai nguyen am: co phu am cuoi thi dau o nguyen am sau (toán, hoàn),
            // khong co thi o nguyen am dau (chào, hòa, mía, mùa, hài)
            vowels.size == 2 -> if (hasFinal || (modernStyle && isOpenGlide(bases[vowels[0]], bases[vowels[1]]))) vowels[1] else vowels[0]
            else -> vowels[0]
        }
    }
}
