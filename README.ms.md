# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · **🇲🇾 Bahasa Melayu** · [🇹🇭 ไทย](README.th.md)

> Pada Windows, bendera mungkin dipaparkan sebagai huruf (VN, GB). Betulkan dengan [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** ialah papan kekunci bahasa Vietnam untuk Android yang ditulis dari kosong dengan Kotlin. Ia mengambil idea daripada [TKey](https://github.com/tuannvbg/tkey) oleh Tuấn Nguyễn, [Vikey](https://vikey.app) oleh Tony Dinh dan OpenKey oleh Tuyen Mai, serta dibina bersama [Perplexity AI](https://www.perplexity.ai). Sumber terbuka di bawah lesen GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=ms)

## ✨ Ciri tambahan

- **⌨️ Gaya menaip** — Telex, Telex Smart, VNI dan Microsoft. Tukar dalam tetapan; baris di atas papan kekunci menunjukkan gaya yang aktif. Semakan suku kata menolak gabungan huruf yang mustahil menjadi bahasa Vietnam, jadi anda kurang membetulkan.
- **🔀 Menaip hibrid dan belajar pada kekunci** — Telex + VNI dan Telex + Microsoft membolehkan anda menaip tanda dengan huruf atau nombor dalam satu perkataan, tanpa menukar mod. Hidupkan tanda kecil pada kekunci untuk belajar kaedah taip terus pada papan kekunci.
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

## 🆕 Yang baharu dalam 1.0.7
- Dua kaedah taip hibrid baharu: Telex + VNI dan Telex + Microsoft. Dalam satu perkataan, tanda boleh ditaip dengan huruf atau nombor, tanpa menukar mod.
- Belajar kaedah taip terus pada kekunci: dengan “Tunjuk tanda kecil pada kekunci”, setiap kekunci memaparkan tandanya di sudut (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: baris nombor muncul sendiri dengan tanda pada setiap nombor).
- Microsoft dan Telex + Microsoft: kekunci koma dan titik menjadi [ (ư) dan ] (ơ) dengan petunjuk kecil; tahan kekunci untuk menaip koma atau titik.
- Penempatan tanda bebas kini turut berfungsi dalam VNI dan kaedah hibrid.
- Senarai kaedah taip memaparkan nama penuh (Telex + VNI, Telex + Microsoft) dan bukan kod pendek. Apabila bertukar ke bahasa Vietnam, butang VI memaparkan Tiếng Việt; pilihan baharu memaparkan nama kaedah taip sebaliknya.
- Kesan menaip baharu pada bar cadangan: bar muzik, ombak, cermin dan titik bercahaya, dengan 4 palet warna. Dimatikan secara lalai.
- Rasa menaip: pilih satu daripada 5 tahap getaran untuk maklum balas kekunci yang lebih ringan atau lebih kuat.
- Maklum balas bar ruang: getaran, bunyi atau kedua-duanya, dengan 12 bunyi terbina dalam, dipilih berasingan untuk bahasa Vietnam dan Inggeris. Dimatikan secara lalai.
- Tahan bar ruang lalu seret ke tepi untuk menggerakkan kursor, atau ke atas dan bawah untuk menukar baris dalam medan berbilang baris. Boleh dimatikan.
- Leret ke kiri pada kekunci padam untuk memadam satu perkataan penuh.
- Pintasan boleh menggunakan {date}, {time} dan {clip}, yang diisi dengan tarikh hari ini, masa dan papan keratan anda apabila dikembangkan.
- Petua tarikh: taip hôm nay, ngày mai atau hôm qua dan bar cadangan menawarkan tarikh penuh beserta hari.
- Perkataan tersembunyi: senaraikan perkataan yang anda tidak mahu lihat dalam cadangan.
- Tukar tema mengikut masa: pilih tema malam dan waktunya, papan kekunci bertukar sendiri.

## 🆕 Yang baharu dalam 1.0.6
- Pembetulan menaip: download dan doww kini keluar dengan betul, dan d dalam perkataan berhuruf asing tidak lagi bertukar menjadi đ.

## 🆕 Yang baharu dalam 1.0.5
- Ditambah CleverType, gaya bar cadangan baharu: butang menu bertukar menjadi butang kotak alat yang membuka menu dengan ikon untuk setiap tindakan.
- Menu CleverType menyediakan Pilih semua, Potong, Salin dan Tampal untuk medan teks yang sedang anda taip.
- Tukar bahasa antara muka terus dari papan kekunci: menu menyenaraikan semua bahasa dan bahasa semasa ditandakan dengan tanda semak.
- Pilih saiz papan kekunci (Kecil, Lalai atau Besar) daripada menu; ia berkuat kuasa serta-merta.
- Dibetulkan: huruf d di awal perkataan Inggeris (dropdown) tidak lagi bertukar menjadi đ, manakala perkataan Vietnam seperti đang, trường dan đi masih ditaip seperti biasa.
- Label bar ruang: pilih TGKey, Vietnamese atau Ruang (bersama English); label berubah serta-merta apabila tetapan ditukar.
- Dibetulkan huruf besar automatik dalam ruang sembang biasa seperti Dola AI, jadi ayat seperti “Em ơi” kini bermula dengan huruf besar.

## 🆕 Yang baharu dalam 1.0.4
- Baharu: kesan butang VI/EN, pilih daripada 6 gaya (termasuk rawak atau mati), dipaparkan apabila bahasa bertukar, secara manual atau automatik.
- Ikon bar alat rata satu garisan dengan jarak sekata, serta butang Emoji dan Tampal baharu.
- Suis baharu untuk menyembunyikan kekunci emoji di sebelah bar ruang supaya bar ruang lebih lebar; emoji masih boleh dibuka dari bar alat.
- Baris bar alat boleh kembang dengan Nota, Tema dan Tetapan.
- Telex: menekan semula kekunci tanda untuk membatalkannya kini mengekalkan huruf yang ditaip (aaa → aa, ddd → dd, keeep → keep).
- Tetapan dan semua teks baharu kini tersedia dalam 22 bahasa.

## 🆕 Yang baharu dalam 1.0.3
- Ditambah pertukaran automatik Inggeris/Vietnam (dimatikan secara lalai): dalam mod Vietnam, perkataan Inggeris menukar papan kekunci kepada bahasa Inggeris. Apabila dimatikan, papan kekunci tidak pernah bertukar sendiri.
- Pertukaran automatik menggunakan senarai perkataan Inggeris daripada TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); perkataan yang dibaca sebagai suku kata Vietnam kekal dalam bahasa Vietnam.

## 🆕 Yang baharu dalam 1.0.2
- Ditambah Perayaan: salji, kelopak, konfeti dan bunga api pada 18 hari perayaan (kalendar suria dan lunar), dengan ucapan dalam 22 bahasa.
- Perayaan berada di tab Alat: pilih Ikut hari perayaan, Mati atau kesan pilihan sendiri, pilih gaya bunga api dan hidupkan setiap perayaan secara berasingan.
- Ditambah ucapan harian dengan emoji: dipaparkan secara rawak apabila anda memilih kesan sendiri; emoji boleh dimatikan.
- Ditambah Matikan hari ini: mematikan kesan perayaan untuk sehari sahaja.
- Sepanduk Perayaan, salji dan ucapan kini sepadan dengan tema papan kekunci.

## 🆕 Yang baharu dalam 1.0.1
- Pilihan baharu: Telex dipertingkat (cc = ch, nn = ng, uu = ươ …), konsonan awal pantas (f = ph, j = gi, w = qu) dan konsonan akhir pantas (h = nh, k = ch, g = ng).
- Pembetulan: sengkang pada d diterima di awal perkataan, jadi duoc kemudian d, w, j menjadi được.
- Pembetulan: tanda nada kini dikenakan pada ư yang dihasilkan oleh w tunggal (twj → tự).
- Menambah 7 bahasa antara muka (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): jumlah 22.
- Konteks cadangan kini lalai kepada Lanjutan: perkataan seterusnya dicadangkan selepas ruang.
- Pelajaran menaip tidak lagi menjadikan huruf pertama huruf besar dalam medan latihan.
- Cadangan frasa sepadan dengan kedua-dua gaya tanda nada (khoẻ dan khỏe ialah perkataan yang sama).
- Menambah pembahagi dan pelapik sisi antara sel cadangan dalam setiap tema.
- Menambah Konteks cadangan: Standard mengekalkan perkataan yang ditaip dalam medan sembang. Lanjutan menambah cadangan perkataan seterusnya.
- Dialog nota dan pintasan kini mengikut gaya TKey.
- Pintasan plxt kini menggantikan perkataan dengan Perplexity dan bukannya menambahnya.
- Menambah 180 frasa pelancongan, hotel dan makan untuk cadangan.
- Menambah 97 frasa penjagaan kesihatan, farmasi dan perkhidmatan kesihatan untuk cadangan.
- Menambah 87 frasa tenaga, alam sekitar dan perubahan iklim untuk cadangan.
- Menambah 187 frasa IT, telekomunikasi dan pendigitalan untuk cadangan.
- Menambah 158 frasa kewangan, perbankan dan pelaburan untuk cadangan.
- Menambah 143 frasa pendidikan, latihan dan pekerjaan untuk cadangan.
- Menambah 159 frasa pertanian, pembangunan luar bandar dan perikanan untuk cadangan.
- Menambah 269 frasa perubatan, penjagaan kesihatan dan kesihatan untuk cadangan.
- Menambah 149 frasa pengangkutan, kargo dan logistik untuk cadangan.
- Menambah 156 frasa tenaga, elektrik dan bahan api untuk cadangan.
- Menambah 196 frasa alam sekitar, iklim dan ekologi untuk cadangan.
- Menambah 211 frasa sains, teknologi dan kejuruteraan untuk cadangan.
- Menambah 158 frasa undang-undang, pentadbiran dan prosedur untuk cadangan.
- Menambah 211 frasa ekonomi, kewangan dan pasaran saham untuk cadangan.
- Menambah 324 frasa pendidikan, sekolah dan pengajian untuk cadangan.
- Menambah 351 frasa kesihatan, perubatan dan penyakit untuk cadangan.
- Menambah 448 frasa makanan, pelancongan dan membeli-belah untuk cadangan.
- Menambah 395 frasa sukan, hiburan dan permainan untuk cadangan.
- Menambah 318 frasa sains, teknologi dan AI untuk cadangan.
- Menambah 1,146 frasa campuran Vietnam-Inggeris untuk cadangan.
- Menambah 472 frasa keluarga, keibubapaan dan kecantikan untuk cadangan.
- Menambah 336 frasa budaya, sejarah, agama, ekonomi dan masyarakat untuk cadangan.
- Menambah 413 frasa pentadbiran, politik, diplomasi dan ketenteraan untuk cadangan.
- Menambah 383 frasa sains tabii untuk cadangan.
- Menambah 827 frasa pertanian, perikanan, alam sekitar dan tenaga untuk cadangan.
- Menambah 589 frasa sukan untuk cadangan.
- Menambah 739 frasa pembinaan, seni bina dan hiasan dalaman untuk cadangan.
- Menambah 832 frasa pelancongan, hotel, restoran dan masakan untuk cadangan.
- Menambah 794 frasa pendidikan dan latihan untuk cadangan.
- Menambah 876 frasa pentadbiran dan perkhidmatan awam untuk cadangan.
- Menambah 1,036 frasa pejabat dan sumber manusia untuk cadangan.
- Menambah 1,300 frasa kehidupan harian dan pemesejan untuk cadangan.
- Menambah 916 frasa pemasaran dan komunikasi untuk cadangan.
- Menambah 1,106 frasa teknologi maklumat untuk cadangan.
- Menambah 1,904 frasa undang-undang dan perundangan untuk cadangan.
- Petunjuk emoji kini menemui nama emoji yang tepat (contohnya "gấu"), serta 1,708 frasa kewangan dan ekonomi.
- Menambah 1,502 frasa perubatan dan kesihatan untuk cadangan.
- Menambah 2,028 frasa kejuruteraan teknikal dan IT untuk cadangan.
- Menambah 2,296 lagi frasa terbina dalam yang biasa untuk cadangan.
- Cadangan frasa kini mengutamakan frasa anda sendiri, kemudian simpulan bahasa terbina dalam, kemudian perkataan kamus; cadangan panjang menggunakan slot emoji apabila kosong.
- Mengutamakan cadangan frasa pilihan, membenarkan bahasa Vietnam dalam medan alamat web dan menyerlahkan kekunci yang ditekan.
- Cadangan menghormati tanda yang anda taip: "chân" tidak lagi mencadangkan "chăng".
- Huruf besar automatik, noktah dengan ruang berganda, bahasa Inggeris untuk medan web dan e-mel, bunyi klik kekunci.
- Pilihan baharu Kedudukan nada: gaya baharu (hoà, thuý) atau gaya lama (hòa, thúy), seperti dalam Vikey
- Pilihan baharu Pulihkan kekunci apabila salah; Semakan ejaan dinamakan semula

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
