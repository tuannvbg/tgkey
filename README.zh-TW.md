# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · **🇹🇼 繁體中文** · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> 在 Windows 上，旗幟可能顯示為字母（VN、GB）。可用 [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) 修正。

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** 是一款以 Kotlin 從零開始撰寫的 Android 越南語鍵盤。它借鑑了 Tuấn Nguyễn 的 [TKey](https://github.com/tuannvbg/tkey)、Tony Dinh 的 [Vikey](https://vikey.app) 和 Tuyen Mai 的 OpenKey，並與 [Perplexity AI](https://www.perplexity.ai) 共同打造。以 GPL-3.0 授權開放原始碼。

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=zh-TW)

## ✨ 新增功能

- **⌨️ 輸入方式** — Telex、Telex Smart、VNI 和 Microsoft。可在設定中切換；鍵盤上方的一行會顯示目前的方式。音節檢查會拒絕不可能是越南語的字母組合，讓你少改錯。
- **✍️ 自由聲調** — 打完字母後再加聲調：`thong` 再按 `o` 得到 “thông”，`dang` 再按 `d` 得到 “đang”，也可以整字刪除來加快輸入。 `duoc` + `d` → `đuoc`。
- **🔤 快速鍵** — 改良的 Telex: 詞首連按兩次： cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). 快速聲母: 詞首： f = ph, j = gi, w = qu. 例如： was = quá. 僅限 Telex。 快速韻尾子音: 母音之後： h = nh, k = ch, g = ng. 例如： arh = ảnh.
- **😀 表情符號** — 輸入字詞時，建議列會顯示表情符號（「mưa」得到 🌧，「xe hơi」得到 🚗），並有可搜尋、分類的完整表情符號面板，以及讓你自訂字詞與表情符號配對的「我的表情符號」。可選擇 Vikey 的原始格線或大型表情符號。
- **💬 片語建議** — 輸入一個字後，建議列會連同常接在後面的字一起提供（「bão」得到「bão táp」）；點選即可一併加入。TGKey 只在你的手機上學習你最常用的字詞，並略過密碼、網址和電子郵件欄位。你也可以新增自己的成語和片語。
- **🔄 英文／越南語自動切換** — 輸入英文單字時，鍵盤會跟著切換，之後再回到越南語。網址、電子郵件和網頁搜尋欄位以英文開始，離開欄位後會回到你的語言。
- **📝 筆記** — 儲存、釘選、搜尋、排序，可連續輸入多則筆記，未儲存就離開時會提醒。
- **📋 剪貼簿記錄** — 最近複製的內容，可再次貼上。點選星號可釘選項目，長按即可刪除。
- **⚡ 快速輸入** — 輸入縮寫後按空白鍵，即可換成完整片語（例如 `vn` 變成「Việt Nam」）；支援釘選、搜尋、排序，刪除時會確認。
- **🎨 主題與數字列** — 淺色、深色、OLED、高對比等更多配色主題，或跟隨系統。可選擇數字列、開發者按鍵列、可調按鍵大小和單手模式。
- **🚫 關閉 TGKey 的應用程式** — 在你選擇的應用程式中，鍵盤會完全照你按的鍵輸入：沒有 Telex、沒有建議、沒有自動修正。適合 Termux 或遊戲。
- **🗣️ 各應用程式的語言** — 每個應用程式都可以用越南語或英語開啟。離開應用程式後，TGKey 會回到你原本使用的語言。
- **🎓 學習輸入** — 用 19 行短句練習 Telex、VNI 或 Microsoft，再到試打室體驗自動閉合符號：10 行、滿分 100 的分數和你的打字速度。
- **💾 匯出與匯入** — 將筆記、快速輸入、已學習的字詞、你的表情符號和成語備份成 JSON 檔案；匯入時會合併並略過重複項目。
- **🌐 22 種介面語言** — 設定、鍵盤面板和更新紀錄都會跟隨你為 TGKey 選擇的語言。
- **🎆 節日** — 節日當天的特效與煙火

## 🆕 1.0.4 新功能

- 新增 VI/EN 按鈕效果：可選 6 種樣式（含隨機或關閉），切換語言或自動切換時顯示。
- 工具列圖示改為單線扁平風格並均勻排列，新增表情符號與貼上按鈕。
- 新增開關，可隱藏空白鍵旁的表情符號鍵，讓空白鍵更寬；仍可從工具列開啟表情符號。
- 工具列可展開，包含筆記、主題與設定。
- Telex：再次按下標記鍵以取消時，現在會保留已輸入的字母（aaa → aa，ddd → dd，keeep → keep）。
- 設定介面與所有新增文字現已支援 22 種語言。
- 新增英語/越南語自動切換（預設關閉）：在越南語模式下輸入英文單字時，鍵盤會切換到英語。關閉時鍵盤絕不會自行切換。
- 自動切換使用來自 TKey 的英語詞表（FrequencyWords、OpenSubtitles，CC BY-SA 4.0）；能讀成越南語音節的詞仍維持越南語。

## 📸 螢幕截圖

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex 輸入"><br><sub>Telex 輸入</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="建議列中的表情符號"><br><sub>建議列中的表情符號</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="表情符號面板"><br><sub>表情符號面板</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="筆記"><br><sub>筆記</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="剪貼簿"><br><sub>剪貼簿</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="快速輸入"><br><sub>快速輸入</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="主題"><br><sub>主題</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="工具"><br><sub>工具</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="關閉 TGKey 的應用程式"><br><sub>關閉 TGKey 的應用程式</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="各應用程式的語言"><br><sub>各應用程式的語言</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="學習越南語輸入"><br><sub>學習越南語輸入</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="單手模式：左"><br><sub>單手模式：左</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="單手模式：右"><br><sub>單手模式：右</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="關於與最近的變更"><br><sub>關於與最近的變更</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="快速鍵"><br><sub>快速鍵</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="節日"><br><sub>節日</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="節日當天的特效與煙火"><br><sub>節日當天的特效與煙火</sub></td></tr>
</table>

## 🌐 22 種介面語言

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 下載與安裝

請從 [Releases](https://github.com/tuannvbg/tgkey/releases) 最新版本的 Assets 下載 APK。安裝後，開啟手機的「設定」，啟用 TGKey 鍵盤並選為目前使用的鍵盤。

## 🤝 TGKey、TKey 與 Vikey

- Vikey，由 Tony Dinh 設計並開發。 OpenKey，作者為 Tuyen Mai。
- Tuấn Nguyễn 的 **TKey** 源自 Vikey。**TGKey** 則從空白專案開始：一個小巧易讀的 Kotlin 程式碼庫，輸入引擎、建議列和設定都只為這個應用程式而寫。它與 Vikey 的作者沒有關聯。
- [vikey.app](https://vikey.app)

## 🐞 意見回饋與錯誤回報

請在 GitHub 上開啟 [Issues](../../issues/new)（需要 GitHub 帳號）。請附上版本（顯示在 TGKey 設定畫面底部）和重現問題的步驟。

## 🙏 致謝與授權

- Vikey，由 Tony Dinh 設計並開發。
- OpenKey，作者為 Tuyen Mai。
- TKey，Tuấn Nguyễn（@tuannvbg）：許多想法的來源，也是此處重複使用的成語、表情符號提示和多項介面翻譯的來源。
- 原始碼採用 **GPL-3.0** 授權；TGKey 同樣以 GPL-3.0 發布。請參閱 `LICENSE` 檔案。
- Termux，由 Fredrik Fornwall 創建，現由 Agnostic Apollo、Henrik Grimler 與 Termux 團隊維護：TGKey 就是在這裡建置與測試。
- GitHub 與 GitHub Actions，由 Tom Preston-Werner、Chris Wanstrath、P. J. Hyett 和 Scott Chacon 創立：用於託管原始碼、建置與簽署各版 APK。
- 部分主題配色改編自 Phil Trinh 的 VietTelex（MIT 授權）。

## 🔐 官方簽章

GitHub Releases 上發布的所有 TGKey APK 都使用同一把金鑰簽署。

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
