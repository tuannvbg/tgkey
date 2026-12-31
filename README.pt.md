# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · [🇪🇸 Español](README.es.md) · [🇮🇩 Bahasa Indonesia](README.id.md) · **🇧🇷 Português** · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> No Windows, as bandeiras podem aparecer como letras (VN, GB). Corrija com [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** é um teclado vietnamita para Android escrito do zero em Kotlin. Ele toma ideias do [TKey](https://github.com/tuannvbg/tkey), de Tuấn Nguyễn, do [Vikey](https://vikey.app), de Tony Dinh, e do OpenKey, de Tuyen Mai, e é criado em conjunto com o [Perplexity AI](https://www.perplexity.ai). Código aberto sob a licença GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=pt)

## ✨ Recursos adicionados

- **⌨️ Estilos de digitação** — Telex, Telex Smart, VNI e Microsoft. Troque nas configurações; a linha acima do teclado mostra qual estilo está ativo. Uma verificação de sílabas rejeita combinações de letras que não podem ser vietnamitas, para você corrigir menos.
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

## 🆕 Novidades da 1.0.4

- Novo: efeitos do botão VI/EN, 6 estilos à escolha (incluindo aleatório e desativado), exibidos ao mudar de idioma ou na troca automática.
- Ícones planos de traço único na barra de ferramentas, distribuídos de forma uniforme, com novos botões de emoji e colar.
- Novo interruptor para ocultar a tecla de emoji ao lado da barra de espaço e deixá-la mais larga; os emojis continuam abrindo pela barra de ferramentas.
- Barra de ferramentas expansível com Notas, Tema e Configurações.
- Telex: ao tocar de novo numa tecla de marca para desfazê-la, as letras digitadas agora são mantidas (aaa → aa, ddd → dd, keeep → keep).
- As configurações e todos os textos novos já estão disponíveis em 22 idiomas.
- Adicionada a troca automática inglês/vietnamita (desativada por padrão): no modo vietnamita, uma palavra em inglês muda o teclado para inglês. Desativada, o teclado nunca troca sozinho.
- A troca automática usa uma lista de palavras em inglês do TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); uma palavra que se lê como sílaba vietnamita continua em vietnamita.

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
