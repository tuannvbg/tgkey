# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · **🇵🇱 Polski** · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> W systemie Windows flagi mogą wyświetlać się jako litery (VN, GB). Napraw to za pomocą [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** to wietnamska klawiatura na Androida, napisana od zera w Kotlinie. Czerpie pomysły z [TKey](https://github.com/tuannvbg/tkey) autorstwa Tuấn Nguyễn, [Vikey](https://vikey.app) autorstwa Tony’ego Dinha i OpenKey autorstwa Tuyen Mai, a powstaje wspólnie z [Perplexity AI](https://www.perplexity.ai). Otwarte oprogramowanie na licencji GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=pl)

## ✨ Dodane funkcje

- **⌨️ Style pisania** — Telex, Telex Smart, VNI i Microsoft. Zmieniaj w ustawieniach; linia nad klawiaturą pokazuje włączony styl. Sprawdzanie sylab odrzuca kombinacje liter, które nie mogą być wietnamskie, więc poprawiasz mniej.
- **✍️ Wolne znaki** — Wpisuj znaki po literach: `thong`, potem `o` daje „thông“, `dang`, potem `d` daje „đang“, a całą literę można usunąć, aby pisać szybciej. `duoc` + `d` → `đuoc`.
- **🔤 Szybkie klawisze** — Ulepszony Telex: Podwójne klawisze na początku słowa: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Szybkie spółgłoski początkowe: Na początku słowa: f = ph, j = gi, w = qu. Przykład: was = quá. Tylko dla Telex. Szybkie spółgłoski końcowe: Po samogłosce: h = nh, k = ch, g = ng. Przykład: arh = ảnh.
- **😀 Emoji** — Emoji podpowiadane na pasku podczas pisania słowa („mưa” daje 🌧, „xe hơi” daje 🚗), pełny panel emoji z wyszukiwaniem i kategoriami oraz „Moje emoji” na własne pary słowo-emoji. Wybierz oryginalną siatkę Vikey lub duże emoji.
- **💬 Podpowiedzi fraz** — Zaraz po słowie pasek proponuje je razem ze słowem, które zwykle po nim występuje („bão” daje „bão táp”); dotknij, aby dodać oba. TGKey uczy się słów, których używasz najczęściej, tylko na twoim telefonie, i pomija pola haseł, adresów internetowych i e-maili. Możesz dodawać własne idiomy i frazy.
- **🔄 Automatyczne przełączanie angielski/wietnamski** — Wpisz angielskie słowo, a klawiatura pójdzie za tobą, po czym wróci do wietnamskiego. Pola adresu internetowego, e-maila i wyszukiwania w sieci zaczynają po angielsku i wracają do twojego języka po opuszczeniu pola.
- **📝 Notatki** — Zapisuj, przypinaj, szukaj, sortuj, wpisuj kilka notatek pod rząd, z ostrzeżeniem przy wyjściu bez zapisu.
- **📋 Historia schowka** — Ostatnio skopiowane rzeczy, gotowe do ponownego wklejenia. Dotknij gwiazdki, aby przypiąć element, i przytrzymaj, aby go usunąć.
- **⚡ Skróty** — Wpisz skrót i naciśnij spację, aby zastąpić go pełną frazą (na przykład `vn` zamienia się w „Việt Nam”); z przypinaniem, wyszukiwaniem, sortowaniem i usuwaniem z potwierdzeniem.
- **🎨 Motywy i rząd cyfr** — Jasny, ciemny, OLED, wysoki kontrast i więcej motywów kolorystycznych albo zgodnie z systemem. Opcjonalny rząd cyfr, rząd klawiszy programisty, regulowany rozmiar klawiszy i tryb jednej ręki.
- **🚫 Aplikacje, w których TGKey jest wyłączony** — W wybranych aplikacjach klawiatura wpisuje dokładnie to, co naciskasz: bez Telex, bez podpowiedzi, bez autokorekty. Dobre do Termux i gier.
- **🗣️ Język dla aplikacji** — Każda aplikacja może otwierać się po wietnamsku lub angielsku. Po wyjściu z aplikacji TGKey wraca do języka, którego używałeś.
- **🎓 Nauka pisania** — Ćwicz Telex, VNI lub Microsoft na 19 krótkich wierszach, a potem wypróbuj automatyczne zamykanie znaków w sali prób: 10 wierszy, wynik na 100 i szybkość pisania.
- **💾 Eksport i import** — Kopia zapasowa notatek, skrótów, zapamiętanych słów, twoich emoji i idiomów w pliku JSON; import łączy dane i pomija duplikaty.
- **🌐 22 języki interfejsu** — Ustawienia, panele klawiatury i lista zmian zależą od języka wybranego dla TGKey.
- **🎆 Święta** — Efekty i fajerwerki w dni świąteczne

## 🆕 Nowości w 1.0.4

- Nowość: efekty przycisku VI/EN, do wyboru 6 stylów (w tym losowy i wyłączony), pokazywane przy zmianie języka i przy automatycznym przełączaniu.
- Płaskie, jednokreskowe ikony paska narzędzi, rozmieszczone równomiernie, z nowymi przyciskami emoji i wklejania.
- Nowy przełącznik ukrywa klawisz emoji obok spacji, aby spacja była szersza; emoji nadal otworzysz z paska narzędzi.
- Rozwijany wiersz paska narzędzi z notatkami, motywem i ustawieniami.
- Telex: ponowne naciśnięcie klawisza znaku, aby go cofnąć, teraz zachowuje wpisane litery (aaa → aa, ddd → dd, keeep → keep).
- Ustawienia i wszystkie nowe teksty są teraz dostępne w 22 językach.
- Dodano automatyczne przełączanie angielski/wietnamski (domyślnie wyłączone): w trybie wietnamskim angielskie słowo przełącza klawiaturę na angielski. Gdy jest wyłączone, klawiatura nigdy nie przełącza się sama.
- Automatyczne przełączanie korzysta z listy angielskich słów z TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); słowo czytane jako sylaba wietnamska pozostaje wietnamskie.

## 📸 Zrzuty ekranu

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Pisanie Telex"><br><sub>Pisanie Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji na pasku"><br><sub>Emoji na pasku</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panel emoji"><br><sub>Panel emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notatki"><br><sub>Notatki</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Schowek"><br><sub>Schowek</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Skróty"><br><sub>Skróty</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Motywy"><br><sub>Motywy</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Narzędzia"><br><sub>Narzędzia</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Aplikacje, w których TGKey jest wyłączony"><br><sub>Aplikacje, w których TGKey jest wyłączony</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Język dla aplikacji"><br><sub>Język dla aplikacji</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Nauka pisania po wietnamsku"><br><sub>Nauka pisania po wietnamsku</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Tryb jednej ręki: lewa"><br><sub>Tryb jednej ręki: lewa</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Tryb jednej ręki: prawa"><br><sub>Tryb jednej ręki: prawa</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Informacje i ostatnie zmiany"><br><sub>Informacje i ostatnie zmiany</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Szybkie klawisze"><br><sub>Szybkie klawisze</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Święta"><br><sub>Święta</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Efekty i fajerwerki w dni świąteczne"><br><sub>Efekty i fajerwerki w dni świąteczne</sub></td></tr>
</table>

## 🌐 22 języki interfejsu

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Pobieranie i instalacja

Pobierz plik APK z sekcji Assets najnowszego wydania w [Releases](https://github.com/tuannvbg/tgkey/releases). Po instalacji otwórz Ustawienia telefonu, włącz klawiaturę TGKey i wybierz ją jako aktywną.

## 🤝 TGKey, TKey i Vikey

- Vikey, zaprojektowany i stworzony przez Tony’ego Dinha. OpenKey, autorstwa Tuyen Mai.
- **TKey** autorstwa Tuấn Nguyễn wyrósł z Vikey. **TGKey** zaczyna od pustego projektu: małego, czytelnego kodu w Kotlinie, w którym silnik pisania, pasek podpowiedzi i ustawienia są napisane tylko dla tej aplikacji. Nie jest powiązany z autorami Vikey.
- [vikey.app](https://vikey.app)

## 🐞 Opinie i zgłaszanie błędów

Otwórz [Issues](../../issues/new) na GitHubie (potrzebne jest konto GitHub). Podaj wersję (widoczną na dole ekranu ustawień TGKey) i kroki pozwalające odtworzyć problem.

## 🙏 Podziękowania i licencja

- Vikey, zaprojektowany i stworzony przez Tony’ego Dinha.
- OpenKey, autorstwa Tuyen Mai.
- TKey autorstwa Tuấn Nguyễn (@tuannvbg): źródło wielu pomysłów oraz idiomów, podpowiedzi emoji i kilku tłumaczeń interfejsu użytych tu ponownie.
- Kod źródłowy ma licencję **GPL-3.0**; TGKey również jest wydawany na licencji GPL-3.0. Zobacz plik `LICENSE`.
- Termux, stworzony przez Fredrika Fornwalla, a obecnie rozwijany przez Agnostic Apollo, Henrika Grimlera i zespół Termux: tu TGKey jest budowany i testowany.
- GitHub i GitHub Actions, założone przez Toma Preston-Wernera, Chrisa Wanstratha, P. J. Hyetta i Scotta Chacona: hosting kodu, budowanie i podpisywanie plików APK wydań.
- Niektóre palety kolorów motywów zaadaptowano z VietTelex autorstwa Phila Trinha (licencja MIT).

## 🔐 Oficjalny podpis

Wszystkie pliki APK TGKey publikowane w GitHub Releases są podpisane tym samym kluczem.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
