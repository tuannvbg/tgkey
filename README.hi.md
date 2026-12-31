# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · **🇮🇳 हिन्दी** · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Windows पर झंडे अक्षरों (VN, GB) के रूप में दिख सकते हैं। [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) से इसे ठीक करें।

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** Android के लिए वियतनामी कीबोर्ड है, जिसे Kotlin में शुरू से लिखा गया है। यह Tuấn Nguyễn के [TKey](https://github.com/tuannvbg/tkey), Tony Dinh के [Vikey](https://vikey.app) और Tuyen Mai के OpenKey से विचार लेता है, और [Perplexity AI](https://www.perplexity.ai) के साथ बनाया जा रहा है। GPL-3.0 लाइसेंस के तहत ओपन सोर्स।

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=hi)

## ✨ जोड़ी गई सुविधाएँ

- **⌨️ टाइपिंग शैलियाँ** — Telex, स्मार्ट Telex, VNI और Microsoft। सेटिंग में बदलें; कीबोर्ड के ऊपर की पंक्ति बताती है कि कौन-सी शैली चालू है। अक्षर-खंड जाँच उन अक्षर-संयोजनों को रोकती है जो वियतनामी नहीं हो सकते, इसलिए सुधार कम करने पड़ते हैं।
- **✍️ मुक्त चिह्न** — अक्षर लिखने के बाद चिह्न लगाएँ: `thong` फिर `o` से “thông”, `dang` फिर `d` से “đang”, और तेज़ टाइपिंग के लिए पूरा अक्षर मिटाया जा सकता है। `duoc` + `d` → `đuoc`.
- **🔤 त्वरित कुंजियाँ** — बेहतर Telex: शब्द की शुरुआत में दोहरी कुंजियाँ: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). तेज़ शुरुआती व्यंजन: शब्द की शुरुआत में: f = ph, j = gi, w = qu. उदाहरण: was = quá. केवल Telex के लिए। तेज़ अंतिम व्यंजन: स्वर के बाद: h = nh, k = ch, g = ng. उदाहरण: arh = ảnh.
- **😀 इमोजी** — शब्द टाइप करते समय सुझाव पट्टी में इमोजी ("mưa" से 🌧, "xe hơi" से 🚗), खोज और श्रेणियों वाला पूरा इमोजी पैनल, और अपने शब्द-इमोजी जोड़े बनाने के लिए "मेरे इमोजी"। Vikey का मूल ग्रिड या बड़े इमोजी चुनें।
- **💬 वाक्यांश सुझाव** — शब्द के तुरंत बाद पट्टी उसे उस शब्द के साथ सुझाती है जो अक्सर आगे आता है ("bão" से "bão táp"); दोनों जोड़ने के लिए टैप करें। TGKey आपके सबसे ज़्यादा इस्तेमाल होने वाले शब्द केवल आपके फ़ोन पर सीखता है और पासवर्ड, वेब व ईमेल फ़ील्ड छोड़ देता है। आप अपने मुहावरे और वाक्यांश जोड़ सकते हैं।
- **🔄 अंग्रेज़ी/वियतनामी ऑटो-स्विच** — अंग्रेज़ी शब्द टाइप करें तो कीबोर्ड आपके साथ बदलता है और फिर वियतनामी में लौट आता है। वेब पता, ईमेल और वेब खोज के फ़ील्ड अंग्रेज़ी से शुरू होते हैं और फ़ील्ड छोड़ने पर आपकी भाषा में लौट आते हैं।
- **📝 नोट्स** — सहेजें, पिन करें, खोजें, क्रमबद्ध करें, लगातार कई नोट्स लिखें, बिना सहेजे निकलने पर चेतावनी।
- **📋 क्लिपबोर्ड इतिहास** — हाल में कॉपी की गई चीज़ें, दोबारा पेस्ट करने के लिए तैयार। किसी आइटम को पिन करने के लिए तारे पर टैप करें, हटाने के लिए देर तक दबाएँ।
- **⚡ शॉर्टकट** — संक्षिप्त रूप टाइप करके स्पेस दबाएँ तो वह पूरे वाक्यांश से बदल जाता है (जैसे `vn` से "Việt Nam"); पिन, खोज, क्रम और पुष्टि के साथ हटाने की सुविधा।
- **🎨 थीम और संख्या पंक्ति** — हल्का, गहरा, OLED, उच्च कंट्रास्ट और अन्य रंग थीम, या सिस्टम के अनुसार। वैकल्पिक संख्या पंक्ति, डेवलपर कुंजी पंक्ति, कुंजी का आकार और एक हाथ मोड।
- **🚫 वे ऐप जहाँ TGKey बंद है** — आपके चुने ऐप में कीबोर्ड ठीक वही टाइप करता है जो आप दबाते हैं: न Telex, न सुझाव, न ऑटो-करेक्ट। Termux या गेम के लिए अच्छा।
- **🗣️ हर ऐप की अपनी भाषा** — हर ऐप वियतनामी या अंग्रेज़ी में खुल सकता है। ऐप छोड़ने पर TGKey उसी भाषा में लौट आता है जो आप इस्तेमाल कर रहे थे।
- **🎓 टाइप करना सीखें** — 19 छोटी पंक्तियों से Telex, VNI या Microsoft का अभ्यास करें, फिर अभ्यास कक्ष में स्वचालित चिह्न बंद करना आज़माएँ: 10 पंक्तियाँ, 100 में से अंक और टाइपिंग गति।
- **💾 एक्सपोर्ट और इम्पोर्ट** — नोट्स, शॉर्टकट, सीखे शब्द, अपने इमोजी और मुहावरों का JSON फ़ाइल में बैकअप लें; इम्पोर्ट मिलाता है और डुप्लिकेट छोड़ देता है।
- **🌐 22 इंटरफ़ेस भाषाएँ** — सेटिंग्स, कीबोर्ड पैनल और बिल्ड नोट्स उसी भाषा में दिखते हैं जो आप TGKey के लिए चुनते हैं।
- **🎆 त्योहार** — त्योहारों के दिन प्रभाव और आतिशबाज़ी

## 🆕 1.0.4 में नया क्या है

- VI/EN बटन के प्रभाव जोड़े गए: 6 शैलियों में से चुनें (यादृच्छिक और बंद सहित); भाषा बदलने पर, हाथ से या अपने आप, दिखते हैं।
- टूलबार के आइकन अब एक रेखा वाले सपाट डिज़ाइन में हैं और बराबर दूरी पर सजे हैं; इमोजी और चिपकाएँ बटन जोड़े गए।
- स्पेस बार के पास की इमोजी कुंजी छिपाने का नया स्विच, ताकि स्पेस बार चौड़ा हो; इमोजी अब भी टूलबार से खुलते हैं।
- फैलने वाली टूलबार पंक्ति, जिसमें नोट्स, थीम और सेटिंग हैं।
- Telex: चिह्न कुंजी को दोबारा दबाकर रद्द करने पर अब टाइप किए अक्षर बने रहते हैं (aaa → aa, ddd → dd, keeep → keep)।
- सेटिंग और सभी नए टेक्स्ट अब 22 भाषाओं में उपलब्ध हैं।
- अंग्रेज़ी/वियतनामी स्वचालित स्विच जोड़ा गया (डिफ़ॉल्ट रूप से बंद): वियतनामी मोड में अंग्रेज़ी शब्द टाइप करने पर कीबोर्ड अंग्रेज़ी पर स्विच हो जाता है। बंद होने पर कीबोर्ड कभी अपने आप स्विच नहीं होता।
- स्वचालित स्विच TKey की अंग्रेज़ी शब्द सूची (FrequencyWords, OpenSubtitles, CC BY-SA 4.0) का उपयोग करता है; जो शब्द वियतनामी अक्षरांश की तरह पढ़ा जा सके, वह वियतनामी ही रहता है।

## 📸 स्क्रीनशॉट

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex टाइपिंग"><br><sub>Telex टाइपिंग</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="पट्टी में इमोजी"><br><sub>पट्टी में इमोजी</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="इमोजी पैनल"><br><sub>इमोजी पैनल</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="नोट्स"><br><sub>नोट्स</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="क्लिपबोर्ड"><br><sub>क्लिपबोर्ड</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="शॉर्टकट"><br><sub>शॉर्टकट</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="थीम"><br><sub>थीम</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="उपकरण"><br><sub>उपकरण</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="वे ऐप जहाँ TGKey बंद है"><br><sub>वे ऐप जहाँ TGKey बंद है</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="हर ऐप की अपनी भाषा"><br><sub>हर ऐप की अपनी भाषा</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="वियतनामी टाइपिंग सीखें"><br><sub>वियतनामी टाइपिंग सीखें</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="एक हाथ मोड: बाएँ"><br><sub>एक हाथ मोड: बाएँ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="एक हाथ मोड: दाएँ"><br><sub>एक हाथ मोड: दाएँ</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="परिचय और हाल के बदलाव"><br><sub>परिचय और हाल के बदलाव</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="त्वरित कुंजियाँ"><br><sub>त्वरित कुंजियाँ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="त्योहार"><br><sub>त्योहार</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="त्योहारों के दिन प्रभाव और आतिशबाज़ी"><br><sub>त्योहारों के दिन प्रभाव और आतिशबाज़ी</sub></td></tr>
</table>

## 🌐 22 इंटरफ़ेस भाषाएँ

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 डाउनलोड और इंस्टॉल

[Releases](https://github.com/tuannvbg/tgkey/releases) पर नवीनतम रिलीज़ के Assets से APK डाउनलोड करें। इंस्टॉल के बाद फ़ोन की सेटिंग्स खोलें, TGKey कीबोर्ड चालू करें और उसे सक्रिय कीबोर्ड चुनें।

## 🤝 TGKey और Vikey

- **Vikey** को Tony Dinh ने डिज़ाइन और विकसित किया है, जो Tuyen Mai के ओपन-सोर्स प्रोजेक्ट **OpenKey** पर आधारित है।
- Tuấn Nguyễn का **TKey** Vikey से विकसित हुआ। **TGKey** एक खाली प्रोजेक्ट से शुरू होता है: एक छोटा, पढ़ने योग्य Kotlin कोड, जहाँ टाइपिंग इंजन, सुझाव पट्टी और सेटिंग सब सिर्फ़ इसी ऐप के लिए लिखे गए हैं। इसका Vikey के लेखकों से कोई संबंध नहीं है।
- यदि आपको मूल ऐप चाहिए, तो [vikey.app](https://vikey.app) पर Vikey का उपयोग करें।

## 🐞 प्रतिक्रिया और बग रिपोर्ट

GitHub पर [Issues](../../issues/new) खोलें (GitHub खाता चाहिए)। कृपया संस्करण (TGKey सेटिंग्स स्क्रीन के नीचे दिखता है) और समस्या दोहराने के चरण लिखें।

## 🙏 आभार और लाइसेंस

- Vikey, Tony Dinh द्वारा डिज़ाइन और विकसित।
- OpenKey, Tuyen Mai द्वारा।
- Tuấn Nguyễn (@tuannvbg) का TKey: कई विचारों का स्रोत, और यहाँ दोबारा इस्तेमाल किए गए मुहावरों, इमोजी संकेतों और कई इंटरफ़ेस अनुवादों का भी।
- सोर्स कोड **GPL-3.0** लाइसेंस के अंतर्गत है; TGKey भी GPL-3.0 के तहत जारी है। `LICENSE` फ़ाइल देखें।
- Termux — Fredrik Fornwall द्वारा निर्मित, अब Agnostic Apollo, Henrik Grimler और Termux टीम द्वारा अनुरक्षित: यहीं TGKey बनाया और परखा जाता है।
- GitHub और GitHub Actions, Tom Preston-Werner, Chris Wanstrath, P. J. Hyett और Scott Chacon द्वारा स्थापित: कोड होस्टिंग, APK निर्माण और हस्ताक्षर।
- कुछ थीम रंग पैलेट Phil Trinh के VietTelex (MIT लाइसेंस) से अपनाए गए हैं।

## 🔐 आधिकारिक हस्ताक्षर

GitHub Releases पर प्रकाशित सभी TGKey APK एक ही कुंजी से हस्ताक्षरित हैं।

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
