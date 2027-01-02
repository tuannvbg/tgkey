# TGKey

[🇻🇳 Tiếng Việt](README.vi.md) · [🇬🇧 English](README.md) · [🇨🇳 中文](README.zh.md) · [🇹🇼 繁體中文](README.zh-TW.md) · [🇷🇺 Русский](README.ru.md) · [🇫🇷 Français](README.fr.md) · [🇩🇪 Deutsch](README.de.md) · [🇺🇦 Українська](README.uk.md) · [🇨🇿 Čeština](README.cs.md) · [🇯🇵 日本語](README.ja.md) · [🇰🇷 한국어](README.ko.md) · [🇰🇭 ខ្មែរ](README.km.md) · [🇱🇦 ລາວ](README.lo.md) · [🇮🇳 हिन्दी](README.hi.md) · [🇮🇳 தமிழ்](README.ta.md) · [🇧🇾 Беларуская](README.be.md) · **🇪🇸 Español** · [🇮🇩 Bahasa Indonesia](README.id.md) · [🇧🇷 Português](README.pt.md) · [🇵🇱 Polski](README.pl.md) · [🇲🇾 Bahasa Melayu](README.ms.md) · [🇹🇭 ไทย](README.th.md)

> En Windows las banderas pueden verse como letras (VN, GB). Solución: [Flag Emoji for Windows Pro](https://github.com/tuannvbg/flag-emoji-for-windows-pro).

<p align="center"><img src="docs/images/en/02-emoji-strip.jpg" width="280" alt="TGKey"></p>

**TGKey** es un teclado vietnamita para Android escrito desde cero en Kotlin. Toma ideas de [TKey](https://github.com/tuannvbg/tkey) de Tuấn Nguyễn, [Vikey](https://vikey.app) de Tony Dinh y OpenKey de Tuyen Mai, y se crea junto con [Perplexity AI](https://www.perplexity.ai). Código abierto bajo la licencia GPL-3.0.

🌐 [tuannvbg.github.io/tgkey](https://tuannvbg.github.io/tgkey/?lang=es)

## ✨ Funciones añadidas

- **⌨️ Estilos de escritura** — Telex, Telex inteligente, VNI y Microsoft. Cámbialo en los ajustes; la línea sobre el teclado muestra qué estilo está activo. Una comprobación de sílabas rechaza combinaciones de letras que no pueden ser vietnamitas, para que corrijas menos.
- **🔀 Escritura híbrida y aprendizaje en las teclas** — Telex + VNI y Telex + Microsoft permiten escribir las marcas con letras o números en la misma palabra, sin cambiar de modo. Activa las marcas pequeñas en las teclas para aprender un método directamente en el teclado.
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

## 🆕 Novedades de la 1.0.7
- Dos nuevos métodos híbridos: Telex + VNI y Telex + Microsoft. Escribe las marcas con letras o con números en la misma palabra, sin cambiar de modo.
- Aprende un método de escritura mirando las teclas: con «Mostrar marcas pequeñas en las teclas», cada tecla muestra su marca en la esquina (Telex: s f r x j z; VNI, Telex + VNI, Microsoft: la fila de números aparece sola con la marca en cada número).
- Microsoft y Telex + Microsoft: las teclas de coma y punto pasan a ser [ (ư) y ] (ơ) con una pista pequeña; mantén pulsada una tecla para escribir la coma o el punto.
- La colocación libre de marcas ya funciona también en VNI y en los métodos híbridos.
- La lista de métodos muestra los nombres completos (Telex + VNI, Telex + Microsoft) en lugar de códigos cortos. Al pasar a vietnamita, el botón VI dice Tiếng Việt; una nueva opción muestra en su lugar el nombre del método.
- Nuevos efectos al escribir en la barra de sugerencias: barras musicales, onda, espejo y puntos brillantes, con 4 paletas de color. Desactivados por defecto.
- Tacto al escribir: elige uno de 5 niveles de vibración para una respuesta de teclas más suave o más fuerte.
- Respuesta de la barra espaciadora: vibración, sonido o ambos, con 12 sonidos integrados, elegidos por separado para vietnamita e inglés. Desactivada por defecto.
- Mantén la barra espaciadora y desliza a los lados para mover el cursor, o arriba y abajo para cambiar de línea en campos de varias líneas. Se puede desactivar.
- Desliza a la izquierda sobre la tecla de borrar para eliminar una palabra entera.
- Los atajos pueden usar {date}, {time} y {clip}, que se rellenan con la fecha de hoy, la hora y tu portapapeles al expandirse.
- Sugerencias de fecha: escribe hôm nay, ngày mai o hôm qua y la barra ofrece la fecha completa con el día de la semana.
- Palabras ocultas: anota las palabras que nunca quieres ver entre las sugerencias.
- Cambio de tema por hora: elige un tema nocturno y las horas, y el teclado cambia solo.

## 🆕 Novedades de la 1.0.6
- Corrección al escribir: download y doww ahora salen bien, y la d en palabras con letras extranjeras ya no se convierte en đ.

## 🆕 Novedades de la 1.0.5
- Añadido CleverType, un nuevo estilo de barra de sugerencias: el botón de menú pasa a ser un botón de caja de herramientas que abre un menú con un icono para cada acción.
- El menú de CleverType incluye Seleccionar todo, Cortar, Copiar y Pegar para el campo en el que escribes.
- Cambia el idioma de la interfaz directamente desde el teclado: el menú lista todos los idiomas y marca el actual con una marca de verificación.
- Elige el tamaño del teclado (Pequeño, Predeterminado o Grande) desde el menú; se aplica al instante.
- Corregido: la d al inicio de palabras en inglés (dropdown) ya no se convierte en đ, y las palabras vietnamitas como đang, trường y đi se siguen escribiendo con normalidad.
- Etiqueta de la barra espaciadora: elige TGKey, Vietnamese o Espacio (junto con English); la etiqueta cambia en cuanto modificas el ajuste.
- Corregidas las mayúsculas automáticas en campos de chat normales como Dola AI: frases como «Em ơi» ahora empiezan con mayúscula.

## 🆕 Novedades de la 1.0.4
- Nuevo: efectos del botón VI/EN, 6 estilos a elegir (incluidos aleatorio y desactivado), que se muestran al cambiar de idioma o al cambiar automáticamente.
- Iconos planos de un solo trazo en la barra de herramientas, repartidos de forma uniforme, con nuevos botones de emoji y pegar.
- Nuevo interruptor para ocultar la tecla de emoji junto a la barra espaciadora y hacerla más ancha; los emoji se siguen abriendo desde la barra de herramientas.
- Barra de herramientas desplegable con Notas, Tema y Ajustes.
- Telex: al volver a pulsar una tecla de marca para deshacerla, ahora se conservan las letras escritas (aaa → aa, ddd → dd, keeep → keep).
- Los ajustes y todos los textos nuevos ya están disponibles en 22 idiomas.

## 🆕 Novedades de la 1.0.3
- Añadido el cambio automático inglés/vietnamita (desactivado por defecto): en modo vietnamita, una palabra en inglés cambia el teclado a inglés. Si está desactivado, el teclado nunca cambia por sí solo.
- El cambio automático usa una lista de palabras en inglés de TKey (FrequencyWords, OpenSubtitles, CC BY-SA 4.0); una palabra que se lee como sílaba vietnamita sigue en vietnamita.

## 🆕 Novedades de la 1.0.2
- Añadidas las fiestas: nieve, pétalos, confeti y fuegos artificiales en 18 días festivos (calendario solar y lunar), con saludos en 22 idiomas.
- Las fiestas están en la pestaña Herramientas: elige Por día festivo, Desactivado o un efecto propio, el estilo de los fuegos artificiales y activa cada fiesta por separado.
- Añadidos deseos diarios con emoji: aparecen en orden aleatorio cuando eliges un efecto tú mismo; el emoji se puede desactivar.
- Añadido Desactivar hoy: apaga el efecto festivo solo por un día.
- El banner de fiestas, la nieve y los deseos ahora combinan con el tema del teclado.

## 🆕 Novedades de la 1.0.1
- Nuevos interruptores opcionales: Telex mejorado (cc = ch, nn = ng, uu = ươ …), consonantes iniciales rápidas (f = ph, j = gi, w = qu) y finales rápidas (h = nh, k = ch, g = ng).
- Corrección: la barra de la d se toma al inicio de la palabra, así duoc y luego d, w, j dan được.
- Corrección: las tildes ya se aplican a la ư creada por una w sola (twj → tự).
- Se añadieron 7 idiomas de interfaz (español, Bahasa Indonesia, ไทย, 繁體中文, polski, Bahasa Melayu, português): 22 en total.
- El contexto de sugerencias ahora es Avanzado por defecto: las palabras siguientes se sugieren después de un espacio.
- Las lecciones de escritura ya no ponen en mayúscula la primera letra en el campo de práctica.
- Las sugerencias de frases reconocen ambos estilos de tono (khoẻ y khỏe son la misma palabra).
- Se añadieron separadores y margen lateral entre las celdas de sugerencias en todos los temas.
- Se añadió Contexto de sugerencias: Estándar conserva las palabras escritas en los campos de chat. Avanzado añade sugerencias de la palabra siguiente.
- Los cuadros de diálogo de notas y atajos ahora siguen el estilo de TKey.
- El atajo plxt ahora reemplaza la palabra por Perplexity en lugar de añadirla.
- Se añadieron 180 frases de viajes, hoteles y restauración para las sugerencias.
- Se añadieron 97 frases de sanidad, farmacia y servicios de salud para las sugerencias.
- Se añadieron 87 frases de energía, medio ambiente y cambio climático para las sugerencias.
- Se añadieron 187 frases de informática, telecomunicaciones y digitalización para las sugerencias.
- Se añadieron 158 frases de finanzas, banca e inversión para las sugerencias.
- Se añadieron 143 frases de educación, formación y empleo para las sugerencias.
- Se añadieron 159 frases de agricultura, desarrollo rural y pesca para las sugerencias.
- Se añadieron 269 frases de medicina, atención sanitaria y salud para las sugerencias.
- Se añadieron 149 frases de transporte, carga y logística para las sugerencias.
- Se añadieron 156 frases de energía, electricidad y combustibles para las sugerencias.
- Se añadieron 196 frases de medio ambiente, clima y ecología para las sugerencias.
- Se añadieron 211 frases de ciencia, tecnología e ingeniería para las sugerencias.
- Se añadieron 158 frases de derecho, administración y trámites para las sugerencias.
- Se añadieron 211 frases de economía, finanzas y bolsa para las sugerencias.
- Se añadieron 324 frases de educación, escuela y estudios para las sugerencias.
- Se añadieron 351 frases de salud, medicina y enfermedades para las sugerencias.
- Se añadieron 448 frases de comida, viajes y compras para las sugerencias.
- Se añadieron 395 frases de deportes, entretenimiento y juegos para las sugerencias.
- Se añadieron 318 frases de ciencia, tecnología e IA para las sugerencias.
- Se añadieron 1146 frases mixtas vietnamita-inglés para las sugerencias.
- Se añadieron 472 frases de familia, crianza y belleza para las sugerencias.
- Se añadieron 336 frases de cultura, historia, religión, economía y sociedad para las sugerencias.
- Se añadieron 413 frases de administración, política, diplomacia y ejército para las sugerencias.
- Se añadieron 383 frases de ciencias naturales para las sugerencias.
- Se añadieron 827 frases de agricultura, pesca, medio ambiente y energía para las sugerencias.
- Se añadieron 589 frases de deportes para las sugerencias.
- Se añadieron 739 frases de construcción, arquitectura e interiorismo para las sugerencias.
- Se añadieron 832 frases de viajes, hoteles, restaurantes y gastronomía para las sugerencias.
- Se añadieron 794 frases de educación y formación para las sugerencias.
- Se añadieron 876 frases de administración y servicio público para las sugerencias.
- Se añadieron 1036 frases de oficina y recursos humanos para las sugerencias.
- Se añadieron 1300 frases de vida cotidiana y mensajería para las sugerencias.
- Se añadieron 916 frases de marketing y comunicación para las sugerencias.
- Se añadieron 1106 frases de tecnologías de la información para las sugerencias.
- Se añadieron 1904 frases de derecho y asuntos jurídicos para las sugerencias.
- La pista de emoji ahora encuentra nombres exactos de emoji (por ejemplo "gấu"), además de 1708 frases de finanzas y economía.
- Se añadieron 1502 frases médicas y de salud para las sugerencias.
- Se añadieron 2028 frases de ingeniería técnica e informática para las sugerencias.
- Se añadieron 2296 frases integradas más comunes para las sugerencias.
- Las sugerencias de frases ahora prefieren tus propias frases, luego los modismos integrados y después las palabras del diccionario; las sugerencias largas usan el espacio del emoji cuando está vacío.
- Se priorizan las sugerencias de frases seleccionadas, se permite el vietnamita en los campos de dirección web y se resaltan las teclas pulsadas.
- Las sugerencias respetan las marcas que escribiste: "chân" ya no sugiere "chăng".
- Mayúsculas automáticas, punto con doble espacio, inglés para campos web y de correo, sonido al pulsar teclas.
- Nueva opción Colocación del tono: estilo nuevo (hoà, thuý) o estilo antiguo (hòa, thúy), como en Vikey
- Nueva opción Restaurar las teclas si es incorrecto; el corrector ortográfico cambia de nombre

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
