"""Print a set's generator output for manual review.  Usage: show.py <setId>"""
import json, sys
from common import set_dir
sid = int(sys.argv[1]); d = set_dir(sid)
W = {w['id']: w for w in json.load(open(d / 'words.json', encoding='utf-8'))}
g = json.load(open(d / 'gen.json', encoding='utf-8'))
for x in g['words']:
    w = W[x['id']]
    old = '' if x['example'] == w['example'] else f"\n  OLD {w['example']}"
    oldn = '' if x['exampleNative'] == w['exampleNative'] else f"  (was: {w['exampleNative']})"
    print(f"{x['id']} {w['original']} ({w['translation']}){old}\n  NEW {x['example']} | {x['exampleNative']}{oldn}\n  D {', '.join(x['distractors'])}" + (f"\n  F {x['fixes']}" if x.get('fixes') else ''))
print('CONFLICTS', [(a, b) for a, b, *_ in g['conflicts']])
