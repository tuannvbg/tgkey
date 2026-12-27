# Chay TKey tren Termux

## 1. Cai goi can thiet

    pkg update && pkg upgrade -y
    pkg install -y git gh openjdk-17 gradle unzip

Kiem tra:

    java -version     # phai la 17
    gradle -v         # can 8.7 tro len

Neu gradle cu hon 8.7:

    pkg install -y gradle
    # hoac tai gradle 8.7 thu cong va dat vao PATH

## 2. Lay ma nguon

    termux-setup-storage
    cd ~
    cp /sdcard/Download/tkey.zip .
    unzip tkey.zip -d tkey
    cd tkey

## 3. Chay kiem thu (khong can Android SDK)

    python3 run_tests.py

Ket qua mong doi: 99/99 ca dat.

## 4. Build APK

Termux khong co Android SDK trong kho chinh thuc, nen buoc nay can SDK:

    pkg install -y aapt apksigner dx ecj

Cach chac chan hon: day code len GitHub de GitHub Actions build APK.

    git init -b main
    git add .
    git commit -m "Khoi tao TKey"
    gh auth login
    gh repo create tkey --public --source=. --remote=origin --push

Sau khi day len, vao tab Actions, chon build-apk, bam Run workflow.
Tai APK o muc Artifacts khi chay xong.

## 5. Cai APK

    # sau khi tai artifact va giai nen
    termux-open app-debug.apk

Hoac mo file bang trinh quan ly file cua Android.

## 6. Bat ban phim

Cai dat > He thong > Ngon ngu va ban phim > Ban phim ao > Quan ly ban phim
> bat "Ban phim tieng Viet" > chon lam ban phim hien tai.

## 7. Thu lan dau

- Go `vieetj` phai ra `việt`.
- Bam lui mot lan phai ra `viêt`.
- Bam dau cach, go `nguoi` phai duoc goi y `người`.
- Bam phim banh rang de mo Cai dat, doi sang VNI, go `vie6t5` phai ra `việt`.
