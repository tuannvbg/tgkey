# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · **🇯🇵 日本語** · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Windows では国旗が文字(VN、GB)で表示されることがあります。[Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) で修正できます。

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey**は、Kotlinでゼロから書いたAndroid用のベトナム語キーボードです。Tuấn Nguyễnさんの[TKey](https://github.com/tuannvbg/tkey)、Tony Dinhさんの[Vikey](https://vikey.app)、Tuyen MaiさんのOpenKeyからアイデアを得て、[Perplexity AI](https://www.perplexity.ai)と一緒に作っています。GPL-3.0ライセンスのオープンソースです。

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=ja)

## ✨ 追加した機能

- **⌨️ 入力方式** — Telex、スマートTelex、VNI、Microsoft。設定で切り替えられ、キーボード上の行に今の方式が表示されます。音節チェックがベトナム語にならない文字の組み合わせを退けるので、修正が減ります。
- **✍️ 自由な声調** — 文字を打ったあとに声調記号を入力できます。`thong` のあと `o` で「thông」、`dang` のあと `d` で「đang」。文字ごと削除して速く打つこともできます。 `duoc` + `d` → `đuoc`。
- **🔤 クイックキー** — Telex の改良: 語頭で同じキーを2回: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). 語頭の子音を素早く入力: 語頭: f = ph, j = gi, w = qu. 例: was = quá. Telex のみ。 語末の子音を素早く入力: 母音の後: h = nh, k = ch, g = ng. 例: arh = ảnh.
- **😀 絵文字** — 単語を入力すると候補バーに絵文字が出ます("mưa" → 🌧、"xe hơi" → 🚗)。検索とカテゴリ付きの絵文字パネル、単語と絵文字を自分で組み合わせる「マイ絵文字」もあります。Vikey 本来のグリッドか大きな絵文字を選べます。
- **💬 フレーズ候補** — 単語の直後に、続きやすい単語と一緒に候補が出ます("bão" → "bão táp")。タップで両方を入力できます。TGKey はよく使う単語を端末内だけで学習し、パスワード、Web、メールの欄は対象外です。自分の慣用句やフレーズも追加できます。
- **🔄 英語/ベトナム語の自動切り替え** — 英単語を打つとキーボードが追従し、そのあとベトナム語に戻ります。Webアドレス、メール、Web検索の欄は英語で始まり、欄を離れると元の言語に戻ります。
- **📝 メモ** — 保存、ピン留め、検索、並べ替え、続けて複数のメモを入力、未保存で閉じるときの警告。
- **📋 クリップボード履歴** — 最近コピーしたものを、もう一度貼り付けられます。星をタップでピン留め、長押しで削除します。
- **⚡ ショートカット** — 略語を入力してスペースを押すと完全な文に置き換わります(例:`vn` が "Việt Nam" に)。ピン留め、検索、並べ替え、確認付き削除に対応。
- **🎨 テーマと数字行** — ライト、ダーク、OLED、ハイコントラストなどの配色テーマ、またはシステムに合わせます。数字行、開発者向けキー行、キーサイズ調整、片手モードも選べます。
- **🚫 TGKey をオフにするアプリ** — 選んだアプリでは、押したキーがそのまま入力されます。Telex も候補も自動修正もありません。Termux やゲームに便利です。
- **🗣️ アプリごとの言語** — アプリごとにベトナム語か英語で開けます。アプリを離れると、TGKeyは使っていた言語に戻ります。
- **🎓 入力を学ぶ** — 19行の短い文でTelex、VNI、Microsoftを練習し、お試しルームで記号の自動閉じを試せます。10行、100点満点のスコア、入力速度が分かります。
- **💾 エクスポートとインポート** — メモ、ショートカット、学習した単語、マイ絵文字、慣用句を JSON ファイルにバックアップできます。インポートは統合され、重複は除かれます。
- **🌐 22 の表示言語** — 設定、キーボードのパネル、ビルドノートは TGKey で選んだ言語に従います。
- **🎆 祝祭日** — 祝祭日のエフェクトと花火

## 🆕 1.0.4 の新機能
- VI/EN ボタンのエフェクトを追加：6 種類から選べます（ランダム、オフを含む）。言語を切り替えたとき、または自動で切り替わったときに表示されます。
- ツールバーのアイコンを一本線のフラットなデザインにして均等に配置し、絵文字ボタンと貼り付けボタンを追加しました。
- スペースキーの横の絵文字キーを隠すスイッチを追加。スペースキーが広くなります。絵文字はツールバーから引き続き開けます。
- 展開できるツールバー行を追加。メモ、テーマ、設定が入っています。
- Telex：記号キーをもう一度押して取り消すと、入力した文字が残るようになりました（aaa → aa、ddd → dd、keeep → keep）。
- 設定画面と新しい文言が 22 言語に対応しました。

## 🆕 1.0.3 の新機能
- 英語/ベトナム語の自動切り替えを追加しました（初期設定はオフ）。ベトナム語モードで英単語を入力すると、キーボードが英語に切り替わります。オフのときは自動では切り替わりません。
- 自動切り替えは TKey の英単語リスト（FrequencyWords、OpenSubtitles、CC BY-SA 4.0）を使います。ベトナム語の音節として読める単語はベトナム語のままです。

## 🆕 1.0.2 の新機能
- 祝日機能を追加：18の祝祭日（新暦・旧暦）に雪、花びら、紙吹雪、花火を表示し、22言語のあいさつを添えます。
- 祝日は「ツール」タブに：祝日に合わせる・オフ・好きな効果を選び、花火の種類と祝日ごとのオン/オフを設定できます。
- 効果を自分で選んだときに、絵文字付きの毎日のひとことをランダムに表示。絵文字はオフにできます。
- 「今日はオフ」を追加：その日だけ祝日の効果を止められます。
- 祝日のバナー、雪、ひとことがキーボードのテーマの色に合うようになりました。

## 🆕 1.0.1 の新機能
- 新しいオプション: Telex の改良（cc = ch、nn = ng、uu = ươ …）、語頭の子音（f = ph、j = gi、w = qu）、語末の子音（h = nh、k = ch、g = ng）。
- 修正: 語頭の d のストロークが入るようになり、duoc のあと d、w、j で được になります。
- 修正: 単独の w で作られた ư に声調記号が付くようになりました (twj → tự)。
- インターフェース言語を7つ追加しました（español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português）：合計22言語。
- 候補のコンテキストの初期設定が「拡張」になりました。スペースの後に次の単語を提案します。
- タイピングレッスンの練習欄で、先頭の文字を自動で大文字にしなくなりました。
- フレーズ候補が両方の声調記号スタイルに対応しました（khoẻとkhỏeは同じ単語として扱います）。
- すべてのテーマで、候補セルの間に区切り線と左右の余白を追加しました。
- 候補のコンテキストを追加しました。標準はチャット欄で入力済みの単語を保持し、拡張は次の単語の候補も加えます。
- メモとショートカットのダイアログがTKeyのスタイルになりました。
- ショートカットplxtは、単語の後に追加するのではなく、単語をPerplexityに置き換えるようになりました。
- 候補用に旅行、ホテル、飲食のフレーズを180件追加しました。
- 候補用に医療、薬局、保健サービスのフレーズを97件追加しました。
- 候補用にエネルギー、環境、気候変動のフレーズを87件追加しました。
- 候補用にIT、通信、デジタル化のフレーズを187件追加しました。
- 候補用に金融、銀行、投資のフレーズを158件追加しました。
- 候補用に教育、研修、雇用のフレーズを143件追加しました。
- 候補用に農業、農村開発、水産業のフレーズを159件追加しました。
- 候補用に医学、医療、健康のフレーズを269件追加しました。
- 候補用に運輸、貨物、物流のフレーズを149件追加しました。
- 候補用にエネルギー、電力、燃料のフレーズを156件追加しました。
- 候補用に環境、気候、生態学のフレーズを196件追加しました。
- 候補用に科学、技術、工学のフレーズを211件追加しました。
- 候補用に法律、行政、手続きのフレーズを158件追加しました。
- 候補用に経済、金融、株式市場のフレーズを211件追加しました。
- 候補用に教育、学校、勉強のフレーズを324件追加しました。
- 候補用に健康、医学、病気のフレーズを351件追加しました。
- 候補用に食べ物、旅行、買い物のフレーズを448件追加しました。
- 候補用にスポーツ、エンターテインメント、ゲームのフレーズを395件追加しました。
- 候補用に科学、技術、AIのフレーズを318件追加しました。
- 候補用にベトナム語と英語が混ざったフレーズを1,146件追加しました。
- 候補用に家族、子育て、美容のフレーズを472件追加しました。
- 候補用に文化、歴史、宗教、経済、社会のフレーズを336件追加しました。
- 候補用に行政、政治、外交、軍事のフレーズを413件追加しました。
- 候補用に自然科学のフレーズを383件追加しました。
- 候補用に農業、水産業、環境、エネルギーのフレーズを827件追加しました。
- 候補用にスポーツのフレーズを589件追加しました。
- 候補用に建設、建築、インテリアのフレーズを739件追加しました。
- 候補用に旅行、ホテル、レストラン、料理のフレーズを832件追加しました。
- 候補用に教育と研修のフレーズを794件追加しました。
- 候補用に行政と公共サービスのフレーズを876件追加しました。
- 候補用にオフィスと人事のフレーズを1,036件追加しました。
- 候補用に日常生活とメッセージのフレーズを1,300件追加しました。
- 候補用にマーケティングとコミュニケーションのフレーズを916件追加しました。
- 候補用に情報技術のフレーズを1,106件追加しました。
- 候補用に法律のフレーズを1,904件追加しました。
- 絵文字ヒントが正確な絵文字名（例：「gấu」）を見つけられるようになり、金融・経済のフレーズも1,708件追加しました。
- 候補用に医療と健康のフレーズを1,502件追加しました。
- 候補用に技術工学とITのフレーズを2,028件追加しました。
- 候補用に、よく使う組み込みフレーズをさらに2,296件追加しました。
- フレーズ候補は、自分のフレーズ、組み込みの慣用句、辞書の単語の順に優先されます。長い候補は、絵文字枠が空のときにその枠も使います。
- 厳選したフレーズ候補を優先し、Webアドレス欄でベトナム語を使えるようにし、押したキーを強調表示します。
- 候補が入力した記号を尊重します。「chân」から「chăng」を提案しなくなりました。
- 自動大文字化、スペース2回でピリオド、Web欄とメール欄では英語、キークリック音。
- 声調記号の位置の新しい設定：Vikeyと同じ新方式（hoà、thuý）または旧方式（hòa、thúy）
- 「誤りのときキーを元に戻す」設定を追加。スペルチェックの名称を変更

## 📸 スクリーンショット

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex 入力"><br><sub>Telex 入力</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="候補バーの絵文字"><br><sub>候補バーの絵文字</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="絵文字パネル"><br><sub>絵文字パネル</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="メモ"><br><sub>メモ</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="クリップボード"><br><sub>クリップボード</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="ショートカット"><br><sub>ショートカット</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="テーマ"><br><sub>テーマ</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="ツール"><br><sub>ツール</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="TGKey をオフにするアプリ"><br><sub>TGKey をオフにするアプリ</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="アプリごとの言語"><br><sub>アプリごとの言語</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="ベトナム語入力を学ぶ"><br><sub>ベトナム語入力を学ぶ</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="片手モード: 左"><br><sub>片手モード: 左</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="片手モード: 右"><br><sub>片手モード: 右</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="アプリ情報と最近の変更"><br><sub>アプリ情報と最近の変更</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="クイックキー"><br><sub>クイックキー</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="祝祭日"><br><sub>祝祭日</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="祝祭日のエフェクトと花火"><br><sub>祝祭日のエフェクトと花火</sub></td></tr>
</table>

## 🌐 22 の表示言語

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 ダウンロードとインストール

[Releases](https://github.com/tuannvbg/tgkey/releases) の最新リリースの Assets から APK をダウンロードします。インストール後、スマートフォンの設定で TGKey キーボードを有効にし、使用中のキーボードに選択してください。

## 🤝 TGKey と Vikey

- **Vikey** は Tony Dinh が設計・開発したもので、Tuyen Mai のオープンソースプロジェクト **OpenKey** をベースにしています。
- Tuấn Nguyễnさんの**TKey**はVikeyから生まれました。**TGKey**は空のプロジェクトから始まります。入力エンジン、候補バー、設定のすべてをこのアプリのためだけに書いた、小さくて読みやすいKotlinのコードです。Vikeyの作者とは無関係です。
- オリジナルのアプリが必要な場合は、[vikey.app](https://vikey.app) の Vikey をご利用ください。

## 🐞 フィードバックと不具合報告

GitHub で [Issues](../../issues/new) を開いてください(GitHub アカウントが必要です)。バージョン(TGKey の設定画面の下部に表示)と再現手順を書いてください。

## 🙏 クレジットとライセンス

- Vikey:Tony Dinh が設計・開発。
- OpenKey:Tuyen Mai。
- Tuấn Nguyễn(@tuannvbg)さんのTKey：多くのアイデアのもとであり、ここで再利用している慣用句、絵文字ヒント、いくつかのインターフェース翻訳の出どころです。
- ソースコードは **GPL-3.0** ライセンスです。TGKey も GPL-3.0 で公開されています。`LICENSE` ファイルをご覧ください。
- Termux — Fredrik Fornwall が創始し、現在は Agnostic Apollo、Henrik Grimler と Termux チームが維持:TGKey のビルドとテストに使用。
- GitHub と GitHub Actions(Tom Preston-Werner、Chris Wanstrath、P. J. Hyett、Scott Chacon が設立):ソースの保管、APK のビルドと署名。
- 一部のテーマ配色は、Phil TrinhさんのVietTelex（MITライセンス）を参考にしています。

## 🔐 公式署名

GitHub Releases で公開されているすべての TGKey の APK は、同じ鍵で署名されています。

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
