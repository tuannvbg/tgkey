# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · **🇧🇷 Português** · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> No Windows, as bandeiras podem aparecer como letras (VN, GB). Corrija com [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** é um teclado vietnamita para Android escrito do zero em Kotlin. Ele toma ideias do [TKey](https://github.com/tuannvbg/tkey), de Tuấn Nguyễn, do [Vikey](https://vikey.app), de Tony Dinh, e do OpenKey, de Tuyen Mai, e é criado em conjunto com o [Perplexity AI](https://www.perplexity.ai). Código aberto sob a licença GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=pt)

## ✨ Recursos adicionados

- **⌨️ Estilos de digitação** — Telex, Telex Smart, VNI e Microsoft. Troque nas configurações; a linha acima do teclado mostra qual estilo está ativo. Uma verificação de sílabas rejeita combinações de letras que não podem ser vietnamitas, para você corrigir menos.
- **🔀 Digitação híbrida e aprendizado nas teclas** — Telex + VNI e Telex + Microsoft permitem digitar as marcas com letras ou números na mesma palavra, sem trocar de modo. Ative as marcas pequenas nas teclas para aprender um método direto no teclado.
- **✍️ Acentos livres** — Digite os acentos depois das letras: `thong` e depois `o` dá “thông”, `dang` e depois `d` dá “đang”, e é possível apagar uma letra inteira para digitar mais rápido. `duoc` + `d` → `đuoc`.
- **🔤 Teclas rápidas** — Telex melhorado: Teclas duplas no início da palavra: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Consoantes iniciais rápidas: No início da palavra: f = ph, j = gi, w = qu. Exemplo: was = quá. Só com Telex. Consoantes finais rápidas: Depois de uma vogal: h = nh, k = ch, g = ng. Exemplo: arh = ảnh.
- **😀 Emoji** — Emoji sugeridos na barra enquanto você digita uma palavra ("mưa" dá 🌧, "xe hơi" dá 🚗), um painel de emoji completo com pesquisa e categorias, e "Meus emoji" para seus próprios pares palavra-emoji. Escolha a grade original do Vikey ou emoji grandes.
- **💬 Sugestões de frases** — Logo após uma palavra, a barra a oferece com a palavra que costuma vir depois ("bão" dá "bão táp"); toque para adicionar as duas. O TGKey aprende as palavras que você mais usa, só no seu telefone, e ignora campos de senha, web e e-mail. Você pode adicionar suas próprias expressões e frases.
- **🔄 Troca automática inglês/vietnamita** — Digite uma palavra em inglês e o teclado acompanha você, depois volta ao vietnamita. Campos de endereço web, e-mail e pesquisa na web começam em inglês e voltam ao seu idioma quando você sai do campo.
- **📝 Notas** — Salvar, fixar, pesquisar, ordenar, digitar várias notas seguidas, com aviso ao sair sem salvar.
- **📋 Histórico da área de transferência** — As últimas coisas que você copiou, prontas para colar de novo. Toque na estrela para fixar um item e mantenha pressionado para apagá-lo.
- **⚡ Atalhos** — Digite uma abreviação e pressione espaço para trocá-la pela frase completa (por exemplo, `vn` vira "Việt Nam"); com fixar, pesquisar, ordenar e apagar com confirmação.
- **🎨 Temas e linha de números** — Claro, escuro, OLED, alto contraste e mais temas de cores, ou seguir o sistema. Linha de números opcional, linha de teclas para desenvolvedores, tamanho das teclas ajustável e modo para uma mão.
- **🚫 Apps em que o TGKey fica desativado** — Nos apps que você escolher, o teclado digita exatamente o que você pressiona: sem Telex, sem sugestões, sem correção automática. Bom para o Termux ou jogos.
- **🗣️ Idioma por app** — Cada app pode abrir em vietnamita ou inglês. Ao sair do app, o TGKey volta ao idioma que você estava usando.
- **🎓 Aprender a digitar** — Pratique Telex, VNI ou Microsoft com 19 linhas curtas e experimente o fechamento automático de marcas na sala de testes: 10 linhas, uma pontuação de 100 e sua velocidade de digitação.
- **💾 Exportar e importar** — Faça backup de notas, atalhos, palavras aprendidas, seus emoji e suas expressões em um arquivo JSON; a importação mescla e ignora duplicatas.
- **🌐 22 idiomas de interface** — As configurações, os painéis do teclado e o registro de alterações seguem o idioma que você escolher para o TGKey.
- **🎆 Festividades** — Efeitos e fogos de artifício em dias festivos

## 🆕 Novidades da 1.0.7
- Dois novos métodos híbridos: Telex + VNI e Telex + Microsoft. Digite as marcas com letras ou números na mesma palavra, sem trocar de modo.
- Aprenda um método de digitação olhando as teclas: com «Mostrar marcas pequenas nas teclas», cada tecla mostra sua marca no canto (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: a linha de números aparece sozinha com a marca em cada número).
- Microsoft e Telex + Microsoft: as teclas de vírgula e ponto viram [ (ư) e ] (ơ) com uma pequena dica; mantenha uma tecla pressionada para digitar a vírgula ou o ponto.
- A colocação livre de marcas agora também funciona no VNI e nos métodos híbridos.
- A lista de métodos mostra os nomes completos (Telex + VNI, Telex + Microsoft) em vez de códigos curtos. Ao mudar para vietnamita, o botão VI diz Tiếng Việt; uma nova opção mostra o nome do método.
- Novos efeitos ao digitar na barra de sugestões: barras musicais, onda, espelho e pontos brilhantes, com 4 paletas de cores. Desativados por padrão.
- Sensação ao digitar: escolha um dos 5 níveis de vibração para um retorno das teclas mais leve ou mais forte.
- Retorno da barra de espaço: vibração, som ou ambos, com 12 sons integrados, escolhidos separadamente para vietnamita e inglês. Desativado por padrão.
- Mantenha a barra de espaço pressionada e deslize para os lados para mover o cursor, ou para cima e para baixo para mudar de linha em campos de várias linhas. Pode ser desativado.
- Deslize para a esquerda na tecla apagar para apagar uma palavra inteira.
- Os atalhos podem usar {date}, {time} e {clip}, preenchidos com a data de hoje, a hora e sua área de transferência ao expandir.
- Sugestões de data: digite hôm nay, ngày mai ou hôm qua e a barra oferece a data completa com o dia da semana.
- Palavras ocultas: liste as palavras que você nunca quer ver nas sugestões.
- Tema por horário: escolha um tema noturno e os horários, e o teclado troca sozinho.

## 🆕 Novidades da 1.0.6
- Correção de digitação: download e doww agora saem certo, e o d em palavras com letras estrangeiras não vira mais đ.

## 🆕 Novidades da 1.0.5
- Adicionado o CleverType, um novo estilo de barra de sugestões: o botão de menu passa a ser um botão de caixa de ferramentas que abre um menu com um ícone para cada ação.
- O menu do CleverType inclui Selecionar tudo, Recortar, Copiar e Colar para o campo de texto em que você está digitando.
- Mude o idioma da interface direto do teclado: o menu lista todos os idiomas e marca o atual com um visto.
- Escolha o tamanho do teclado (Pequeno, Padrão ou Grande) no menu; a mudança é imediata.
- Corrigido: o d no início de palavras em inglês (dropdown) não vira mais đ, e palavras vietnamitas como đang, trường e đi continuam sendo digitadas normalmente.
- Rótulo da barra de espaço: escolha TGKey, Vietnamese ou Espaço (junto com English); o rótulo muda assim que você altera a configuração.
- Corrigidas as maiúsculas automáticas em campos de chat comuns, como o Dola AI, então frases como “Em ơi” agora começam com letra maiúscula.

## 🆕 Novidades da 1.0.4
- Novo: efeitos do botão VI/EN, 6 estilos à escolha (incluindo aleatório e desativado), exibidos ao mudar de idioma ou na troca automática.
- Ícones planos de traço único na barra de ferramentas, distribuídos de forma uniforme, com novos botões de emoji e colar.
- Novo interruptor para ocultar a tecla de emoji ao lado da barra de espaço e deixá-la mais larga; os emojis continuam abrindo pela barra de ferramentas.
- Barra de ferramentas expansível com Notas, Tema e Configurações.
- Telex: ao tocar de novo numa tecla de marca para desfazê-la, as letras digitadas agora são mantidas (aaa → aa, ddd → dd, keeep → keep).
- As configurações e todos os textos novos já estão disponíveis em 22 idiomas.

## 🆕 Novidades da 1.0.3
- Adicionada a troca automática inglês/vietnamita (desativada por padrão): no modo vietnamita, uma palavra em inglês muda o teclado para inglês. Desativada, o teclado nunca troca sozinho.
- A troca automática usa uma lista de palavras em inglês do TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); uma palavra que se lê como sílaba vietnamita continua em vietnamita.

## 🆕 Novidades da 1.0.2
- Adicionadas as festividades: neve, pétalas, confete e fogos de artifício em 18 dias festivos (calendário solar e lunar), com saudações em 22 idiomas.
- As festividades ficam na aba Ferramentas: escolha Por dia festivo, Desativado ou um efeito próprio, o estilo dos fogos e ative cada festividade separadamente.
- Adicionados votos diários com emoji: aparecem em ordem aleatória quando você escolhe um efeito; o emoji pode ser desativado.
- Adicionado Desativar hoje: desliga o efeito festivo por um dia apenas.
- O banner das festividades, a neve e os votos agora combinam com o tema do teclado.

## 🆕 Novidades da 1.0.1
- Novas opções: Telex melhorado (cc = ch, nn = ng, uu = ươ …), consoantes iniciais rápidas (f = ph, j = gi, w = qu) e finais rápidas (h = nh, k = ch, g = ng).
- Correção: o traço do d é aceito no início da palavra, então duoc e depois d, w, j dá được.
- Correção: os acentos agora são aplicados ao ư criado por um w sozinho (twj → tự).
- Adicionados 7 idiomas de interface (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): 22 no total.
- O contexto de sugestões agora é Avançado por padrão: as próximas palavras são sugeridas depois de um espaço.
- As lições de digitação não colocam mais em maiúscula a primeira letra no campo de prática.
- As sugestões de frases reconhecem os dois estilos de tom (khoẻ e khỏe são a mesma palavra).
- Foram adicionados divisores e margem lateral entre as células de sugestões em todos os temas.
- Adicionado Contexto das sugestões: Padrão mantém as palavras digitadas em campos de chat. Avançado acrescenta sugestões da próxima palavra.
- As caixas de diálogo de notas e atalhos agora seguem o estilo do TKey.
- O atalho plxt agora substitui a palavra por Perplexity em vez de acrescentá-la.
- Adicionadas 180 frases de viagem, hotelaria e alimentação para as sugestões.
- Adicionadas 97 frases de saúde, farmácia e serviços de saúde para as sugestões.
- Adicionadas 87 frases de energia, meio ambiente e mudança climática para as sugestões.
- Adicionadas 187 frases de TI, telecomunicações e digitalização para as sugestões.
- Adicionadas 158 frases de finanças, bancos e investimentos para as sugestões.
- Adicionadas 143 frases de educação, formação e emprego para as sugestões.
- Adicionadas 159 frases de agricultura, desenvolvimento rural e pesca para as sugestões.
- Adicionadas 269 frases de medicina, assistência médica e saúde para as sugestões.
- Adicionadas 149 frases de transporte, frete e logística para as sugestões.
- Adicionadas 156 frases de energia, eletricidade e combustíveis para as sugestões.
- Adicionadas 196 frases de meio ambiente, clima e ecologia para as sugestões.
- Adicionadas 211 frases de ciência, tecnologia e engenharia para as sugestões.
- Adicionadas 158 frases de direito, administração e procedimentos para as sugestões.
- Adicionadas 211 frases de economia, finanças e bolsa de valores para as sugestões.
- Adicionadas 324 frases de educação, escola e estudos para as sugestões.
- Adicionadas 351 frases de saúde, medicina e doenças para as sugestões.
- Adicionadas 448 frases de comida, viagem e compras para as sugestões.
- Adicionadas 395 frases de esportes, entretenimento e jogos para as sugestões.
- Adicionadas 318 frases de ciência, tecnologia e IA para as sugestões.
- Adicionadas 1.146 frases mistas vietnamita-inglês para as sugestões.
- Adicionadas 472 frases de família, criação de filhos e beleza para as sugestões.
- Adicionadas 336 frases de cultura, história, religião, economia e sociedade para as sugestões.
- Adicionadas 413 frases de administração, política, diplomacia e militares para as sugestões.
- Adicionadas 383 frases de ciências naturais para as sugestões.
- Adicionadas 827 frases de agricultura, pesca, meio ambiente e energia para as sugestões.
- Adicionadas 589 frases de esportes para as sugestões.
- Adicionadas 739 frases de construção, arquitetura e decoração de interiores para as sugestões.
- Adicionadas 832 frases de viagem, hotel, restaurante e culinária para as sugestões.
- Adicionadas 794 frases de educação e formação para as sugestões.
- Adicionadas 876 frases de administração e serviço público para as sugestões.
- Adicionadas 1.036 frases de escritório e RH para as sugestões.
- Adicionadas 1.300 frases de vida cotidiana e mensagens para as sugestões.
- Adicionadas 916 frases de marketing e comunicação para as sugestões.
- Adicionadas 1.106 frases de tecnologia da informação para as sugestões.
- Adicionadas 1.904 frases de direito e jurídicas para as sugestões.
- A dica de emoji agora encontra nomes exatos de emoji (por exemplo "gấu"), além de 1.708 frases de finanças e economia.
- Adicionadas 1.502 frases médicas e de saúde para as sugestões.
- Adicionadas 2.028 frases de engenharia técnica e TI para as sugestões.
- Adicionadas mais 2.296 frases integradas comuns para as sugestões.
- As sugestões de frases agora preferem suas próprias frases, depois as expressões integradas e depois as palavras do dicionário; sugestões longas usam o espaço do emoji quando vazio.
- Priorizadas as sugestões de frases selecionadas, permitido vietnamita nos campos de endereço web e destacadas as teclas pressionadas.
- As sugestões respeitam as marcas que você digitou: "chân" não sugere mais "chăng".
- Maiúsculas automáticas, ponto com espaço duplo, inglês para campos web e de e-mail, som de clique das teclas.
- Nova opção Posição do tom: estilo novo (hoà, thuý) ou estilo antigo (hòa, thúy), como no Vikey
- Nova opção Restaurar as teclas se estiver errado; a verificação ortográfica foi renomeada

## 📸 Capturas de tela

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Digitação Telex"><br><sub>Digitação Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji na barra"><br><sub>Emoji na barra</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Painel de emoji"><br><sub>Painel de emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notas"><br><sub>Notas</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Área de transferência"><br><sub>Área de transferência</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Atalhos"><br><sub>Atalhos</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Temas"><br><sub>Temas</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Ferramentas"><br><sub>Ferramentas</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Apps em que o TGKey fica desativado"><br><sub>Apps em que o TGKey fica desativado</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Idioma por app"><br><sub>Idioma por app</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Aprender a digitar em vietnamita"><br><sub>Aprender a digitar em vietnamita</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Modo para uma mão: esquerda"><br><sub>Modo para uma mão: esquerda</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Modo para uma mão: direita"><br><sub>Modo para uma mão: direita</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Sobre e alterações recentes"><br><sub>Sobre e alterações recentes</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Teclas rápidas"><br><sub>Teclas rápidas</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Festividades"><br><sub>Festividades</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Efeitos e fogos de artifício em dias festivos"><br><sub>Efeitos e fogos de artifício em dias festivos</sub></td></tr>
</table>

## 🌐 22 idiomas de interface

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Baixar e instalar

Baixe o APK nos Assets da versão mais recente em [Releases](https://github.com/tuannvbg/tgkey/releases). Depois de instalar, abra as Configurações do telefone, ative o teclado TGKey e selecione-o como teclado ativo.

## 🤝 TGKey, TKey e Vikey

- Vikey, projetado e desenvolvido por Tony Dinh. OpenKey, de Tuyen Mai.
- O **TKey**, de Tuấn Nguyễn, nasceu do Vikey. O **TGKey** parte de um projeto vazio: uma base de código Kotlin pequena e legível em que o motor de digitação, a barra de sugestões e as configurações são escritos só para este app. Não é afiliado aos autores do Vikey.
- [vikey.app](https://vikey.app)

## 🐞 Feedback e relatos de erros

Abra [Issues](../../issues/new) no GitHub (é necessária uma conta do GitHub). Informe a versão (mostrada no fim da tela de configurações do TGKey) e os passos para reproduzir o problema.

## 🙏 Créditos e licença

- Vikey, projetado e desenvolvido por Tony Dinh.
- OpenKey, de Tuyen Mai.
- TKey, de Tuấn Nguyễn (@tuannvbg): fonte de muitas ideias, e das expressões idiomáticas, dicas de emoji e várias traduções da interface reaproveitadas aqui.
- O código-fonte está sob a licença **GPL-3.0**; o TGKey também é lançado sob GPL-3.0. Veja o arquivo `LICENSE`.
- Termux, criado por Fredrik Fornwall e hoje mantido por Agnostic Apollo, Henrik Grimler e a equipe do Termux: onde o TGKey é compilado e testado.
- GitHub e GitHub Actions, fundados por Tom Preston-Werner, Chris Wanstrath, P. J. Hyett e Scott Chacon: hospedagem do código, compilação e assinatura dos APKs de cada versão.
- Algumas paletas de cores dos temas são adaptadas do VietTelex, de Phil Trinh (licença MIT).

## 🔐 Assinatura oficial

Todos os APKs do TGKey publicados no GitHub Releases são assinados com a mesma chave.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
