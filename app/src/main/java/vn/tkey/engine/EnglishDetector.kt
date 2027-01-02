package vn.tkey.engine

/**
 * Nhan dien chu dang go co phai tieng Anh khong, de khong ep dau tieng Viet.
 *
 * Uu tien tuyet doi tieng Viet: cach doc nao ra am tiet hop le thi luon duoc dung.
 * Nguyen tac: chi danh dau khi that su co bang chung. Chuoi nao con co the la
 * tieng Viet hop le thi de yen, vi tha bo sot mot tu tieng Anh con hon pha mot
 * tu tieng Viet.
 *
 * Ba tin hieu duoc dung:
 * 1. Tu nam trong danh sach tieng Anh thong dung ma ban go tieng Viet se doi khac.
 * 2. Chuoi co cum phu am khong the dung dau am tiet tieng Viet.
 * 3. Chuoi co nguyen am khong co trong van tieng Viet.
 */
object EnglishDetector {

    /**
     * Tu tieng Anh ma bo may Telex/VNI se bien doi thanh chu Viet khac.
     * Chi gom tu khong trung voi tu tieng Viet, de khong chan nham.
     */
    private val ENGLISH_ONLY = setOf(
        "as", "or", "see", "seen", "sees", "too", "tool", "zoo", "bee", "beef", 
        "cool", "food", "fool", "soon", "soot", "noon", "room", "root",
        "the", "this", "that", "those", "there", "then", "than", "they", "them",
        "and", "are", "was", "were", "has", "have", "had", "does", "did", "done",
        "for", "from", "with", "without", "will", "would", "should", "could", "can",
        "not", "but", "if", "else", "when", "where", "what", "which", "who", "why", "how",
        "all", "any", "some", "many", "more", "most", "other", "such", "only", "also",
        "just", "like", "make", "made", "take", "took", "give", "gave", "get", "got",
        "go", "went", "come", "came", "know", "knew", "think", "thought", "say", "said",
        "tell", "told", "find", "found", "work", "worked", "call", "called", "try", "tried",
        "ask", "asked", "need", "needed", "feel", "felt", "leave", "left", "put",
        "mean", "keep", "let", "begin", "seem", "help", "talk", "turn", "start", "show",
        "hear", "play", "run", "move", "live", "believe", "hold", "bring", "happen",
        "write", "provide", "sit", "stand", "lose", "pay", "meet", "include", "continue",
        "set", "learn", "change", "lead", "understand", "watch", "follow", "stop",
        "create", "speak", "read", "allow", "add", "spend", "grow", "open", "walk",
        "win", "offer", "remember", "love", "consider", "appear", "buy", "wait",
        "serve", "die", "send", "expect", "build", "stay", "fall", "cut", "reach",
        "kill", "remain", "suggest", "raise", "pass", "sell", "require", "report",
        "decide", "pull", "return", "explain", "hope", "develop", "carry", "break",
        "receive", "agree", "support", "hit", "produce", "eat", "cover", "catch",
        "draw", "choose", "cause", "point", "listen", "realize", "place", "close",
        "case", "week", "company", "system", "program", "question", "government",
        "number", "night", "point", "home", "water", "room", "mother", "area",
        "money", "story", "fact", "month", "lot", "right", "study", "book", "eye",
        "job", "word", "business", "issue", "side", "kind", "head", "house", "service",
        "friend", "father", "power", "hour", "game", "line", "end", "member", "law",
        "city", "community", "name", "president", "team", "minute", "idea",
        "kid", "body", "information", "back", "parent", "face", "others", "level",
        "office", "door", "health", "person", "art", "war", "history", "party",
        "result", "change", "morning", "reason", "research", "girl", "guy", "moment",
        "air", "teacher", "force", "education",
        "two", "twice", "twin", "twenty", "twelve",
        "test", "time", "year", "day", "way", "thing", "world", "life", "hand", "part",
        "child", "woman", "place", "group", "problem", "never", "ever", "even", "every",
        "very", "well", "still", "same", "few", "both", "between", "through",
        "during", "before", "after", "above", "below", "again", "against", "because",
        "while", "until", "since", "though", "although", "however", "therefore",
        "example", "people", "first", "next", "new", "old", "good", "great",
        "small", "large", "long", "high", "early", "late", "young", "important",
        "different", "possible", "public", "local", "social", "national", "political",
        "economic", "real", "best", "better", "free", "full", "sure", "clear", "ready",
        "hard", "easy", "true", "wrong", "there", "their", "about", "into", "over",
        "under", "again", "once", "here", "today", "tomorrow", "yesterday",
        "please", "thanks", "thank", "sorry", "yes", "okay", "hello", "world", "email",
        "online", "website", "computer", "software", "hardware", "update", "download",
        "upload", "install", "folder", "file", "server", "network", "window", "screen",
        "keyboard", "mouse", "printer", "phone", "mobile", "tablet", "laptop"
    )

    /** Cum phu am khong the dung dau am tiet tieng Viet. */
    private val IMPOSSIBLE_ONSETS = listOf(
        "bl", "br", "cl", "cr", "dr", "fl", "fr", "gl", "gr", "pl", "pr",
        "sc", "sk", "sl", "sm", "sn", "sp", "st", "sw",
        "shr", "spl", "spr", "str", "scr", "sch", "kn", "wr", "ps", "pn"
    )

    /** Cum nguyen am khong co trong van tieng Viet. */
    private val IMPOSSIBLE_VOWELS = listOf(
        "ae", "ea", "ee", "ei", "ou", "ue", "ye", "yo", "yu"
    )

    /** Phu am khong bao gio dung cuoi am tiet tieng Viet. */
    private val BAD_CODAS = listOf("b", "d", "g", "h", "k", "l", "r", "s", "v", "f", "j", "w", "z")

    /** A consonant prefix that must not lose a letter to a deferred tone. */
    internal fun hasImpossibleOnset(raw: String): Boolean =
        IMPOSSIBLE_ONSETS.any { raw.lowercase().startsWith(it) }

    /** True khi [word] la mot tu tieng Anh thong dung trong danh sach. */
    fun isCommonEnglish(word: String): Boolean = stripToneAndCase(word) in ENGLISH_ONLY

    private fun stripToneAndCase(word: String): String {
        val nfd = java.text.Normalizer.normalize(word, java.text.Normalizer.Form.NFD)
        val sb = StringBuilder()
        for (c in nfd) if (c !in '\u0300'..'\u036f') sb.append(c)
        return java.text.Normalizer.normalize(sb.toString(), java.text.Normalizer.Form.NFC).lowercase()
    }

    /**
     * Tra ve true neu nen giu nguyen chu da bam thay vi bien doi.
     * [raw] la chuoi phim goc cua tu dang go, chua qua bien doi.
     * [vietnamese] la ket qua neu bien doi.
     */
    fun shouldKeepRaw(
        raw: String,
        vietnamese: String,
        toneKeys: Set<Char> = emptySet(),
        letterKeys: Set<Char> = emptySet()
    ): Boolean {
        val plain = stripToneAndCase(raw)
        if (plain.length < 2) return false
        if (plain == stripToneAndCase(vietnamese)) return false

        // Uu tien tuyet doi tieng Viet: bo go ra mot am tiet hop le (hoac dang do dang)
        // thi khong bao gio giu chu tieng Anh, ke ca khi chuoi trung tu tieng Anh
        // (bee -> be, been -> ben, see -> se). Chi giu khi khong the la tieng Viet.
        if (vietnamese.isNotEmpty() && SyllableValidator.isAcceptable(vietnamese)) return false

        // Tu dien la tin hieu manh nhat: "as" ra "a", "or" ra "o", "too" ra "to".
        if (plain in ENGLISH_ONLY) return true

        // Neu ban go da ra mot am tiet tieng Viet hop le thi khong doan bua,
        // vi chuoi nhu "tieengs" cung chua "ee" va tan cung bang "s".
        if (vietnamese.isNotEmpty() && vn.tkey.engine.SyllableValidator.isAcceptable(vietnamese)) return false

        if (IMPOSSIBLE_ONSETS.any { plain.startsWith(it) }) return true
        if (IMPOSSIBLE_VOWELS.any { plain.contains(it) }) return true

        // Phim dang la phim dau hoac phim sua cua kieu go thi khong duoc coi la
        // phu am cuoi: "nguwow" dang go do "nguoi", khong phai tieng Anh.
        val last = plain.last()
        if (last in toneKeys || last in letterKeys) return false

        if (plain.length >= 3 && last.toString() in BAD_CODAS) return true
        if (plain.length >= 3 && plain[plain.length - 2] == last && last !in "aeiou") return true
        return false
    }
}
