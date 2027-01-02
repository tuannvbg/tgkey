# TGKey

**🇻🇳 Tiếng Việt** · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Trên Windows, cờ có thể hiện thành chữ cái (VN, GB). Sửa bằng [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/vi/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** là bộ gõ tiếng Việt cho Android, viết lại từ đầu bằng Kotlin. Dự án lấy ý tưởng từ [TKey](https://github.com/tuannvbg/tkey) của Tuấn Nguyễn, [Vikey](https://vikey.app) của Tony Dinh và OpenKey của Tuyen Mai, và được xây dựng cùng [Perplexity AI](https://www.perplexity.ai). Mã nguồn mở theo giấy phép GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=vi)

## ✨ Tính năng thêm vào

- **⌨️ Kiểu gõ** — Telex, Telex thông minh, VNI và Microsoft. Đổi trong cài đặt, dòng trên bàn phím cho biết kiểu đang dùng. Bộ kiểm tra âm tiết loại những tổ hợp chữ không thể là tiếng Việt nên bạn ít phải sửa hơn.
- **🔀 Kiểu gõ lai và học kiểu gõ** — Telex + VNI và Telex + Microsoft cho gõ dấu bằng chữ hoặc bằng số trong cùng một từ, không phải đổi chế độ. Bật dấu nhỏ trên phím để học kiểu gõ ngay trên bàn phím.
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

## 🆕 Có gì mới ở 1.0.7
- Thêm hai kiểu gõ lai: Telex + VNI và Telex + Microsoft. Trong cùng một từ, gõ dấu bằng chữ hay bằng số đều được, không phải đổi chế độ.
- Học kiểu gõ ngay trên phím: bật Hiện dấu nhỏ trên phím thì mỗi phím ghi dấu của nó ở góc (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: hàng số tự hiện, mỗi số có ký hiệu riêng).
- Microsoft và Telex + Microsoft: phím dấu phẩy và dấu chấm thành [ (ư) và ] (ơ) kèm chữ gợi ý; giữ phím để gõ dấu phẩy hoặc dấu chấm.
- Gõ dấu tự do dùng được cả ở VNI và các kiểu gõ lai.
- Danh sách kiểu gõ ghi tên đầy đủ (Telex + VNI, Telex + Microsoft) thay cho mã viết tắt. Khi bàn phím chuyển sang tiếng Việt, nút VI báo Tiếng Việt; có thêm tùy chọn báo tên kiểu gõ.
- Thêm hiệu ứng khi gõ phím trên dải gợi ý: cột nhạc, sóng, gương, chấm sáng, với 4 bảng màu. Mặc định tắt.
- Cảm giác gõ: chọn 1 trong 5 mức rung để phím phản hồi nhẹ hay mạnh theo ý bạn.
- Phản hồi phím cách: rung, tiếng hoặc cả hai, có 12 âm thanh dựng sẵn, chọn riêng cho tiếng Việt và tiếng Anh. Mặc định tắt.
- Giữ phím cách rồi trượt ngang để dời con trỏ, trượt dọc để lên xuống dòng ở ô nhiều dòng. Có thể tắt.
- Vuốt trái trên phím xóa để xóa cả từ.
- Gõ tắt dùng được {date}, {time} và {clip}, tự điền ngày hôm nay, giờ hiện tại và nội dung clipboard khi mở rộng.
- Gợi ý ngày tháng: gõ hôm nay, ngày mai hoặc hôm qua thì dải gợi ý đưa ra ngày đầy đủ kèm thứ.
- Từ ẩn: liệt kê những từ bạn không muốn thấy trong gợi ý.
- Tự đổi giao diện theo giờ: chọn giao diện ban đêm và khung giờ, bàn phím tự chuyển.

## 🆕 Có gì mới ở 1.0.6
- Sửa lỗi gõ: download và doww ra đúng, chữ d trong từ có chữ ngoại lai không còn thành đ.

## 🆕 Có gì mới ở 1.0.5
- Thêm CleverType, một kiểu thanh gợi ý mới: nút menu thành nút hộp công cụ, mở menu có biểu tượng cho từng chức năng.
- Menu CleverType có Chọn tất cả, Cắt, Sao chép và Dán cho ô đang gõ.
- Đổi ngôn ngữ giao diện ngay trên bàn phím: menu liệt kê mọi ngôn ngữ, ngôn ngữ đang dùng có dấu ✓.
- Chọn cỡ bàn phím (Nhỏ, Mặc định hoặc Lớn) từ menu, áp dụng ngay.
- Sửa lỗi: chữ d đầu từ tiếng Anh (dropdown) không còn thành đ, còn từ tiếng Việt như đang, trường, đi vẫn gõ bình thường.
- Nhãn phím cách: chọn TGKey, Vietnamese hoặc Dấu cách (kèm English), nhãn đổi ngay khi bạn đổi cài đặt.
- Sửa lỗi tự viết hoa trong ô chat thường như Dola AI, nên câu như “Em ơi” giờ bắt đầu bằng chữ hoa.

## 🆕 Có gì mới ở 1.0.4
- Thêm hiệu ứng cho nút VI/EN: chọn 6 kiểu (kể cả ngẫu nhiên hoặc tắt), hiện khi đổi ngôn ngữ hoặc khi tự chuyển.
- Hàng công cụ dùng icon phẳng một nét, dàn đều, thêm nút Emoji và nút Dán.
- Thêm công tắc ẩn phím Emoji cạnh phím cách để phím cách rộng hơn; emoji vẫn mở được từ hàng công cụ.
- Hàng công cụ mở rộng được, gồm Ghi chú, Giao diện và Cài đặt.
- Telex: bấm lại phím dấu để bỏ dấu giờ giữ lại chữ đã gõ (aaa → aa, ddd → dd, keeep → keep).
- Cài đặt và các chuỗi mới đã có đủ 22 ngôn ngữ.

## 🆕 Có gì mới ở 1.0.3
- Thêm Tự chuyển Anh/Việt (mặc định tắt): ở chế độ Việt, gặp từ tiếng Anh bàn phím tự chuyển sang tiếng Anh. Khi tắt, bàn phím tuyệt đối không tự chuyển.
- Tự chuyển dùng danh sách từ tiếng Anh của TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); từ đọc ra được một âm tiết tiếng Việt vẫn giữ tiếng Việt.

## 🆕 Có gì mới ở 1.0.2
- Thêm Lễ hội: tuyết, hoa rơi, pháo giấy và pháo hoa vào 18 ngày lễ (dương lịch và âm lịch), kèm lời chúc bằng 22 ngôn ngữ.
- Lễ hội nằm ở tab Tiện ích: chọn Theo ngày lễ, Tắt hoặc một hiệu ứng riêng, chọn kiểu pháo hoa và bật tắt từng ngày lễ.
- Thêm câu chúc thường ngày kèm emoji, hiện ngẫu nhiên khi bạn tự chọn hiệu ứng; có công tắc tắt emoji.
- Thêm Tắt hôm nay: tắt hiệu ứng lễ hội chỉ trong một ngày.
- Biểu ngữ Lễ hội, tuyết và câu chúc giờ hợp màu theme bàn phím.

## 🆕 Có gì mới ở 1.0.1
- Thêm 3 tùy chọn trong cài đặt: Telex cải tiến (cc = ch, nn = ng, uu = ươ …), gõ nhanh phụ âm đầu (f = ph, j = gi, w = qu) và gõ nhanh phụ âm cuối (h = nh, k = ch, g = ng).
- Sửa: gạch của d được nhận ngay từ đầu từ, nên duoc rồi d, w, j ra được.
- Sửa: dấu thanh đặt đúng trên ư do phím w đứng một mình tạo ra (twj → tự).
- Thêm 7 ngôn ngữ giao diện (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): tổng cộng 22 ngôn ngữ.
- Bối cảnh gợi ý giờ mặc định là Nâng cao: gợi ý từ tiếp theo sau khi gõ dấu cách.
- Bài học gõ không còn tự viết hoa chữ đầu trong ô luyện tập.
- Gợi ý cụm từ nhận cả hai kiểu dấu (khoẻ và khỏe là cùng một từ).
- Thêm vạch ngăn và khoảng đệm hai bên giữa các ô gợi ý ở mọi giao diện.
- Thêm Bối cảnh gợi ý: Tiêu chuẩn giữ các từ đã gõ trong ô trò chuyện. Nâng cao thêm gợi ý từ tiếp theo.
- Hộp thoại Ghi chú và Phím tắt giờ theo phong cách TKey.
- Phím tắt plxt giờ thay từ bằng Perplexity thay vì nối thêm vào sau.
- Thêm 180 cụm từ du lịch, khách sạn và ăn uống để gợi ý.
- Thêm 97 cụm từ y tế, nhà thuốc và dịch vụ sức khỏe để gợi ý.
- Thêm 87 cụm từ năng lượng, môi trường và biến đổi khí hậu để gợi ý.
- Thêm 187 cụm từ công nghệ thông tin, viễn thông và chuyển đổi số để gợi ý.
- Thêm 158 cụm từ tài chính, ngân hàng và đầu tư để gợi ý.
- Thêm 143 cụm từ giáo dục, đào tạo và việc làm để gợi ý.
- Thêm 159 cụm từ nông nghiệp, nông thôn và thủy sản để gợi ý.
- Thêm 269 cụm từ y khoa, chăm sóc sức khỏe và sức khỏe để gợi ý.
- Thêm 149 cụm từ giao thông, vận tải và logistics để gợi ý.
- Thêm 156 cụm từ năng lượng, điện và nhiên liệu để gợi ý.
- Thêm 196 cụm từ môi trường, khí hậu và sinh thái để gợi ý.
- Thêm 211 cụm từ khoa học, công nghệ và kỹ thuật để gợi ý.
- Thêm 158 cụm từ pháp luật, hành chính và thủ tục để gợi ý.
- Thêm 211 cụm từ kinh tế, tài chính và chứng khoán để gợi ý.
- Thêm 324 cụm từ giáo dục, trường học và học tập để gợi ý.
- Thêm 351 cụm từ sức khỏe, y tế và bệnh tật để gợi ý.
- Thêm 448 cụm từ ẩm thực, du lịch và mua sắm để gợi ý.
- Thêm 395 cụm từ thể thao, giải trí và trò chơi để gợi ý.
- Thêm 318 cụm từ khoa học, công nghệ và AI để gợi ý.
- Thêm 1.146 cụm từ Việt-Anh xen kẽ để gợi ý.
- Thêm 472 cụm từ gia đình, nuôi dạy con và làm đẹp để gợi ý.
- Thêm 336 cụm từ văn hóa, lịch sử, tôn giáo, kinh tế và xã hội để gợi ý.
- Thêm 413 cụm từ hành chính, chính trị, ngoại giao và quân sự để gợi ý.
- Thêm 383 cụm từ khoa học tự nhiên để gợi ý.
- Thêm 827 cụm từ nông nghiệp, thủy sản, môi trường và năng lượng để gợi ý.
- Thêm 589 cụm từ thể thao để gợi ý.
- Thêm 739 cụm từ xây dựng, kiến trúc và nội thất để gợi ý.
- Thêm 832 cụm từ du lịch, khách sạn, nhà hàng và ẩm thực để gợi ý.
- Thêm 794 cụm từ giáo dục và đào tạo để gợi ý.
- Thêm 876 cụm từ hành chính và dịch vụ công để gợi ý.
- Thêm 1.036 cụm từ văn phòng và nhân sự để gợi ý.
- Thêm 1.300 cụm từ đời sống hằng ngày và nhắn tin để gợi ý.
- Thêm 916 cụm từ tiếp thị và truyền thông để gợi ý.
- Thêm 1.106 cụm từ công nghệ thông tin để gợi ý.
- Thêm 1.904 cụm từ pháp luật và pháp lý để gợi ý.
- Gợi ý emoji giờ tìm đúng tên emoji (ví dụ "gấu"), cùng 1.708 cụm từ tài chính và kinh tế.
- Thêm 1.502 cụm từ y tế và sức khỏe để gợi ý.
- Thêm 2.028 cụm từ kỹ thuật công trình và công nghệ thông tin để gợi ý.
- Thêm 2.296 cụm từ thông dụng có sẵn để gợi ý.
- Gợi ý cụm từ giờ ưu tiên cụm từ của bạn, rồi đến thành ngữ có sẵn, rồi đến từ điển; gợi ý dài dùng ô emoji khi ô đó trống.
- Ưu tiên gợi ý cụm từ đã chọn lọc, cho phép tiếng Việt trong ô địa chỉ web, và làm nổi phím đang nhấn.
- Gợi ý tôn trọng dấu bạn gõ: "chân" không còn gợi ý "chăng".
- Tự viết hoa, chấm khi cách hai lần, tiếng Anh cho ô web và email, âm thanh bấm phím.
- Tùy chọn Kiểu đặt dấu mới: kiểu mới (hoà, thuý) hoặc kiểu cũ (hòa, thúy), như Vikey
- Tùy chọn Khôi phục phím khi gõ sai; Kiểm tra chính tả được đổi tên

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
