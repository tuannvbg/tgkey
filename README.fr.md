# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · **🇫🇷 Français** · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Sous Windows, les drapeaux peuvent s’afficher sous forme de lettres (VN, GB). Corrigez cela avec [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** est un clavier vietnamien pour Android, écrit de zéro en Kotlin. Il reprend des idées de [TKey](https://github.com/tuannvbg/tkey) de Tuấn Nguyễn, de [Vikey](https://vikey.app) de Tony Dinh et d’OpenKey de Tuyen Mai, et il est construit avec [Perplexity AI](https://www.perplexity.ai). Open source sous licence GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=fr)

## ✨ Fonctions ajoutées

- **⌨️ Styles de saisie** — Telex, Telex intelligent, VNI et Microsoft. Changez dans les réglages ; la ligne au-dessus du clavier indique le style actif. Une vérification des syllabes rejette les combinaisons de lettres impossibles en vietnamien, pour moins de corrections.
- **✍️ Tons libres** — Tapez les tons après les lettres : `thong` puis `o` donne « thông », `dang` puis `d` donne « đang », et une lettre entière peut être effacée pour taper plus vite. `duoc` + `d` → `đuoc`.
- **🔤 Touches rapides** — Telex amélioré: Touches doublées en début de mot : cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Consonnes initiales rapides: En début de mot : f = ph, j = gi, w = qu. Exemple : was = quá. Telex uniquement. Consonnes finales rapides: Après une voyelle : h = nh, k = ch, g = ng. Exemple : arh = ảnh.
- **😀 Emoji** — Emoji suggérés dans la barre en tapant un mot ("mưa" donne 🌧, "xe hơi" donne 🚗), un panneau d’emoji complet avec recherche et catégories, et « Mes emoji » pour vos propres associations mot-emoji. Au choix : la grille d’origine de Vikey ou de grands emoji.
- **💬 Suggestions d’expressions** — Juste après un mot, la barre le propose avec le mot qui le suit souvent ("bão" donne "bão táp") ; touchez pour ajouter les deux. TGKey apprend les mots que vous utilisez le plus, uniquement sur votre téléphone, et ignore les champs de mot de passe, web et e-mail. Vous pouvez ajouter vos propres expressions.
- **🔄 Changement automatique anglais/vietnamien** — Tapez un mot anglais : le clavier vous suit, puis revient au vietnamien. Les champs d’adresse web, d’e-mail et de recherche web démarrent en anglais et reprennent votre langue quand vous les quittez.
- **📝 Notes** — Enregistrer, épingler, rechercher, trier, saisir plusieurs notes d’affilée, avertissement si vous quittez sans enregistrer.
- **📋 Historique du presse-papiers** — Les dernières choses copiées, prêtes à être recollées. Touchez l’étoile pour épingler un élément, appuyez longuement pour le supprimer.
- **⚡ Raccourcis** — Tapez une abréviation puis espace pour la remplacer par la phrase complète (par exemple `vn` devient "Việt Nam") ; avec épinglage, recherche, tri et suppression avec confirmation.
- **🎨 Thèmes et rangée de chiffres** — Clair, sombre, OLED, contraste élevé et d’autres thèmes de couleur, ou suivre le système. Rangée de chiffres, rangée de touches pour développeurs, taille des touches réglable et mode une main en option.
- **🚫 Applications sans TGKey** — Dans les applications que vous choisissez, le clavier saisit exactement les touches pressées : pas de Telex, pas de suggestions, pas de correction automatique. Idéal pour Termux ou les jeux.
- **🗣️ Langue par application** — Chaque application peut s’ouvrir en vietnamien ou en anglais. Quand vous la quittez, TGKey revient à la langue que vous utilisiez.
- **🎓 Apprendre à taper** — Entraînez-vous à Telex, VNI ou Microsoft avec 19 lignes courtes, puis essayez la fermeture auto des signes dans la salle d’essai : 10 lignes, un score sur 100 et votre vitesse de frappe.
- **💾 Export et import** — Sauvegardez notes, raccourcis, mots appris, vos emoji et vos expressions dans un fichier JSON ; l’import fusionne et ignore les doublons.
- **🌐 22 langues d’interface** — Les réglages, les panneaux du clavier et les notes de version suivent la langue choisie pour TGKey.
- **🎆 Fêtes** — Effets et feux d’artifice les jours de fête

## 🆕 Nouveautés de la version 1.0.4

- Nouveau : effets du bouton VI/EN, 6 styles au choix (dont aléatoire ou désactivé), affichés lors d’un changement de langue manuel ou automatique.
- Icônes plates à trait unique dans la barre d’outils, réparties régulièrement, avec de nouveaux boutons Emoji et Coller.
- Nouveau commutateur pour masquer la touche emoji à côté de la barre d’espace et l’élargir ; les emoji restent accessibles depuis la barre d’outils.
- Barre d’outils extensible avec Notes, Thème et Réglages.
- Telex : en réappuyant sur une touche de signe pour l’annuler, les lettres saisies sont désormais conservées (aaa → aa, ddd → dd, keeep → keep).
- Les réglages et tous les nouveaux textes sont disponibles en 22 langues.
- Ajout du changement automatique anglais/vietnamien (désactivé par défaut) : en mode vietnamien, un mot anglais fait passer le clavier en anglais. Désactivé, le clavier ne change jamais de lui-même.
- Le changement automatique utilise une liste de mots anglais de TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0) ; un mot qui se lit comme une syllabe vietnamienne reste en vietnamien.

## 📸 Captures d’écran

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Saisie Telex"><br><sub>Saisie Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji dans la barre"><br><sub>Emoji dans la barre</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panneau d’emoji"><br><sub>Panneau d’emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notes"><br><sub>Notes</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Presse-papiers"><br><sub>Presse-papiers</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Raccourcis"><br><sub>Raccourcis</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Thèmes"><br><sub>Thèmes</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Outils"><br><sub>Outils</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Applications sans TGKey"><br><sub>Applications sans TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Langue par application"><br><sub>Langue par application</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Apprendre à taper en vietnamien"><br><sub>Apprendre à taper en vietnamien</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Mode une main: Gauche"><br><sub>Mode une main: Gauche</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Mode une main: Droite"><br><sub>Mode une main: Droite</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="À propos et dernières modifications"><br><sub>À propos et dernières modifications</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Touches rapides"><br><sub>Touches rapides</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Fêtes"><br><sub>Fêtes</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Effets et feux d’artifice les jours de fête"><br><sub>Effets et feux d’artifice les jours de fête</sub></td></tr>
</table>

## 🌐 22 langues d’interface

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Téléchargement et installation

Téléchargez l’APK dans les Assets de la dernière version sur [Releases](https://github.com/tuannvbg/tgkey/releases). Après l’installation, ouvrez les Réglages du téléphone, activez le clavier TGKey et choisissez-le comme clavier actif.

## 🤝 TGKey et Vikey

- **Vikey** est conçu et développé par Tony Dinh, à partir du projet open source **OpenKey** de Tuyen Mai.
- **TKey**, de Tuấn Nguyễn, est issu de Vikey. **TGKey** part d’un projet vide : une petite base de code Kotlin lisible où le moteur de saisie, la barre de suggestions et les réglages sont écrits pour cette seule application. Il n’est pas affilié aux auteurs de Vikey.
- Si vous voulez l’application d’origine, utilisez Vikey sur [vikey.app](https://vikey.app).

## 🐞 Retours et signalement de bugs

Ouvrez une [Issue](../../issues/new) sur GitHub (un compte GitHub est nécessaire). Indiquez la version (affichée en bas de l’écran des réglages de TGKey) et les étapes pour reproduire.

## 🙏 Crédits et licence

- Vikey, conçu et développé par Tony Dinh.
- OpenKey, par Tuyen Mai.
- TKey, de Tuấn Nguyễn (@tuannvbg) : source de nombreuses idées, ainsi que des idiomes, des indices d’emoji et de plusieurs traductions d’interface réutilisés ici.
- Le code source est sous licence **GPL-3.0** ; TGKey est aussi publié sous GPL-3.0. Voir le fichier `LICENSE`.
- Termux — créé par Fredrik Fornwall, maintenu aujourd'hui par Agnostic Apollo, Henrik Grimler et l'équipe Termux : là où TGKey est compilé et testé.
- GitHub et GitHub Actions, fondés par Tom Preston-Werner, Chris Wanstrath, P. J. Hyett et Scott Chacon : hébergement du code, compilation et signature des APK.
- Certaines palettes de couleurs des thèmes sont adaptées de VietTelex de Phil Trinh (licence MIT).

## 🔐 Signature officielle

Tous les APK TGKey publiés sur GitHub Releases sont signés avec la même clé.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
