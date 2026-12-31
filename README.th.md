# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · **🇹🇭 ไทย**

> บน Windows ธงอาจแสดงเป็นตัวอักษร (VN, GB) แก้ไขได้ด้วย [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro)

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** เป็นแป้นพิมพ์ภาษาเวียดนามสำหรับ Android ที่เขียนขึ้นใหม่ตั้งแต่ต้นด้วย Kotlin นำแนวคิดมาจาก [TKey](https://github.com/tuannvbg/tkey) โดย Tuấn Nguyễn, [Vikey](https://vikey.app) โดย Tony Dinh และ OpenKey โดย Tuyen Mai และสร้างร่วมกับ [Perplexity AI](https://www.perplexity.ai) โอเพนซอร์สภายใต้สัญญาอนุญาต GPL-3.0

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=th)

## ✨ ฟีเจอร์ที่เพิ่ม

- **⌨️ รูปแบบการพิมพ์** — Telex, Telex Smart, VNI และ Microsoft สลับได้ในการตั้งค่า บรรทัดเหนือแป้นพิมพ์แสดงรูปแบบที่เปิดอยู่ การตรวจพยางค์จะปฏิเสธชุดตัวอักษรที่เป็นภาษาเวียดนามไม่ได้ ทำให้คุณแก้ไขน้อยลง
- **✍️ วรรณยุกต์อิสระ** — พิมพ์วรรณยุกต์หลังตัวอักษร: `thong` แล้ว `o` ได้ “thông”, `dang` แล้ว `d` ได้ “đang”, และลบทั้งตัวอักษรได้เพื่อพิมพ์เร็วขึ้น. `duoc` + `d` → `đuoc`
- **🔤 คีย์ลัด** — Telex ปรับปรุง: กดคีย์ซ้ำที่ต้นคำ: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). พยัญชนะต้นแบบเร็ว: ที่ต้นคำ: f = ph, j = gi, w = qu. ตัวอย่าง: was = quá. ใช้กับ Telex เท่านั้น พยัญชนะท้ายแบบเร็ว: หลังสระ: h = nh, k = ch, g = ng. ตัวอย่าง: arh = ảnh.
- **😀 อีโมจิ** — แสดงอีโมจิแนะนำบนแถบขณะพิมพ์คำ ("mưa" ได้ 🌧, "xe hơi" ได้ 🚗) มีแผงอีโมจิเต็มรูปแบบพร้อมค้นหาและหมวดหมู่ และ "อีโมจิของฉัน" สำหรับจับคู่คำกับอีโมจิเอง เลือกตารางดั้งเดิมของ Vikey หรืออีโมจิขนาดใหญ่ได้
- **💬 คำแนะนำวลี** — ทันทีหลังพิมพ์คำ แถบจะเสนอคำนั้นพร้อมคำที่มักตามหลัง ("bão" ได้ "bão táp") แตะเพื่อเพิ่มทั้งสองคำ TGKey เรียนรู้คำที่คุณใช้บ่อยที่สุดเฉพาะในโทรศัพท์ของคุณ และข้ามช่องรหัสผ่าน เว็บ และอีเมล คุณเพิ่มสำนวนและวลีของตัวเองได้
- **🔄 สลับอังกฤษ/เวียดนามอัตโนมัติ** — พิมพ์คำภาษาอังกฤษแล้วแป้นพิมพ์จะตามคุณไป จากนั้นกลับไปภาษาเวียดนาม ช่องที่อยู่เว็บ อีเมล และค้นหาเว็บจะเริ่มด้วยภาษาอังกฤษ และกลับไปภาษาของคุณเมื่อออกจากช่อง
- **📝 บันทึก** — บันทึก ปักหมุด ค้นหา เรียงลำดับ พิมพ์หลายบันทึกต่อเนื่อง และเตือนเมื่อออกโดยไม่ได้บันทึก
- **📋 ประวัติคลิปบอร์ด** — สิ่งที่คัดลอกล่าสุด พร้อมวางอีกครั้ง แตะดาวเพื่อปักหมุดรายการ กดค้างเพื่อลบ
- **⚡ ทางลัด** — พิมพ์คำย่อแล้วกดเว้นวรรคเพื่อแทนที่ด้วยวลีเต็ม (เช่น `vn` กลายเป็น "Việt Nam") มีปักหมุด ค้นหา เรียงลำดับ และลบพร้อมการยืนยัน
- **🎨 ธีมและแถวตัวเลข** — สว่าง มืด OLED คอนทราสต์สูง และธีมสีอื่น ๆ หรือตามระบบ เลือกแถวตัวเลข แถวปุ่มสำหรับนักพัฒนา ปรับขนาดปุ่ม และโหมดมือเดียวได้
- **🚫 แอปที่ปิด TGKey** — ในแอปที่คุณเลือก แป้นพิมพ์จะพิมพ์ตามที่กดเป๊ะ ๆ: ไม่มี Telex ไม่มีคำแนะนำ ไม่มีการแก้อัตโนมัติ เหมาะกับ Termux หรือเกม
- **🗣️ ภาษาตามแอป** — แต่ละแอปสามารถเปิดเป็นภาษาเวียดนามหรืออังกฤษได้ เมื่อออกจากแอป TGKey จะกลับไปใช้ภาษาที่คุณใช้อยู่
- **🎓 เรียนพิมพ์** — ฝึก Telex, VNI หรือ Microsoft ด้วย 19 บรรทัดสั้น ๆ แล้วลองปิดเครื่องหมายอัตโนมัติในห้องทดลอง: 10 บรรทัด คะแนนเต็ม 100 และความเร็วการพิมพ์ของคุณ
- **💾 ส่งออกและนำเข้า** — สำรองบันทึก ทางลัด คำที่เรียนรู้ อีโมจิ และสำนวนของคุณลงไฟล์ JSON การนำเข้าจะรวมและข้ามรายการซ้ำ
- **🌐 ภาษาอินเทอร์เฟซ 22 ภาษา** — การตั้งค่า แผงแป้นพิมพ์ และบันทึกการเปลี่ยนแปลงเป็นไปตามภาษาที่คุณเลือกให้ TGKey
- **🎆 เทศกาล** — เอฟเฟกต์และดอกไม้ไฟในวันเทศกาล

## 🆕 มีอะไรใหม่ใน 1.0.4

- เพิ่มเอฟเฟกต์ปุ่ม VI/EN: เลือกได้ 6 แบบ (รวมสุ่มและปิด) แสดงเมื่อเปลี่ยนภาษาทั้งแบบแมนนวลและอัตโนมัติ
- ไอคอนแถบเครื่องมือเป็นแบบเส้นเดียวแบนราบ จัดเรียงเท่ากัน พร้อมปุ่มอีโมจิและปุ่มวางใหม่
- เพิ่มสวิตช์ซ่อนปุ่มอีโมจิข้างปุ่มเว้นวรรค เพื่อให้ปุ่มเว้นวรรคกว้างขึ้น ยังเปิดอีโมจิได้จากแถบเครื่องมือ
- แถบเครื่องมือขยายได้ มีโน้ต ธีม และการตั้งค่า
- Telex: เมื่อกดปุ่มเครื่องหมายซ้ำเพื่อยกเลิก ตัวอักษรที่พิมพ์ไว้จะยังอยู่ (aaa → aa, ddd → dd, keeep → keep)
- การตั้งค่าและข้อความใหม่ทั้งหมดรองรับ 22 ภาษาแล้ว
- เพิ่มการสลับอัตโนมัติอังกฤษ/เวียดนาม (ปิดเป็นค่าเริ่มต้น): ในโหมดเวียดนาม เมื่อพิมพ์คำภาษาอังกฤษ แป้นพิมพ์จะสลับเป็นอังกฤษ เมื่อปิดไว้ แป้นพิมพ์จะไม่สลับเองเด็ดขาด
- การสลับอัตโนมัติใช้รายการคำภาษาอังกฤษจาก TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); คำที่อ่านได้เป็นพยางค์เวียดนามจะคงเป็นภาษาเวียดนาม

## 📸 ภาพหน้าจอ

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="การพิมพ์แบบ Telex"><br><sub>การพิมพ์แบบ Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="อีโมจิบนแถบ"><br><sub>อีโมจิบนแถบ</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="แผงอีโมจิ"><br><sub>แผงอีโมจิ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="บันทึก"><br><sub>บันทึก</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="คลิปบอร์ด"><br><sub>คลิปบอร์ด</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="ทางลัด"><br><sub>ทางลัด</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="ธีม"><br><sub>ธีม</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="เครื่องมือ"><br><sub>เครื่องมือ</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="แอปที่ปิด TGKey"><br><sub>แอปที่ปิด TGKey</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="ภาษาตามแอป"><br><sub>ภาษาตามแอป</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="เรียนพิมพ์ภาษาเวียดนาม"><br><sub>เรียนพิมพ์ภาษาเวียดนาม</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="โหมดมือเดียว: ซ้าย"><br><sub>โหมดมือเดียว: ซ้าย</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="โหมดมือเดียว: ขวา"><br><sub>โหมดมือเดียว: ขวา</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="เกี่ยวกับและการเปลี่ยนแปลงล่าสุด"><br><sub>เกี่ยวกับและการเปลี่ยนแปลงล่าสุด</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="คีย์ลัด"><br><sub>คีย์ลัด</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="เทศกาล"><br><sub>เทศกาล</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="เอฟเฟกต์และดอกไม้ไฟในวันเทศกาล"><br><sub>เอฟเฟกต์และดอกไม้ไฟในวันเทศกาล</sub></td></tr>
</table>

## 🌐 ภาษาอินเทอร์เฟซ 22 ภาษา

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 ดาวน์โหลดและติดตั้ง

ดาวน์โหลด APK จาก Assets ของรุ่นล่าสุดที่ [Releases](https://github.com/tuannvbg/tgkey/releases) หลังติดตั้งแล้ว ให้เปิดการตั้งค่าของโทรศัพท์ เปิดใช้แป้นพิมพ์ TGKey และเลือกเป็นแป้นพิมพ์ที่ใช้งาน

## 🤝 TGKey, TKey และ Vikey

- Vikey ออกแบบและสร้างโดย Tony Dinh OpenKey โดย Tuyen Mai
- **TKey** โดย Tuấn Nguyễn เติบโตมาจาก Vikey ส่วน **TGKey** เริ่มจากโปรเจกต์ว่างเปล่า: โค้ด Kotlin ขนาดเล็กที่อ่านง่าย โดยเอนจินการพิมพ์ แถบคำแนะนำ และการตั้งค่าเขียนขึ้นเพื่อแอปนี้เท่านั้น ไม่มีความเกี่ยวข้องกับผู้เขียน Vikey
- [vikey.app](https://vikey.app)

## 🐞 ข้อเสนอแนะและรายงานบั๊ก

เปิด [Issues](../../issues/new) บน GitHub (ต้องมีบัญชี GitHub) โปรดระบุเวอร์ชัน (แสดงที่ด้านล่างของหน้าการตั้งค่า TGKey) และขั้นตอนที่ทำให้เกิดปัญหาซ้ำ

## 🙏 เครดิตและสัญญาอนุญาต

- Vikey ออกแบบและสร้างโดย Tony Dinh
- OpenKey โดย Tuyen Mai
- TKey โดย Tuấn Nguyễn (@tuannvbg): แหล่งที่มาของหลายแนวคิด รวมถึงสำนวน คำใบ้อีโมจิ และคำแปลอินเทอร์เฟซบางส่วนที่นำมาใช้ซ้ำที่นี่
- ซอร์สโค้ดใช้สัญญาอนุญาต **GPL-3.0** และ TGKey เผยแพร่ภายใต้ GPL-3.0 เช่นกัน ดูไฟล์ `LICENSE`
- Termux สร้างโดย Fredrik Fornwall และปัจจุบันดูแลโดย Agnostic Apollo, Henrik Grimler และทีม Termux: ที่ที่ใช้สร้างและทดสอบ TGKey
- GitHub และ GitHub Actions ก่อตั้งโดย Tom Preston-Werner, Chris Wanstrath, P. J. Hyett และ Scott Chacon: เก็บซอร์สโค้ด สร้าง และลงลายเซ็น APK ของแต่ละรุ่น
- จานสีธีมบางชุดดัดแปลงจาก VietTelex โดย Phil Trinh (สัญญาอนุญาต MIT)

## 🔐 ลายเซ็นทางการ

APK ของ TGKey ทุกไฟล์ที่เผยแพร่บน GitHub Releases ลงลายเซ็นด้วยกุญแจเดียวกัน

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
