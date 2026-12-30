# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · **🇪🇸 Español** · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> En Windows las banderas pueden verse como letras (VN, GB). Solución: [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** es un teclado vietnamita para Android escrito desde cero en Kotlin. Toma ideas de [TKey](https://github.com/tuannvbg/tkey) de Tuấn Nguyễn, [Vikey](https://vikey.app) de Tony Dinh y OpenKey de Tuyen Mai, y se crea junto con [Perplexity AI](https://www.perplexity.ai). Código abierto bajo la licencia GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=es)

## ✨ Funciones añadidas

- **⌨️ Estilos de escritura** — Telex, Telex inteligente, VNI y Microsoft. Cámbialo en los ajustes; la línea sobre el teclado muestra qué estilo está activo. Una comprobación de sílabas rechaza combinaciones de letras que no pueden ser vietnamitas, para que corrijas menos.
- **✍️ Tildes libres** — Escribe las tildes después de las letras: `thong` y luego `o` da “thông”, `dang` y luego `d` da “đang”, y puedes borrar una letra entera para escribir más rápido. `duoc` + `d` → `đuoc`.
- **🔤 Teclas rápidas** — Telex mejorado: Teclas dobles al inicio de la palabra: cc = ch, gg = gi, kk = kh, nn = ng, pp = ph, qq = qu, tt = th; uu = ươ (nuucs = nước). Consonantes iniciales rápidas: Al inicio de la palabra: f = ph, j = gi, w = qu. Ejemplo: was = quá. Solo con Telex. Consonantes finales rápidas: Después de una vocal: h = nh, k = ch, g = ng. Ejemplo: arh = ảnh.
- **😀 Emoji** — Emoji sugeridos en la barra al escribir una palabra ("mưa" da 🌧, "xe hơi" da 🚗), un panel de emoji completo con búsqueda y categorías, y "Mis emoji" para tus propias parejas palabra-emoji. Elige la cuadrícula original de Vikey o emoji grandes.
- **💬 Sugerencias de frases** — Justo después de una palabra, la barra la ofrece con la palabra que suele seguirla ("bão" da "bão táp"); toca para añadir ambas. TGKey aprende las palabras que más usas, solo en tu teléfono, y omite los campos de contraseña, web y correo. Puedes añadir tus propios modismos y frases.
- **🔄 Cambio automático inglés/vietnamita** — Escribe una palabra en inglés y el teclado te sigue y luego vuelve al vietnamita. Los campos de dirección web, correo y búsqueda web empiezan en inglés y vuelven a tu idioma al salir del campo.
- **📝 Notas** — Guardar, fijar, buscar, ordenar, escribir varias notas seguidas y aviso si sales sin guardar.
- **📋 Historial del portapapeles** — Lo último que copiaste, listo para pegar de nuevo. Toca la estrella para fijar un elemento y mantén pulsado para borrarlo.
- **⚡ Atajos** — Escribe una abreviatura y pulsa espacio para sustituirla por la frase completa (por ejemplo `vn` pasa a "Việt Nam"); con fijar, buscar, ordenar y borrar con confirmación.
- **🎨 Temas y fila de números** — Claro, oscuro, OLED, alto contraste y más temas de color, o seguir el sistema. Fila de números opcional, fila de teclas para desarrolladores, tamaño de teclas ajustable y modo a una mano.
- **🚫 Aplicaciones donde TGKey está desactivado** — En las aplicaciones que elijas, el teclado escribe exactamente lo que pulsas: sin Telex, sin sugerencias, sin autocorrección. Ideal para Termux o juegos.
- **🗣️ Idioma por aplicación** — Cada aplicación puede abrirse en vietnamita o en inglés. Al salir de la aplicación, TGKey vuelve al idioma que usabas.
- **🎓 Aprende a escribir** — Practica Telex, VNI o Microsoft con 19 líneas cortas y prueba el cierre automático de marcas en la sala de pruebas: 10 líneas, una puntuación sobre 100 y tu velocidad de escritura.
- **💾 Exportar e importar** — Copia de seguridad de notas, atajos, palabras aprendidas, tus emoji y tus modismos en un archivo JSON; al importar se combinan y se omiten los duplicados.
- **🌐 22 idiomas de interfaz** — Los ajustes, los paneles del teclado y el registro de cambios siguen el idioma que elijas para TGKey.
- **🎆 Festividades** — Efectos y fuegos artificiales en días festivos

## 🆕 Novedades de la 1.0.2

- Añadidas las fiestas: nieve, pétalos, confeti y fuegos artificiales en 18 días festivos (calendario solar y lunar), con saludos en 22 idiomas.
- Las fiestas están en la pestaña Herramientas: elige Por día festivo, Desactivado o un efecto propio, el estilo de los fuegos artificiales y activa cada fiesta por separado.
- Añadidos deseos diarios con emoji: aparecen en orden aleatorio cuando eliges un efecto tú mismo; el emoji se puede desactivar.
- Añadido Desactivar hoy: apaga el efecto festivo solo por un día.
- El banner de fiestas, la nieve y los deseos ahora combinan con el tema del teclado.
- Nuevos interruptores opcionales: Telex mejorado (cc = ch, nn = ng, uu = ươ …), consonantes iniciales rápidas (f = ph, j = gi, w = qu) y finales rápidas (h = nh, k = ch, g = ng).
- Corrección: las tildes ya se aplican a la ư creada por una w sola (twj → tự).
- Corrección: la barra de la d se toma al inicio de la palabra, así duoc y luego d, w, j dan được.

## 📸 Capturas de pantalla

<table>
<tr><td align="center" width="33%"><img src="docs/images/en/01-typing.jpg" width="200" alt="Escritura Telex"><br><sub>Escritura Telex</sub></td><td align="center" width="33%"><img src="docs/images/en/02-emoji-strip.jpg" width="200" alt="Emoji en la barra"><br><sub>Emoji en la barra</sub></td><td align="center" width="33%"><img src="docs/images/en/03-emoji-panel.jpg" width="200" alt="Panel de emoji"><br><sub>Panel de emoji</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/04-notes.jpg" width="200" alt="Notas"><br><sub>Notas</sub></td><td align="center" width="33%"><img src="docs/images/en/05-clipboard.jpg" width="200" alt="Portapapeles"><br><sub>Portapapeles</sub></td><td align="center" width="33%"><img src="docs/images/en/06-shortcuts.jpg" width="200" alt="Atajos"><br><sub>Atajos</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/07-themes.jpg" width="200" alt="Temas"><br><sub>Temas</sub></td><td align="center" width="33%"><img src="docs/images/en/08-tools.jpg" width="200" alt="Herramientas"><br><sub>Herramientas</sub></td><td align="center" width="33%"><img src="docs/images/en/09-apps-off.jpg" width="200" alt="Aplicaciones donde TGKey está desactivado"><br><sub>Aplicaciones donde TGKey está desactivado</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/10-language-per-app.jpg" width="200" alt="Idioma por aplicación"><br><sub>Idioma por aplicación</sub></td><td align="center" width="33%"><img src="docs/images/en/11-learn-typing.jpg" width="200" alt="Aprende a escribir en vietnamita"><br><sub>Aprende a escribir en vietnamita</sub></td><td align="center" width="33%"><img src="docs/images/en/13-one-handed-left.jpg" width="200" alt="Modo a una mano: izquierda"><br><sub>Modo a una mano: izquierda</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/14-one-handed-right.jpg" width="200" alt="Modo a una mano: derecha"><br><sub>Modo a una mano: derecha</sub></td><td align="center" width="33%"><img src="docs/images/en/15-about.jpg" width="200" alt="Acerca de y cambios recientes"><br><sub>Acerca de y cambios recientes</sub></td><td align="center" width="33%"><img src="docs/images/en/16-settings.jpg" width="200" alt="Teclas rápidas"><br><sub>Teclas rápidas</sub></td></tr>
<tr><td align="center" width="33%"><img src="docs/images/en/17-festival.jpg" width="200" alt="Festividades"><br><sub>Festividades</sub></td><td align="center" width="33%"><img src="docs/images/en/18-festival-tools.jpg" width="200" alt="Efectos y fuegos artificiales en días festivos"><br><sub>Efectos y fuegos artificiales en días festivos</sub></td></tr>
</table>

## 🌐 22 idiomas de interfaz

🇻🇳 Tiếng Việt · 🇬🇧 English · 🇨🇳 中文 · 🇹🇼 繁體中文 · 🇷🇺 Русский · 🇫🇷 Français · 🇩🇪 Deutsch · 🇺🇦 Українська · 🇨🇿 Čeština · 🇯🇵 日本語 · 🇰🇷 한국어 · 🇰🇭 ខ្មែរ · 🇱🇦 ລາວ · 🇮🇳 हिन्दी · 🇮🇳 தமிழ் · 🇧🇾 Беларуская · 🇪🇸 Español · 🇮🇩 Bahasa Indonesia · 🇧🇷 Português · 🇵🇱 Polski · 🇲🇾 Bahasa Melayu · 🇹🇭 ไทย

## 📥 Descarga e instalación

Descarga el APK desde los Assets de la última versión en [Releases](https://github.com/tuannvbg/tgkey/releases). Después de instalarlo, abre los Ajustes del teléfono, activa el teclado TGKey y selecciónalo como teclado activo.

## 🤝 TGKey, TKey y Vikey

- Vikey, diseñado y desarrollado por Tony Dinh. OpenKey, de Tuyen Mai.
- **TKey**, de Tuấn Nguyễn, nació de Vikey. **TGKey** parte de un proyecto vacío: una base de código Kotlin pequeña y legible en la que el motor de escritura, la barra de sugerencias y los ajustes están escritos solo para esta aplicación. No está afiliado con los autores de Vikey.
- [vikey.app](https://vikey.app)

## 🐞 Comentarios y errores

Abre [Issues](../../issues/new) en GitHub (hace falta una cuenta de GitHub). Indica la versión (aparece al final de la pantalla de ajustes de TGKey) y los pasos para reproducir el problema.

## 🙏 Créditos y licencia

- Vikey, diseñado y desarrollado por Tony Dinh.
- OpenKey, de Tuyen Mai.
- TKey, de Tuấn Nguyễn (@tuannvbg): fuente de muchas ideas, y de los modismos, las pistas de emoji y varias traducciones de la interfaz reutilizados aquí.
- El código fuente está bajo la licencia **GPL-3.0**; TGKey también se publica bajo GPL-3.0. Consulta el archivo `LICENSE`.
- Termux, creado por Fredrik Fornwall y mantenido hoy por Agnostic Apollo, Henrik Grimler y el equipo de Termux: donde se compila y prueba TGKey.
- GitHub y GitHub Actions, fundados por Tom Preston-Werner, Chris Wanstrath, P. J. Hyett y Scott Chacon: alojamiento del código, compilación y firma de los APK de cada versión.
- Algunas paletas de colores de los temas están adaptadas de VietTelex, de Phil Trinh (licencia MIT).

## 🔐 Firma oficial

Todos los APK de TGKey publicados en GitHub Releases están firmados con la misma clave.

SHA-256: `60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E`
