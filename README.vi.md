# TGKey

**TGKey** là bộ gõ tiếng Việt cho Android, viết lại từ đầu bằng Kotlin. Dự án lấy ý tưởng từ [TKey](https://github.com/tuannvbg/tkey) của Tuấn Nguyễn, [Vikey](https://vikey.app) của Tony Dinh và OpenKey của Tuyen Mai, và được xây dựng cùng [Perplexity AI](https://www.perplexity.ai).

TGKey là phần mềm mã nguồn mở theo giấy phép GPL-3.0.

## Vì sao có thêm một bộ gõ nữa

TKey phát triển từ Vikey và giữ nguyên bộ máy gõ của Vikey. TGKey thì bắt đầu từ một dự án trống: một mã nguồn Kotlin nhỏ, dễ đọc, trong đó bộ máy gõ, dải gợi ý và màn hình cài đặt đều được viết riêng cho ứng dụng này. Mục tiêu là một bộ gõ dễ đọc, dễ kiểm thử và dễ sửa.

## Làm cùng Perplexity AI

TGKey được viết theo cách vibe-coding. Ý tưởng, các quy tắc gõ tiếng Việt và mọi lần thử trên máy thật đều do con người làm; phần mã được viết cùng Perplexity AI. Người làm vẫn phải tự thử và chịu trách nhiệm về kết quả.

## Tính năng

| Tính năng | Mô tả |
|---|---|
| ⌨️ Kiểu gõ | Telex, Telex thông minh, VNI và Microsoft. Đổi trong cài đặt, dải gợi ý hiện kiểu đang dùng. |
| ✅ Kiểm tra âm tiết | Bộ máy loại những tổ hợp chữ không thể là âm tiết tiếng Việt, nhờ vậy gõ ít và sửa ít hơn. |
| 💬 Gợi ý cụm từ | Sau một từ, dải gợi ý đưa ra những từ thường đi sau nó. Hai chế độ: Chuẩn giữ dải gợi ý gọn, Nâng cao gợi ý từ tiếp theo ngay sau khi gõ dấu cách. Cách so khớp không phân biệt vị trí dấu, nên `khoẻ` và `khỏe` là một từ. |
| 🌐 Nhận biết tiếng Anh | Gõ một từ tiếng Anh, bộ gõ theo bạn rồi quay lại tiếng Việt. Ở ô địa chỉ web, email và tìm kiếm web, bộ gõ bắt đầu bằng tiếng Anh và trở lại ngôn ngữ của bạn khi rời ô. |
| 🔤 Dấu và chữ hoa | `ie` thành `iê`, `ye` thành `yê`, `uou` thành `ươu` tự động. Chữ đầu câu được viết hoa, trừ ô tập trong bài học gõ. |
| 📝 Ghi chú | Viết, sửa và giữ các ghi chú ngắn ngay trong bộ gõ. |
| 📋 Bộ nhớ tạm | Những gì bạn vừa sao chép, sẵn sàng để dán lại. Nhấn giữ để xoá. |
| ⚡ Gõ tắt | Mỗi dòng một mục theo dạng `keyword=text`; gõ từ khoá rồi nhấn dấu cách để mở ra. |
| 🎨 Giao diện và phím | Sáng, tối, xanh dương hoặc theo hệ thống. Có công tắc riêng cho âm thanh phím và rung. |
| ␣ Chi tiết nhỏ | Nhấn dấu cách hai lần để được dấu chấm và một dấu cách. Một vạch mảnh trên dải gợi ý cho biết kiểu gõ và việc tự đóng dấu đang bật hay tắt. |
| 🌍 15 ngôn ngữ giao diện | Màn hình cài đặt và các bảng trong bộ gõ theo ngôn ngữ bạn chọn. |

## Ngôn ngữ giao diện

Tiếng Việt và tiếng Anh đã đầy đủ. Mười ba ngôn ngữ còn lại đã dịch phần cài đặt chính và màn hình giới thiệu: 中文, Русский, Français, Deutsch, Українська, Čeština, 日本語, 한국어, ខ្មែរ, ລາວ, हिन्दी, தமிழ், Беларуская.

Chọn ngôn ngữ ở **Cài đặt bàn phím › Ngôn ngữ giao diện**.

## Tải và cài đặt

Tải APK trong mục Assets của bản phát hành mới nhất ở [Releases](../../releases). Sau khi cài, mở Cài đặt của máy, bật bàn phím TGKey và chọn làm bàn phím đang dùng.

## Góp ý và báo lỗi

Mở [Issues](../../issues/new) trên GitHub. Bạn ghi kèm phiên bản, hiện ở cuối màn hình cài đặt TGKey, và các bước để gặp lỗi.

## Ghi công và giấy phép

- TKey, của Tuấn Nguyễn ([@tuannvbg](https://github.com/tuannvbg)): nguồn của nhiều ý tưởng, cùng kho thành ngữ, gợi ý emoji và một số bản dịch giao diện được dùng lại ở đây.
- Vikey, do Tony Dinh thiết kế và xây dựng.
- OpenKey, của Tuyen Mai.
- TGKey: viết lại từ đầu bằng Kotlin, cùng Perplexity AI.
- Mã nguồn theo giấy phép **GPL-3.0**; TGKey cũng phát hành theo GPL-3.0. Xem tệp `LICENSE`.

## Chữ ký chính thức

Mọi APK của TGKey phát hành trên GitHub Releases đều được ký bằng cùng một khoá.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
