# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · **🇩🇪 Deutsch** · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Unter Windows werden Flaggen evtl. als Buchstaben (VN, GB) angezeigt. Behebe das mit [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** ist eine vietnamesische Tastatur für Android, von Grund auf in Kotlin geschrieben. Sie übernimmt Ideen von [TKey](https://github.com/tuannvbg/tkey) von Tuấn Nguyễn, [Vikey](https://vikey.app) von Tony Dinh und OpenKey von Tuyen Mai und entsteht gemeinsam mit [Perplexity AI](https://www.perplexity.ai). Open Source unter der GPL-3.0-Lizenz.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=de)

## ✨ Neue Funktionen

- **⌨️ Eingabestile** — Telex, Smart Telex, VNI und Microsoft. Wechsle in den Einstellungen; die Zeile über der Tastatur zeigt den aktiven Stil. Eine Silbenprüfung lehnt Buchstabenfolgen ab, die kein Vietnamesisch sein können, damit du weniger korrigierst.
- **🔀 Mischmethoden und Lernen auf den Tasten** — Telex + VNI und Telex + Microsoft erlauben Töne mit Buchstaben oder Zahlen im selben Wort, ohne Moduswechsel. Mit kleinen Zeichen auf den Tasten lernst du eine Tippmethode direkt auf der Tastatur.
- **✍️ Freie Zeichen** — Tonzeichen kommen nach den Buchstaben: `thong` dann `o` ergibt „thông“, `dang` dann `d` ergibt „đang“, und ein ganzer Buchstabe lässt sich löschen, um schneller zu tippen. `duoc` + `d` → `đuoc`.
- **🔤 Schnelltasten** — Verbessertes Telex: Doppelte Tasten am Wortanfang: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Schnelle Anfangskonsonanten: Am Wortanfang: f = ph, j = gi, w = qu. Beispiel: was = quá. Nur mit Telex. Schnelle Endkonsonanten: Nach einem Vokal: h = nh, k = ch, g = ng. Beispiel: arh = ảnh.
- **😀 Emoji** — Emoji-Vorschläge in der Leiste beim Tippen eines Wortes ("mưa" ergibt 🌧, "xe hơi" ergibt 🚗), ein vollständiges Emoji-Panel mit Suche und Kategorien und „Meine Emoji“ für eigene Wort-Emoji-Paare. Wahlweise Vikeys Original-Raster oder große Emoji.
- **💬 Phrasenvorschläge** — Direkt nach einem Wort bietet die Leiste es mit dem häufig folgenden Wort an ("bão" ergibt "bão táp"); tippe, um beide zu übernehmen. TGKey lernt deine häufigsten Wörter nur auf deinem Telefon und überspringt Passwort-, Web- und E-Mail-Felder. Eigene Redewendungen und Phrasen sind möglich.
- **🔄 Automatischer Wechsel Englisch/Vietnamesisch** — Tippe ein englisches Wort, und die Tastatur folgt dir und kehrt danach zum Vietnamesischen zurück. Felder für Webadressen, E-Mail und Websuche starten auf Englisch und gehen beim Verlassen zu deiner Sprache zurück.
- **📝 Notizen** — Speichern, anheften, suchen, sortieren, mehrere Notizen hintereinander eingeben, Warnung beim Verlassen ohne Speichern.
- **📋 Zwischenablage-Verlauf** — Das zuletzt Kopierte, bereit zum erneuten Einfügen. Tippe auf den Stern, um einen Eintrag anzuheften, und halte gedrückt, um ihn zu löschen.
- **⚡ Kürzel** — Kürzel eintippen und Leertaste drücken, um es durch die volle Phrase zu ersetzen (z. B. wird `vn` zu "Việt Nam"); mit Anheften, Suche, Sortierung und Löschen mit Bestätigung.
- **🎨 Designs und Zahlenreihe** — Hell, dunkel, OLED, hoher Kontrast und weitere Farbdesigns oder dem System folgen. Optional Zahlenreihe, Entwickler-Tastenreihe, einstellbare Tastengröße und Einhandmodus.
- **🚫 Apps ohne TGKey** — In den Apps, die du auswählst, tippt die Tastatur genau das, was du drückst: kein Telex, keine Vorschläge, keine Autokorrektur. Gut für Termux oder Spiele.
- **🗣️ Sprache pro App** — Jede App kann auf Vietnamesisch oder Englisch starten. Wenn du die App verlässt, kehrt TGKey zu der Sprache zurück, die du zuvor genutzt hast.
- **🎓 Tippen lernen** — Übe Telex, VNI oder Microsoft mit 19 kurzen Zeilen und probiere dann „Zeichen automatisch schließen“ in der Probierstube aus: 10 Zeilen, eine Punktzahl von 100 und deine Tippgeschwindigkeit.
- **💾 Export und Import** — Sichere Notizen, Kürzel, gelernte Wörter, deine Emoji und Redewendungen in einer JSON-Datei; der Import führt zusammen und überspringt Duplikate.
- **🌐 22 Oberflächensprachen** — Einstellungen, Tastatur-Panels und Build-Notizen folgen der Sprache, die du für TGKey wählst.
- **🎆 Feiertage** — Effekte und Feuerwerk an Festtagen

## 🆕 Was ist neu in 1.0.7
- Zwei neue Mischmethoden: Telex + VNI und Telex + Microsoft. Töne lassen sich im selben Wort mit Buchstaben oder Zahlen tippen, ohne den Modus zu wechseln.
- Eine Tippmethode an den Tasten lernen: Mit „Kleine Zeichen auf Tasten zeigen“ zeigt jede Taste ihr Zeichen in der Ecke (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: Die Zahlenreihe erscheint automatisch mit dem Zeichen auf jeder Zahl).
- Microsoft und Telex + Microsoft: Die Tasten für Komma und Punkt werden zu [ (ư) und ] (ơ) mit kleinem Hinweis; Taste gedrückt halten für Komma oder Punkt.
- Freie Zeichenplatzierung funktioniert jetzt auch bei VNI und den Mischmethoden.
- Die Liste der Tippmethoden zeigt volle Namen (Telex + VNI, Telex + Microsoft) statt Kürzel. Beim Wechsel zu Vietnamesisch zeigt die VI-Taste „Tiếng Việt“; eine neue Option zeigt stattdessen den Namen der Tippmethode.
- Neue Tippeffekte in der Vorschlagsleiste: Musikbalken, Welle, Spiegel und leuchtende Punkte mit 4 Farbpaletten. Standardmäßig aus.
- Tippgefühl: Wähle eine von 5 Vibrationsstufen für leichteres oder stärkeres Tastenfeedback.
- Leertasten-Feedback: Vibration, Ton oder beides, mit 12 eingebauten Tönen, getrennt für Vietnamesisch und Englisch wählbar. Standardmäßig aus.
- Leertaste gedrückt halten und seitlich wischen bewegt den Cursor, nach oben oder unten wechselt die Zeile in mehrzeiligen Feldern. Abschaltbar.
- Auf der Löschtaste nach links wischen löscht ein ganzes Wort.
- Kürzel können {date}, {time} und {clip} nutzen; beim Erweitern werden das heutige Datum, die Uhrzeit und deine Zwischenablage eingesetzt.
- Datumshinweise: Tippe hôm nay, ngày mai oder hôm qua, und die Vorschlagsleiste bietet das volle Datum mit Wochentag an.
- Ausgeblendete Wörter: Liste Wörter auf, die du nie in den Vorschlägen sehen willst.
- Design nach Tageszeit wechseln: Wähle ein Nachtdesign und die Uhrzeiten, die Tastatur wechselt von selbst.

## 🆕 Was ist neu in 1.0.6
- Tippfehler behoben: download und doww werden jetzt richtig geschrieben, und ein d in Wörtern mit fremden Buchstaben wird nicht mehr zu đ.

## 🆕 Was ist neu in 1.0.5
- CleverType hinzugefügt, ein neuer Stil der Vorschlagsleiste: Die Menütaste wird zur Werkzeugkasten-Taste und öffnet ein Menü mit einem Symbol für jede Aktion.
- Das CleverType-Menü bietet Alles auswählen, Ausschneiden, Kopieren und Einfügen für das Textfeld, in dem Sie tippen.
- Die Oberflächensprache lässt sich direkt auf der Tastatur wechseln: Das Menü listet alle Sprachen auf, die aktuelle ist mit einem Häkchen markiert.
- Die Tastaturgröße (Klein, Standard oder Groß) wählen Sie im Menü; sie gilt sofort.
- Behoben: Ein d am Anfang englischer Wörter (dropdown) wird nicht mehr zu đ, vietnamesische Wörter wie đang, trường und đi lassen sich weiter normal tippen.
- Leertasten-Beschriftung: Wählen Sie TGKey, Vietnamese oder Leertaste (jeweils mit English); die Beschriftung ändert sich sofort nach der Umstellung.
- Behoben: Die automatische Großschreibung funktioniert jetzt in normalen Chatfeldern wie Dola AI, Sätze wie „Em ơi“ beginnen also mit Großbuchstaben.

## 🆕 Was ist neu in 1.0.4
- Neu: Effekte für die VI/EN-Taste – 6 Stile zur Auswahl (auch zufällig oder aus), sichtbar beim Sprachwechsel und beim automatischen Wechsel.
- Flache Einzelstrich-Symbole in der Werkzeugleiste, gleichmäßig verteilt, mit neuen Tasten für Emoji und Einfügen.
- Neuer Schalter blendet die Emoji-Taste neben der Leertaste aus, damit die Leertaste breiter wird; Emojis öffnen sich weiter über die Werkzeugleiste.
- Ausklappbare Werkzeugleiste mit Notizen, Design und Einstellungen.
- Telex: Erneutes Drücken einer Zeichentaste zum Rückgängigmachen behält jetzt die getippten Buchstaben (aaa → aa, ddd → dd, keeep → keep).
- Einstellungen und alle neuen Texte gibt es jetzt in 22 Sprachen.

## 🆕 Was ist neu in 1.0.3
- Automatischer Wechsel Englisch/Vietnamesisch hinzugefügt (standardmäßig aus): Im vietnamesischen Modus schaltet ein englisches Wort die Tastatur auf Englisch. Ist er aus, wechselt die Tastatur nie von selbst.
- Der automatische Wechsel nutzt eine englische Wortliste von TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); ein Wort, das sich als vietnamesische Silbe lesen lässt, bleibt vietnamesisch.

## 🆕 Was ist neu in 1.0.2
- Feiertage hinzugefügt: Schnee, Blütenblätter, Konfetti und Feuerwerk an 18 Festtagen (Sonnen- und Mondkalender) mit Grüßen in 22 Sprachen.
- Feiertage im Tab Werkzeuge: Nach Feiertag, Aus oder einen eigenen Effekt wählen, den Feuerwerksstil festlegen und jeden Feiertag einzeln ein- oder ausschalten.
- Alltagswünsche mit Emoji hinzugefügt: Sie erscheinen in zufälliger Reihenfolge, wenn Sie selbst einen Effekt wählen; die Emoji lassen sich abschalten.
- Heute aus hinzugefügt: Den Festtagseffekt nur für einen Tag ausschalten.
- Banner, Schnee und Wünsche der Feiertage passen sich jetzt dem Tastaturdesign an.

## 🆕 Was ist neu in 1.0.1
- Neue optionale Schalter: verbessertes Telex (cc = ch, nn = ng, uu = ươ …), schnelle Anfangskonsonanten (f = ph, j = gi, w = qu) und schnelle Endkonsonanten (h = nh, k = ch, g = ng).
- Behoben: Der Strich beim d wird am Wortanfang übernommen, duoc und dann d, w, j ergibt được.
- Behoben: Tonzeichen werden jetzt auf das ư gesetzt, das ein einzelnes w erzeugt (twj → tự).
- 7 Oberflächensprachen hinzugefügt (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): insgesamt 22.
- Der Vorschlagskontext ist jetzt standardmäßig „Erweitert“: Nächste Wörter werden nach einem Leerzeichen vorgeschlagen.
- Tippübungen schreiben den ersten Buchstaben im Übungsfeld nicht mehr groß.
- Phrasenvorschläge erkennen beide Tonzeichen-Stile (khoẻ und khỏe sind dasselbe Wort).
- Trennlinien und seitlicher Abstand zwischen den Vorschlagsfeldern in jedem Design hinzugefügt.
- Vorschlagskontext hinzugefügt: „Standard“ behält die getippten Wörter in Chatfeldern. „Erweitert“ schlägt zusätzlich das nächste Wort vor.
- Die Dialoge für Notizen und Kürzel folgen jetzt dem TKey-Stil.
- Das Kürzel plxt ersetzt das Wort jetzt durch Perplexity, statt es anzuhängen.
- 180 Phrasen zu Reisen, Hotel und Gastronomie für Vorschläge hinzugefügt.
- 97 Phrasen zu Gesundheitswesen, Apotheke und Gesundheitsdienste für Vorschläge hinzugefügt.
- 87 Phrasen zu Energie, Umwelt und Klimawandel für Vorschläge hinzugefügt.
- 187 Phrasen zu IT, Telekommunikation und Digitalisierung für Vorschläge hinzugefügt.
- 158 Phrasen zu Finanzen, Bankwesen und Geldanlage für Vorschläge hinzugefügt.
- 143 Phrasen zu Bildung, Ausbildung und Beschäftigung für Vorschläge hinzugefügt.
- 159 Phrasen zu Landwirtschaft, ländliche Entwicklung und Fischerei für Vorschläge hinzugefügt.
- 269 Phrasen zu Medizin, Gesundheitsversorgung und Gesundheit für Vorschläge hinzugefügt.
- 149 Phrasen zu Verkehr, Fracht und Logistik für Vorschläge hinzugefügt.
- 156 Phrasen zu Energie, Strom und Kraftstoffe für Vorschläge hinzugefügt.
- 196 Phrasen zu Umwelt, Klima und Ökologie für Vorschläge hinzugefügt.
- 211 Phrasen zu Wissenschaft, Technik und Ingenieurwesen für Vorschläge hinzugefügt.
- 158 Phrasen zu Recht, Verwaltung und Verfahren für Vorschläge hinzugefügt.
- 211 Phrasen zu Wirtschaft, Finanzen und Börse für Vorschläge hinzugefügt.
- 324 Phrasen zu Bildung, Schule und Studium für Vorschläge hinzugefügt.
- 351 Phrasen zu Gesundheit, Medizin und Krankheiten für Vorschläge hinzugefügt.
- 448 Phrasen zu Essen, Reisen und Einkaufen für Vorschläge hinzugefügt.
- 395 Phrasen zu Sport, Unterhaltung und Spiele für Vorschläge hinzugefügt.
- 318 Phrasen zu Wissenschaft, Technologie und KI für Vorschläge hinzugefügt.
- 1.146 gemischte vietnamesisch-englische Phrasen für Vorschläge hinzugefügt.
- 472 Phrasen zu Familie, Erziehung und Schönheit für Vorschläge hinzugefügt.
- 336 Phrasen zu Kultur, Geschichte, Religion, Wirtschaft und Gesellschaft für Vorschläge hinzugefügt.
- 413 Phrasen zu Verwaltung, Politik, Diplomatie und Militär für Vorschläge hinzugefügt.
- 383 Phrasen zu Naturwissenschaften für Vorschläge hinzugefügt.
- 827 Phrasen zu Landwirtschaft, Fischerei, Umwelt und Energie für Vorschläge hinzugefügt.
- 589 Phrasen zu Sport für Vorschläge hinzugefügt.
- 739 Phrasen zu Bau, Architektur und Innenausbau für Vorschläge hinzugefügt.
- 832 Phrasen zu Reisen, Hotel, Restaurant und Küche für Vorschläge hinzugefügt.
- 794 Phrasen zu Bildung und Ausbildung für Vorschläge hinzugefügt.
- 876 Phrasen zu Verwaltung und öffentlichen Dienst für Vorschläge hinzugefügt.
- 1.036 Phrasen zu Büro und Personalwesen für Vorschläge hinzugefügt.
- 1.300 Phrasen zu Alltag und Nachrichten für Vorschläge hinzugefügt.
- 916 Phrasen zu Marketing und Kommunikation für Vorschläge hinzugefügt.
- 1.106 Phrasen zu Informationstechnik für Vorschläge hinzugefügt.
- 1.904 Phrasen zu Recht und Rechtswesen für Vorschläge hinzugefügt.
- Der Emoji-Hinweis findet jetzt exakte Emoji-Namen (zum Beispiel „gấu“), dazu 1.708 Phrasen zu Finanzen und Volkswirtschaft.
- 1.502 Phrasen zu Medizin und Gesundheit für Vorschläge hinzugefügt.
- 2.028 Phrasen zu Technik, Ingenieurwesen und IT für Vorschläge hinzugefügt.
- 2.296 weitere gängige integrierte Phrasen für Vorschläge hinzugefügt.
- Phrasenvorschläge bevorzugen jetzt Ihre eigenen Phrasen, dann integrierte Redewendungen, dann Wörterbuchwörter; lange Vorschläge nutzen das Emoji-Feld, wenn es leer ist.
- Kuratierte Phrasenvorschläge haben Vorrang, Vietnamesisch ist in Webadressfeldern erlaubt, und gedrückte Tasten werden hervorgehoben.
- Vorschläge respektieren die getippten Zeichen: „chân“ schlägt nicht mehr „chăng“ vor.
- Automatische Großschreibung, Punkt per doppeltem Leerzeichen, Englisch für Web- und E-Mail-Felder, Tastenklick-Ton.
- Neue Option „Position des Tonzeichens“: neuer Stil (hoà, thuý) oder alter Stil (hòa, thúy), wie in Vikey
- Neue Option „Tasten zurücksetzen, wenn falsch“; „Rechtschreibprüfung“ umbenannt

## 📸 Screenshots

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex-Eingabe"><br><sub>Telex-Eingabe</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji in der Leiste"><br><sub>Emoji in der Leiste</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Emoji-Panel"><br><sub>Emoji-Panel</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notizen"><br><sub>Notizen</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Zwischenablage"><br><sub>Zwischenablage</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Kürzel"><br><sub>Kürzel</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Designs"><br><sub>Designs</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Extras"><br><sub>Extras</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Apps ohne TGKey"><br><sub>Apps ohne TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Sprache pro App"><br><sub>Sprache pro App</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Vietnamesisch tippen lernen"><br><sub>Vietnamesisch tippen lernen</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Einhandmodus: Links"><br><sub>Einhandmodus: Links</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Einhandmodus: Rechts"><br><sub>Einhandmodus: Rechts</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Info und letzte Änderungen"><br><sub>Info und letzte Änderungen</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Schnelltasten"><br><sub>Schnelltasten</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Feiertage"><br><sub>Feiertage</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Effekte und Feuerwerk an Festtagen"><br><sub>Effekte und Feuerwerk an Festtagen</sub></td></tr>
</table>

## 🌐 22 Oberflächensprachen

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Download und Installation

Lade die APK aus den Assets der neuesten Version unter [Releases](https://github.com/tuannvbg/tgkey/releases) herunter. Öffne nach der Installation die Einstellungen deines Telefons, aktiviere die TGKey-Tastatur und wähle sie als aktive Tastatur.

## 🤝 TGKey und Vikey

- **Vikey** wurde von Tony Dinh entworfen und entwickelt, auf Basis des Open-Source-Projekts **OpenKey** von Tuyen Mai.
- **TKey** von Tuấn Nguyễn entstand aus Vikey. **TGKey** beginnt mit einem leeren Projekt: einer kleinen, gut lesbaren Kotlin-Codebasis, in der Eingabe-Engine, Vorschlagsleiste und Einstellungen allein für diese App geschrieben sind. Es steht in keiner Verbindung zu den Vikey-Autoren.
- Wenn du die Original-App möchtest, nutze Vikey auf [vikey.app](https://vikey.app).

## 🐞 Feedback und Fehlerberichte

Öffne ein [Issue](../../issues/new) auf GitHub (ein GitHub-Konto ist nötig). Gib bitte die Version (unten in den TGKey-Einstellungen) und die Schritte zur Reproduktion an.

## 🙏 Danksagungen und Lizenz

- Vikey, entworfen und entwickelt von Tony Dinh.
- OpenKey, von Tuyen Mai.
- TKey von Tuấn Nguyễn (@tuannvbg): Quelle vieler Ideen sowie der hier wiederverwendeten Redewendungen, Emoji-Hinweise und mehrerer Oberflächenübersetzungen.
- Der Quellcode steht unter der **GPL-3.0**-Lizenz; TGKey erscheint ebenfalls unter GPL-3.0. Siehe die Datei `LICENSE`.
- Termux — von Fredrik Fornwall ins Leben gerufen, heute von Agnostic Apollo, Henrik Grimler und dem Termux-Team gepflegt: hier wird TGKey gebaut und getestet.
- GitHub und GitHub Actions, gegründet von Tom Preston-Werner, Chris Wanstrath, P. J. Hyett und Scott Chacon: Quellcode-Hosting, Bauen und Signieren der APKs.
- Einige Farbpaletten der Designs sind von VietTelex von Phil Trinh übernommen (MIT-Lizenz).

## 🔐 Offizielle Signatur

Alle auf GitHub Releases veröffentlichten TGKey-APKs sind mit demselben Schlüssel signiert.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
