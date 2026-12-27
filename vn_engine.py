"""Ban tham chieu bo may go tieng Viet, dung de chay bo ca CSV bang Python."""
import unicodedata
from dataclasses import dataclass, field

TONE_MARKS = {'sac': '\u0301', 'huyen': '\u0300', 'hoi': '\u0309', 'nga': '\u0303', 'nang': '\u0323'}
MOD_MARKS = {'circ': '\u0302', 'breve': '\u0306', 'horn': '\u031b'}
VOWELS = set('aeiouy')

TONES = {
    'telex': {'s': 'sac', 'f': 'huyen', 'r': 'hoi', 'x': 'nga', 'j': 'nang'},
    'vni': {'1': 'sac', '2': 'huyen', '3': 'hoi', '4': 'nga', '5': 'nang'},
    'mswin': {'8': 'sac', '5': 'huyen', '6': 'hoi', '7': 'nga', '9': 'nang'},
    'msuni': {'8': 'sac', '5': 'huyen', '6': 'hoi', '7': 'nga', '9': 'nang'},
}

LETTERS = {
    'telex': {('a', 'a'): 'circ', ('e', 'e'): 'circ', ('o', 'o'): 'circ',
              ('w', 'a'): 'breve', ('w', 'o'): 'horn', ('w', 'u'): 'horn'},
    'vni': {('6', 'a'): 'circ', ('6', 'e'): 'circ', ('6', 'o'): 'circ',
            ('7', 'o'): 'horn', ('7', 'u'): 'horn', ('8', 'a'): 'breve'},
    'mswin': {('1', 'a'): 'breve', ('2', 'a'): 'circ', ('3', 'e'): 'circ', ('4', 'o'): 'circ'},
    'msuni': {('1', 'a'): 'breve', ('2', 'a'): 'circ', ('3', 'e'): 'circ', ('4', 'o'): 'circ'},
}

RHYMES = set("""a ac ach ai am an ang anh ao ap at au ay
ăc ăm ăn ăng ăp ăt âm ân âng âp ât âu ây
e ec em en eng eo ep et ê êch êm ên ênh êp êt êu
i ia ich im in inh ip it iu iêc iêm iên iêng iêp iêt iêu
o oa oac oach oai oam oan oang oanh oao oap oat oay oăc oăm oăn oăng oăt
oc oe oen oeo oet oi om on ong ooc oong oop op ot
ô ôc ôi ôm ôn ông ôp ôt ơ ơi ơm ơn ơp ơt
u ua uân uât uây uc uê ui um un ung uôc uôi uôm uôn uông uôt uơ up ut
uy uya uych uyên uyêt uynh uyt uyu
ư ưa ưc ưi ưm ưn ưng ưt ưu ươc ươi ươm ươn ương ươp ươt ươu
y yên yêt yêu""".split())

INITIALS = ['ngh', 'ch', 'gh', 'gi', 'kh', 'ng', 'nh', 'ph', 'qu', 'th', 'tr',
            'b', 'c', 'd', 'đ', 'g', 'h', 'k', 'l', 'm', 'n', 'p', 'r', 's', 't', 'v', 'x']

ENGLISH = set("""as or see seen too the and for with what when where how not but if all any some
more most other such only also just like make take give get go come know think say tell find
work call try ask need feel leave put mean keep let begin seem help talk turn start show hear
play run move live believe hold bring happen write provide sit stand lose pay meet include
continue set learn change lead understand watch follow stop create speak read allow add spend
grow open walk win offer remember love consider appear buy wait serve die send expect build
stay fall cut reach kill remain suggest raise pass sell require report decide pull return
explain hope develop carry break receive agree support hit produce eat cover catch draw choose
cause point listen realize place close case week company system program question government
number night home water room mother area money story fact month lot right study book eye job
word business issue side kind head house service friend father power hour game line end member
law car city community name president team minute idea kid body information back parent face
others level office door health person art war history party result morning reason research girl
guy moment air teacher force education test time year day way thing world life hand part child
woman group problem never ever even every very well still own same few both between through
during before after above below again against because while until since though although however
therefore example people first last next new old good great small large long high low early
late young important different possible public local social national political economic real
best better free full sure clear ready hard easy true wrong there their about into over under
once here now today tomorrow yesterday please thanks thank sorry yes okay hello email online
website computer software hardware update download upload install folder file server network
window screen keyboard mouse printer phone mobile tablet laptop soon one two three four five six seven eight nine ten you your moon noon room root foot food fool tool cool pool boom boot book look took good wood wool""".split())

BAD_ONSETS = ['bl', 'br', 'cl', 'cr', 'dr', 'fl', 'fr', 'gl', 'gr', 'pl', 'pr',
              'sc', 'sk', 'sl', 'sm', 'sn', 'sp', 'st', 'sw',
              'shr', 'spl', 'spr', 'str', 'scr', 'sch', 'kn', 'wr', 'ps', 'pn']
BAD_CODAS = set('bdghklrsvfjwz')


def strip_tone(word):
    nfd = unicodedata.normalize('NFD', word)
    out = ''.join(c for c in nfd if c not in TONE_MARKS.values())
    return unicodedata.normalize('NFC', out).lower()


def split_initial(plain):
    for initial in INITIALS:
        if plain.startswith(initial):
            return initial, plain[len(initial):]
    return '', plain


def _initial_ok(initial, rhyme):
    if not rhyme:
        return False
    front = rhyme[0] in 'ieê'
    if initial == 'k':
        return front
    if initial == 'c':
        return not front
    if initial == 'g':
        return not front
    if initial == 'gh':
        return front
    if initial == 'ng':
        return not front
    if initial == 'ngh':
        return front
    if initial == 'qu':
        return rhyme[0] in 'ae\u00eaioy\u01a1'
    return True


def is_valid_syllable(word):
    plain = strip_tone(word)
    if not plain:
        return False
    initial, rhyme = split_initial(plain)
    if initial == 'gi' and rhyme.startswith('ê'):
        rhyme = 'i' + rhyme
    return rhyme in RHYMES and _initial_ok(initial, rhyme)


def is_acceptable(word):
    if is_valid_syllable(word):
        return True
    plain = strip_tone(word)
    if not plain:
        return True
    initial, rhyme = split_initial(plain)
    if initial == 'gi' and rhyme.startswith('ê'):
        rhyme = 'i' + rhyme
    if not rhyme:
        return True
    if not _initial_ok(initial, rhyme):
        return False
    return any(len(r) > len(rhyme) and r.startswith(rhyme) for r in RHYMES)


def place_tone(bases, mods):
    start = 2 if len(bases) >= 2 and bases[0] == 'q' and bases[1] == 'u' else 0
    vowels = [i for i in range(len(bases)) if i >= start and bases[i] in VOWELS]
    if not vowels:
        return None
    for i in vowels:
        if bases[i] == 'o' and i in mods:
            return i
    for i in vowels:
        if i in mods:
            return i
    if len(vowels) >= 2 and bases[vowels[-1]] in 'iy':
        return vowels[-2]
    if len(vowels) >= 3:
        return vowels[-2]
    if len(vowels) == 2:
        has_final = vowels[-1] < len(bases) - 1
        if bases[vowels[0]] in 'ou' and not has_final:
            return vowels[0]
        return vowels[-1]
    return vowels[0]


def should_keep_raw(raw, vietnamese, method):
    plain = strip_tone(raw)
    if len(plain) < 2 or plain == strip_tone(vietnamese):
        return False
    if plain in ENGLISH:
        return True
    if vietnamese and is_valid_syllable(vietnamese):
        return False
    if any(plain.startswith(o) for o in BAD_ONSETS):
        return True
    last = plain[-1]
    if last in TONES[method] or (method == 'telex' and last == 'w'):
        return False
    if len(plain) >= 3 and last in BAD_CODAS:
        return True
    if len(plain) >= 3 and plain[-1] == plain[-2] and last not in 'aeiou':
        return True
    return False


@dataclass
class _Word:
    bases: list = field(default_factory=list)
    upper: list = field(default_factory=list)
    mods: dict = field(default_factory=dict)
    tone: str = None
    tone_index: int = None


class Engine:
    def __init__(self, method, validate=True, english=True):
        self.method = method
        self.validate = validate
        self.english = english
        self.word = _Word()
        self.raw = ''
        self.history = []

    def text(self):
        out = []
        for i, base in enumerate(self.word.bases):
            s = base.upper() if self.word.upper[i] else base
            if i in self.word.mods:
                s += MOD_MARKS[self.word.mods[i]]
            if self.word.tone and i == self.word.tone_index:
                s += TONE_MARKS[self.word.tone]
            out.append(unicodedata.normalize('NFC', s))
        return ''.join(out)

    def feed(self, key):
        if not key.isalnum():
            out = self.text() + key
            self.word = _Word()
            self.raw = ''
            self.history.clear()
            return out
        self.history.append((self.word.bases[:], self.word.upper[:], dict(self.word.mods),
                             self.word.tone, self.word.tone_index))
        before = (self.word.bases[:], self.word.upper[:], dict(self.word.mods),
                  self.word.tone, self.word.tone_index)
        self.raw += key
        self._apply(key)
        result = self.text()
        if self.english and should_keep_raw(self.raw, result, self.method):
            self.word = _Word()
            for c in self.raw:
                self.word.bases.append(c.lower())
                self.word.upper.append(c.isupper())
        elif self.validate and not is_acceptable(result):
            b, u, m, t, ti = before
            self.word = _Word(b[:], u[:], dict(m), t, ti)
            self.word.bases.append(key.lower())
            self.word.upper.append(key.isupper())
        return self.text()

    def undo(self):
        if not self.history:
            return None
        b, u, m, t, ti = self.history.pop()
        self.word = _Word(b[:], u[:], dict(m), t, ti)
        return self.text()

    def _apply(self, key):
        low = key.lower()
        upper = key.isupper()
        tone = TONES[self.method].get(low)
        if tone:
            if self.word.tone == tone:
                self.word.tone = None
                self.word.tone_index = None
                self.word.bases.append(low)
                self.word.upper.append(upper)
            else:
                index = place_tone(self.word.bases, self.word.mods)
                if index is None:
                    self.word.bases.append(low)
                    self.word.upper.append(upper)
                else:
                    self.word.tone = tone
                    self.word.tone_index = index
            return
        if self.word.bases:
            last = self.word.bases[-1]
            index = len(self.word.bases) - 1
            if low == 'd' and last == 'd':
                self.word.bases[index] = 'đ'
                self.word.upper[index] = self.word.upper[index] or upper
                self.word.mods.pop(index, None)
                return
            if low == '9' and last == 'd':
                self.word.bases[index] = 'đ'
                return
            mod = LETTERS[self.method].get((low, last))
            if mod:
                if self.word.mods.get(index) == mod:
                    self.word.bases.append(low)
                    self.word.upper.append(upper)
                else:
                    self.word.mods[index] = mod
                    if low == 'w' and last == 'o' and index > 0 and self.word.bases[index - 1] == 'u':
                        self.word.mods[index - 1] = 'horn'
                return
        if self.method == 'telex' and low == 'w':
            self.word.bases.append('\u01b0')
            self.word.upper.append(upper)
            return
        self.word.bases.append(low)
        self.word.upper.append(upper)


def undo_sequence(method, keys, validate=True, english=True):
    """Chuoi trang thai sau tung lan bam lui, tu lan dau den khi rong."""
    engine = Engine(method, validate=validate, english=english)
    for key in keys:
        engine.feed(key)
    out = []
    while True:
        state = engine.undo()
        if state is None:
            return out
        out.append(state)
        if len(out) > 10_000:
            raise RuntimeError("hoan tac khong dung")


def undo_depth(method, keys, validate=True, english=True):
    """So lan bam lui de tu dang go ve rong."""
    engine = Engine(method, validate=validate, english=english)
    for key in keys:
        engine.feed(key)
    steps = 0
    while True:
        if engine.undo() is None:
            return steps
        steps += 1
        if steps > 10_000:
            raise RuntimeError("hoan tac khong dung")


def tone_position(method, keys, validate=True, english=True):
    """Vi tri dat dau thanh trong tu cuoi cung, None neu khong co."""
    engine = Engine(method, validate=validate, english=english)
    for key in keys:
        engine.feed(key)
    return engine.word.tone_index


def type_text(method, keys, validate=True, english=True):
    engine = Engine(method, validate=validate, english=english)
    committed = ''
    shown = ''
    for key in keys:
        out = engine.feed(key)
        if not key.isalnum():
            committed += out
            shown = committed
        else:
            shown = committed + out
    return shown
