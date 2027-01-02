# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · **🇰🇷 한국어** · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> Windows에서는 국기가 글자(VN, GB)로 보일 수 있습니다. [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro)로 해결하세요.

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey**는 Kotlin으로 처음부터 새로 만든 Android용 베트남어 키보드입니다. Tuấn Nguyễn의 [TKey](https://github.com/tuannvbg/tkey), Tony Dinh의 [Vikey](https://vikey.app), Tuyen Mai의 OpenKey에서 아이디어를 얻었고 [Perplexity AI](https://www.perplexity.ai)와 함께 만들고 있습니다. GPL-3.0 라이선스의 오픈 소스입니다.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=ko)

## ✨ 추가된 기능

- **⌨️ 입력 방식** — Telex, 스마트 Telex, VNI, Microsoft. 설정에서 바꿀 수 있고 키보드 위의 줄에 현재 방식이 표시됩니다. 음절 검사가 베트남어가 될 수 없는 글자 조합을 거부해 고칠 일이 줄어듭니다.
- **🔀 혼합 입력 방식과 키 위에서 배우기** — Telex + VNI와 Telex + Microsoft는 한 단어 안에서 부호를 글자나 숫자로 입력할 수 있어 모드를 바꿀 필요가 없습니다. 키의 작은 표시를 켜면 키보드에서 바로 입력 방식을 익힐 수 있습니다.
- **✍️ 자유 성조** — 글자를 입력한 뒤 성조를 넣을 수 있습니다. `thong` 다음 `o`는 “thông”, `dang` 다음 `d`는 “đang”이며, 글자 전체를 지워 더 빠르게 입력할 수 있습니다. `duoc` + `d` → `đuoc`.
- **🔤 빠른 키** — 개선된 Telex: 단어 첫머리에서 같은 키 두 번: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). 빠른 초성 자음: 단어 첫머리: f = ph, j = gi, w = qu. 예: was = quá. Telex 전용. 빠른 종성 자음: 모음 뒤: h = nh, k = ch, g = ng. 예: arh = ảnh.
- **😀 이모지** — 단어를 입력하면 추천 바에 이모지가 나타납니다("mưa" → 🌧, "xe hơi" → 🚗). 검색과 카테고리가 있는 전체 이모지 패널, 단어와 이모지를 직접 짝지어 두는 "내 이모지"도 있습니다. Vikey 원래 격자나 큰 이모지를 고를 수 있습니다.
- **💬 구절 추천** — 단어 바로 뒤에 자주 이어지는 단어와 함께 추천합니다("bão" → "bão táp"). 탭하면 둘 다 입력됩니다. TGKey는 자주 쓰는 단어를 휴대폰 안에서만 학습하며 비밀번호, 웹, 이메일 입력란은 건너뜁니다. 나만의 관용구와 구절도 추가할 수 있습니다.
- **🔄 영어/베트남어 자동 전환** — 영어 단어를 입력하면 키보드가 따라가고 다시 베트남어로 돌아옵니다. 웹 주소, 이메일, 웹 검색 입력란은 영어로 시작하고 입력란을 벗어나면 원래 언어로 돌아갑니다.
- **📝 메모** — 저장, 고정, 검색, 정렬, 여러 메모 연속 입력, 저장하지 않고 나갈 때 경고.
- **📋 클립보드 기록** — 최근 복사한 내용을 다시 붙여넣을 수 있습니다. 별을 눌러 고정하고 길게 눌러 삭제하세요.
- **⚡ 단축 입력** — 줄임말을 입력하고 스페이스를 누르면 전체 문구로 바뀝니다(예: `vn` → "Việt Nam"). 고정, 검색, 정렬, 확인 후 삭제를 지원합니다.
- **🎨 테마와 숫자 줄** — 라이트, 다크, OLED, 고대비 등 더 많은 색상 테마 또는 시스템 설정을 따릅니다. 숫자 줄, 개발자 키 줄, 키 크기 조절, 한 손 모드를 선택할 수 있습니다.
- **🚫 TGKey를 끄는 앱** — 선택한 앱에서는 누른 키가 그대로 입력됩니다. Telex, 추천, 자동 고침이 없습니다. Termux나 게임에 좋습니다.
- **🗣️ 앱별 언어** — 앱마다 베트남어 또는 영어로 열 수 있습니다. 앱에서 나가면 TGKey가 쓰던 언어로 돌아갑니다.
- **🎓 타자 배우기** — 19개의 짧은 줄로 Telex, VNI, Microsoft를 연습한 뒤, 체험실에서 기호 자동 닫기를 써 보세요. 10줄, 100점 만점 점수, 입력 속도를 보여 줍니다.
- **💾 내보내기와 가져오기** — 메모, 단축 입력, 학습한 단어, 내 이모지, 관용구를 JSON 파일로 백업합니다. 가져오기는 병합하고 중복은 건너뜁니다.
- **🌐 22개 표시 언어** — 설정, 키보드 패널, 빌드 노트가 TGKey에서 고른 언어를 따릅니다.
- **🎆 명절·기념일** — 기념일의 효과와 불꽃놀이

## 🆕 1.0.7 새로운 기능
- 새로운 혼합 입력 방식 두 가지를 추가했습니다: Telex + VNI와 Telex + Microsoft. 한 단어 안에서 부호를 글자나 숫자로 입력할 수 있어 모드를 바꿀 필요가 없습니다.
- 키를 보면서 입력 방식을 배우세요. ‘키에 작은 표시 보기’를 켜면 각 키 모서리에 부호가 표시됩니다(Telex: s f r x j z, VNI·Telex + VNI·Microsoft: 숫자 줄이 자동으로 나타나고 각 숫자에 부호가 표시됩니다).
- Microsoft와 Telex + Microsoft: 쉼표와 마침표 키가 작은 힌트와 함께 [ (ư)와 ] (ơ)로 바뀝니다. 키를 길게 누르면 쉼표나 마침표를 입력합니다.
- 자유 부호 위치 지정이 VNI와 혼합 방식에서도 작동합니다.
- 입력 방식 목록에 짧은 코드 대신 전체 이름(Telex + VNI, Telex + Microsoft)이 표시됩니다. 베트남어로 전환하면 VI 버튼에 Tiếng Việt가 표시되며, 새 옵션으로 입력 방식 이름을 대신 표시할 수 있습니다.
- 추천 바에 새 입력 효과가 추가되었습니다: 음악 막대, 물결, 거울, 빛나는 점, 4가지 색상 팔레트. 기본값은 꺼짐입니다.
- 입력 느낌: 5단계 진동 세기 중에서 선택해 키 반응을 더 가볍게 또는 더 강하게 조절하세요.
- 스페이스 바 피드백: 진동, 소리 또는 둘 다, 내장 소리 12종을 베트남어와 영어에 따로 선택할 수 있습니다. 기본값은 꺼짐입니다.
- 스페이스 바를 길게 누른 채 옆으로 밀면 커서가 움직이고, 위아래로 밀면 여러 줄 입력란에서 줄이 바뀝니다. 끌 수 있습니다.
- 삭제 키를 왼쪽으로 쓸어 단어 전체를 지우세요.
- 단축어에 {date}, {time}, {clip}을 쓸 수 있으며, 펼칠 때 오늘 날짜, 시간, 클립보드 내용으로 채워집니다.
- 날짜 힌트: hôm nay, ngày mai, hôm qua를 입력하면 추천 바에 요일이 포함된 전체 날짜가 나타납니다.
- 숨길 단어: 추천에서 보고 싶지 않은 단어를 목록으로 등록하세요.
- 시간대별 테마 전환: 야간 테마와 시간을 고르면 키보드가 스스로 전환됩니다.

## 🆕 1.0.6 새로운 기능
- 입력 수정: download와 doww가 올바르게 입력되고, 외래 문자가 들어간 단어의 d가 더 이상 đ로 바뀌지 않습니다.

## 🆕 1.0.5 새로운 기능
- 새로운 추천 바 스타일 CleverType을 추가했습니다. 메뉴 버튼이 도구 상자 버튼으로 바뀌고, 동작마다 아이콘이 있는 메뉴가 열립니다.
- CleverType 메뉴에 입력 중인 텍스트 필드용 모두 선택, 잘라내기, 복사, 붙여넣기를 추가했습니다.
- 키보드에서 바로 인터페이스 언어를 바꿀 수 있습니다. 메뉴에 모든 언어가 표시되고 현재 언어에는 체크 표시가 붙습니다.
- 메뉴에서 키보드 크기(작게, 기본, 크게)를 선택하면 바로 적용됩니다.
- 수정: 영어 단어(dropdown) 앞의 d가 더 이상 đ로 바뀌지 않으며, đang, trường, đi 같은 베트남어 단어는 기존처럼 입력됩니다.
- 스페이스바 라벨: TGKey, Vietnamese, 스페이스(English와 함께) 중에서 고를 수 있으며, 설정을 바꾸면 라벨이 바로 바뀝니다.
- Dola AI 같은 일반 채팅 입력란에서 자동 대문자가 적용되도록 수정했습니다. 이제 “Em ơi” 같은 문장이 대문자로 시작합니다.

## 🆕 1.0.4 새로운 기능
- VI/EN 버튼 효과 추가: 6가지 스타일(무작위, 끄기 포함) 중에서 선택하며, 언어가 바뀌거나 자동 전환될 때 표시됩니다.
- 도구 모음 아이콘을 한 줄 선의 평면 디자인으로 바꾸고 고르게 배치했으며, 이모지와 붙여넣기 버튼을 추가했습니다.
- 스페이스바 옆 이모지 키를 숨기는 스위치를 추가해 스페이스바를 더 넓게 쓸 수 있습니다. 이모지는 도구 모음에서 계속 열 수 있습니다.
- 펼칠 수 있는 도구 모음 줄을 추가했습니다. 메모, 테마, 설정이 들어 있습니다.
- Telex: 기호 키를 다시 눌러 취소하면 입력한 글자가 그대로 남습니다(aaa → aa, ddd → dd, keeep → keep).
- 설정 화면과 새 문구가 22개 언어로 제공됩니다.

## 🆕 1.0.3 새로운 기능
- 영어/베트남어 자동 전환을 추가했습니다(기본값은 꺼짐). 베트남어 모드에서 영어 단어를 입력하면 키보드가 영어로 전환됩니다. 꺼 두면 키보드가 스스로 전환하지 않습니다.
- 자동 전환은 TKey의 영어 단어 목록(FrequencyWords, OpenSubtitles, CC BY-SA 4.0)을 사용하며, 베트남어 음절로 읽히는 단어는 베트남어로 유지됩니다.

## 🆕 1.0.2 새로운 기능
- 명절 기능 추가: 18개 기념일(양력·음력)에 눈, 꽃잎, 색종이, 불꽃놀이를 보여 주고 22개 언어 인사말을 곁들입니다.
- 명절은 도구 탭에 있어요: 기념일에 맞춤, 끄기, 직접 고른 효과 중에서 선택하고 불꽃놀이 스타일과 기념일별 켜기/끄기를 정할 수 있어요.
- 효과를 직접 고르면 이모지가 붙은 일상 덕담이 무작위로 나와요. 이모지는 끌 수 있어요.
- ‘오늘은 끄기’ 추가: 하루만 명절 효과를 끌 수 있어요.
- 명절 배너, 눈, 덕담이 이제 키보드 테마 색에 맞춰져요.

## 🆕 1.0.1 새로운 기능
- 새 옵션: 개선된 Telex(cc = ch, nn = ng, uu = ươ …), 빠른 초성 자음(f = ph, j = gi, w = qu), 빠른 종성 자음(h = nh, k = ch, g = ng).
- 수정: 단어 첫 d의 획이 적용되어 duoc 다음 d, w, j를 누르면 được가 됩니다.
- 수정: 단독 w로 만들어진 ư에 성조 부호가 적용됩니다 (twj → tự).
- 인터페이스 언어 7개를 추가했습니다(español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): 총 22개.
- 추천 문맥의 기본값이 이제 '고급'입니다. 스페이스 뒤에 다음 단어를 추천합니다.
- 타이핑 레슨의 연습 입력란에서 첫 글자를 더 이상 자동으로 대문자로 만들지 않습니다.
- 문구 추천이 두 가지 성조 기호 방식을 모두 인식합니다(khoẻ와 khỏe는 같은 단어).
- 모든 테마에서 추천 칸 사이에 구분선과 좌우 여백을 추가했습니다.
- 추천 문맥을 추가했습니다. 표준은 채팅 입력란에서 입력한 단어를 유지하고, 고급은 다음 단어 추천을 더합니다.
- 메모와 단축어 대화상자가 이제 TKey 스타일을 따릅니다.
- 단축어 plxt가 이제 단어 뒤에 붙이는 대신 단어를 Perplexity로 바꿉니다.
- 추천용으로 여행, 호텔, 식사 문구 180개를 추가했습니다.
- 추천용으로 보건, 약국, 보건 서비스 문구 97개를 추가했습니다.
- 추천용으로 에너지, 환경, 기후변화 문구 87개를 추가했습니다.
- 추천용으로 IT, 통신, 디지털화 문구 187개를 추가했습니다.
- 추천용으로 금융, 은행, 투자 문구 158개를 추가했습니다.
- 추천용으로 교육, 훈련, 고용 문구 143개를 추가했습니다.
- 추천용으로 농업, 농촌 개발, 수산업 문구 159개를 추가했습니다.
- 추천용으로 의학, 의료, 건강 문구 269개를 추가했습니다.
- 추천용으로 운송, 화물, 물류 문구 149개를 추가했습니다.
- 추천용으로 에너지, 전력, 연료 문구 156개를 추가했습니다.
- 추천용으로 환경, 기후, 생태 문구 196개를 추가했습니다.
- 추천용으로 과학, 기술, 공학 문구 211개를 추가했습니다.
- 추천용으로 법률, 행정, 절차 문구 158개를 추가했습니다.
- 추천용으로 경제, 금융, 주식시장 문구 211개를 추가했습니다.
- 추천용으로 교육, 학교, 공부 문구 324개를 추가했습니다.
- 추천용으로 건강, 의학, 질병 문구 351개를 추가했습니다.
- 추천용으로 음식, 여행, 쇼핑 문구 448개를 추가했습니다.
- 추천용으로 스포츠, 엔터테인먼트, 게임 문구 395개를 추가했습니다.
- 추천용으로 과학, 기술, AI 문구 318개를 추가했습니다.
- 추천용으로 베트남어와 영어가 섞인 문구 1,146개를 추가했습니다.
- 추천용으로 가족, 육아, 뷰티 문구 472개를 추가했습니다.
- 추천용으로 문화, 역사, 종교, 경제, 사회 문구 336개를 추가했습니다.
- 추천용으로 행정, 정치, 외교, 군사 문구 413개를 추가했습니다.
- 추천용으로 자연과학 문구 383개를 추가했습니다.
- 추천용으로 농업, 수산업, 환경, 에너지 문구 827개를 추가했습니다.
- 추천용으로 스포츠 문구 589개를 추가했습니다.
- 추천용으로 건설, 건축, 인테리어 문구 739개를 추가했습니다.
- 추천용으로 여행, 호텔, 식당, 요리 문구 832개를 추가했습니다.
- 추천용으로 교육 및 훈련 문구 794개를 추가했습니다.
- 추천용으로 행정 및 공공 서비스 문구 876개를 추가했습니다.
- 추천용으로 사무 및 인사 문구 1,036개를 추가했습니다.
- 추천용으로 일상생활 및 메시지 문구 1,300개를 추가했습니다.
- 추천용으로 마케팅 및 커뮤니케이션 문구 916개를 추가했습니다.
- 추천용으로 정보기술 문구 1,106개를 추가했습니다.
- 추천용으로 법률 문구 1,904개를 추가했습니다.
- 이모지 힌트가 정확한 이모지 이름(예: "gấu")을 찾으며, 금융 및 경제 문구 1,708개도 추가했습니다.
- 추천용으로 의료 및 건강 문구 1,502개를 추가했습니다.
- 추천용으로 기술 공학 및 IT 문구 2,028개를 추가했습니다.
- 추천용으로 자주 쓰는 기본 제공 문구 2,296개를 더 추가했습니다.
- 문구 추천이 이제 내 문구, 기본 제공 관용구, 사전 단어 순으로 우선합니다. 긴 추천은 이모지 칸이 비어 있으면 그 칸도 사용합니다.
- 엄선한 문구 추천을 우선하고, 웹 주소 입력란에서 베트남어를 허용하며, 누른 키를 강조 표시합니다.
- 추천이 입력한 기호를 존중합니다. 이제 "chân"이 "chăng"을 추천하지 않습니다.
- 자동 대문자, 스페이스 두 번으로 마침표, 웹 및 이메일 입력란에서 영어, 키 클릭 소리.
- 새 성조 기호 위치 옵션: Vikey처럼 새 방식(hoà, thuý) 또는 옛 방식(hòa, thúy)
- 새 옵션 '틀리면 키 복원', '맞춤법 검사'로 이름 변경

## 📸 스크린샷

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Telex 입력"><br><sub>Telex 입력</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="추천 바의 이모지"><br><sub>추천 바의 이모지</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="이모지 패널"><br><sub>이모지 패널</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="메모"><br><sub>메모</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="클립보드"><br><sub>클립보드</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="단축 입력"><br><sub>단축 입력</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="테마"><br><sub>테마</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="도구"><br><sub>도구</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="TGKey를 끄는 앱"><br><sub>TGKey를 끄는 앱</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="앱별 언어"><br><sub>앱별 언어</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="베트남어 입력 배우기"><br><sub>베트남어 입력 배우기</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="한 손 모드: 왼쪽"><br><sub>한 손 모드: 왼쪽</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="한 손 모드: 오른쪽"><br><sub>한 손 모드: 오른쪽</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="정보 및 최근 변경 사항"><br><sub>정보 및 최근 변경 사항</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="빠른 키"><br><sub>빠른 키</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="명절·기념일"><br><sub>명절·기념일</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="기념일의 효과와 불꽃놀이"><br><sub>기념일의 효과와 불꽃놀이</sub></td></tr>
</table>

## 🌐 22개 표시 언어

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 다운로드 및 설치

[Releases](https://github.com/tuannvbg/tgkey/releases)의 최신 릴리스 Assets에서 APK를 내려받으세요. 설치 후 휴대폰 설정에서 TGKey 키보드를 켜고 현재 키보드로 선택하세요.

## 🤝 TGKey와 Vikey

- **Vikey**는 Tony Dinh이 설계하고 개발했으며, Tuyen Mai의 오픈 소스 프로젝트 **OpenKey**를 기반으로 합니다.
- Tuấn Nguyễn의 **TKey**는 Vikey에서 자랐습니다. **TGKey**는 빈 프로젝트에서 시작합니다. 입력 엔진, 추천 바, 설정이 모두 이 앱만을 위해 쓰인 작고 읽기 쉬운 Kotlin 코드입니다. Vikey 저자와는 관련이 없습니다.
- 원본 앱을 원하시면 [vikey.app](https://vikey.app)의 Vikey를 사용하세요.

## 🐞 의견과 버그 신고

GitHub에서 [Issues](../../issues/new)를 열어 주세요(GitHub 계정 필요). 버전(TGKey 설정 화면 맨 아래에 표시)과 재현 방법을 적어 주세요.

## 🙏 크레딧과 라이선스

- Vikey: Tony Dinh이 설계하고 개발.
- OpenKey: Tuyen Mai.
- Tuấn Nguyễn(@tuannvbg)의 TKey: 많은 아이디어의 출처이며, 여기서 다시 쓴 관용구, 이모지 힌트, 일부 인터페이스 번역의 출처입니다.
- 소스 코드는 **GPL-3.0** 라이선스이며 TGKey도 GPL-3.0으로 공개됩니다. `LICENSE` 파일을 참고하세요.
- Termux — Fredrik Fornwall이 만들고, 현재 Agnostic Apollo, Henrik Grimler와 Termux 팀이 유지합니다: TGKey를 빌드하고 테스트하는 곳입니다.
- GitHub와 GitHub Actions(Tom Preston-Werner, Chris Wanstrath, P. J. Hyett, Scott Chacon 설립): 소스 보관, APK 빌드 및 서명.
- 일부 테마 색상표는 Phil Trinh의 VietTelex(MIT 라이선스)를 참고했습니다.

## 🔐 공식 서명

GitHub Releases에 게시된 모든 TGKey APK는 같은 키로 서명됩니다.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
