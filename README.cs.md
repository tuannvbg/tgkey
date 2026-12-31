# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · **🇨🇿 Čeština** · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Ve Windows se vlajky mohou zobrazit jako písmena (VN, GB). Opravte to pomocí [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** je vietnamská klávesnice pro Android napsaná od nuly v Kotlinu. Přebírá nápady z [TKey](https://github.com/tuannvbg/tkey) od Tuấn Nguyễn, [Vikey](https://vikey.app) od Tony Dinha a OpenKey od Tuyen Mai a vzniká společně s [Perplexity AI](https://www.perplexity.ai). Open source pod licencí GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=cs)

## ✨ Přidané funkce

- **⌨️ Styly psaní** — Telex, chytrý Telex, VNI a Microsoft. Přepínáte v nastavení; řádek nad klávesnicí ukazuje aktivní styl. Kontrola slabik odmítne kombinace písmen, které nemohou být vietnamsky, takže opravujete méně.
- **✍️ Volné znaky** — Pište znaménka po písmenech: `thong` a pak `o` dá „thông“, `dang` a pak `d` dá „đang“, a celé písmeno lze smazat, abyste psali rychleji. `duoc` + `d` → `đuoc`.
- **🔤 Rychlé klávesy** — Vylepšený Telex: Zdvojené klávesy na začátku slova: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Rychlé počáteční souhlásky: Na začátku slova: f = ph, j = gi, w = qu. Příklad: was = quá. Jen pro Telex. Rychlé koncové souhlásky: Po samohlásce: h = nh, k = ch, g = ng. Příklad: arh = ảnh.
- **😀 Emoji** — Emoji navržená v liště při psaní slova ("mưa" dá 🌧, "xe hơi" dá 🚗), úplný panel emoji s vyhledáváním a kategoriemi a „Moje emoji“ pro vlastní dvojice slovo-emoji. Na výběr je původní mřížka Vikey nebo velká emoji.
- **💬 Návrhy frází** — Hned po slově lišta nabídne slovo spolu s tím, které často následuje ("bão" dá "bão táp"); klepnutím přidáte obě. TGKey se učí nejčastější slova jen ve vašem telefonu a přeskakuje pole hesel, webu a e-mailu. Můžete přidat vlastní rčení a fráze.
- **🔄 Automatické přepínání angličtina/vietnamština** — Napíšete anglické slovo a klávesnice vás následuje a pak se vrátí k vietnamštině. Pole pro webové adresy, e-maily a webové vyhledávání začínají angličtinou a po opuštění pole se vrátí k vašemu jazyku.
- **📝 Poznámky** — Ukládání, připnutí, hledání, řazení, zadání více poznámek za sebou, upozornění při odchodu bez uložení.
- **📋 Historie schránky** — Poslední zkopírované věci připravené k opětovnému vložení. Klepnutím na hvězdičku položku připnete, dlouhým stisknutím ji smažete.
- **⚡ Zkratky** — Napište zkratku a stiskněte mezerník, aby se nahradila celou frází (například `vn` se změní na "Việt Nam"); s připnutím, hledáním, řazením a mazáním s potvrzením.
- **🎨 Motivy a číselná řada** — Světlý, tmavý, OLED, vysoký kontrast a další barevné motivy, nebo podle systému. Volitelně řada číslic, řada kláves pro vývojáře, nastavitelná velikost kláves a režim jedné ruky.
- **🚫 Aplikace bez TGKey** — V aplikacích, které vyberete, klávesnice píše přesně to, co stisknete: bez Telexu, bez návrhů, bez automatických oprav. Hodí se pro Termux nebo hry.
- **🗣️ Jazyk podle aplikace** — Každá aplikace se může otevřít ve vietnamštině nebo angličtině. Po opuštění aplikace se TGKey vrátí k jazyku, který jste používali.
- **🎓 Učení psaní** — Procvičujte Telex, VNI nebo Microsoft na 19 krátkých řádcích a pak vyzkoušejte automatické uzavírání značek ve zkušební místnosti: 10 řádků, skóre ze 100 a rychlost psaní.
- **💾 Export a import** — Zálohujte poznámky, zkratky, naučená slova, svá emoji a rčení do souboru JSON; import data sloučí a přeskočí duplicity.
- **🌐 22 jazyků rozhraní** — Nastavení, panely klávesnice a poznámky k sestavení se řídí jazykem, který pro TGKey vyberete.
- **🎆 Svátky** — Efekty a ohňostroj ve svátečních dnech

## 🆕 Co je nového v 1.0.4

- Nově: efekty tlačítka VI/EN, na výběr 6 stylů (včetně náhodného a vypnutého), zobrazují se při změně jazyka i při automatickém přepnutí.
- Ploché jednočárové ikony na panelu nástrojů, rovnoměrně rozmístěné, s novými tlačítky Emoji a Vložit.
- Nový přepínač skryje klávesu emoji vedle mezerníku, aby byl mezerník širší; emoji lze dál otevřít z panelu nástrojů.
- Rozbalovací řádek panelu nástrojů s poznámkami, motivem a nastavením.
- Telex: opětovné stisknutí klávesy znaménka pro zrušení nyní zachová napsaná písmena (aaa → aa, ddd → dd, keeep → keep).
- Nastavení a všechny nové texty jsou nyní k dispozici ve 22 jazycích.
- Přidáno automatické přepínání angličtina/vietnamština (ve výchozím stavu vypnuto): ve vietnamském režimu anglické slovo přepne klávesnici do angličtiny. Když je vypnuto, klávesnice se nikdy nepřepne sama.
- Automatické přepínání používá seznam anglických slov z TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); slovo, které lze číst jako vietnamskou slabiku, zůstane vietnamské.

## 📸 Snímky obrazovky

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Psaní Telex"><br><sub>Psaní Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji v liště"><br><sub>Emoji v liště</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panel emoji"><br><sub>Panel emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Poznámky"><br><sub>Poznámky</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Schránka"><br><sub>Schránka</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Zkratky"><br><sub>Zkratky</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Motivy"><br><sub>Motivy</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Nástroje"><br><sub>Nástroje</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Aplikace bez TGKey"><br><sub>Aplikace bez TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Jazyk podle aplikace"><br><sub>Jazyk podle aplikace</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Učení vietnamského psaní"><br><sub>Učení vietnamského psaní</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Režim jedné ruky: Vlevo"><br><sub>Režim jedné ruky: Vlevo</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Režim jedné ruky: Vpravo"><br><sub>Režim jedné ruky: Vpravo</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="O aplikaci a poslední změny"><br><sub>O aplikaci a poslední změny</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Rychlé klávesy"><br><sub>Rychlé klávesy</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Svátky"><br><sub>Svátky</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Efekty a ohňostroj ve svátečních dnech"><br><sub>Efekty a ohňostroj ve svátečních dnech</sub></td></tr>
</table>

## 🌐 22 jazyků rozhraní

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Stažení a instalace

Stáhněte APK z Assets nejnovějšího vydání na stránce [Releases](https://github.com/tuannvbg/tgkey/releases). Po instalaci otevřete Nastavení telefonu, zapněte klávesnici TGKey a vyberte ji jako aktivní.

## 🤝 TGKey a Vikey

- **Vikey** navrhl a vytvořil Tony Dinh na základě open-source projektu **OpenKey** od Tuyen Mai.
- **TKey** od Tuấn Nguyễn vyrostl z Vikey. **TGKey** začíná od prázdného projektu: malého čitelného kódu v Kotlinu, kde jsou psací engine, řádek návrhů i nastavení napsány jen pro tuto aplikaci. S autory Vikey nijak nesouvisí.
- Pokud chcete původní aplikaci, použijte Vikey na [vikey.app](https://vikey.app).

## 🐞 Zpětná vazba a hlášení chyb

Otevřete [Issue](../../issues/new) na GitHubu (je potřeba účet GitHub). Uveďte verzi (je dole na obrazovce nastavení TGKey) a kroky k reprodukci.

## 🙏 Poděkování a licence

- Vikey, navrhl a vytvořil Tony Dinh.
- OpenKey, autor Tuyen Mai.
- TKey od Tuấn Nguyễn (@tuannvbg): zdroj mnoha nápadů a také rčení, nápověd emoji a několika překladů rozhraní, které se zde znovu používají.
- Zdrojový kód je pod licencí **GPL-3.0**; TGKey je také vydáván pod GPL-3.0. Viz soubor `LICENSE`.
- Termux — vytvořil Fredrik Fornwall, dnes jej spravují Agnostic Apollo, Henrik Grimler a tým Termux: zde se TGKey sestavuje a testuje.
- GitHub a GitHub Actions, které založili Tom Preston-Werner, Chris Wanstrath, P. J. Hyett a Scott Chacon: hostování kódu, sestavení a podepisování APK.
- Některé barevné palety motivů jsou převzaty z VietTelex od Phil Trinh (licence MIT).

## 🔐 Oficiální podpis

Všechna APK TGKey zveřejněná na GitHub Releases jsou podepsána stejným klíčem.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
