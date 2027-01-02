# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · **🇵🇱 Polski** · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> W systemie Windows flagi mogą wyświetlać się jako litery (VN, GB). Napraw to za pomocą [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** to wietnamska klawiatura na Androida, napisana od zera w Kotlinie. Czerpie pomysły z [TKey](https://github.com/tuannvbg/tkey) autorstwa Tuấn Nguyễn, [Vikey](https://vikey.app) autorstwa Tony’ego Dinha i OpenKey autorstwa Tuyen Mai, a powstaje wspólnie z [Perplexity AI](https://www.perplexity.ai). Otwarte oprogramowanie na licencji GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=pl)

## ✨ Dodane funkcje

- **⌨️ Style pisania** — Telex, Telex Smart, VNI i Microsoft. Zmieniaj w ustawieniach; linia nad klawiaturą pokazuje włączony styl. Sprawdzanie sylab odrzuca kombinacje liter, które nie mogą być wietnamskie, więc poprawiasz mniej.
- **🔀 Pisanie hybrydowe i nauka na klawiszach** — Telex + VNI i Telex + Microsoft pozwalają wpisywać znaki literami lub cyframi w jednym słowie, bez przełączania trybu. Włącz małe znaki na klawiszach, by uczyć się metody wpisywania prosto na klawiaturze.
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

## 🆕 Nowości w 1.0.7
- Dwie nowe metody hybrydowe: Telex + VNI i Telex + Microsoft. W jednym słowie znaki można wpisywać literami lub cyframi, bez przełączania trybu.
- Ucz się metody wpisywania na samych klawiszach: po włączeniu „Pokaż małe znaki na klawiszach” każdy klawisz pokazuje swój znak w rogu (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: rząd cyfr pojawia się sam ze znakiem na każdej cyfrze).
- Microsoft i Telex + Microsoft: klawisze przecinka i kropki stają się [ (ư) i ] (ơ) z małą podpowiedzią; przytrzymaj klawisz, aby wpisać przecinek lub kropkę.
- Swobodne stawianie znaków działa teraz także w VNI i metodach hybrydowych.
- Lista metod wpisywania pokazuje pełne nazwy (Telex + VNI, Telex + Microsoft) zamiast krótkich kodów. Po przełączeniu na wietnamski przycisk VI pokazuje Tiếng Việt; nowa opcja pokazuje zamiast tego nazwę metody.
- Nowe efekty pisania na pasku podpowiedzi: słupki muzyczne, fala, lustro i świecące kropki, 4 palety kolorów. Domyślnie wyłączone.
- Odczucie pisania: wybierz jeden z 5 poziomów wibracji, by reakcja klawiszy była lżejsza lub mocniejsza.
- Reakcja spacji: wibracja, dźwięk lub oba, 12 wbudowanych dźwięków, osobno dla wietnamskiego i angielskiego. Domyślnie wyłączona.
- Przytrzymaj spację i przesuń w bok, aby przesunąć kursor, albo w górę i w dół, aby zmienić wiersz w polach wielowierszowych. Można wyłączyć.
- Przesuń w lewo po klawiszu usuwania, aby usunąć całe słowo.
- Skróty mogą używać {date}, {time} i {clip}, które po rozwinięciu zamieniają się w dzisiejszą datę, godzinę i zawartość schowka.
- Podpowiedzi daty: wpisz hôm nay, ngày mai lub hôm qua, a pasek zaproponuje pełną datę z dniem tygodnia.
- Ukryte słowa: wypisz słowa, których nigdy nie chcesz widzieć w podpowiedziach.
- Zmiana motywu według godziny: wybierz motyw nocny i godziny, a klawiatura zmieni się sama.

## 🆕 Nowości w 1.0.6
- Poprawka pisania: download i doww wychodzą teraz poprawnie, a d w słowach z obcymi literami nie zamienia się już w đ.

## 🆕 Nowości w 1.0.5
- Dodano CleverType, nowy styl paska podpowiedzi: przycisk menu zmienia się w przycisk skrzynki z narzędziami i otwiera menu z ikoną dla każdej czynności.
- Menu CleverType zawiera Zaznacz wszystko, Wytnij, Kopiuj i Wklej dla pola tekstowego, w którym piszesz.
- Język interfejsu można zmienić prosto z klawiatury: menu wyświetla wszystkie języki, a bieżący jest oznaczony znacznikiem wyboru.
- Rozmiar klawiatury (Mały, Domyślny lub Duży) wybierzesz w menu; zmiana działa od razu.
- Naprawiono: litera d na początku angielskich słów (dropdown) nie zamienia się już w đ, a wietnamskie słowa, takie jak đang, trường i đi, wpisuje się jak dotąd.
- Etykieta spacji: wybierz TGKey, Vietnamese lub Spacja (razem z English); etykieta zmienia się od razu po zmianie ustawienia.
- Naprawiono automatyczne wielkie litery w zwykłych polach czatu, takich jak Dola AI, więc zdania typu „Em ơi“ zaczynają się teraz wielką literą.

## 🆕 Nowości w 1.0.4
- Nowość: efekty przycisku VI/EN, do wyboru 6 stylów (w tym losowy i wyłączony), pokazywane przy zmianie języka i przy automatycznym przełączaniu.
- Płaskie, jednokreskowe ikony paska narzędzi, rozmieszczone równomiernie, z nowymi przyciskami emoji i wklejania.
- Nowy przełącznik ukrywa klawisz emoji obok spacji, aby spacja była szersza; emoji nadal otworzysz z paska narzędzi.
- Rozwijany wiersz paska narzędzi z notatkami, motywem i ustawieniami.
- Telex: ponowne naciśnięcie klawisza znaku, aby go cofnąć, teraz zachowuje wpisane litery (aaa → aa, ddd → dd, keeep → keep).
- Ustawienia i wszystkie nowe teksty są teraz dostępne w 22 językach.

## 🆕 Nowości w 1.0.3
- Dodano automatyczne przełączanie angielski/wietnamski (domyślnie wyłączone): w trybie wietnamskim angielskie słowo przełącza klawiaturę na angielski. Gdy jest wyłączone, klawiatura nigdy nie przełącza się sama.
- Automatyczne przełączanie korzysta z listy angielskich słów z TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); słowo czytane jako sylaba wietnamska pozostaje wietnamskie.

## 🆕 Nowości w 1.0.2
- Dodano święta: śnieg, płatki, konfetti i fajerwerki w 18 dniach świątecznych (kalendarz słoneczny i księżycowy) z życzeniami w 22 językach.
- Święta są na karcie Narzędzia: wybierz Według świąt, Wyłączone lub własny efekt, styl fajerwerków i włączaj każde święto osobno.
- Dodano codzienne życzenia z emoji: pojawiają się w losowej kolejności, gdy sam wybierzesz efekt; emoji można wyłączyć.
- Dodano Wyłącz na dziś: wyłącza efekt świąteczny tylko na jeden dzień.
- Baner Święta, śnieg i życzenia pasują teraz do motywu klawiatury.

## 🆕 Nowości w 1.0.1
- Nowe opcjonalne przełączniki: ulepszony Telex (cc = ch, nn = ng, uu = ươ …), szybkie spółgłoski początkowe (f = ph, j = gi, w = qu) i końcowe (h = nh, k = ch, g = ng).
- Poprawka: kreska przy d jest przyjmowana na początku słowa, więc duoc, potem d, w, j daje được.
- Poprawka: znaki tonalne działają teraz na ư utworzone przez pojedyncze w (twj → tự).
- Dodano 7 języków interfejsu (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): łącznie 22.
- Kontekst podpowiedzi jest teraz domyślnie Zaawansowany: następne słowa są podpowiadane po spacji.
- Lekcje pisania nie zamieniają już pierwszej litery na wielką w polu ćwiczeń.
- Podpowiedzi fraz rozpoznają oba style znaków tonów (khoẻ i khỏe to to samo słowo).
- Dodano separatory i odstępy boczne między komórkami podpowiedzi we wszystkich motywach.
- Dodano Kontekst podpowiedzi: Standardowy zachowuje wpisane słowa w polach czatu. Zaawansowany dodaje podpowiedzi następnego słowa.
- Okna notatek i skrótów mają teraz styl TKey.
- Skrót plxt zastępuje teraz słowo wyrazem Perplexity zamiast go dopisywać.
- Dodano 180 fraz o podróżach, hotelach i gastronomii do podpowiedzi.
- Dodano 97 fraz o opiece zdrowotnej, aptekach i usługach zdrowotnych do podpowiedzi.
- Dodano 87 fraz o energii, środowisku i zmianach klimatu do podpowiedzi.
- Dodano 187 fraz o IT, telekomunikacji i cyfryzacji do podpowiedzi.
- Dodano 158 fraz o finansach, bankowości i inwestycjach do podpowiedzi.
- Dodano 143 fraz o edukacji, szkoleniach i zatrudnieniu do podpowiedzi.
- Dodano 159 fraz o rolnictwie, rozwoju wsi i rybołówstwie do podpowiedzi.
- Dodano 269 fraz o medycynie, opiece zdrowotnej i zdrowiu do podpowiedzi.
- Dodano 149 fraz o transporcie, przewozie towarów i logistyce do podpowiedzi.
- Dodano 156 fraz o energii, elektryczności i paliwach do podpowiedzi.
- Dodano 196 fraz o środowisku, klimacie i ekologii do podpowiedzi.
- Dodano 211 fraz o nauce, technologii i inżynierii do podpowiedzi.
- Dodano 158 fraz o prawie, administracji i procedurach do podpowiedzi.
- Dodano 211 fraz o gospodarce, finansach i giełdzie do podpowiedzi.
- Dodano 324 fraz o edukacji, szkole i nauce do podpowiedzi.
- Dodano 351 fraz o zdrowiu, medycynie i chorobach do podpowiedzi.
- Dodano 448 fraz o jedzeniu, podróżach i zakupach do podpowiedzi.
- Dodano 395 fraz o sporcie, rozrywce i grach do podpowiedzi.
- Dodano 318 fraz o nauce, technologii i AI do podpowiedzi.
- Dodano 1146 mieszanych fraz wietnamsko-angielskich do podpowiedzi.
- Dodano 472 fraz o rodzinie, wychowaniu dzieci i urodzie do podpowiedzi.
- Dodano 336 fraz o kulturze, historii, religii, gospodarce i społeczeństwie do podpowiedzi.
- Dodano 413 fraz o administracji, polityce, dyplomacji i wojsku do podpowiedzi.
- Dodano 383 fraz o naukach przyrodniczych do podpowiedzi.
- Dodano 827 fraz o rolnictwie, rybołówstwie, środowisku i energii do podpowiedzi.
- Dodano 589 fraz o sporcie do podpowiedzi.
- Dodano 739 fraz o budownictwie, architekturze i wnętrzach do podpowiedzi.
- Dodano 832 fraz o podróżach, hotelach, restauracjach i kuchni do podpowiedzi.
- Dodano 794 fraz o edukacji i szkoleniach do podpowiedzi.
- Dodano 876 fraz o administracji i służbie publicznej do podpowiedzi.
- Dodano 1036 fraz o pracy biurowej i HR do podpowiedzi.
- Dodano 1300 fraz o życiu codziennym i komunikatorach do podpowiedzi.
- Dodano 916 fraz o marketingu i komunikacji do podpowiedzi.
- Dodano 1106 fraz o technologiach informatycznych do podpowiedzi.
- Dodano 1904 fraz o prawie i kwestiach prawnych do podpowiedzi.
- Podpowiedź emoji znajduje teraz dokładne nazwy emoji (na przykład „gấu”), a także 1708 fraz o finansach i ekonomii.
- Dodano 1502 fraz medycznych i zdrowotnych do podpowiedzi.
- Dodano 2028 fraz o inżynierii technicznej i IT do podpowiedzi.
- Dodano 2296 kolejnych popularnych wbudowanych fraz do podpowiedzi.
- Podpowiedzi fraz najpierw wybierają twoje własne frazy, potem wbudowane idiomy, a na końcu słowa ze słownika; długie podpowiedzi zajmują miejsce emoji, gdy jest puste.
- Wyróżniono wyselekcjonowane podpowiedzi fraz, dopuszczono wietnamski w polach adresu internetowego i podświetlono naciśnięte klawisze.
- Podpowiedzi uwzględniają wpisane znaki: „chân” nie podpowiada już „chăng”.
- Automatyczne wielkie litery, kropka po podwójnej spacji, angielski w polach internetowych i e-mail, dźwięk klawiszy.
- Nowa opcja Położenie tonu: nowy styl (hoà, thuý) lub stary styl (hòa, thúy), jak w Vikey
- Nowa opcja Przywracaj klawisze przy błędzie; Sprawdzanie pisowni zmieniło nazwę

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
