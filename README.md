# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · **🇬🇧 English** · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> On Windows the flags may show as letters (VN, GB). Fix it with [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** is a Vietnamese keyboard for Android, written from scratch in Kotlin. It takes ideas from [TKey](https://github.com/tuannvbg/tkey) by Tuấn Nguyễn, [Vikey](https://vikey.app) by Tony Dinh and OpenKey by Tuyen Mai, and it is built together with [Perplexity AI](https://www.perplexity.ai). Open source under the GPL-3.0 license.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=en)

## ✨ Added features

- **⌨️ Typing styles** — Telex, Smart Telex, VNI and Microsoft. Switch in settings; the line above the keyboard shows which style is on. A syllable check rejects letter combinations that cannot be Vietnamese, so you correct less.
- **🔀 Hybrid typing and learning on the keys** — Telex + VNI and Telex + Microsoft let you type marks with letters or numbers in the same word, no mode switch. Turn on small marks on keys to learn a typing method right on the keyboard.
- **✍️ Free marks** — Type marks after the letters: `thong` then `o` gives “thông”, `dang` then `d` gives “đang”, and a whole letter can be deleted to type faster. `duoc` + `d` → `đuoc`.
- **🔤 Quick keys** — Improved Telex: Doubled keys at the start of a word: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Quick initial consonants: At the start of a word: f = ph, j = gi, w = qu. Example: was = quá. Telex only. Quick final consonants: After a vowel: h = nh, k = ch, g = ng. Example: arh = ảnh.
- **😀 Emoji** — Emoji suggested in the strip as you type a word ("mưa" gives 🌧, "xe hơi" gives 🚗), a full emoji panel with search and categories, and "My emoji" for your own word-to-emoji pairs. Choose Vikey’s original grid or big emoji.
- **💬 Phrase suggestions** — Right after a word the strip offers it with the word that often follows ("bão" gives "bão táp"); tap to add both. TGKey learns the words you use most, only on your phone, and skips password, web and email fields. You can add your own idioms and phrases.
- **🔄 Auto English/Vietnamese switching** — Type an English word and the keyboard follows you, then comes back to Vietnamese. Web address, email and web search fields start in English and return to your language when you leave the field.
- **📝 Notes** — Save, pin, search, sort, enter several notes in a row, warning when you leave unsaved.
- **📋 Clipboard history** — The last things you copied, ready to paste again. Tap the star to pin an item, long-press to delete it.
- **⚡ Shortcuts** — Type an abbreviation and press space to replace it with the full phrase (for example `vn` becomes "Việt Nam"); with pin, search, sort and delete with confirmation.
- **🎨 Themes and number row** — Light, dark, OLED, high contrast and more colour themes, or follow the system. Optional number row, developer key row, adjustable key size and one-handed mode.
- **🚫 Apps where TGKey is off** — In the apps you pick, the keyboard types exactly what you press: no Telex, no suggestions, no auto-correct. Good for Termux or games.
- **🗣️ Language per app** — Each app can open in Vietnamese or English. When you leave the app, TGKey goes back to the language you were using.
- **🎓 Learn to type** — Practise Telex, VNI or Microsoft with 19 short lines, then try Auto-close marks in the try-out room: 10 lines, a score out of 100 and your typing speed.
- **💾 Export and import** — Back up notes, shortcuts, learned words, your emoji and your idioms to a JSON file; import merges and skips duplicates.
- **🌐 22 interface languages** — The settings, keyboard panels and build notes follow the language you pick for TGKey.
- **🎆 Festivals** — Effects and fireworks on festival days

## 🆕 What’s new in 1.0.7
- Two new hybrid typing methods: Telex + VNI and Telex + Microsoft. Type marks with letters or with numbers in the same word, no need to switch modes.
- Learn a typing method by looking at the keys: turn on Show small marks on keys and each key shows its mark in the corner (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: the number row appears by itself with the mark on every number).
- Microsoft and Telex + Microsoft: the comma and period keys become [ (ư) and ] (ơ) with a small hint; hold a key to type the comma or period.
- Free mark placement now works in VNI and the hybrid methods too.
- The typing method list shows full names (Telex + VNI, Telex + Microsoft) instead of short codes. When the keyboard switches to Vietnamese, the VI button says Tiếng Việt; a new option shows the typing method name instead.
- New typing effects on the suggestion bar: music bars, wave, mirror and glowing dots, with 4 color palettes. Off by default.
- Typing feel: choose one of 5 vibration levels for lighter or stronger key feedback.
- Space bar feedback: vibrate, sound or both, with 12 built-in sounds, chosen separately for Vietnamese and English. Off by default.
- Hold the space bar, then slide sideways to move the cursor, or up and down to change line in multi-line fields. It can be switched off.
- Swipe left on the delete key to delete a whole word.
- Shortcuts can use {date}, {time} and {clip}, filled in with today's date, the time and your clipboard when they expand.
- Date hints: type hôm nay, ngày mai or hôm qua and the suggestion bar offers the full date with the weekday.
- Hidden words: list the words you never want to see among the suggestions.
- Change theme by time of day: pick a night theme and the hours, and the keyboard switches by itself.

## 🆕 What’s new in 1.0.6
- Typing fix: download and doww now come out right, and d in words with foreign letters no longer turns into đ.

## 🆕 What’s new in 1.0.5
- Added CleverType, a new suggestion bar style: the menu button becomes a toolbox button that opens a menu with an icon for every action.
- The CleverType menu has Select all, Cut, Copy and Paste for the text field you are typing in.
- Switch the interface language right from the keyboard: the menu lists every language, with a check mark on the current one.
- Choose the keyboard size (Small, Default or Large) from the menu; it applies immediately.
- Fixed: a d at the start of English words (dropdown) no longer turns into đ, while Vietnamese words like đang, trường and đi still type normally.
- Space bar label: choose TGKey, Vietnamese or Space (shown with English), and the label updates as soon as you change the setting.
- Fixed automatic capital letters in plain chat boxes such as Dola AI, so sentences like “Em ơi” now start with a capital.

## 🆕 What’s new in 1.0.4
- Added VI/EN button effects: choose from 6 styles (including random or off), shown when the language changes or switches automatically.
- Flat single-stroke toolbar icons, evenly spaced, with new Emoji and Paste buttons.
- New switch to hide the Emoji key next to the space bar so the space bar is wider; emoji still open from the toolbar.
- Expandable toolbar row with Notes, Theme and Settings.
- Telex: pressing a mark key again to undo it now keeps the letters you typed (aaa → aa, ddd → dd, keeep → keep).
- Settings and all new strings are now available in all 22 languages.

## 🆕 What’s new in 1.0.3
- Added Auto switch English/Vietnamese (off by default): in Vietnamese mode, an English word switches the keyboard to English. When it is off, the keyboard never switches by itself.
- Auto switch uses an English word list from TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); a word that reads as a Vietnamese syllable stays Vietnamese.

## 🆕 What’s new in 1.0.2
- Added Festivals: snow, petals, confetti and fireworks on 18 festival days (solar and lunar), with greetings in 22 languages.
- Festivals are in the Tools tab: choose By festival day, Off or an effect of your own, pick the fireworks style and switch each festival on or off.
- Added everyday wishes with emoji, shown in random order when you pick an effect yourself; a switch turns the emoji off.
- Added Off today: turn the festival effect off for one day only.
- The Festivals banner, the snow and the wishes now follow the keyboard theme.

## 🆕 What’s new in 1.0.1
- New optional switches: improved Telex (cc = ch, nn = ng, uu = ươ …), quick initial consonants (f = ph, j = gi, w = qu) and quick final consonants (h = nh, k = ch, g = ng).
- Fix: the stroke of d is taken at the start of a word, so duoc then d, w and j gives được.
- Fix: a tone now lands on the ư made by a lone w (twj → tự).
- Added 7 interface languages (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): 22 in total.
- Suggestion context now defaults to Advanced: next words are suggested after a space.
- Typing lessons no longer capitalize the first letter in the practice field.
- Phrase suggestions match both tone-mark styles (khoẻ and khỏe are the same word).
- Added dividers and side padding between suggestion cells in every theme.
- Added Suggestion context: Standard keeps the typed words in chat fields. Advanced adds next-word suggestions.
- Notes and shortcut dialogs now follow the TKey style.
- The plxt shortcut now replaces the word with Perplexity instead of appending it.
- Added 180 travel, hotel and dining phrases for suggestions.
- Added 97 healthcare, pharmacy and health service phrases for suggestions.
- Added 87 energy, environment and climate change phrases for suggestions.
- Added 187 IT, telecom and digitalization phrases for suggestions.
- Added 158 finance, banking and investment phrases for suggestions.
- Added 143 education, training and employment phrases for suggestions.
- Added 159 agriculture, rural development and fisheries phrases for suggestions.
- Added 269 medical, healthcare and health phrases for suggestions.
- Added 149 transport, freight and logistics phrases for suggestions.
- Added 156 energy, electricity and fuel phrases for suggestions.
- Added 196 environment, climate and ecology phrases for suggestions.
- Added 211 science, technology and engineering phrases for suggestions.
- Added 158 law, administration and procedure phrases for suggestions.
- Added 211 economy, finance and stock market phrases for suggestions.
- Added 324 education, school and study phrases for suggestions.
- Added 351 health, medical and disease phrases for suggestions.
- Added 448 food, travel and shopping phrases for suggestions.
- Added 395 sports, entertainment and games phrases for suggestions.
- Added 318 science, technology and AI phrases for suggestions.
- Added 1,146 Vietnamese-English mixed phrases for suggestions.
- Added 472 family, parenting and beauty phrases for suggestions.
- Added 336 culture, history, religion, economy and society phrases for suggestions.
- Added 413 administration, politics, diplomacy and military phrases for suggestions.
- Added 383 natural science phrases for suggestions.
- Added 827 agriculture, fisheries, environment and energy phrases for suggestions.
- Added 589 sports phrases for suggestions.
- Added 739 construction, architecture and interior phrases for suggestions.
- Added 832 travel, hotel, restaurant and cuisine phrases for suggestions.
- Added 794 education and training phrases for suggestions.
- Added 876 administration and public service phrases for suggestions.
- Added 1,036 office and HR phrases for suggestions.
- Added 1,300 everyday life and messaging phrases for suggestions.
- Added 916 marketing and communications phrases for suggestions.
- Added 1,106 information technology phrases for suggestions.
- Added 1,904 law and legal phrases for suggestions.
- Emoji hint now finds exact emoji names (for example "gấu"), plus 1,708 finance and economics phrases.
- Added 1,502 medical and health phrases for suggestions.
- Added 2,028 technical engineering and IT phrases for suggestions.
- Added 2,296 more common built-in phrases for suggestions.
- Phrase suggestions now prefer your own phrases, then built-in idioms, then dictionary words; long suggestions use the emoji slot when empty.
- Prioritize curated phrase suggestions, allow Vietnamese in web address fields, and highlight pressed keys.
- Suggestions respect the marks you typed: "chân" no longer suggests "chăng".
- Auto-capitalization, double-space period, English for web and email fields, key click sound.
- New Tone placement option: new style (hoà, thuý) or old style (hòa, thúy), as in Vikey
- New Restore keys when wrong option; Spell check renamed

## 📸 Screenshots

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex typing"><br><sub>Telex typing</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji in the strip"><br><sub>Emoji in the strip</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Emoji panel"><br><sub>Emoji panel</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notes"><br><sub>Notes</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Clipboard"><br><sub>Clipboard</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Shortcuts"><br><sub>Shortcuts</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Themes"><br><sub>Themes</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Tools"><br><sub>Tools</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Apps where TGKey is off"><br><sub>Apps where TGKey is off</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Language per app"><br><sub>Language per app</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Learn Vietnamese typing"><br><sub>Learn Vietnamese typing</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="One-handed mode: Left"><br><sub>One-handed mode: Left</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="One-handed mode: Right"><br><sub>One-handed mode: Right</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="About and recent changes"><br><sub>About and recent changes</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Quick keys"><br><sub>Quick keys</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Festivals"><br><sub>Festivals</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Effects and fireworks on festival days"><br><sub>Effects and fireworks on festival days</sub></td></tr>
</table>

## 🌐 22 interface languages

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Download and install

Download the APK from the Assets of the latest release on [Releases](https://github.com/tuannvbg/tgkey/releases). After installing, open your phone’s Settings, enable the TGKey keyboard and select it as your active keyboard.

## 🤝 TGKey and Vikey

- **Vikey** is designed and built by Tony Dinh, based on the open-source **OpenKey** project by Tuyen Mai.
- **TKey**, by Tuấn Nguyễn, grew out of Vikey. **TGKey** starts from an empty project: a small, readable Kotlin codebase where the typing engine, the suggestion strip and the settings are all written for this app alone. It is not affiliated with the Vikey authors.
- If you want the original app, use Vikey at [vikey.app](https://vikey.app).

## 🐞 Feedback and bug reports

Open [Issues](../../issues/new) on GitHub (a GitHub account is needed). Please include the version (shown at the bottom of the TGKey settings screen) and the steps to reproduce.

## 🙏 Credits and license

- Vikey, designed and built by Tony Dinh.
- OpenKey, by Tuyen Mai.
- TKey, by Tuấn Nguyễn (@tuannvbg): the source of many ideas, and of the idioms, emoji hints and several interface translations reused here.
- The source is under the **GPL-3.0** license; TGKey is also released under GPL-3.0. See the `LICENSE` file.
- Termux — created by Fredrik Fornwall, now maintained by Agnostic Apollo, Henrik Grimler and the Termux team: where TGKey is built and tested.
- GitHub and GitHub Actions, founded by Tom Preston-Werner, Chris Wanstrath, P. J. Hyett and Scott Chacon: source hosting, building and signing the release APKs.
- Some theme colour palettes are adapted from VietTelex by Phil Trinh (MIT license).

## 🔐 Official signature

All TGKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
