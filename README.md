# TGKey

Bộ gõ tiếng Việt cho Android, viết bằng Kotlin, không phụ thuộc thư viện ngoài.

## Tính năng

- Bốn kiểu gõ: Telex, VNI, Microsoft (bố cục Windows), Microsoft (UniKey).
- Đặt dấu thanh đúng vị trí, kể cả `qu`, `gi`, `oa`, `oe`, `uy`, `uô`, `ươ`.
- Kiểm tra âm tiết tiếng Việt trước khi hiển thị.
- Nhận diện tiếng Anh, không ép dấu vào từ tiếng Anh.
- Gợi ý từ theo tiền tố và theo cặp từ, có học.
- Tự sửa lỗi chính tả: gõ không dấu và sai một ký tự.
- Hoàn tác từng phím trong từ đang gõ.
- Cài đặt: kiểu gõ, nhận diện tiếng Anh, kiểm tra âm tiết, rung.

## Cấu trúc

    app/src/main/java/vn/tkey/engine/   bộ máy gõ, thuần Kotlin, không phụ thuộc Android
    app/src/main/java/vn/tkey/ime/      bàn phím, cài đặt, gợi ý, sửa lỗi
    app/src/test/                        kiểm thử JVM + bộ ca CSV
    testcases.csv                        đặc tả chạy được bằng cả Kotlin và Python
    vn_engine.py, run_tests.py           bản tham chiếu Python để đối chiếu

## Build trên Termux

    pkg install git openjdk-17 gradle
    git clone https://github.com/<tai-khoan>/tkey.git
    cd tkey
    gradle assembleDebug

APK nằm ở `app/build/outputs/apk/debug/app-debug.apk`.

## Kiểm thử

    gradle test          # Kotlin, gồm cả bộ ca CSV
    python3 run_tests.py # Python, cùng bộ ca

## Giới hạn hiện tại

- Từ điển có khoảng 8.700 âm tiết (`generate_dictionary.py`) và hơn 54.000 từ ghép dùng để gợi ý
  (`generate_phrases.py`), sinh từ danh sách công khai.
- Chưa có bộ gợi ý theo ngữ cảnh câu.
- Chưa hỗ trợ gõ tắt và macro.

## Ghi công

Danh sách từ tham khảo từ dự án [duyet/vietnamese-wordlist](https://github.com/duyet/vietnamese-wordlist), giấy phép GPL-2.0 (danh sách gốc của Ho Ngoc Duc).

## Giấy phép

GPL-3.0 hoặc mới hơn. Xem file LICENSE và NOTICE.
