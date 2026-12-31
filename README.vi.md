# TGKey

**🇻🇳 Tiếng Việt** · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Trên Windows, cờ có thể hiện thành chữ cái (VN, GB). Sửa bằng [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/vi/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** là bộ gõ tiếng Việt cho Android, viết lại từ đầu bằng Kotlin. Dự án lấy ý tưởng từ [TKey](https://github.com/tuannvbg/tkey) của Tuấn Nguyễn, [Vikey](https://vikey.app) của Tony Dinh và OpenKey của Tuyen Mai, và được xây dựng cùng [Perplexity AI](https://www.perplexity.ai). Mã nguồn mở theo giấy phép GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=vi)

## ✨ Tính năng thêm vào

- **⌨️ Kiểu gõ** — Telex, Telex thông minh, VNI và Microsoft. Đổi trong cài đặt, dòng trên bàn phím cho biết kiểu đang dùng. Bộ kiểm tra âm tiết loại những tổ hợp chữ không thể là tiếng Việt nên bạn ít phải sửa hơn.
- **✍️ Dấu tự do** — Gõ dấu sau khi đã gõ chữ: `thong` rồi `o` ra “thông”, `dang` rồi `d` ra “đang”, và xoá trọn chữ cái để gõ nhanh hơn. `duoc` + `d` → `đuoc`.
- **🔤 Phím gõ nhanh** — Telex cải tiến: Gõ đôi ở đầu từ: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th. Gõ uu ra ươ (nuucs ra nước). Gõ nhanh phụ âm đầu: Ở đầu từ: f = ph, j = gi, w = qu. Ví dụ: was ra quá. Chỉ dùng với Telex. Gõ nhanh phụ âm cuối: Sau nguyên âm: h = nh, k = ch, g = ng. Ví dụ: arh ra ảnh.
- **😀 Emoji** — Gợi ý emoji ngay trên dải gợi ý khi gõ từ ("mưa" ra 🌧, "xe hơi" ra 🚗), bảng emoji đầy đủ có tìm kiếm và nhóm, và "Emoji của tôi" để tự ghép từ với emoji. Chọn lưới gốc của Vikey hoặc emoji cỡ lớn.
- **💬 Gợi ý cụm từ** — Ngay sau một từ, dải gợi ý đưa kèm từ hay đi theo ("bão" ra "bão táp"); chạm để thêm cả hai. TGKey học những từ bạn hay gõ, chỉ trên máy bạn, và bỏ qua ô mật khẩu, web, email. Bạn có thể tự thêm thành ngữ và cụm từ.
- **🔄 Tự chuyển Anh/Việt** — Gõ một từ tiếng Anh, bàn phím theo bạn rồi quay lại tiếng Việt. Ô địa chỉ web, email và tìm kiếm web bắt đầu bằng tiếng Anh và trở lại ngôn ngữ của bạn khi bạn rời ô.
- **📝 Ghi chú** — Lưu, ghim, tìm kiếm, sắp xếp, nhập nhiều ghi chú liên tiếp, cảnh báo khi thoát chưa lưu.
- **📋 Bảng nhớ tạm** — Những gì bạn vừa sao chép, sẵn sàng để dán lại. Chạm ngôi sao để ghim, nhấn giữ để xoá.
- **⚡ Gõ tắt** — Gõ viết tắt rồi bấm cách để thay bằng cụm đầy đủ (ví dụ `vn` thành "Việt Nam"); có ghim, tìm kiếm, sắp xếp, xóa có xác nhận.
- **🎨 Giao diện và hàng số** — Sáng, tối, OLED, tương phản cao và nhiều bảng màu khác, hoặc theo hệ thống. Có hàng số, hàng phím cho lập trình viên, chỉnh cỡ phím và chế độ một tay.
- **🚫 Ứng dụng tắt TGKey** — Ở những ứng dụng bạn chọn, bàn phím gõ đúng phím bạn bấm: không Telex, không gợi ý, không tự sửa. Hợp với Termux hay game.
- **🗣️ Ngôn ngữ theo ứng dụng** — Mỗi ứng dụng có thể tự mở bằng tiếng Việt hoặc tiếng Anh. Rời ứng dụng, TGKey trả lại ngôn ngữ bạn đang dùng.
- **🎓 Học gõ** — Luyện Telex, VNI hoặc Microsoft qua 19 dòng ngắn, rồi thử Tự đóng mũ trong phòng gõ thử: 10 dòng, điểm trên 100 và tốc độ gõ.
- **💾 Xuất và nhập** — Sao lưu ghi chú, gõ tắt, từ đã học, emoji và thành ngữ của bạn ra file JSON; nhập sẽ gộp và bỏ mục trùng.
- **🌐 22 ngôn ngữ giao diện** — Cài đặt, các bảng trên bàn phím và ghi chú bản dựng đều theo ngôn ngữ bạn chọn cho TGKey.
- **🎆 Lễ hội** — Hiệu ứng và pháo hoa vào ngày lễ

## 🆕 Có gì mới ở 1.0.4

- Thêm hiệu ứng cho nút VI/EN: chọn 6 kiểu (kể cả ngẫu nhiên hoặc tắt), hiện khi đổi ngôn ngữ hoặc khi tự chuyển.
- Hàng công cụ dùng icon phẳng một nét, dàn đều, thêm nút Emoji và nút Dán.
- Thêm công tắc ẩn phím Emoji cạnh phím cách để phím cách rộng hơn; emoji vẫn mở được từ hàng công cụ.
- Hàng công cụ mở rộng được, gồm Ghi chú, Giao diện và Cài đặt.
- Telex: bấm lại phím dấu để bỏ dấu giờ giữ lại chữ đã gõ (aaa → aa, ddd → dd, keeep → keep).
- Cài đặt và các chuỗi mới đã có đủ 22 ngôn ngữ.
- Thêm Tự chuyển Anh/Việt (mặc định tắt): ở chế độ Việt, gặp từ tiếng Anh bàn phím tự chuyển sang tiếng Anh. Khi tắt, bàn phím tuyệt đối không tự chuyển.
- Tự chuyển dùng danh sách từ tiếng Anh của TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); từ đọc ra được một âm tiết tiếng Việt vẫn giữ tiếng Việt.

## 📸 Ảnh chụp màn hình

<table>
<tr><td align="center" width="33%"><img src="docs/images/vi/01-typing.jpg" width="200" alt="Gõ Telex"><br><sub>Gõ Telex</sub></td><td align="center" width="33%"><img src="docs/images/vi/02-emoji-strip.jpg" width="200" alt="Emoji trên dải gợi ý"><br><sub>Emoji trên dải gợi ý</sub></td><td align="center" width="33%"><img src="docs/images/vi/03-emoji-panel.jpg" width="200" alt="Bảng emoji"><br><sub>Bảng emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/vi/04-notes.jpg" width="200" alt="Ghi chú"><br><sub>Ghi chú</sub></td><td align="center" width="33%"><img src="docs/images/vi/05-clipboard.jpg" width="200" alt="Bảng nhớ tạm"><br><sub>Bảng nhớ tạm</sub></td><td align="center" width="33%"><img src="docs/images/vi/06-shortcuts.jpg" width="200" alt="Gõ tắt"><br><sub>Gõ tắt</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/vi/07-themes.jpg" width="200" alt="Giao diện"><br><sub>Giao diện</sub></td><td align="center" width="33%"><img src="docs/images/vi/08-tools.jpg" width="200" alt="Tiện ích"><br><sub>Tiện ích</sub></td><td align="center" width="33%"><img src="docs/images/vi/09-apps-off.jpg" width="200" alt="Ứng dụng tắt TGKey"><br><sub>Ứng dụng tắt TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/vi/10-language-per-app.jpg" width="200" alt="Ngôn ngữ theo ứng dụng"><br><sub>Ngôn ngữ theo ứng dụng</sub></td><td align="center" width="33%"><img src="docs/images/vi/11-learn-typing.jpg" width="200" alt="Học gõ tiếng Việt"><br><sub>Học gõ tiếng Việt</sub></td><td align="center" width="33%"><img src="docs/images/vi/12-tryout-room.jpg" width="200" alt="Phòng gõ thử Tự đóng mũ"><br><sub>Phòng gõ thử Tự đóng mũ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/vi/13-one-handed-left.jpg" width="200" alt="Chế độ một tay: Trái"><br><sub>Chế độ một tay: Trái</sub></td><td align="center" width="33%"><img src="docs/images/vi/14-one-handed-right.jpg" width="200" alt="Chế độ một tay: Phải"><br><sub>Chế độ một tay: Phải</sub></td><td align="center" width="33%"><img src="docs/images/vi/15-about.jpg" width="200" alt="Giới thiệu và thay đổi gần đây"><br><sub>Giới thiệu và thay đổi gần đây</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/vi/16-settings.jpg" width="200" alt="Phím gõ nhanh"><br><sub>Phím gõ nhanh</sub></td><td align="center" width="33%"><img src="docs/images/vi/17-festival.jpg" width="200" alt="Lễ hội"><br><sub>Lễ hội</sub></td><td align="center" width="33%"><img src="docs/images/vi/18-festival-tools.jpg" width="200" alt="Hiệu ứng và pháo hoa vào ngày lễ"><br><sub>Hiệu ứng và pháo hoa vào ngày lễ</sub></td></tr>
</table>

## 🌐 22 ngôn ngữ giao diện

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Tải và cài đặt

Tải file APK trong mục Assets của bản phát hành mới nhất tại [Releases](https://github.com/tuannvbg/tgkey/releases). Sau khi cài, vào Cài đặt của điện thoại, bật bàn phím TGKey và chọn làm bàn phím đang dùng.

## 🤝 TGKey và Vikey

- **Vikey** do Tony Dinh thiết kế và phát triển, dựa trên dự án mã nguồn mở **OpenKey** của Tuyen Mai.
- **TKey** của Tuấn Nguyễn phát triển từ Vikey. **TGKey** bắt đầu từ một dự án trống: một mã nguồn Kotlin nhỏ, dễ đọc, trong đó bộ máy gõ, dải gợi ý và màn hình cài đặt đều được viết riêng cho ứng dụng này. TGKey không liên kết với tác giả Vikey.
- Nếu bạn muốn dùng ứng dụng gốc, hãy dùng Vikey tại [vikey.app](https://vikey.app).

## 🐞 Góp ý và báo lỗi

Mở [Issues](../../issues/new) trên GitHub (cần tài khoản GitHub). Hãy ghi rõ phiên bản (xem ở cuối màn hình cài đặt TGKey) và các bước tái hiện.

## 🙏 Ghi công và giấy phép

- Vikey, thiết kế và phát triển bởi Tony Dinh.
- OpenKey, bởi Tuyen Mai.
- TKey, của Tuấn Nguyễn (@tuannvbg): nguồn của nhiều ý tưởng, cùng kho thành ngữ, gợi ý emoji và một số bản dịch giao diện được dùng lại ở đây.
- Mã nguồn theo giấy phép **GPL-3.0**; TGKey cũng phát hành theo GPL-3.0. Xem file `LICENSE`.
- Termux — Fredrik Fornwall khởi tạo, nay do Agnostic Apollo và Henrik Grimler cùng nhóm Termux duy trì: nơi build và chạy thử TGKey.
- GitHub và GitHub Actions, sáng lập bởi Tom Preston-Werner, Chris Wanstrath, P. J. Hyett và Scott Chacon: lưu mã nguồn, build và ký APK phát hành.
- Một số bảng màu giao diện tham khảo từ VietTelex của Phil Trinh (giấy phép MIT).

## 🔐 Chữ ký chính thức

Mọi bản APK TGKey phát hành trên GitHub Releases đều được ký bằng cùng một khóa.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
