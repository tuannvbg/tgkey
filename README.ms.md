# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · **🇲🇾 Bahasa Melayu** · [🇹🇭 ไทย](README.th.md)

> Pada Windows, bendera mungkin dipaparkan sebagai huruf (VN, GB). Betulkan dengan [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** ialah papan kekunci bahasa Vietnam untuk Android yang ditulis dari kosong dengan Kotlin. Ia mengambil idea daripada [TKey](https://github.com/tuannvbg/tkey) oleh Tuấn Nguyễn, [Vikey](https://vikey.app) oleh Tony Dinh dan OpenKey oleh Tuyen Mai, serta dibina bersama [Perplexity AI](https://www.perplexity.ai). Sumber terbuka di bawah lesen GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=ms)

## ✨ Ciri tambahan

- **⌨️ Gaya menaip** — Telex, Telex Smart, VNI dan Microsoft. Tukar dalam tetapan; baris di atas papan kekunci menunjukkan gaya yang aktif. Semakan suku kata menolak gabungan huruf yang mustahil menjadi bahasa Vietnam, jadi anda kurang membetulkan.
- **✍️ Tanda bebas** — Taip tanda selepas huruf: `thong` kemudian `o` menjadi “thông”, `dang` kemudian `d` menjadi “đang”, dan satu huruf penuh boleh dipadam untuk menaip lebih pantas. `duoc` + `d` → `đuoc`.
- **🔤 Kekunci pantas** — Telex dipertingkat: Kekunci berganda di awal perkataan: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Konsonan awal pantas: Di awal perkataan: f = ph, j = gi, w = qu. Contoh: was = quá. Hanya untuk Telex. Konsonan akhir pantas: Selepas vokal: h = nh, k = ch, g = ng. Contoh: arh = ảnh.
- **😀 Emoji** — Emoji dicadangkan pada bar semasa anda menaip perkataan ("mưa" menjadi 🌧, "xe hơi" menjadi 🚗), panel emoji penuh dengan carian dan kategori, serta "Emoji saya" untuk pasangan perkataan-emoji anda sendiri. Pilih grid asal Vikey atau emoji besar.
- **💬 Cadangan frasa** — Sejurus selepas sesuatu perkataan, bar menawarkannya bersama perkataan yang sering mengikutinya ("bão" menjadi "bão táp"); ketik untuk menambah kedua-duanya. TGKey mempelajari perkataan yang paling kerap anda gunakan, hanya pada telefon anda, dan melangkau medan kata laluan, web dan e-mel. Anda boleh menambah simpulan bahasa dan frasa sendiri.
- **🔄 Penukaran automatik Inggeris/Vietnam** — Taip perkataan Inggeris dan papan kekunci mengikut anda, kemudian kembali ke bahasa Vietnam. Medan alamat web, e-mel dan carian web bermula dalam bahasa Inggeris dan kembali ke bahasa anda apabila anda keluar daripada medan.
- **📝 Nota** — Simpan, semat, cari, isih, taip beberapa nota berturut-turut, dengan amaran apabila keluar tanpa menyimpan.
- **📋 Sejarah papan keratan** — Perkara terakhir yang anda salin, sedia untuk ditampal semula. Ketik bintang untuk menyemat item, tekan lama untuk memadamnya.
- **⚡ Pintasan** — Taip singkatan dan tekan ruang untuk menggantikannya dengan frasa penuh (contohnya `vn` menjadi "Việt Nam"); dengan semat, carian, isihan dan padam dengan pengesahan.
- **🎨 Tema dan baris nombor** — Cerah, gelap, OLED, kontras tinggi dan lebih banyak tema warna, atau ikut sistem. Baris nombor pilihan, baris kekunci pembangun, saiz kekunci boleh laras dan mod satu tangan.
- **🚫 Aplikasi yang TGKey dimatikan** — Dalam aplikasi yang anda pilih, papan kekunci menaip tepat apa yang anda tekan: tiada Telex, tiada cadangan, tiada pembetulan automatik. Sesuai untuk Termux atau permainan.
- **🗣️ Bahasa mengikut aplikasi** — Setiap aplikasi boleh dibuka dalam bahasa Vietnam atau Inggeris. Apabila anda keluar daripada aplikasi, TGKey kembali ke bahasa yang anda gunakan.
- **🎓 Belajar menaip** — Berlatih Telex, VNI atau Microsoft dengan 19 baris pendek, kemudian cuba Tutup tanda automatik di bilik percubaan: 10 baris, skor daripada 100 dan kelajuan menaip anda.
- **💾 Eksport dan import** — Sandarkan nota, pintasan, perkataan yang dipelajari, emoji dan simpulan bahasa anda ke fail JSON; import menggabungkan dan melangkau pendua.
- **🌐 22 bahasa antara muka** — Tetapan, panel papan kekunci dan log perubahan mengikut bahasa yang anda pilih untuk TGKey.
- **🎆 Perayaan** — Kesan dan bunga api pada hari perayaan

## 🆕 Yang baharu dalam 1.0.4

- Baharu: kesan butang VI/EN, pilih daripada 6 gaya (termasuk rawak atau mati), dipaparkan apabila bahasa bertukar, secara manual atau automatik.
- Ikon bar alat rata satu garisan dengan jarak sekata, serta butang Emoji dan Tampal baharu.
- Suis baharu untuk menyembunyikan kekunci emoji di sebelah bar ruang supaya bar ruang lebih lebar; emoji masih boleh dibuka dari bar alat.
- Baris bar alat boleh kembang dengan Nota, Tema dan Tetapan.
- Telex: menekan semula kekunci tanda untuk membatalkannya kini mengekalkan huruf yang ditaip (aaa → aa, ddd → dd, keeep → keep).
- Tetapan dan semua teks baharu kini tersedia dalam 22 bahasa.
- Ditambah pertukaran automatik Inggeris/Vietnam (dimatikan secara lalai): dalam mod Vietnam, perkataan Inggeris menukar papan kekunci kepada bahasa Inggeris. Apabila dimatikan, papan kekunci tidak pernah bertukar sendiri.
- Pertukaran automatik menggunakan senarai perkataan Inggeris daripada TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); perkataan yang dibaca sebagai suku kata Vietnam kekal dalam bahasa Vietnam.

## 📸 Tangkapan skrin

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Menaip Telex"><br><sub>Menaip Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji pada bar"><br><sub>Emoji pada bar</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panel emoji"><br><sub>Panel emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Nota"><br><sub>Nota</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Papan keratan"><br><sub>Papan keratan</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Pintasan"><br><sub>Pintasan</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Tema"><br><sub>Tema</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Alat"><br><sub>Alat</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Aplikasi yang TGKey dimatikan"><br><sub>Aplikasi yang TGKey dimatikan</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Bahasa mengikut aplikasi"><br><sub>Bahasa mengikut aplikasi</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Belajar menaip bahasa Vietnam"><br><sub>Belajar menaip bahasa Vietnam</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Mod satu tangan: kiri"><br><sub>Mod satu tangan: kiri</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Mod satu tangan: kanan"><br><sub>Mod satu tangan: kanan</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Perihal dan perubahan terkini"><br><sub>Perihal dan perubahan terkini</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Kekunci pantas"><br><sub>Kekunci pantas</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Perayaan"><br><sub>Perayaan</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Kesan dan bunga api pada hari perayaan"><br><sub>Kesan dan bunga api pada hari perayaan</sub></td></tr>
</table>

## 🌐 22 bahasa antara muka

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Muat turun dan pasang

Muat turun APK daripada Assets keluaran terkini di [Releases](https://github.com/tuannvbg/tgkey/releases). Selepas dipasang, buka Tetapan telefon, aktifkan papan kekunci TGKey dan pilihnya sebagai papan kekunci aktif.

## 🤝 TGKey, TKey dan Vikey

- Vikey, direka dan dibina oleh Tony Dinh. OpenKey, oleh Tuyen Mai.
- **TKey** oleh Tuấn Nguyễn lahir daripada Vikey. **TGKey** bermula daripada projek kosong: kod Kotlin yang kecil dan mudah dibaca, dengan enjin menaip, bar cadangan dan tetapan semuanya ditulis untuk aplikasi ini sahaja. Ia tidak berkaitan dengan penulis Vikey.
- [vikey.app](https://vikey.app)

## 🐞 Maklum balas dan laporan pepijat

Buka [Issues](../../issues/new) di GitHub (akaun GitHub diperlukan). Sertakan versi (dipaparkan di bahagian bawah skrin tetapan TGKey) dan langkah untuk menghasilkan semula masalah.

## 🙏 Kredit dan lesen

- Vikey, direka dan dibina oleh Tony Dinh.
- OpenKey, oleh Tuyen Mai.
- TKey oleh Tuấn Nguyễn (@tuannvbg): sumber banyak idea, serta simpulan bahasa, petunjuk emoji dan beberapa terjemahan antara muka yang digunakan semula di sini.
- Kod sumber berlesen **GPL-3.0**; TGKey juga dikeluarkan di bawah GPL-3.0. Lihat fail `LICENSE`.
- Termux, dicipta oleh Fredrik Fornwall dan kini diselenggara oleh Agnostic Apollo, Henrik Grimler dan pasukan Termux: tempat TGKey dibina dan diuji.
- GitHub dan GitHub Actions, diasaskan oleh Tom Preston-Werner, Chris Wanstrath, P. J. Hyett dan Scott Chacon: pengehosan kod sumber, pembinaan dan penandatanganan APK keluaran.
- Beberapa palet warna tema diadaptasi daripada VietTelex oleh Phil Trinh (lesen MIT).

## 🔐 Tandatangan rasmi

Semua APK TGKey yang diterbitkan di GitHub Releases ditandatangani dengan kunci yang sama.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
