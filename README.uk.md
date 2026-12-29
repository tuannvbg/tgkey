# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · **🇺🇦 Українська** · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> У Windows прапори можуть відображатися літерами (VN, GB). Виправте це за допомогою [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** — в’єтнамська клавіатура для Android, написана з нуля на Kotlin. Вона бере ідеї з [TKey](https://github.com/tuannvbg/tkey) Tuấn Nguyễn, [Vikey](https://vikey.app) Tony Dinh та OpenKey Tuyen Mai і створюється разом із [Perplexity AI](https://www.perplexity.ai). Відкритий код за ліцензією GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=uk)

## ✨ Додані функції

- **⌨️ Способи введення** — Telex, розумний Telex, VNI та Microsoft. Перемикайте в налаштуваннях; рядок над клавіатурою показує ввімкнений спосіб. Перевірка складів відхиляє поєднання літер, яких не буває в’єтнамською, тож виправляти доводиться менше.
- **😀 Емодзі** — Емодзі в рядку підказок під час набору слова ("mưa" дає 🌧, "xe hơi" дає 🚗), повна панель емодзі з пошуком і категоріями та «Мої емодзі» для ваших пар слово-емодзі. Можна вибрати початкову сітку Vikey або великі емодзі.
- **💬 Підказки фраз** — Одразу після слова рядок пропонує його разом зі словом, що часто йде далі ("bão" дає "bão táp"); торкніться, щоб додати обидва. TGKey запам’ятовує ваші найчастіші слова лише на телефоні й пропускає поля паролів, веб-адрес і пошти. Можна додати власні ідіоми та фрази.
- **🔄 Автоперемикання англійська/в’єтнамська** — Наберіть англійське слово, і клавіатура піде за вами, а потім повернеться до в’єтнамської. Поля веб-адреси, пошти та вебпошуку починаються з англійської й повертають вашу мову, коли ви залишаєте поле.
- **📝 Нотатки** — Збереження, закріплення, пошук, сортування, введення кількох нотаток поспіль, попередження при виході без збереження.
- **📋 Історія буфера обміну** — Останнє скопійоване, готове до повторного вставлення. Торкніться зірочки, щоб закріпити запис, і утримуйте, щоб видалити.
- **⚡ Скорочення** — Введіть скорочення й натисніть пробіл, щоб замінити його повною фразою (наприклад, `vn` стає "Việt Nam"); є закріплення, пошук, сортування та видалення з підтвердженням.
- **🎨 Теми та ряд цифр** — Світла, темна, OLED, висока контрастність та інші кольорові теми або за системою. За бажанням ряд цифр, ряд клавіш для розробників, розмір клавіш і режим однією рукою.
- **🚫 Застосунки без TGKey** — У вибраних застосунках клавіатура вводить рівно те, що ви натискаєте: без Telex, без підказок, без автовиправлення. Добре для Termux чи ігор.
- **🗣️ Мова для кожного застосунку** — Кожен застосунок може відкриватися в’єтнамською або англійською. Коли ви виходите із застосунку, TGKey повертає мову, якою ви користувалися.
- **🎓 Вчимося друкувати** — Тренуйте Telex, VNI або Microsoft на 19 коротких рядках, а потім спробуйте автозакриття знаків у пробній залі: 10 рядків, оцінка зі 100 і швидкість друку.
- **💾 Експорт та імпорт** — Резервна копія нотаток, скорочень, вивчених слів, ваших емодзі й ідіом у файл JSON; імпорт об’єднує дані та пропускає дублікати.
- **🌐 22 мови інтерфейсу** — Налаштування, панелі клавіатури та нотатки про збірку відповідають мові, яку ви обрали для TGKey.

## 🆕 Що нового в 1.0.1

- Додано 7 мов інтерфейсу (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): разом 22.
- Контекст підказок тепер за промовчанням «Розширений»: наступні слова пропонуються після пробілу.
- Уроки введення більше не ставлять велику першу літеру в полі для практики.
- Підказки фраз враховують обидва стилі тонових знаків (khoẻ і khỏe — одне й те саме слово).
- Додано роздільники та бічні відступи між комірками підказок в усіх темах.

## 📸 Знімки екрана

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Набір Telex"><br><sub>Набір Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Емодзі в рядку підказок"><br><sub>Емодзі в рядку підказок</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Панель емодзі"><br><sub>Панель емодзі</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Нотатки"><br><sub>Нотатки</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Буфер обміну"><br><sub>Буфер обміну</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Скорочення"><br><sub>Скорочення</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Теми"><br><sub>Теми</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Інструменти"><br><sub>Інструменти</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Застосунки без TGKey"><br><sub>Застосунки без TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Мова для кожного застосунку"><br><sub>Мова для кожного застосунку</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Вчимося друкувати по-в’єтнамськи"><br><sub>Вчимося друкувати по-в’єтнамськи</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Режим однією рукою: Ліворуч"><br><sub>Режим однією рукою: Ліворуч</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Режим однією рукою: Праворуч"><br><sub>Режим однією рукою: Праворуч</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Про застосунок і останні зміни"><br><sub>Про застосунок і останні зміни</sub></td></tr>
</table>

## 🌐 22 мови інтерфейсу

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Завантаження та встановлення

Завантажте APK із розділу Assets останнього релізу на сторінці [Releases](https://github.com/tuannvbg/tgkey/releases). Після встановлення відкрийте «Налаштування» телефона, увімкніть клавіатуру TGKey і виберіть її поточною.

## 🤝 TGKey і Vikey

- **Vikey** розроблений і створений Tony Dinh на основі проєкту з відкритим кодом **OpenKey** від Tuyen Mai.
- **TKey** Tuấn Nguyễn виріс із Vikey. **TGKey** починається з порожнього проєкту: невеликого зрозумілого коду на Kotlin, де рушій набору, рядок підказок і налаштування написані лише для цього застосунку. Він не пов’язаний з авторами Vikey.
- Якщо вам потрібен оригінальний застосунок, користуйтеся Vikey на [vikey.app](https://vikey.app).

## 🐞 Відгуки та повідомлення про помилки

Створіть [Issue](../../issues/new) на GitHub (потрібен обліковий запис GitHub). Вкажіть версію (внизу екрана налаштувань TGKey) і кроки відтворення.

## 🙏 Подяки та ліцензія

- Vikey — розроблений і створений Tony Dinh.
- OpenKey — Tuyen Mai.
- TKey Tuấn Nguyễn (@tuannvbg): джерело багатьох ідей, а також ідіом, підказок емодзі та кількох перекладів інтерфейсу, використаних тут повторно.
- Вихідний код поширюється за ліцензією **GPL-3.0**; TGKey також випускається за GPL-3.0. Див. файл `LICENSE`.
- Termux — створений Fredrik Fornwall, нині підтримується Agnostic Apollo, Henrik Grimler і командою Termux: тут TGKey збирають і тестують.
- GitHub і GitHub Actions, засновані Tom Preston-Werner, Chris Wanstrath, P. J. Hyett і Scott Chacon: зберігання коду, збірка та підпис APK.
- Деякі кольорові палітри тем адаптовано з VietTelex Phil Trinh (ліцензія MIT).

## 🔐 Офіційний підпис

Усі APK TGKey, опубліковані в GitHub Releases, підписані одним і тим самим ключем.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
