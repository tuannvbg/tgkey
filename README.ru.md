# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · **🇷🇺 Русский** · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> В Windows флаги могут отображаться буквами (VN, GB). Исправьте с помощью [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** — вьетнамская клавиатура для Android, написанная с нуля на Kotlin. Она берёт идеи из [TKey](https://github.com/tuannvbg/tkey) Tuấn Nguyễn, [Vikey](https://vikey.app) Tony Dinh и OpenKey Tuyen Mai и создаётся вместе с [Perplexity AI](https://www.perplexity.ai). Открытый код по лицензии GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=ru)

## ✨ Добавленные функции

- **⌨️ Способы ввода** — Telex, умный Telex, VNI и Microsoft. Переключайте в настройках; строка над клавиатурой показывает включённый способ. Проверка слогов отклоняет сочетания букв, которых не бывает во вьетнамском, поэтому исправлять приходится меньше.
- **😀 Эмодзи** — Эмодзи в строке подсказок при вводе слова ("mưa" даёт 🌧, "xe hơi" даёт 🚗), полная панель эмодзи с поиском и категориями и «Мои эмодзи» для ваших пар слово-эмодзи. Можно выбрать исходную сетку Vikey или крупные эмодзи.
- **💬 Подсказки фраз** — Сразу после слова строка предлагает его вместе с частым продолжением ("bão" даёт "bão táp"); нажмите, чтобы добавить оба. TGKey запоминает ваши частые слова только на телефоне и пропускает поля паролей, адресов и почты. Можно добавить свои идиомы и фразы.
- **🔄 Автопереключение английский/вьетнамский** — Наберите английское слово, и клавиатура последует за вами, а затем вернётся ко вьетнамскому. Поля веб-адреса, почты и веб-поиска начинаются с английского и возвращают ваш язык при выходе из поля.
- **📝 Заметки** — Сохранение, закрепление, поиск, сортировка, ввод нескольких заметок подряд, предупреждение при выходе без сохранения.
- **📋 История буфера обмена** — Последнее скопированное, готовое к повторной вставке. Нажмите на звёздочку, чтобы закрепить запись, и удерживайте, чтобы удалить.
- **⚡ Сокращения** — Введите сокращение и нажмите пробел, чтобы заменить его полной фразой (например, `vn` превращается в "Việt Nam"); есть закрепление, поиск, сортировка и удаление с подтверждением.
- **🎨 Темы и ряд цифр** — Светлая, тёмная, OLED, высокая контрастность и другие цветовые темы или по системе. По желанию ряд цифр, ряд клавиш для разработчиков, размер клавиш и режим одной руки.
- **🚫 Приложения без TGKey** — В выбранных приложениях клавиатура вводит ровно то, что вы нажали: без Telex, без подсказок, без автоисправления. Подходит для Termux и игр.
- **🗣️ Язык для каждого приложения** — Каждое приложение может открываться по-вьетнамски или по-английски. При выходе из приложения TGKey возвращает тот язык, которым вы пользовались.
- **🎓 Учимся печатать** — Тренируйте Telex, VNI или Microsoft на 19 коротких строках, затем попробуйте автозакрытие знаков в пробном зале: 10 строк, оценка из 100 и скорость печати.
- **💾 Экспорт и импорт** — Резервная копия заметок, сокращений, выученных слов, ваших эмодзи и идиом в файл JSON; импорт объединяет данные и пропускает дубликаты.
- **🌐 22 языка интерфейса** — Настройки, панели клавиатуры и заметки о сборке следуют языку, выбранному для TGKey.

## 🆕 Что нового в 1.0.1

- Добавлено 7 языков интерфейса (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): всего 22.
- Контекст подсказок теперь по умолчанию «Расширенный»: следующие слова предлагаются после пробела.
- Уроки ввода больше не ставят заглавную первую букву в поле для практики.
- Подсказки фраз учитывают оба стиля тоновых знаков (khoẻ и khỏe — одно и то же слово).
- Добавлены разделители и боковые отступы между ячейками подсказок во всех темах.

## 📸 Скриншоты

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Набор Telex"><br><sub>Набор Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Эмодзи в строке подсказок"><br><sub>Эмодзи в строке подсказок</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Панель эмодзи"><br><sub>Панель эмодзи</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Заметки"><br><sub>Заметки</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Буфер обмена"><br><sub>Буфер обмена</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Сокращения"><br><sub>Сокращения</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Темы"><br><sub>Темы</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Инструменты"><br><sub>Инструменты</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Приложения без TGKey"><br><sub>Приложения без TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Язык для каждого приложения"><br><sub>Язык для каждого приложения</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Учимся печатать по-вьетнамски"><br><sub>Учимся печатать по-вьетнамски</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Режим одной руки: Слева"><br><sub>Режим одной руки: Слева</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Режим одной руки: Справа"><br><sub>Режим одной руки: Справа</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="О приложении и последние изменения"><br><sub>О приложении и последние изменения</sub></td></tr>
</table>

## 🌐 22 языка интерфейса

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Скачать и установить

Скачайте APK из раздела Assets последнего релиза на странице [Releases](https://github.com/tuannvbg/tgkey/releases). После установки откройте «Настройки» телефона, включите клавиатуру TGKey и выберите её как текущую.

## 🤝 TGKey и Vikey

- **Vikey** разработан и создан Tony Dinh на основе проекта с открытым кодом **OpenKey** от Tuyen Mai.
- **TKey** Tuấn Nguyễn вырос из Vikey. **TGKey** начинается с пустого проекта: небольшого понятного кода на Kotlin, где движок набора, строка подсказок и настройки написаны только для этого приложения. Он не связан с авторами Vikey.
- Если вам нужно оригинальное приложение, используйте Vikey на [vikey.app](https://vikey.app).

## 🐞 Отзывы и сообщения об ошибках

Откройте [Issues](../../issues/new) на GitHub (нужна учётная запись GitHub). Укажите версию (она внизу экрана настроек TGKey) и шаги воспроизведения.

## 🙏 Благодарности и лицензия

- Vikey — разработан и создан Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey Tuấn Nguyễn (@tuannvbg): источник многих идей, а также идиом, подсказок эмодзи и нескольких переводов интерфейса, использованных здесь повторно.
- Исходный код распространяется по лицензии **GPL-3.0**; TGKey тоже выпускается по GPL-3.0. См. файл `LICENSE`.
- Termux — создан Fredrik Fornwall, сейчас поддерживается Agnostic Apollo, Henrik Grimler и командой Termux: здесь TGKey собирается и тестируется.
- GitHub и GitHub Actions, основанные Tom Preston-Werner, Chris Wanstrath, P. J. Hyett и Scott Chacon: хранение кода, сборка и подпись APK.
- Некоторые цветовые палитры тем адаптированы из VietTelex Phil Trinh (лицензия MIT).

## 🔐 Официальная подпись

Все APK TGKey, опубликованные в GitHub Releases, подписаны одним и тем же ключом.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
