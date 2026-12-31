# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · **🇮🇩 Bahasa Indonesia** · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Di Windows, bendera bisa tampil sebagai huruf (VN, GB). Perbaiki dengan [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** adalah papan ketik bahasa Vietnam untuk Android yang ditulis dari nol dengan Kotlin. TGKey mengambil ide dari [TKey](https://github.com/tuannvbg/tkey) oleh Tuấn Nguyễn, [Vikey](https://vikey.app) oleh Tony Dinh, dan OpenKey oleh Tuyen Mai, serta dibuat bersama [Perplexity AI](https://www.perplexity.ai). Sumber terbuka berlisensi GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=id)

## ✨ Fitur tambahan

- **⌨️ Gaya ketik** — Telex, Telex Cerdas, VNI, dan Microsoft. Ganti di pengaturan; baris di atas papan ketik menunjukkan gaya yang aktif. Pemeriksa suku kata menolak kombinasi huruf yang tidak mungkin berupa bahasa Vietnam, sehingga kamu lebih sedikit mengoreksi.
- **✍️ Tanda bebas** — Ketik tanda setelah huruf: `thong` lalu `o` menjadi “thông”, `dang` lalu `d` menjadi “đang”, dan satu huruf penuh bisa dihapus agar mengetik lebih cepat. `duoc` + `d` → `đuoc`.
- **🔤 Tombol cepat** — Telex yang ditingkatkan: Tombol ganda di awal kata: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Konsonan awal cepat: Di awal kata: f = ph, j = gi, w = qu. Contoh: was = quá. Hanya untuk Telex. Konsonan akhir cepat: Setelah vokal: h = nh, k = ch, g = ng. Contoh: arh = ảnh.
- **😀 Emoji** — Emoji disarankan di bilah saat kamu mengetik kata ("mưa" menjadi 🌧, "xe hơi" menjadi 🚗), panel emoji lengkap dengan pencarian dan kategori, serta "Emoji saya" untuk pasangan kata-emoji milikmu. Pilih kisi asli Vikey atau emoji besar.
- **💬 Saran frasa** — Tepat setelah sebuah kata, bilah menawarkannya bersama kata yang sering mengikutinya ("bão" menjadi "bão táp"); ketuk untuk menambahkan keduanya. TGKey mempelajari kata yang paling sering kamu pakai, hanya di ponselmu, dan melewati kolom kata sandi, web, dan email. Kamu bisa menambah idiom dan frasa sendiri.
- **🔄 Peralihan otomatis Inggris/Vietnam** — Ketik kata bahasa Inggris dan papan ketik mengikutimu, lalu kembali ke bahasa Vietnam. Kolom alamat web, email, dan pencarian web dimulai dalam bahasa Inggris dan kembali ke bahasamu saat kamu keluar dari kolom.
- **📝 Catatan** — Simpan, sematkan, cari, urutkan, ketik beberapa catatan berturut-turut, dengan peringatan saat keluar tanpa menyimpan.
- **📋 Riwayat papan klip** — Hal terakhir yang kamu salin, siap ditempel lagi. Ketuk bintang untuk menyematkan item, tekan lama untuk menghapusnya.
- **⚡ Pintasan** — Ketik singkatan lalu tekan spasi untuk menggantinya dengan frasa lengkap (misalnya `vn` menjadi "Việt Nam"); dengan sematan, pencarian, pengurutan, dan hapus dengan konfirmasi.
- **🎨 Tema dan baris angka** — Terang, gelap, OLED, kontras tinggi, dan lebih banyak tema warna, atau ikuti sistem. Baris angka opsional, baris tombol pengembang, ukuran tombol yang dapat diatur, dan mode satu tangan.
- **🚫 Aplikasi tempat TGKey dimatikan** — Di aplikasi yang kamu pilih, papan ketik mengetik persis yang kamu tekan: tanpa Telex, tanpa saran, tanpa koreksi otomatis. Cocok untuk Termux atau game.
- **🗣️ Bahasa per aplikasi** — Setiap aplikasi dapat terbuka dalam bahasa Vietnam atau Inggris. Saat kamu keluar dari aplikasi, TGKey kembali ke bahasa yang kamu pakai.
- **🎓 Belajar mengetik** — Latih Telex, VNI, atau Microsoft dengan 19 baris pendek, lalu coba Tutup tanda otomatis di ruang uji coba: 10 baris, skor dari 100, dan kecepatan mengetikmu.
- **💾 Ekspor dan impor** — Cadangkan catatan, pintasan, kata yang dipelajari, emoji, dan idiom milikmu ke file JSON; impor menggabungkan dan melewati duplikat.
- **🌐 22 bahasa antarmuka** — Pengaturan, panel papan ketik, dan catatan perubahan mengikuti bahasa yang kamu pilih untuk TGKey.
- **🎆 Hari raya** — Efek dan kembang api pada hari raya

## 🆕 Yang baru di 1.0.4

- Baru: efek tombol VI/EN, pilih dari 6 gaya (termasuk acak atau mati), tampil saat bahasa berganti, manual maupun otomatis.
- Ikon bilah alat datar satu garis dengan jarak merata, plus tombol Emoji dan Tempel baru.
- Sakelar baru untuk menyembunyikan tombol emoji di samping spasi agar spasi lebih lebar; emoji tetap bisa dibuka dari bilah alat.
- Baris bilah alat yang bisa diperluas berisi Catatan, Tema, dan Pengaturan.
- Telex: menekan lagi tombol tanda untuk membatalkannya kini mempertahankan huruf yang diketik (aaa → aa, ddd → dd, keeep → keep).
- Pengaturan dan semua teks baru kini tersedia dalam 22 bahasa.
- Ditambahkan alih otomatis Inggris/Vietnam (nonaktif secara bawaan): dalam mode Vietnam, kata Inggris mengalihkan keyboard ke bahasa Inggris. Saat nonaktif, keyboard tidak pernah beralih sendiri.
- Alih otomatis memakai daftar kata Inggris dari TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); kata yang terbaca sebagai suku kata Vietnam tetap dalam bahasa Vietnam.

## 📸 Tangkapan layar

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Mengetik Telex"><br><sub>Mengetik Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji di bilah"><br><sub>Emoji di bilah</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panel emoji"><br><sub>Panel emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Catatan"><br><sub>Catatan</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Papan klip"><br><sub>Papan klip</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Pintasan"><br><sub>Pintasan</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Tema"><br><sub>Tema</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Alat"><br><sub>Alat</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Aplikasi tempat TGKey dimatikan"><br><sub>Aplikasi tempat TGKey dimatikan</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Bahasa per aplikasi"><br><sub>Bahasa per aplikasi</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Belajar mengetik bahasa Vietnam"><br><sub>Belajar mengetik bahasa Vietnam</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Mode satu tangan: kiri"><br><sub>Mode satu tangan: kiri</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Mode satu tangan: kanan"><br><sub>Mode satu tangan: kanan</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Tentang dan perubahan terbaru"><br><sub>Tentang dan perubahan terbaru</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Tombol cepat"><br><sub>Tombol cepat</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Hari raya"><br><sub>Hari raya</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Efek dan kembang api pada hari raya"><br><sub>Efek dan kembang api pada hari raya</sub></td></tr>
</table>

## 🌐 22 bahasa antarmuka

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Unduh dan pasang

Unduh APK dari Assets pada rilis terbaru di [Releases](https://github.com/tuannvbg/tgkey/releases). Setelah dipasang, buka Pengaturan ponsel, aktifkan papan ketik TGKey, lalu pilih sebagai papan ketik aktif.

## 🤝 TGKey, TKey, dan Vikey

- Vikey, dirancang dan dibuat oleh Tony Dinh. OpenKey, oleh Tuyen Mai.
- **TKey**, oleh Tuấn Nguyễn, tumbuh dari Vikey. **TGKey** dimulai dari proyek kosong: basis kode Kotlin yang kecil dan mudah dibaca, tempat mesin ketik, bilah saran, dan pengaturan ditulis khusus untuk aplikasi ini. TGKey tidak berafiliasi dengan penulis Vikey.
- [vikey.app](https://vikey.app)

## 🐞 Masukan dan laporan bug

Buka [Issues](../../issues/new) di GitHub (perlu akun GitHub). Sertakan versi (tampil di bagian bawah layar pengaturan TGKey) dan langkah untuk mereproduksi masalah.

## 🙏 Kredit dan lisensi

- Vikey, dirancang dan dibuat oleh Tony Dinh.
- OpenKey, oleh Tuyen Mai.
- TKey, oleh Tuấn Nguyễn (@tuannvbg): sumber banyak ide, serta idiom, petunjuk emoji, dan beberapa terjemahan antarmuka yang dipakai ulang di sini.
- Kode sumber berlisensi **GPL-3.0**; TGKey juga dirilis dengan GPL-3.0. Lihat berkas `LICENSE`.
- Termux, dibuat oleh Fredrik Fornwall dan kini dipelihara oleh Agnostic Apollo, Henrik Grimler, dan tim Termux: tempat TGKey dibangun dan diuji.
- GitHub dan GitHub Actions, didirikan oleh Tom Preston-Werner, Chris Wanstrath, P. J. Hyett, dan Scott Chacon: hosting kode sumber, pembuatan, dan penandatanganan APK rilis.
- Beberapa palet warna tema diadaptasi dari VietTelex oleh Phil Trinh (lisensi MIT).

## 🔐 Tanda tangan resmi

Semua APK TGKey yang dipublikasikan di GitHub Releases ditandatangani dengan kunci yang sama.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
