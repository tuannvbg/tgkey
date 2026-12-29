#!/usr/bin/env python3
"""Checks the generated docs: links, images, language bars, signature. Usage: python3 tools/check_docs.py"""
import json, os, re, sys
root = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
D = json.load(open(os.path.join(root, 'tools', 'docs_data.json'), encoding='utf-8'))
ORDER, SHOTS = D['order'], D['shots']
SHA = '60:08:80:F8:6D:6A:66:D2:57:C9:E6:11:CE:A2:FD:CD:AB:EA:31:F8:5A:AA:B4:BE:EA:4A:F4:2A:B8:13:E5:0E'
bad = []
def fail(m): bad.append(m)
names = {l: ('README.md' if l == 'en' else 'README.%s.md' % l) for l in ORDER}
bars = set()
for l, fn in names.items():
    p = os.path.join(root, fn)
    if not os.path.isfile(p):
        fail('missing ' + fn); continue
    t = open(p, encoding='utf-8').read()
    if SHA not in t: fail(fn + ': signature SHA-256 missing')
    first = t.split('\n')[2]
    bars.add(re.sub(r'\*\*(.+?)\*\*', r'[\1](x)', re.sub(r'\[([^\]]+)\]\([^)]*\)', r'[\1](x)', first)))
    for target in re.findall(r'\]\((README[^)#?]*)\)', t):
        if not os.path.isfile(os.path.join(root, target)): fail('%s: broken link %s' % (fn, target))
    for img in re.findall(r'src="(docs/images/[^"]+)"', t):
        if not os.path.isfile(os.path.join(root, img)): fail('%s: missing image %s' % (fn, img))
    if l != 'vi' and 'docs/images/vi/' in t: fail(fn + ': uses Vietnamese screenshots')
    if l == 'vi' and 'docs/images/en/' in t: fail(fn + ': uses English screenshots')
if len(bars) > 1: fail('language bars differ between READMEs')
for sub in ('en', 'vi'):
    for s in SHOTS:
        p = os.path.join(root, 'docs', 'images', sub, s + '.jpg')
        if not os.path.isfile(p): print('NOTE: no %s/%s.jpg (hidden on the site and in the README)' % (sub, s))
        elif os.path.getsize(p) > 150 * 1024: fail('%s is over 150 KB' % p)
idx = os.path.join(root, 'docs', 'index.html')
if not os.path.isfile(idx): fail('docs/index.html missing')
else:
    h = open(idx, encoding='utf-8').read()
    for l in ORDER:
        if '"name": "%s"' % D['langs'][l]['name'] not in h: fail('docs/index.html lacks language ' + l)
for k in ('logo.png',):
    if not os.path.isfile(os.path.join(root, 'docs', 'assets', k)): fail('docs/assets/' + k + ' missing')
if bad:
    print('\n'.join('FAIL: ' + b for b in bad)); sys.exit(1)
print('docs OK (%d READMEs, site, images)' % len(ORDER))
