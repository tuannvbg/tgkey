# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · **🇫🇷 Français** · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Sous Windows, les drapeaux peuvent s’afficher sous forme de lettres (VN, GB). Corrigez cela avec [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** est un clavier vietnamien pour Android, écrit de zéro en Kotlin. Il reprend des idées de [TKey](https://github.com/tuannvbg/tkey) de Tuấn Nguyễn, de [Vikey](https://vikey.app) de Tony Dinh et d’OpenKey de Tuyen Mai, et il est construit avec [Perplexity AI](https://www.perplexity.ai). Open source sous licence GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=fr)

## ✨ Fonctions ajoutées

- **⌨️ Styles de saisie** — Telex, Telex intelligent, VNI et Microsoft. Changez dans les réglages ; la ligne au-dessus du clavier indique le style actif. Une vérification des syllabes rejette les combinaisons de lettres impossibles en vietnamien, pour moins de corrections.
- **🔀 Saisie hybride et apprentissage sur les touches** — Telex + VNI et Telex + Microsoft permettent de taper les marques avec des lettres ou des chiffres dans le même mot, sans changer de mode. Activez les petites marques sur les touches pour apprendre une méthode directement sur le clavier.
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

## 🆕 Nouveautés de la version 1.0.7
- Deux nouvelles méthodes hybrides : Telex + VNI et Telex + Microsoft. Tapez les marques avec des lettres ou des chiffres dans le même mot, sans changer de mode.
- Apprenez une méthode de saisie grâce aux touches : avec « Afficher de petites marques sur les touches », chaque touche montre sa marque dans le coin (Telex : s f r x j z ; VNI, Telex + VNI, Microsoft : la rangée de chiffres apparaît seule avec la marque sur chaque chiffre).
- Microsoft et Telex + Microsoft : les touches virgule et point deviennent [ (ư) et ] (ơ) avec un petit repère ; maintenez une touche pour taper la virgule ou le point.
- Le placement libre des marques fonctionne aussi avec VNI et les méthodes hybrides.
- La liste des méthodes de saisie affiche les noms complets (Telex + VNI, Telex + Microsoft) au lieu de codes courts. Au passage en vietnamien, le bouton VI indique Tiếng Việt ; une nouvelle option affiche plutôt le nom de la méthode.
- Nouveaux effets de frappe sur la barre de suggestions : barres musicales, vague, miroir et points lumineux, avec 4 palettes. Désactivés par défaut.
- Ressenti de frappe : choisissez l’un des 5 niveaux de vibration pour un retour des touches plus léger ou plus fort.
- Retour de la barre d’espace : vibration, son ou les deux, avec 12 sons intégrés, réglables séparément pour le vietnamien et l’anglais. Désactivé par défaut.
- Maintenez la barre d’espace puis glissez sur le côté pour déplacer le curseur, ou vers le haut et le bas pour changer de ligne dans les champs multilignes. Peut être désactivé.
- Balayez vers la gauche sur la touche d’effacement pour supprimer un mot entier.
- Les raccourcis peuvent utiliser {date}, {time} et {clip}, remplacés par la date du jour, l’heure et votre presse-papiers lors du développement.
- Suggestions de date : tapez hôm nay, ngày mai ou hôm qua et la barre propose la date complète avec le jour de la semaine.
- Mots masqués : listez les mots que vous ne voulez jamais voir dans les suggestions.
- Thème selon l’heure : choisissez un thème nocturne et les heures, le clavier change tout seul.

## 🆕 Nouveautés de la version 1.0.6
- Correction de saisie : download et doww s’écrivent maintenant correctement, et un d dans un mot contenant des lettres étrangères ne devient plus đ.

## 🆕 Nouveautés de la version 1.0.5
- Ajout de CleverType, un nouveau style de barre de suggestions : le bouton de menu devient un bouton boîte à outils qui ouvre un menu avec une icône pour chaque action.
- Le menu CleverType propose Tout sélectionner, Couper, Copier et Coller pour le champ où vous saisissez.
- Changez la langue de l’interface directement depuis le clavier : le menu liste toutes les langues et coche celle en cours.
- Choisissez la taille du clavier (Petit, Par défaut ou Grand) depuis le menu ; elle s’applique immédiatement.
- Correction : un d au début d’un mot anglais (dropdown) ne devient plus đ, et les mots vietnamiens comme đang, trường et đi se saisissent toujours normalement.
- Libellé de la barre d’espace : choisissez TGKey, Vietnamese ou Espace (avec English) ; le libellé change dès que vous modifiez le réglage.
- Correction des majuscules automatiques dans les champs de discussion ordinaires comme Dola AI : les phrases comme « Em ơi » commencent désormais par une majuscule.

## 🆕 Nouveautés de la version 1.0.4
- Nouveau : effets du bouton VI/EN, 6 styles au choix (dont aléatoire ou désactivé), affichés lors d’un changement de langue manuel ou automatique.
- Icônes plates à trait unique dans la barre d’outils, réparties régulièrement, avec de nouveaux boutons Emoji et Coller.
- Nouveau commutateur pour masquer la touche emoji à côté de la barre d’espace et l’élargir ; les emoji restent accessibles depuis la barre d’outils.
- Barre d’outils extensible avec Notes, Thème et Réglages.
- Telex : en réappuyant sur une touche de signe pour l’annuler, les lettres saisies sont désormais conservées (aaa → aa, ddd → dd, keeep → keep).
- Les réglages et tous les nouveaux textes sont disponibles en 22 langues.

## 🆕 Nouveautés de la version 1.0.3
- Ajout du changement automatique anglais/vietnamien (désactivé par défaut) : en mode vietnamien, un mot anglais fait passer le clavier en anglais. Désactivé, le clavier ne change jamais de lui-même.
- Le changement automatique utilise une liste de mots anglais de TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0) ; un mot qui se lit comme une syllabe vietnamienne reste en vietnamien.

## 🆕 Nouveautés de la version 1.0.2
- Ajout des fêtes : neige, pétales, confettis et feux d’artifice pendant 18 jours de fête (calendriers solaire et lunaire), avec des vœux en 22 langues.
- Les fêtes sont dans l’onglet Outils : choisissez Selon la fête, Désactivé ou un effet à vous, le style des feux d’artifice et activez chaque fête séparément.
- Ajout de vœux quotidiens avec emoji : ils s’affichent dans un ordre aléatoire quand vous choisissez vous-même un effet ; l’emoji peut être désactivé.
- Ajout de « Désactiver aujourd’hui » : coupe l’effet de fête pour un seul jour.
- La bannière des fêtes, la neige et les vœux s’accordent désormais au thème du clavier.

## 🆕 Nouveautés de la version 1.0.1
- Nouvelles options : Telex amélioré (cc = ch, nn = ng, uu = ươ …), consonnes initiales rapides (f = ph, j = gi, w = qu) et finales rapides (h = nh, k = ch, g = ng).
- Correction : la barre du d est prise en début de mot, donc duoc puis d, w, j donne được.
- Correction : les tons s'appliquent désormais au ư créé par un w seul (twj → tự).
- 7 langues d’interface ajoutées (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português) : 22 au total.
- Le contexte des suggestions est désormais « Avancé » par défaut : les mots suivants sont suggérés après un espace.
- Les leçons de frappe ne mettent plus la première lettre en majuscule dans le champ d’exercice.
- Les suggestions d’expressions reconnaissent les deux styles de signes de ton (khoẻ et khỏe sont le même mot).
- Ajout de séparateurs et de marges latérales entre les cases de suggestion dans tous les thèmes.
- Ajout du contexte des suggestions : « Standard » garde les mots saisis dans les champs de discussion. « Avancé » ajoute des suggestions de mot suivant.
- Les boîtes de dialogue des notes et des raccourcis suivent désormais le style TKey.
- Le raccourci plxt remplace désormais le mot par Perplexity au lieu de l’ajouter à la suite.
- 180 expressions sur les voyages, l’hôtellerie et la restauration ajoutées aux suggestions.
- 97 expressions sur la santé, la pharmacie et les services de santé ajoutées aux suggestions.
- 87 expressions sur l’énergie, l’environnement et le changement climatique ajoutées aux suggestions.
- 187 expressions sur l’informatique, les télécoms et la numérisation ajoutées aux suggestions.
- 158 expressions sur la finance, la banque et l’investissement ajoutées aux suggestions.
- 143 expressions sur l’éducation, la formation et l’emploi ajoutées aux suggestions.
- 159 expressions sur l’agriculture, le développement rural et la pêche ajoutées aux suggestions.
- 269 expressions sur la médecine, les soins et la santé ajoutées aux suggestions.
- 149 expressions sur le transport, le fret et la logistique ajoutées aux suggestions.
- 156 expressions sur l’énergie, l’électricité et les carburants ajoutées aux suggestions.
- 196 expressions sur l’environnement, le climat et l’écologie ajoutées aux suggestions.
- 211 expressions sur la science, la technologie et l’ingénierie ajoutées aux suggestions.
- 158 expressions sur le droit, l’administration et les procédures ajoutées aux suggestions.
- 211 expressions sur l’économie, la finance et la bourse ajoutées aux suggestions.
- 324 expressions sur l’éducation, l’école et les études ajoutées aux suggestions.
- 351 expressions sur la santé, la médecine et les maladies ajoutées aux suggestions.
- 448 expressions sur la cuisine, les voyages et les achats ajoutées aux suggestions.
- 395 expressions sur le sport, les loisirs et les jeux ajoutées aux suggestions.
- 318 expressions sur la science, la technologie et l’IA ajoutées aux suggestions.
- 1 146 expressions mixtes vietnamien-anglais ajoutées aux suggestions.
- 472 expressions sur la famille, l’éducation des enfants et la beauté ajoutées aux suggestions.
- 336 expressions sur la culture, l’histoire, la religion, l’économie et la société ajoutées aux suggestions.
- 413 expressions sur l’administration, la politique, la diplomatie et l’armée ajoutées aux suggestions.
- 383 expressions sur les sciences naturelles ajoutées aux suggestions.
- 827 expressions sur l’agriculture, la pêche, l’environnement et l’énergie ajoutées aux suggestions.
- 589 expressions sur le sport ajoutées aux suggestions.
- 739 expressions sur la construction, l’architecture et l’aménagement intérieur ajoutées aux suggestions.
- 832 expressions sur les voyages, l’hôtellerie, la restauration et la cuisine ajoutées aux suggestions.
- 794 expressions sur l’éducation et la formation ajoutées aux suggestions.
- 876 expressions sur l’administration et le service public ajoutées aux suggestions.
- 1 036 expressions sur le bureau et les ressources humaines ajoutées aux suggestions.
- 1 300 expressions sur la vie quotidienne et la messagerie ajoutées aux suggestions.
- 916 expressions sur le marketing et la communication ajoutées aux suggestions.
- 1 106 expressions sur les technologies de l’information ajoutées aux suggestions.
- 1 904 expressions sur le droit et le juridique ajoutées aux suggestions.
- L’indice emoji trouve désormais les noms d’emoji exacts (par exemple « gấu »), avec en plus 1 708 expressions de finance et d’économie.
- 1 502 expressions sur la médecine et la santé ajoutées aux suggestions.
- 2 028 expressions sur l’ingénierie technique et l’informatique ajoutées aux suggestions.
- 2 296 expressions intégrées courantes supplémentaires ajoutées aux suggestions.
- Les suggestions d’expressions privilégient désormais vos propres expressions, puis les idiomes intégrés, puis les mots du dictionnaire ; les longues suggestions utilisent la case emoji quand elle est vide.
- Priorité aux suggestions d’expressions sélectionnées, vietnamien autorisé dans les champs d’adresse web et mise en évidence des touches pressées.
- Les suggestions respectent les signes saisis : « chân » ne suggère plus « chăng ».
- Majuscule automatique, point par double espace, anglais pour les champs web et e-mail, son de clic des touches.
- Nouvelle option Placement du ton : nouveau style (hoà, thuý) ou ancien style (hòa, thúy), comme dans Vikey
- Nouvelle option Rétablir les touches en cas d’erreur ; Vérification orthographique renommée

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
