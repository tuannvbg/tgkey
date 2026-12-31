NHAN PHIM CACH: TGKey / Theo ngon ngu
======================================

Cach dung trong Termux:

  cd ~/tgkey
  unzip -o /duong/dan/tgkey-space-label.zip -d .
  python apply_space_label.py .
  ./gradlew assembleDebug

Sau khi build ok:
  git add -A && git commit -m "Them tuy chon nhan phim cach TGKey/ngon ngu"
  git push

Script an toan: chay lai nhieu lan khong bi lap, dung chuoi Unicode
tieng Viet that de khop file.
