#!/usr/bin/env python3
"""Validates res/values*/strings*.xml the way aapt2 would, so mistakes fail here instead of on CI.
Usage: python3 tools/check_strings.py [res_dir]   (default: app/src/main/res)"""
import glob, os, re, sys
import xml.etree.ElementTree as ET

res = sys.argv[1] if len(sys.argv) > 1 else 'app/src/main/res'
if not os.path.isdir(res):
    sys.exit('FAIL: res dir not found: ' + res)

problems = []
warns = []
def fail(f, msg):
    problems.append('%s: %s' % (os.path.relpath(f, res), msg))

ESC_OK = set('ntbf\\\'"@?')
SPEC = re.compile(r'%(?:(\d+)\$)?[-#+ 0,(]*\d*(?:\.\d+)?[sdfxXeEgGcb]')

def spec(t):
    return sorted(m.group(0) for m in SPEC.finditer(t.replace('%%', '')))

def raw_strings(path):
    src = open(path, encoding='utf-8').read()
    return {m.group(1): m.group(2) for m in
            re.finditer(r'<string\s+name="([^"]+)"[^>]*>(.*?)</string>', src, re.S)}

def check_raw(f, name, v):
    quoted = len(v) >= 2 and v[0] == '"' and v[-1] == '"'
    i = 0
    while i < len(v):
        c = v[i]
        if c == '\\':
            n = v[i + 1] if i + 1 < len(v) else ''
            if n == 'u':
                if not re.match(r'[0-9a-fA-F]{4}', v[i + 2:i + 6]):
                    fail(f, '"%s": invalid unicode escape near "%s"' % (name, v[i:i + 8]))
                i += 6
                continue
            if n not in ESC_OK:
                fail(f, '"%s": unknown escape "\\%s"' % (name, n))
            i += 2
            continue
        if c == "'" and not quoted:
            fail(f, '"%s": unescaped apostrophe near "%s" (use \\\' or the typographic \u2019)'
                 % (name, v[max(0, i - 8):i + 8]))
        i += 1
    if v[:1] in ('@', '?'):
        fail(f, '"%s": starts with %s; escape it as \\%s' % (name, v[0], v[0]))
    if '&' in re.sub(r'&(amp|lt|gt|quot|apos|#\d+|#x[0-9a-fA-F]+);', '', v):
        fail(f, '"%s": raw & (write &amp;)' % name)

files = sorted(glob.glob(os.path.join(res, 'values*', 'strings*.xml')))
data = {}
for f in files:
    try:
        ET.parse(f)
    except ET.ParseError as e:
        fail(f, 'not valid XML (%s)' % e)
        continue
    names = re.findall(r'<string\s+name="([^"]+)"', open(f, encoding='utf-8').read())
    for n in sorted({x for x in names if names.count(x) > 1}):
        fail(f, 'name "%s" appears twice' % n)
    d = raw_strings(f)
    data[f] = d
    for n, v in d.items():
        check_raw(f, n, v)

merged = {}
for f, d in data.items():
    folder = os.path.basename(os.path.dirname(f))
    m = merged.setdefault(folder, {})
    for n, v in d.items():
        if n in m:
            fail(f, '"%s" is also defined in %s of the same folder' % (n, m[n][0]))
        m[n] = (os.path.basename(f), v)

if 'values' in merged:
    base = merged['values']
    for folder, m in sorted(merged.items()):
        if folder == 'values':
            continue
        for n in sorted(set(base) - set(m)):
            warns.append('%s: missing "%s" (falls back to English)' % (folder, n))
        for n in sorted(set(m) - set(base)):
            fail(os.path.join(res, folder, m[n][0]), 'extra "%s" (not in English)' % n)
        for n, (fn, v) in m.items():
            if n in base and spec(v) != spec(base[n][1]):
                fail(os.path.join(res, folder, fn), '"%s" uses %s but English uses %s'
                     % (n, spec(v) or 'no specifiers', spec(base[n][1]) or 'no specifiers'))

# PLACEHOLDER_CHECK: {0}, {1}... must match English; no stray control characters.
PH = re.compile(r'\{\d+\}')
if 'values' in merged:
    for folder, m in sorted(merged.items()):
        if folder == 'values':
            continue
        for n, (fn, v) in m.items():
            if n in base and sorted(PH.findall(v)) != sorted(PH.findall(base[n][1])):
                fail(os.path.join(res, folder, fn), '"%s" has placeholders %s but English has %s'
                     % (n, PH.findall(v), PH.findall(base[n][1])))
            if re.search('[\\x00-\\x08\\x0b\\x0c\\x0e-\\x1f\\u202a-\\u202e]', v):
                fail(os.path.join(res, folder, fn), '"%s" contains a control character' % n)

# CHANGELOG_CHECK: every res/raw*/changelog.txt line is "VERSION . [DATE .] text"; translations should match English.
def _cl(path):
    return [l for l in open(path, encoding='utf-8').read().split('\n') if l.strip()]
_en = os.path.join(res, 'raw', 'changelog.txt')
if os.path.isfile(_en):
    _en_lines = _cl(_en)
    _pat = re.compile(r'^\d+(\.\d+)+ \u00b7 ')
    for _f in sorted(glob.glob(os.path.join(res, 'raw*', 'changelog.txt'))):
        _lines = _cl(_f)
        for _i, _l in enumerate(_lines, 1):
            if not _pat.match(_l):
                fail(_f, 'line %d does not start with a version: %r' % (_i, _l[:40]))
        if _f != _en and len(_lines) != len(_en_lines):
            warns.append('%s: %d changelog lines but English has %d' % (os.path.relpath(_f, res), len(_lines), len(_en_lines)))

if warns:
    print('WARN: %d untranslated string(s); first: %s' % (len(warns), warns[0]))
if problems:
    print('\n'.join('FAIL: ' + p for p in problems[:60]))
    print('%d problem(s) in %d files' % (len(problems), len(files)))
    sys.exit(1)
print('strings OK (%d files, %d locales)' % (len(files), len({os.path.dirname(f) for f in files})))
