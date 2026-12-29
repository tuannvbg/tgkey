#!/usr/bin/env python3
"""Generates README.md, README.vi.md, README.<xx>.md and docs/index.html (GitHub Pages) from tools/docs_data.json.
Usage: python3 tools/gen_docs.py   (run from the repository root)"""
import html as H, json, os, re, sys
root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
D = json.load(open(os.path.join(root, 'tools', 'docs_data.json'), encoding='utf-8'))
ORDER, SHOTS, L = D['order'], D['shots'], D['langs']
REPO = 'https://github.com/tuannvbg/tgkey'
SITE = 'https://tuannvbg.github.io/tgkey/'
SHA = '60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E'
VER = '1.0.1'
HERO = '02-emoji-strip'

def readme_name(l):
    return 'README.md' if l == 'en' else 'README.%s.md' % l

def imgset(l):
    return 'vi' if l == 'vi' else 'en'

def have(sub, shot):
    return os.path.isfile(os.path.join(root, 'docs', 'images', sub, shot + '.jpg'))

def md(s):
    s = re.sub(r'<a href="([^"]+)">(.*?)</a>', r'[\2](\1)', s)
    s = re.sub(r'<strong>(.*?)</strong>', r'**\1**', s)
    s = re.sub(r'<code>(.*?)</code>', r'`\1`', s)
    s = re.sub(r'<[^>]+>', '', s)
    return H.unescape(s)

def bar(cur):
    out = []
    for l in ORDER:
        t = L[l]
        label = '%s %s' % (t['flag'], t['name'])
        out.append('**%s**' % label if l == cur else '[%s](%s)' % (label, readme_name(l)))
    return ' · '.join(out)

def readme(l):
    t, sub = L[l], imgset(l)
    o = ['# TGKey', '', bar(l), '', '> ' + md(t['flagfix']), '',
         '<p align="center"><img src="docs/images/%s/%s.jpg" width="280" alt="TGKey"></p>' % (sub, HERO), '',
         md(t['intro']), '', '🌐 [%s](%s?lang=%s)' % (SITE.replace('https://', '').rstrip('/'), SITE, l), '']
    o += ['## ' + t['h_feat'], '']
    for title, desc in t['f']:
        o.append('- **%s** — %s' % (md(title), md(desc)))
    o += ['', '## ' + t['h_new'], '']
    o += ['- ' + md(x) for x in t['new']]
    o += ['', '## ' + t['h_shots'], '', '<table>']
    cells = [(s, t['caps'][i]) for i, s in enumerate(SHOTS) if have(sub, s)]
    for i in range(0, len(cells), 3):
        row = ''.join('<td align="center" width="33%%"><img src="docs/images/%s/%s.jpg" width="200" alt="%s"><br><sub>%s</sub></td>'
                      % (sub, s, H.escape(c, quote=True), H.escape(c)) for s, c in cells[i:i + 3])
        o.append('<tr>%s</tr>' % row)
    o += ['</table>', '', '## ' + t['h_langs'], '',
          ' · '.join('%s %s' % (L[x]['flag'], L[x]['name']) for x in ORDER), '']
    o += ['## ' + md(t['h_dl']), '', md(t['dl']), '']
    o += ['## ' + md(t['h_vikey']), ''] + ['- ' + md(x) for x in t['v']] + ['']
    o += ['## ' + md(t['h_fb']), '', md(t['fb']).replace('(https://github.com/tuannvbg/tgkey/issues/new)', '(../../issues/new)'), '']
    o += ['## ' + md(t['h_cr']), ''] + ['- ' + md(x) for x in t['c']] + ['']
    o += ['## ' + md(t['h_sig']), '', md(t['sig']), '', 'SHA-256: `%s`' % SHA, '']
    return '\n'.join(o)

TEMPLATE = r"""<!doctype html>
<html lang="en"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>TGKey</title>
<meta name="description" content="">
<meta name="theme-color" content="#4f46e5">
<link rel="icon" type="image/png" href="assets/logo.png">
<meta property="og:title" content="TGKey"><meta property="og:image" content="assets/logo.png">
<style>
__CSS__
</style></head><body>
<header class="nav"><div class="wrap"><a class="brand" href="./"><img src="assets/logo.png" alt="TGKey"> TGKey</a>
<div class="right"><nav id="nav"></nav><div class="dd"><button id="ddbtn" aria-haspopup="listbox" aria-expanded="false"></button><ul id="ddmenu" role="listbox" hidden></ul></div></div></div></header>
<div id="flagfix" hidden><div class="wrap"><span id="fftext"></span><button id="ffx" aria-label="close">×</button></div></div>
<main id="app"></main>
<footer><div class="wrap" id="foot"></div></footer>
<noscript><div class="wrap" style="padding:30px 20px"><p>TGKey - <a href="__REPO__#readme">GitHub README</a></p></div></noscript>
<script>
const T=__DATA__;
const ORDER=__ORDER__, SHOTS=__SHOTS__, G="__REPO__", VER="__VER__", SHA="__SHA__", HERO="__HERO__";
const $=s=>document.querySelector(s);
const flagImg=l=>`<span class="fl">${T[l].flag}</span>`;
function pick(){
  const q=new URLSearchParams(location.search).get("lang");
  if(q&&T[q])return q;
  try{const s=localStorage.getItem("tgkey-lang");if(s&&T[s])return s}catch(e){}
  for(const n of (navigator.languages||[navigator.language||"en"])){const t=n.toLowerCase();if(/^zh-(tw|hk|mo|hant)/.test(t)&&T["zh-TW"])return "zh-TW";const p=t.split("-")[0];if(T[p])return p}
  return "en";
}
let cur=pick();
function render(){
  const t=T[cur], set=cur==="vi"?"vi":"en";
  document.documentElement.lang=cur; document.title=t.title;
  document.querySelector('meta[name=description]').content=t.desc;
  $("#nav").innerHTML=`<a href="#features">${t.nav[0]}</a><a href="#screens">${t.nav[1]}</a><a href="#download">${t.nav[2]}</a><a href="${G}">GitHub</a>`;
  $("#ddbtn").innerHTML=`${flagImg(cur)}<span>${t.name}</span><span class="car">▾</span>`;
  $("#ddmenu").innerHTML=ORDER.map(l=>`<li role="option" tabindex="0" data-l="${l}" aria-selected="${l===cur}">${flagImg(l)}<span>${T[l].name}</span></li>`).join("");
  $("#app").innerHTML=`
<div class="hero"><div class="wrap">
<img class="logo" src="assets/logo.png" alt="TGKey">
<h1>${t.tag}</h1><p class="lead">${t.lead}</p>
<div class="btns"><a class="btn p" href="#download">${t.btn_dl}</a><a class="btn s" href="${G}">${t.btn_src}</a></div>
<span class="badge">v${VER} · ${t.badge}</span>
<img class="phone" src="images/${set}/${HERO}.jpg" alt="TGKey" onerror="this.style.display='none'">
</div></div>
<section><div class="wrap"><p>${t.intro}</p></div></section>
<section id="features"><div class="wrap"><h2>${t.h_feat}</h2><div class="grid" style="margin-top:18px">
${t.f.map(f=>`<div class="card"><h3>${f[0]}</h3><p>${f[1]}</p></div>`).join("")}</div></div></section>
<section><div class="wrap"><h2>${t.h_new}</h2><ul class="new">${t.new.map(n=>`<li>${n}</li>`).join("")}</ul></div></section>
<section id="screens"><div class="wrap"><h2>${t.h_shots}</h2><div class="shots" style="margin-top:14px">
${SHOTS.map((s,i)=>`<figure><a href="images/${set}/${s}.jpg"><img src="images/${set}/${s}.jpg" alt="${t.caps[i]}" loading="lazy" onerror="this.closest('figure').style.display='none'"></a><figcaption>${t.caps[i]}</figcaption></figure>`).join("")}</div></div></section>
<section><div class="wrap"><h2>${t.h_langs}</h2><div class="chips">
${ORDER.map(l=>`<button data-l="${l}" aria-current="${l===cur}">${flagImg(l)} ${T[l].name}</button>`).join("")}</div></div></section>
<section id="download"><div class="wrap"><h2>${t.h_dl}</h2><p>${t.dl}</p>
<h3>${t.h_sig}</h3><p>${t.sig}</p><p><code>${SHA}</code></p></div></section>
<section><div class="wrap"><h2>${t.h_vikey}</h2><ul>${t.v.map(x=>`<li>${x}</li>`).join("")}</ul></div></section>
<section><div class="wrap"><h2>${t.h_fb}</h2><p>${t.fb}</p></div></section>`;
  $("#foot").innerHTML=`<h2 style="font-size:18px">${t.h_cr}</h2><ul>${t.c.map(x=>`<li>${x}</li>`).join("")}</ul>
<p><a href="https://vikey.app">vikey.app</a> · <a href="https://www.perplexity.ai">Perplexity AI</a> · <a href="${G}">GitHub</a> · <a href="https://github.com/tuannvbg/flag-emoji-for-windows-pro">Flag Emoji for Windows Pro</a></p>`;
  $("#fftext").innerHTML=t.flagfix;
}
function setLang(l){
  cur=l;try{localStorage.setItem("tgkey-lang",l)}catch(e){}
  const u=new URL(location.href);u.searchParams.set("lang",l);history.replaceState(null,"",u);
  render();closeMenu();
}
function openMenu(){$("#ddmenu").hidden=false;$("#ddbtn").setAttribute("aria-expanded","true")}
function closeMenu(){$("#ddmenu").hidden=true;$("#ddbtn").setAttribute("aria-expanded","false")}
$("#ddbtn").addEventListener("click",e=>{e.stopPropagation();$("#ddmenu").hidden?openMenu():closeMenu()});
$("#ddmenu").addEventListener("click",e=>{const li=e.target.closest("li");if(li)setLang(li.dataset.l)});
$("#ddmenu").addEventListener("keydown",e=>{const li=e.target.closest("li");if(!li)return;
  if(e.key==="Enter"||e.key===" "){e.preventDefault();setLang(li.dataset.l)}
  if(e.key==="ArrowDown"&&li.nextElementSibling){e.preventDefault();li.nextElementSibling.focus()}
  if(e.key==="ArrowUp"&&li.previousElementSibling){e.preventDefault();li.previousElementSibling.focus()}});
document.addEventListener("click",e=>{if(!e.target.closest(".dd"))closeMenu()});
document.addEventListener("keydown",e=>{if(e.key==="Escape")closeMenu()});
$("#app").addEventListener("click",e=>{const b=e.target.closest(".chips button");if(b){setLang(b.dataset.l);scrollTo({top:0,behavior:"smooth"})}});
function flagsBroken(){
  try{const f=(s)=>{const c=document.createElement("canvas");c.width=64;c.height=40;const x=c.getContext("2d");x.font="28px 'Segoe UI Emoji','Apple Color Emoji','Noto Color Emoji',sans-serif";x.fillText(s,4,30);return c.toDataURL()};
  return f("\u{1F1FB}\u{1F1F3}")===f("\u{1F1FB}\u200C\u{1F1F3}")}catch(e){return false}
}
if(flagsBroken()&&!sessionStorage.getItem("ffx"))$("#flagfix").hidden=false;
$("#ffx").addEventListener("click",()=>{$("#flagfix").hidden=true;try{sessionStorage.setItem("ffx","1")}catch(e){}});
render();
</script></body></html>
"""

def site():
    data = json.dumps({l: L[l] for l in ORDER}, ensure_ascii=False).replace('</', '<\\/')
    css = open(os.path.join(root, 'tools', 'docs.css'), encoding='utf-8').read()
    out = TEMPLATE
    for k, v in (('__CSS__', css), ('__DATA__', data), ('__ORDER__', json.dumps(ORDER)), ('__SHOTS__', json.dumps(SHOTS)),
                 ('__REPO__', REPO), ('__VER__', VER), ('__SHA__', SHA), ('__HERO__', HERO)):
        out = out.replace(k, v)
    return out

if __name__ == '__main__':
    for l in ORDER:
        open(os.path.join(root, readme_name(l)), 'w', encoding='utf-8', newline='\n').write(readme(l))
    os.makedirs(os.path.join(root, 'docs'), exist_ok=True)
    open(os.path.join(root, 'docs', 'index.html'), 'w', encoding='utf-8', newline='\n').write(site())
    print('Wrote %d READMEs and docs/index.html' % len(ORDER))
