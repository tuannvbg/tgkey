# TGKey

**TGKey** is a Vietnamese keyboard for Android, written from scratch in Kotlin. It takes ideas from [TKey](https://github.com/tuannvbg/tkey) by Tuấn Nguyễn, [Vikey](https://vikey.app) by Tony Dinh and OpenKey by Tuyen Mai, and it is built together with [Perplexity AI](https://www.perplexity.ai).

TGKey is open source under the GPL-3.0 license.

## Why another Vietnamese keyboard

TKey grew out of Vikey and keeps Vikey's typing engine. TGKey starts from an empty project instead: a small, readable Kotlin codebase where the typing engine, the suggestion strip and the settings screen are all written for this app alone. The goal is a keyboard that is easy to read, easy to test and easy to change.

## Made with Perplexity AI

TGKey is vibe-coded. The ideas, the rules of Vietnamese typing and every test on a real device came from a human; the code was written together with Perplexity AI. The person building still tests everything and takes responsibility for the result.

## Features

| Feature | Description |
|---|---|
| ⌨️ Typing styles | Telex, Telex Smart, VNI and Microsoft. Switch in settings and the strip shows which style is on. |
| ✅ Syllable check | The engine rejects letter combinations that cannot be a Vietnamese syllable, so you type less and correct less. |
| 💬 Phrase suggestions | After a word, the strip offers the words that usually follow it. Two modes: Standard keeps the strip short, Advanced suggests the next word right after a space. Matching ignores how tone marks are placed, so `khoẻ` and `khỏe` are the same word. |
| 🌐 English detection | Type an English word and the keyboard follows you, then comes back to Vietnamese. In web address, email and web search fields it starts in English and returns to your language when you leave the field. |
| 🔤 Marks and capitals | `ie` becomes `iê`, `ye` becomes `yê`, `uou` becomes `ươu` on their own. The first letter of a sentence is capitalized, except in the practice field of typing lessons. |
| 📝 Notes | Write, edit and keep short notes inside the keyboard. |
| 📋 Clipboard | The last things you copied, ready to paste again. Long-press to delete. |
| ⚡ Shortcuts | One entry per line as `keyword=text`; type the keyword and press space to expand it. |
| 🎨 Themes and keys | Light, dark, blue or follow the system. Key click sound and vibration, each with its own switch. |
| ␣ Small touches | Double-tap space for a period and a space. A thin line above the strip shows the typing style and whether auto-close marks is on. |
| 🌍 15 interface languages | The settings screen and the keyboard panels follow the language you pick. |

## Interface languages

Vietnamese and English are complete. The other thirteen are translated for the main settings and about screens: 中文, Русский, Français, Deutsch, Українська, Čeština, 日本語, 한국어, ខ្មែរ, ລາວ, हिन्दी, தமிழ், Беларуская.

Pick the language in **Keyboard settings › Interface language**.

## Download and install

Download the APK from the Assets of the latest release on [Releases](../../releases). After installing, open your phone's Settings, enable the TGKey keyboard and select it as your active keyboard.

## Feedback and bug reports

Open [Issues](../../issues/new) on GitHub. Please include the version, shown at the bottom of the TGKey settings screen, and the steps to reproduce.

## Credits and license

- TKey, by Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)): the source of many ideas, and of the idioms, emoji hints and several interface translations reused here.
- Vikey, designed and built by Tony Dinh.
- OpenKey, by Tuyen Mai.
- TGKey: written from scratch in Kotlin, together with Perplexity AI.
- The source is under the **GPL-3.0** license; TGKey is released under GPL-3.0 as well. See the `LICENSE` file.

## Official signature

All TGKey APKs published on GitHub Releases are signed with the same key.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
