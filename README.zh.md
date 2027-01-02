# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · **🇨🇳 中文** · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> 在 Windows 上,国旗可能显示为字母(VN、GB)。用 [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro) 修复。

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** 是一款用 Kotlin 从零开始编写的 Android 越南语输入法。它借鉴了 Tuấn Nguyễn 的 [TKey](https://github.com/tuannvbg/tkey)、Tony Dinh 的 [Vikey](https://vikey.app) 和 Tuyen Mai 的 OpenKey 的想法,并与 [Perplexity AI](https://www.perplexity.ai) 共同打造。采用 GPL-3.0 许可证开源。

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=zh)

## ✨ 新增功能

- **⌨️ 输入方式** — Telex、智能 Telex、VNI 和 Microsoft。在设置中切换;键盘上方的一行显示当前方式。音节检查会拒绝不可能是越南语的字母组合,让你少改错。
- **🔀 混合输入法与按键学习** — Telex + VNI 和 Telex + Microsoft 让你在同一个词里用字母或数字输入符号，无需切换模式。开启按键小标记，直接在键盘上学习输入法。
- **✍️ 自由声调** — 打完字母后再加声调：`thong` 再按 `o` 得到 “thông”，`dang` 再按 `d` 得到 “đang”，也可以整字删除来加快输入。 `duoc` + `d` → `đuoc`。
- **🔤 快捷键** — 改进的 Telex: 词首连按两次： cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). 快速声母: 词首： f = ph, j = gi, w = qu. 例如： was = quá. 仅限 Telex。 快速韵尾辅音: 元音之后： h = nh, k = ch, g = ng. 例如： arh = ảnh.
- **😀 表情符号** — 输入词语时在建议栏显示表情符号("mưa" 得到 🌧,"xe hơi" 得到 🚗),带搜索和分类的完整表情面板,以及可自定义词语与表情配对的"我的表情"。可选 Vikey 原版网格或大尺寸表情。
- **💬 短语建议** — 输入一个词后,建议栏会连同常跟在后面的词一起给出("bão" 得到 "bão táp"),点按即可一起输入。TGKey 只在你的手机上学习常用词,并跳过密码、网址和邮箱输入框。你还可以添加自己的成语和短语。
- **🔄 英语/越南语自动切换** — 输入英文单词时键盘会跟着切换,之后再回到越南语。网址、邮箱和网页搜索输入框以英语开始,离开输入框后回到你的语言。
- **📝 笔记** — 保存、置顶、搜索、排序,可连续输入多条笔记,未保存退出时会提醒。
- **📋 剪贴板历史** — 最近复制的内容,可再次粘贴。点按星标可置顶,长按可删除。
- **⚡ 快捷输入** — 输入缩写后按空格,替换为完整短语(例如 `vn` 变成 "Việt Nam");支持置顶、搜索、排序,删除前需确认。
- **🎨 主题和数字行** — 浅色、深色、OLED、高对比度等更多配色主题,或跟随系统。可选数字行、开发者按键行、可调按键大小和单手模式。
- **🚫 关闭 TGKey 的应用** — 在你选定的应用里,键盘按键即所得:没有 Telex、没有建议、没有自动更正。适合 Termux 或游戏。
- **🗣️ 按应用设置语言** — 每个应用都可以用越南语或英语打开。离开该应用后,TGKey 会回到你之前使用的语言。
- **🎓 学习打字** — 用 19 行短句练习 Telex、VNI 或 Microsoft,再到试打室体验自动闭合符号:10 行、满分 100 的得分和打字速度。
- **💾 导出和导入** — 将笔记、快捷输入、已学词语、你的表情和成语备份为 JSON 文件;导入时合并并跳过重复项。
- **🌐 22 种界面语言** — 设置、键盘面板和版本说明都会跟随你为 TGKey 选择的语言。
- **🎆 节日** — 节日当天的特效与烟花

## 🆕 1.0.7 版本更新
- 新增两种混合输入法：Telex + VNI 和 Telex + Microsoft。同一个词里，符号既可以用字母输入，也可以用数字输入，无需切换模式。
- 直接看按键学输入法：开启“在按键上显示小标记”后，每个键的角落会显示它的标记（Telex：s f r x j z；VNI、Telex + VNI、Microsoft：数字行自动出现，每个数字都带有标记）。
- Microsoft 和 Telex + Microsoft：逗号和句号键变为 [（ư）和 ]（ơ），并带有小提示；长按按键可输入逗号或句号。
- 自由标记位置现在也适用于 VNI 和混合输入法。
- 输入法列表显示完整名称（Telex + VNI、Telex + Microsoft），不再用简短代码。键盘切换到越南语时，VI 按钮显示 Tiếng Việt；新选项可改为显示输入法名称。
- 建议栏新增打字效果：音乐条、波浪、镜像和发光圆点，共 4 种配色。默认关闭。
- 打字手感：可选 5 档振动强度，按键反馈更轻或更强。
- 空格键反馈：振动、声音或两者兼有，内置 12 种声音，越南语和英语可分别选择。默认关闭。
- 按住空格键左右滑动可移动光标，上下滑动可在多行输入框中换行。可以关闭。
- 在删除键上向左滑动，可删除整个单词。
- 快捷短语可使用 {date}、{time} 和 {clip}，展开时会填入今天的日期、时间和剪贴板内容。
- 日期提示：输入 hôm nay、ngày mai 或 hôm qua，建议栏会给出带星期的完整日期。
- 隐藏词：列出你不想在建议中看到的词。
- 按时间切换主题：选择夜间主题和时段，键盘会自动切换。

## 🆕 1.0.6 版本更新
- 输入修复：download 和 doww 输出正确，含外来字母的词中 d 不再变成 đ。

## 🆕 1.0.5 版本更新
- 新增 CleverType，全新的建议栏样式：菜单按钮变成工具箱按钮，点开后每个操作都有图标。
- CleverType 菜单提供“全选”、“剪切”、“复制”和“粘贴”，作用于你正在输入的文本框。
- 可直接在键盘上切换界面语言：菜单列出所有语言，当前使用的语言会打勾。
- 可在菜单中选择键盘大小（小、默认或大），立即生效。
- 修复：英文单词（dropdown）开头的 d 不会再变成 đ，而 đang、trường、đi 等越南语单词仍可正常输入。
- 空格键标签：可选择 TGKey、Vietnamese 或空格（搭配 English），更改设置后标签会立即更新。
- 修复 Dola AI 等普通聊天输入框的自动大写，“Em ơi”这类句子现在会以大写开头。

## 🆕 1.0.4 版本更新
- 新增 VI/EN 按钮效果：可选 6 种样式（含随机或关闭），切换语言或自动切换时显示。
- 工具栏图标改为单线扁平风格并均匀排布，新增表情符号和粘贴按钮。
- 新增开关，可隐藏空格键旁的表情符号键，让空格键更宽；仍可从工具栏打开表情符号。
- 工具栏可展开，包含笔记、主题和设置。
- Telex：再次按下标记键撤销时，现在会保留已输入的字母（aaa → aa，ddd → dd，keeep → keep）。
- 设置界面和所有新增文字现已支持 22 种语言。

## 🆕 1.0.3 版本更新
- 新增英语/越南语自动切换（默认关闭）：在越南语模式下输入英文单词时，键盘会切换到英语。关闭时键盘绝不会自行切换。
- 自动切换使用来自 TKey 的英语词表（FrequencyWords、OpenSubtitles，CC BY-SA 4.0）；能读成越南语音节的词仍保持越南语。

## 🆕 1.0.2 版本更新
- 新增节日功能：18个节日（公历和农历）会出现雪花、花瓣、彩纸和烟花，并附有22种语言的祝福语。
- 节日设置位于“工具”标签：可选择按节日、关闭或自选效果，选择烟花样式，并逐个开关节日。
- 新增带表情的日常祝福语：自选效果时随机显示，可关闭表情。
- 新增“今天关闭”：只在当天关闭节日效果。
- 节日横幅、雪花和祝福语现在会跟随键盘主题配色。

## 🆕 1.0.1 版本更新
- 新增可选开关：改进的 Telex（cc = ch、nn = ng、uu = ươ …）、快速声母（f = ph、j = gi、w = qu）和快速韵尾辅音（h = nh、k = ch、g = ng）。
- 修复：词首的 d 能加上横杠，所以 duoc 再按 d、w、j 得到 được。
- 修复：单独输入 w 生成的 ư 现在能正确添加声调符号（twj → tự）。
- 新增 7 种界面语言（español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português）：共 22 种。
- 建议上下文现在默认为“高级”：输入空格后会建议下一个单词。
- 打字课程不再把练习框中的第一个字母自动大写。
- 短语建议同时匹配两种声调符号写法（khoẻ 和 khỏe 是同一个词）。
- 在所有主题中为建议格之间添加了分隔线和左右边距。
- 新增“建议上下文”：“标准”会在聊天框中保留已输入的单词，“高级”会额外建议下一个单词。
- 便签和快捷输入对话框现在采用 TKey 风格。
- 快捷输入 plxt 现在会把该词替换为 Perplexity，而不是追加在后面。
- 为建议新增了180条旅行、酒店和餐饮短语。
- 为建议新增了97条医疗保健、药房和健康服务短语。
- 为建议新增了87条能源、环境和气候变化短语。
- 为建议新增了187条IT、电信和数字化短语。
- 为建议新增了158条金融、银行和投资短语。
- 为建议新增了143条教育、培训和就业短语。
- 为建议新增了159条农业、农村发展和渔业短语。
- 为建议新增了269条医学、医疗和健康短语。
- 为建议新增了149条交通、货运和物流短语。
- 为建议新增了156条能源、电力和燃料短语。
- 为建议新增了196条环境、气候和生态短语。
- 为建议新增了211条科学、技术和工程短语。
- 为建议新增了158条法律、行政和程序短语。
- 为建议新增了211条经济、金融和股市短语。
- 为建议新增了324条教育、学校和学习短语。
- 为建议新增了351条健康、医学和疾病短语。
- 为建议新增了448条美食、旅行和购物短语。
- 为建议新增了395条体育、娱乐和游戏短语。
- 为建议新增了318条科学、技术和人工智能短语。
- 为建议新增了1,146条越南语和英语混合的短语。
- 为建议新增了472条家庭、育儿和美容短语。
- 为建议新增了336条文化、历史、宗教、经济和社会短语。
- 为建议新增了413条行政、政治、外交和军事短语。
- 为建议新增了383条自然科学短语。
- 为建议新增了827条农业、渔业、环境和能源短语。
- 为建议新增了589条体育短语。
- 为建议新增了739条建筑、建筑设计和室内装饰短语。
- 为建议新增了832条旅行、酒店、餐厅和美食短语。
- 为建议新增了794条教育和培训短语。
- 为建议新增了876条行政和公共服务短语。
- 为建议新增了1,036条办公和人力资源短语。
- 为建议新增了1,300条日常生活和消息短语。
- 为建议新增了916条营销和传播短语。
- 为建议新增了1,106条信息技术短语。
- 为建议新增了1,904条法律短语。
- 表情提示现在能找到准确的表情名称（例如“gấu”），并新增了1,708条金融和经济短语。
- 为建议新增了1,502条医疗和健康短语。
- 为建议新增了2,028条技术工程和 IT短语。
- 为建议另外新增了2,296条常用的内置短语。
- 短语建议现在优先使用您自己的短语，其次是内置成语，再其次是词典单词；当表情格为空时，较长的建议会占用表情格。
- 优先显示精选短语建议，允许在网址输入框中使用越南语，并高亮显示按下的按键。
- 建议会尊重您输入的符号：“chân”不再建议“chăng”。
- 自动大写、双击空格输入句号、网页和电子邮件输入框使用英语、按键点击声。
- 新增“声调符号位置”选项：与 Vikey 相同的新式（hoà、thuý）或旧式（hòa、thúy）
- 新增“出错时还原按键”选项；“拼写检查”已改名

## 📸 截图

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex 输入"><br><sub>Telex 输入</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="建议栏中的表情"><br><sub>建议栏中的表情</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="表情面板"><br><sub>表情面板</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="笔记"><br><sub>笔记</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="剪贴板"><br><sub>剪贴板</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="快捷输入"><br><sub>快捷输入</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="主题"><br><sub>主题</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="工具"><br><sub>工具</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="关闭 TGKey 的应用"><br><sub>关闭 TGKey 的应用</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="按应用设置语言"><br><sub>按应用设置语言</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="学习越南语输入"><br><sub>学习越南语输入</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="单手模式: 左"><br><sub>单手模式: 左</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="单手模式: 右"><br><sub>单手模式: 右</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="关于和最近更新"><br><sub>关于和最近更新</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="快捷键"><br><sub>快捷键</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="节日"><br><sub>节日</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="节日当天的特效与烟花"><br><sub>节日当天的特效与烟花</sub></td></tr>
</table>

## 🌐 22 种界面语言

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 下载和安装

在 [Releases](https://github.com/tuannvbg/tgkey/releases) 页面最新版本的 Assets 中下载 APK。安装后,打开手机的"设置",启用 TGKey 键盘并将其选为当前键盘。

## 🤝 TGKey 与 Vikey

- **Vikey** 由 Tony Dinh 设计和开发,基于 Tuyen Mai 的开源项目 **OpenKey**。
- Tuấn Nguyễn 的 **TKey** 源自 Vikey。**TGKey** 则从空白项目开始:一个小巧易读的 Kotlin 代码库,输入引擎、建议栏和设置都只为这个应用而写。它与 Vikey 的作者没有关联。
- 如果你想使用原版应用,请前往 [vikey.app](https://vikey.app) 使用 Vikey。

## 🐞 反馈和报告问题

在 GitHub 上提交 [Issues](../../issues/new)(需要 GitHub 账号)。请注明版本号(位于 TGKey 设置界面底部)和复现步骤。

## 🙏 致谢和许可证

- Vikey,由 Tony Dinh 设计和开发。
- OpenKey,作者 Tuyen Mai。
- TKey,Tuấn Nguyễn(@tuannvbg):许多想法的来源,也是此处重复使用的成语、表情提示和多项界面翻译的来源。
- 源代码采用 **GPL-3.0** 许可证;TGKey 同样以 GPL-3.0 发布。详见 `LICENSE` 文件。
- Termux — 由 Fredrik Fornwall 创建,现由 Agnostic Apollo、Henrik Grimler 与 Termux 团队维护:构建和测试 TGKey 的地方。
- GitHub 与 GitHub Actions,由 Tom Preston-Werner、Chris Wanstrath、P. J. Hyett 和 Scott Chacon 创立:托管源码,构建并签名发布版 APK。
- 部分主题配色改编自 Phil Trinh 的 VietTelex(MIT 许可证)。

## 🔐 官方签名

发布在 GitHub Releases 上的所有 TGKey APK 都使用同一把密钥签名。

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
