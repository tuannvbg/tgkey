# Phát hành TGKey

Quy trình cố định cho mỗi bản phát hành. Làm đúng thứ tự, đừng nhảy bước.

## 1. Quy ước phiên bản

- Bản `1.0.N` có `versionCode = 100000 + N * 10`.
- Ví dụ: 1.0.4 -> 100040, 1.0.5 -> 100050, 1.0.43 -> 100430.
- Ba chỗ phải cùng một số: `versionName` và `versionCode` trong `app/build.gradle.kts`, và `VER` trong `docs/index.html`.
- `SHA` trong `docs/index.html` là vân tay chứng chỉ ký. Không đổi.

## 2. Cập nhật nội dung

Mỗi bản phát hành cần:

- Mục "What's new" cho phiên bản mới trong 22 file `README.<lang>.md`, số dòng khớp nhau giữa các ngôn ngữ.
- Cùng nội dung đó trong `docs/index.html`.
- Chuỗi giao diện mới (nếu có) trong mọi `app/src/main/res/values*/strings*.xml`.

## 3. Kiểm tra trước khi commit

Cả ba phải sạch:

    python3 tools/check_strings.py
    python3 tools/check_scripts.py
    git diff --check

`check_strings.py` báo số chuỗi chưa dịch; con số này là thông tin, không phải lỗi chặn.
`check_scripts.py` là heuristic, có thể báo nhầm ký tự hợp lệ — xem từng trường hợp, đừng sửa mù.

## 4. Build và thử trên máy

Đẩy `dev` lên là workflow tự build:

    git push origin dev

Mở tab Actions, đợi job `build-apk` xanh, tải artifact `TGKey-v<version>`, cài lên máy thật và thử các điểm vừa sửa. Đây là bản ký thật, không phải debug.

Workflow chỉ chạy khi push lên `main`/`dev` hoặc bấm tay. Nó không chạy khi push tag và không tự tạo GitHub Release.

## 5. Hợp vào main, đặt tag

Chỉ làm sau khi bản build thử chạy đúng:

    git checkout main
    git pull --ff-only
    git merge --no-ff dev -m "release: TGKey <version>"
    git push origin main
    git tag -a v<version> -m "TGKey <version>"
    git push origin v<version>
    git checkout dev

## 6. Tạo Release thủ công

Vào GitHub > Releases > chọn tag `v<version>` > đính file `TGKey-v<version>.apk` lấy từ artifact > mô tả lấy từ mục "What's new" của bản đó.

Bước này chưa tự động. Nếu sau này thêm `softprops/action-gh-release` chạy khi đẩy tag `v*` thì bỏ được bước này.

## 7. Nếu có gì sai

Dừng trước bước hợp vào `main`. Sửa trên `dev`, đẩy lại để build lại, thử lại. Không đặt tag cho bản chưa thử.
