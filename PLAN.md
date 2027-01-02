# PLAN.md - Kế hoạch đưa tính năng từ TKey sang TGKey

Nguồn tham khảo: [tuannvbg/TKey](https://github.com/tuannvbg/TKey) (GPL-3.0), phát triển tiếp từ Vikey (Tony Dinh, GPL-3.0), dựa trên OpenKey (Tuyen Mai, GPL-3.0).

Nguyên tắc làm việc:
- Mỗi lần chỉ làm một nhóm nhỏ, push, chờ CI xanh rồi mới sang nhóm kế.
- Chuyển mã thuần Kotlin của TKey thì giữ ghi chú nguồn ở đầu file. Không đưa C++/JNI hay mô hình `.bin` vào TGKey.
- Mỗi mục xong phải thử trên máy thật rồi mới đánh dấu [x].

Chú thích: [x] đã đưa vào gói, [ ] chưa làm. Đã đưa vào gói nghĩa là đã viết mã, chưa chắc đã build và thử trên máy.

## 1. Đã làm

- [x] Kiểu gõ: Telex, Telex Smart, VNI, Microsoft (đã gộp)
- [x] Giao diện: 22 bảng màu (màu tham khảo từ VietTelex, MIT)
- [x] Ghi chú, bộ nhớ tạm, gõ tắt kiểu TKey: 3 tab, ghim ★, tìm kiếm, sắp xếp, XOÁ HẾT bấm hai lần, giữ lâu để Sửa/Xoá có xác nhận, nhập liên tục và có thông báo khi lưu
- [x] Ứng dụng tắt TGKey (Termux, game): `ExcludedApps.kt`
- [x] Sao lưu / khôi phục JSON, định dạng theo TKey: `Backup.kt`
- [x] Máy tính nhanh trên thanh gợi ý: `Calc.kt` (gõ `2+3=`)
- [x] Công cụ chữ khi bôi đen: bỏ dấu, Title Case, HOA, thường: `TextTools.kt`
- [x] Hàng phím lập trình (Esc, Tab, Ctrl, mũi tên, / - |) và công tắc hàng số
- [x] Caps Lock, ưu tiên tiếng Việt, sửa `hown`, `howw`, `oiw`
- [x] Ưu tiên tuyệt đối tiếng Việt: cách đọc nào ra âm tiết hợp lệ thì luôn dùng (`bee` ra bê, `been` ra bên, `see` ra sê, `as` ra á); gõ `w` lần hai sau ơ/ư/ă thì ra chữ w (`howw` ra how). Chữ Anh chỉ được giữ khi không thể là tiếng Việt (smart, download, software)
- [x] Chế độ một tay (trái/phải, nút đổi bên và về toàn chiều rộng) và cỡ phím 80-130% (đã viết, chờ build và thử)

Đã thử trên máy (27/12): máy tính nhanh (475.000 / 475000), công cụ chữ khi bôi đen, hàng phím lập trình hiện đúng. Cần thử: chế độ một tay, cỡ phím.

## 2. Việc kế tiếp (dễ, thay đổi bố cục)

- [ ] Cảm giác gõ (độ nhạy). Tham khảo `TypingFeel.kt`
- [ ] Gõ cách hai lần ra dấu chấm, tự viết hoa đầu câu (nếu chưa có đủ)
- [ ] Giữ phím để ra ký tự phụ (ă â á ... đ), bong bóng xem trước phím

## 3. Việc vừa (cần dữ liệu hoặc nhiều giao diện)

- [x] Gợi ý emoji trên thanh gợi ý ("mưa" ra 🌧): `EmojiHints.kt` (đã viết, chờ build và thử)
- [ ] Bảng emoji có tìm kiếm và danh mục. Tham khảo `EmojiKeyboardView.kt`
- [ ] Emoji riêng của người dùng (từ -> emoji). Tham khảo `UserEmoji.kt`
- [x] Gợi ý cụm từ và thành ngữ: `Idioms.kt` + `phrases_vi.txt` (đã viết, chờ build và thử)
- [ ] Từ đã học từ tệp, gợi ý từ kế tiếp bằng mô hình (cần dữ liệu lớn). Tham khảo `UserWords.kt`, `NextWords.kt`
- [ ] Ngôn ngữ riêng cho từng ứng dụng. Tham khảo `AppLangLock.kt`
- [ ] Bỏ qua nội dung nhạy cảm (mật khẩu) khi lưu bộ nhớ tạm
- [ ] Cảnh báo khi rời bảng ghi chú mà chưa lưu
- [ ] Kéo trên phím cách để di chuyển con trỏ

## 4. Việc nặng (làm sau cùng)

- [ ] Tự sửa lỗi gõ trượt phím và mô hình chạm. Tham khảo `TapModel.kt`, `SuggestLM.kt`, `SuggestNN.kt` (cần mô hình dữ liệu lớn)
- [x] Bài tập gõ Telex/VNI (19 dòng) và ô "Thử bàn phím" ở đầu Cài đặt: `TypingLessonActivity.kt` (đã viết, chờ build và thử)
- [ ] Phòng thử "tự đóng dấu" (SmartRoomScreen)
- [ ] Đa ngôn ngữ giao diện (TKey có 15 ngôn ngữ)
- [ ] Hiệu ứng lễ hội, pháo hoa, âm phím. Tham khảo `Festivals.kt`, `SeasonalEffect.kt`, `Haptics.kt`

## 5. Giấy phép và ghi công

- [ ] Thêm file `LICENSE` (GPL-3.0) vào repo TGKey
- [ ] Thêm mục "Ghi công" trong tab Giới thiệu: Vikey (Tony Dinh), OpenKey (Tuyen Mai), TKey (tuannvbg), VietTelex (Phil Trinh, MIT, chỉ bảng màu)
- [ ] Giữ ghi chú nguồn ở đầu mọi file chuyển từ TKey

## 6. Quy trình cho mỗi gói

1. Giải nén gói vào `~/tgkey`, xem `git status --short`.
2. `git add -A`, `git commit`, `git push`.
3. `gh run list --limit 4`: chờ `test` và `build-apk` cùng xanh, đúng tiêu đề commit mới.
4. Cài APK, thử các mục "cần thử trên máy" ở trên.
5. Nếu đỏ: `gh run view --log-failed | grep -E "^e: " | head -20` rồi gửi dòng lỗi.
6. Đánh dấu [x] khi đã thử trên máy.

## 7. Dọn dẹp còn tồn

- [ ] Xoá `tgkey-theme-confirm-delete.patch` bị kéo nhầm vào repo (nếu còn)
- [ ] Rút gọn dòng "Chọn TGKey làm bàn phím mặc định" cho vừa một dòng
- [ ] Tăng padding cuối trang Cài đặt để thanh điều hướng dưới không che dòng cuối

## Chuyển VI / EN

- [ ] Đã có bản vá, chờ CI và thử trên máy: chạm VI/EN để đổi ngôn ngữ, giữ để chọn kiểu gõ tiếng Việt.

## 8. Từ ảnh chụp màn hình TKey (27/12 tối)

- [x] Gợi ý thành ngữ ngay khi đang gõ dở: gõ "có chí" thì ô đầu hiện "chí thì nên", chạm để chèn cả cụm (đã viết, chờ build và thử)
- [x] Ô gợi ý cụm hiển thị "từ vừa gõ + phần còn lại", chạm chỉ chèn phần còn lại (đã viết, chờ build và thử)
- [ ] Gợi ý "từ hay đi sau" kèm từ bạn hay gõ: gõ xong "bão" hiện "bão táp", "bão lũ" (cần bảng từ kế tiếp)
- [x] Màn "Thành ngữ và cụm từ riêng": thêm, sửa, xóa, tìm (đã viết, chờ build và thử)
- [x] Sao lưu JSON có thêm từ đã học, emoji riêng, thành ngữ riêng; 3 công tắc chọn mục xuất/nhập (đã viết, chờ build và thử)
- [ ] Thành ngữ riêng: ẩn cụm có sẵn
- [x] Màn "Emoji riêng cho từ": nhập từ hoặc cụm tối đa 3 từ, tìm emoji theo tên; sửa, xóa, tìm (đã viết, chờ build và thử)
- [x] "Xem và xóa từng từ" đã học, và nút "Xóa các từ đã học" (đã viết, chờ build và thử)
- [ ] "Ngôn ngữ theo ứng dụng": mỗi ứng dụng nhớ VI hoặc EN riêng
- [ ] Công tắc "Nút cài đặt trên dải gợi ý"
- [ ] Nhãn "Kiểu gõ: Telex" ngắn trên dải gợi ý khi mới mở bàn phím (tùy chọn)
- [x] Cài đặt kiểu TKey đã có: "Khi chọn kiểu gõ" (chuyển sang tiếng Việt), "Báo kiểu gõ trên bàn phím", "Tự đóng mũ (thử nghiệm)" với ie/ye/uou, khối cảnh báo + "Vào học gõ chuẩn" + "Gửi góp ý" (đã viết, chờ build và thử)
- [ ] Tự đóng mũ phần uô/ươ (cần bảng từ: cuộc, được, xuống, xương và dấu thanh đổi lựa chọn)
- [x] "Phòng gõ thử" cho Tự đóng mũ: 10 dòng, điểm /100, giây, chữ mỗi phút (đã viết, chờ build và thử)
- [ ] "Tự chuyển Anh/Việt", "Đặt dấu hoà/hòa", "Trả lại phím khi sai" (TGKey đang có "Kiểm tra âm tiết" làm phần gần giống)
- [x] Cỡ emoji trong bảng (TGKey to hoặc Vikey 3 hàng 7 cột), Học từ bạn hay gõ, Tôn trọng chế độ ẩn danh, Gợi ý ở ô web và trình duyệt (đã viết, chờ build và thử)
- [ ] Nút cài đặt trên dải gợi ý có công tắc bật/tắt
- [x] Thư viện thành ngữ mở rộng từ 134 lên 637 cụm (assets/Idioms.txt)
- [ ] Phòng gõ thử: thêm dòng có uô/ươ khi làm xong phần bảng từ
- [x] Kiểu gõ Microsoft theo bố cục Windows: 1–4 ra ă â ê ô, 0 sau d ra đ, [ ra ư, ] ra ơ; số đứng đầu từ vẫn là số; có tab Microsoft trong Học gõ và Phòng gõ thử (đã viết, chờ build và thử)
- [x] Cách đánh số phiên bản theo TKey: 1.0.N, versionCode = 100000 + N × 10; trang Giới thiệu có phiên bản, lời giới thiệu và nhật ký thay đổi
- [x] Nền đa ngôn ngữ 15 ngôn ngữ: mặc định tiếng Anh, values-vi tiếng Việt, 13 ngôn ngữ còn lại lấy bản dịch của TKey cho phần bài học, phòng gõ thử, cảnh báo Tự đóng mũ, dòng báo kiểu gõ; chọn ngôn ngữ ở Giới thiệu
- [ ] Dịch phần còn lại sang 15 ngôn ngữ: chuyển khoảng 330 chuỗi tiếng Việt viết thẳng trong mã (Cài đặt, hộp thoại quản lý, bàn phím) sang tài nguyên, tái dùng bản dịch của TKey nếu có
- [ ] Nút "Bàn phím Microsoft": thêm ơ/ư tiện hơn trên điện thoại (hiện ư ơ ở phím [ và ])

## Học từ TKey, làm sau

Đã so mã TKey (`~/Vikey`, thư mục `Android/` và `Engine/`) với TGKey ngày 01/01/2027. TGKey đã có phần lớn; còn thiếu:

- [x] Biến `{date}`, `{time}`, `{clip}` trong gõ tắt (1.0.7, đã viết, chờ build và thử; TKey: `Macros.kt`)
- [x] Độ rung khi gõ 5 mức, có thanh kéo và rung thử (1.0.7, đã viết, chờ build và thử; TKey: `TypingFeel.kt`)
- [x] Hiệu ứng khi gõ phím: cột nhạc, sóng, gương, chấm sáng, 4 bảng màu (1.0.7, đã thử ổn; TKey: `VisualizerView.kt`, chế độ Default, vùng dải gợi ý)
- [ ] Hiệu ứng khi gõ: vùng "toàn bàn phím" và "tràn lên trên"; kiểu hiển thị viên thuốc nổi của TKey
- [x] Phản hồi riêng cho phím cách: tắt, rung, tiếng, cả hai; 12 âm sinh trong mã, chọn riêng cho tiếng Việt và tiếng Anh (1.0.7, đã viết, chờ build và thử; TKey: `SpaceFeedback.kt`)
- [x] Giữ phím cách để di chuyển con trỏ: trượt ngang dời con trỏ, trượt dọc lên xuống dòng ở ô nhiều dòng; có công tắc tắt (1.0.7, đã viết, chờ build và thử; TKey: `KeyboardView.kt` cursor mode). TGKey chưa có chế độ này nên làm cả ngang lẫn dọc, dùng phím mũi tên
- [ ] Simple Telex 1 và Simple Telex 2 (TKey: lõi C++ `Engine/`, cần định nghĩa lại luật ở Kotlin)
- [ ] Khoá ngôn ngữ theo ứng dụng có hộp thoại quản lý (TKey: `AppLangLock.kt`, `AppLangLockDialog.kt`)
- [ ] Đặt tên trên phím cách: TKey hoặc ngôn ngữ đang gõ (TKey: `SPACE_LABEL`)
- [ ] Kiểu pháo hoa của TKey (`FireworksStyles.kt`; phần pháo hoa trong `VisualizerView.kt` TGKey đã có ở `FestiveView`)
- [ ] Màn sửa gõ tắt: dòng gợi ý các biến `{date}`, `{time}`, `{clip}`
- [ ] Gợi ý bằng mô hình học máy và bigram (TKey: `SuggestLM.kt`, `SuggestNN.kt`, `Engine/BigramData.h`; cần dữ liệu lớn)
- Không làm: nhắc đánh giá (`Nudges`), vì TKey đã bỏ nhắc lỗi do người dùng thấy phiền.

## Từ danh sách ý tưởng (02/01/2027)

Đã có sẵn từ trước: Telex, VNI, Microsoft, gõ tự do dấu, Telex + VNI; tự viết hoa; kiểm tra chính tả; gợi ý thành ngữ và emoji; tự học từ; gõ tắt; ghi chú; máy tính nhỏ (gõ `=`); sao lưu JSON; bài luyện gõ; theme sáng, tối, OLED, tương phản cao; hàng số, một tay, cỡ phím; 22 ngôn ngữ.

- [x] Gợi ý ngày tháng: gõ "hôm nay", "ngày mai", "hôm qua", "hôm kia", "ngày kia" thì gợi ý thêm thứ và ngày (`DateWords.kt`, có kiểm thử; 1.0.7, chờ build và thử)
- [x] Vuốt trái trên phím xóa để xóa cả từ (1.0.7, chờ build và thử)
- [x] Từ ẩn khỏi gợi ý: danh sách do người dùng tự nhập (`HiddenWords.kt`, có kiểm thử; 1.0.7, chờ build và thử)
- [ ] Hoàn tác và làm lại ở mức văn bản: phím Undo/Redo trên bàn phím (đã có hoàn tác trong bộ gõ, chưa có Redo)
- [x] Tự đổi theme theo giờ: giao diện đã chọn ban ngày, giao diện ban đêm theo khoảng giờ tự đặt (`ThemeSchedule.kt`, có kiểm thử; 1.0.7, chờ build và thử)
- [ ] Theme tự tạo: chọn màu nền, phím, nhấn
- [ ] Thống kê gõ cục bộ: tổng số chữ, tốc độ, từ hay gõ nhầm
- [ ] Lịch sử clipboard có ghim, thư viện mẫu văn bản (đã có ghi chú và gõ tắt, xem có gộp được không)
- [ ] Profile bàn phím (công việc, cá nhân, trẻ em)
- [ ] Chế độ game: thu nhỏ, tắt gợi ý và hiệu ứng (đã có danh sách ứng dụng tắt TGKey)
- [ ] Kéo tự do chiều cao bàn phím (hiện có 5 mức cỡ phím)
- [ ] Bộ lọc tự động thêm dấu câu thông minh (cân nhắc: dễ gây phiền, nếu làm thì tắt mặc định)
- [ ] Nhập chữ viết tay (nặng: cần mô hình nhận dạng, để sau)

## Ý tưởng từ Dola AI (02/01/2027)

Ưu tiên theo độ hợp lý: làm trước những ý chạy hoàn toàn trên máy, không cần dữ liệu ngoài.

- [ ] Lịch sử gõ tìm kiếm được: chỉ lưu cụm đã gõ, tắt mặc định, bỏ qua ô mật khẩu, có nút xóa hết (nên làm trước; gần với tính năng tự học từ đang có)
- [ ] Hoàn thành nửa câu từ cụm đã gõ: mở rộng từ cặp từ (`learnPair`, `nextWord`) sang cụm ba đến bốn từ, chỉ học trên máy
- [ ] Đọc to từ vừa gõ bằng `TextToSpeech` của Android (giọng tiếng Việt tùy máy; nhỏ, làm được nhanh)
- [ ] Công thức toán trên dải gợi ý: đổi `a^2` thành `a²` bằng bảng ký tự mũ và chỉ số (làm dạng chữ Unicode, không vẽ công thức)
- [ ] Gợi ý thiếu dấu nghiêm trọng: mở rộng `VietnameseSpellCorrector`, chỉ gợi ý, không tự sửa
- [ ] Gợi ý hashtag: lấy từ các từ khóa đã gõ, biến thành `#tukhoa` không dấu
- [ ] Flashcard học từ trong bàn phím (cần bộ từ vựng riêng; cân nhắc sau)
- [ ] Gõ song ngữ, dịch ngay trên dải gợi ý (cần từ điển dịch ngoại tuyến; nặng)
- [ ] Từ điển đồng nghĩa, trái nghĩa khi nhấn giữ từ (cần dữ liệu từ điển có giấy phép phù hợp)
- [ ] Mini-game luyện gõ (mở rộng `TypingLessonActivity`)

## Học từ FunInput (02/01/2027)

- [x] Hiện dấu nhỏ ở góc phím s, f, r, x, j, z (Telex); VNI, Telex + VNI và Microsoft tự hiện hàng số có ký hiệu ở góc (VNI: 1 đến 5 dấu thanh, 6 đến 9 mũ, râu, trăng, đ, 0 xóa dấu; Microsoft: 1 đến 4 ă â ê ô, 5 đến 9 dấu thanh, 0 đ); tắt mặc định (`HintKeyView.kt`; 1.0.7, chờ build và thử)
- [x] Kiểu Microsoft: phím `,` và `.` thành `[` (ư) và `]` (ơ) có chữ gợi ý ở góc; giữ phím để gõ dấu phẩy, dấu chấm; có công tắc (1.0.7, chờ build và thử)
- [x] Kiểu gõ lai Telex + Microsoft (`Method.TELEX_MS`): dấu thanh bằng chữ Telex hoặc số 5 đến 9 của Microsoft, 1 đến 4 ă â ê ô, `[` `]` ư ơ (1.0.7, chờ build và thử)
- [x] Nhãn kiểu gõ đầy đủ ở menu giữ phím ngôn ngữ (Telex + VNI, không viết T+V); nút VI khi chuyển sang tiếng Việt báo "Tiếng Việt" mặc định, tùy chọn báo tên kiểu gõ (1.0.7, chờ build và thử)
