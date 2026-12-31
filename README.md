# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · **🇬🇧 English** · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> On Windows the flags may show as letters (VN, GB). Fix it with [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** is a Vietnamese keyboard for Android, written from scratch in Kotlin. It takes ideas from [TKey](https://github.com/tuannvbg/tkey) by Tuấn Nguyễn, [Vikey](https://vikey.app) by Tony Dinh and OpenKey by Tuyen Mai, and it is built together with [Perplexity AI](https://www.perplexity.ai). Open source under the GPL-3.0 license.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=en)

## ✨ Added features

- **⌨️ Typing styles** — Telex, Smart Telex, VNI and Microsoft. Switch in settings; the line above the keyboard shows which style is on. A syllable check rejects letter combinations that cannot be Vietnamese, so you correct less.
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

## 🆕 What’s new in 1.0.4

- Added VI/EN button effects: choose from 6 styles (including random or off), shown when the language changes or switches automatically.
- Flat single-stroke toolbar icons, evenly spaced, with new Emoji and Paste buttons.
- New switch to hide the Emoji key next to the space bar so the space bar is wider; emoji still open from the toolbar.
- Expandable toolbar row with Notes, Theme and Settings.
- Telex: pressing a mark key again to undo it now keeps the letters you typed (aaa → aa, ddd → dd, keeep → keep).
- Settings and all new strings are now available in all 22 languages.
- Added Auto switch English/Vietnamese (off by default): in Vietnamese mode, an English word switches the keyboard to English. When it is off, the keyboard never switches by itself.
- Auto switch uses an English word list from TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); a word that reads as a Vietnamese syllable stays Vietnamese.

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
