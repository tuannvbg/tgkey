# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · **🇧🇾 Беларуская** · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> У Windows сцягі могуць паказвацца літарамі (VN, GB). Выпраўце гэта з дапамогай [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** — в’етнамская клавіятура для Android, напісаная з нуля на Kotlin. Яна бярэ ідэі з [TKey](https://github.com/tuannvbg/tkey) Tuấn Nguyễn, [Vikey](https://vikey.app) Tony Dinh і OpenKey Tuyen Mai і ствараецца разам з [Perplexity AI](https://www.perplexity.ai). Адкрыты код пад ліцэнзіяй GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=be)

## ✨ Дададзеныя функцыі

- **⌨️ Спосабы ўводу** — Telex, разумны Telex, VNI і Microsoft. Пераключайце ў наладах; радок над клавіятурай паказвае ўключаны спосаб. Праверка складоў адхіляе спалучэнні літар, якіх не бывае ў в’етнамскай, таму выпраўляць даводзіцца менш.
- **😀 Эмодзі** — Эмодзі ў стужцы падказак падчас набору слова ("mưa" дае 🌧, "xe hơi" дае 🚗), поўная панэль эмодзі з пошукам і катэгорыямі і «Мае эмодзі» для вашых пар слова-эмодзі. Можна выбраць зыходную сетку Vikey або буйныя эмодзі.
- **💬 Падказкі фраз** — Адразу пасля слова стужка прапануе яго разам са словам, што часта ідзе следам ("bão" дае "bão táp"); націсніце, каб дадаць абодва. TGKey запамінае вашы найчасцейшыя словы толькі на тэлефоне і прапускае палі пароляў, вэб-адрасоў і пошты. Можна дадаць уласныя ідыёмы і фразы.
- **🔄 Аўтапераключэнне англійская/в’етнамская** — Набярыце англійскае слова, і клавіятура пойдзе за вамі, а потым вернецца да в’етнамскай. Палі вэб-адраса, пошты і вэб-пошуку пачынаюцца з англійскай і вяртаюць вашу мову, калі вы пакідаеце поле.
- **📝 Нататкі** — Захаванне, замацаванне, пошук, сартаванне, увод некалькіх нататак запар, папярэджанне пры выхадзе без захавання.
- **📋 Гісторыя буфера абмену** — Апошняе скапіраванае, гатовае да паўторнай устаўкі. Націсніце на зорачку, каб замацаваць запіс, і ўтрымлівайце, каб выдаліць.
- **⚡ Ярлыкі** — Набярыце скарачэнне і націсніце прабел, каб замяніць яго поўнай фразай (напрыклад, `vn` становіцца "Việt Nam"); ёсць замацаванне, пошук, сартаванне і выдаленне з пацвярджэннем.
- **🎨 Тэмы і рад лічбаў** — Светлая, цёмная, OLED, высокая кантрастнасць і іншыя каляровыя тэмы або па сістэме. Па жаданні рад лічбаў, рад клавіш для распрацоўшчыкаў, памер клавіш і рэжым адной рукі.
- **🚫 Праграмы без TGKey** — У абраных праграмах клавіятура набірае роўна тое, што вы націскаеце: без Telex, без падказак, без аўтавыпраўлення. Добра для Termux або гульняў.
- **🗣️ Мова для кожнай праграмы** — Кожная праграма можа адкрывацца па-в’етнамску або па-англійску. Калі вы выходзіце з праграмы, TGKey вяртае мову, якой вы карысталіся.
- **🎓 Вучымся друкаваць** — Трэніруйце Telex, VNI або Microsoft на 19 кароткіх радках, а потым паспрабуйце аўтазакрыццё знакаў у пробным пакоі: 10 радкоў, ацэнка са 100 і хуткасць друку.
- **💾 Экспарт і імпарт** — Рэзервовая копія нататак, ярлыкоў, вывучаных слоў, вашых эмодзі і ідыём у файл JSON; імпарт аб’ядноўвае і прапускае паўторы.
- **🌐 22 мовы інтэрфейсу** — Налады, панэлі клавіятуры і нататкі пра зборку адпавядаюць мове, якую вы абралі для TGKey.

## 🆕 Што новага ў 1.0.1

- Дададзена 7 моў інтэрфейсу (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): усяго 22.
- Кантэкст падказак цяпер па змаўчанні «Пашыраны»: наступныя словы прапануюцца пасля прабелу.
- Урокі ўводу больш не ставяць вялікай першую літару ў полі для практыкі.
- Падказкі фраз улічваюць абодва стылі танальных знакаў (khoẻ і khỏe — адно і тое ж слова).
- Дададзены раздзяляльнікі і бакавыя водступы паміж ячэйкамі падказак ва ўсіх тэмах.

## 📸 Здымкі экрана

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Набор Telex"><br><sub>Набор Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Эмодзі ў стужцы падказак"><br><sub>Эмодзі ў стужцы падказак</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Панэль эмодзі"><br><sub>Панэль эмодзі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Нататкі"><br><sub>Нататкі</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Буфер абмену"><br><sub>Буфер абмену</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Ярлыкі"><br><sub>Ярлыкі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Тэмы"><br><sub>Тэмы</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Інструменты"><br><sub>Інструменты</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Праграмы без TGKey"><br><sub>Праграмы без TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Мова для кожнай праграмы"><br><sub>Мова для кожнай праграмы</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Вучымся друкаваць па-в’етнамску"><br><sub>Вучымся друкаваць па-в’етнамску</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Рэжым адной рукі: Злева"><br><sub>Рэжым адной рукі: Злева</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Рэжым адной рукі: Справа"><br><sub>Рэжым адной рукі: Справа</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Пра праграму і апошнія змены"><br><sub>Пра праграму і апошнія змены</sub></td></tr>
</table>

## 🌐 22 мовы інтэрфейсу

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Спампаваць і ўсталяваць

Спампуйце APK з раздзела Assets апошняга рэлізу на старонцы [Releases](https://github.com/tuannvbg/tgkey/releases). Пасля ўсталёўкі адкрыйце «Налады» тэлефона, уключыце клавіятуру TGKey і выберыце яе бягучай.

## 🤝 TGKey і Vikey

- **Vikey** распрацаваны і створаны Tony Dinh на аснове праекта з адкрытым кодам **OpenKey** ад Tuyen Mai.
- **TKey** Tuấn Nguyễn вырас з Vikey. **TGKey** пачынаецца з пустога праекта: невялікага зразумелага кода на Kotlin, дзе рухавік набору, радок падказак і налады напісаны толькі для гэтай праграмы. Ён не звязаны з аўтарамі Vikey.
- Калі вам патрэбна арыгінальная праграма, карыстайцеся Vikey на [vikey.app](https://vikey.app).

## 🐞 Водгукі і паведамленні пра памылкі

Стварыце [Issue](../../issues/new) на GitHub (патрэбны ўліковы запіс GitHub). Пазначце версію (унізе экрана налад TGKey) і крокі для паўтарэння.

## 🙏 Падзякі і ліцэнзія

- Vikey — распрацаваны і створаны Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey Tuấn Nguyễn (@tuannvbg): крыніца многіх ідэй, а таксама ідыём, падказак эмодзі і некалькіх перакладаў інтэрфейсу, выкарыстаных тут паўторна.
- Зыходны код распаўсюджваецца па ліцэнзіі **GPL-3.0**; TGKey таксама выпускаецца па GPL-3.0. Гл. файл `LICENSE`.
- Termux — створаны Fredrik Fornwall, цяпер падтрымліваецца Agnostic Apollo, Henrik Grimler і камандай Termux: тут TGKey збіраюць і тэстуюць.
- GitHub і GitHub Actions, заснаваныя Tom Preston-Werner, Chris Wanstrath, P. J. Hyett і Scott Chacon: захоўванне коду, зборка і подпіс APK.
- Некаторыя каляровыя палітры тэм адаптаваны з VietTelex Phil Trinh (ліцэнзія MIT).

## 🔐 Афіцыйны подпіс

Усе APK TGKey, апублікаваныя ў GitHub Releases, падпісаны адным і тым жа ключом.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
