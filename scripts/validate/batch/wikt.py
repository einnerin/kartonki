"""Справка из английского Викисловаря: произношение, значения, русские переводы. Кеш — _work/wikt.json.

Данные CC BY-SA: только для сверки, в приложение не копировать. Сервер просит не частить — не ускорять паузы."""
import json
import re
import sys
import time
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path

C = Path(__file__).resolve().parent / "_work" / "wikt.json"


def get(titles):
    d=urllib.parse.urlencode(dict(action="query",prop="revisions",rvprop="content",rvslots="main",format="json",formatversion=2,redirects=1,titles="|".join(titles))).encode()
    r=urllib.request.Request("https://en.wiktionary.org/w/api.php",data=d,headers={"User-Agent":"vocab-check/1.0 (offline dictionary comparison)"})
    for k in range(8):
        try:
            j=json.load(urllib.request.urlopen(r,timeout=60));break
        except urllib.error.HTTPError as e:
            if e.code not in(429,503):raise
            time.sleep(max(int(e.headers.get("Retry-After") or 0),20*(k+1)))
        except (urllib.error.URLError,TimeoutError,ConnectionError):   # обрыв связи — подождать и повторить
            time.sleep(30*(k+1))
    else:sys.exit("лимит сервера, продолжить позже")
    time.sleep(3);return j
def clean(t):
    t=re.sub(r"\{\{(?:lb|label|senseid|sense)\|[^{}]*\}\}",lambda m:"("+", ".join(x for x in m[0].strip("{}").split("|")[2:] if "=" not in x)+") " if m[0][2:4] in("lb","la") else "",t)
    t=re.sub(r"\{\{[^{}|]*\|(?:en\|)?([^{}|]*)[^{}]*\}\}",r"\1",t);return re.sub(r"\[\[(?:[^\]|]*\|)?([^\]]*)\]\]",r"\1",t).replace("'''","").replace("''","").strip()
def parse(txt):
    m=re.search(r"(?:^|\n)==English==\n(.*?)(?=\n==[^=]|\Z)",txt,re.S)
    if not m:return None
    e=m[1];defs={};pos=None
    for l in e.splitlines():
        h=re.match(r"=+\s*([^=]+?)\s*=+$",l)
        if h:pos=h[1]
        elif re.match(r"# ?[^:*#]",l) and pos:
            defs.setdefault(pos,[]).append(clean(l[1:])[:220])
    return dict(ipa=[x[:200] for x in re.findall(r"\{\{IPA\|en\|[^{}]*\}\}",e)][:8],defs={k:v[:10] for k,v in defs.items()},
      ru=[[clean(a)[:60],sorted(set(re.findall(r"\{\{tt?\+?\|ru\|([^|{}]+)",b)))] for a,b in re.findall(r"\{\{trans-top[^|{}]*\|?([^{}]*)\}\}(.*?)\{\{trans-bottom",e,re.S)],
      transpage="/translations" in e)


def fetch(words):
    C.parent.mkdir(exist_ok=True)
    cache=json.loads(C.read_text(encoding='utf-8')) if C.exists() else {}
    todo=[w for w in dict.fromkeys(words) if w not in cache]
    for i in range(0,len(todo),15):
        q=todo[i:i+15];j=get(q)["query"];back={}
        for k in("normalized","redirects"):
            for x in j.get(k,[]):back[x["to"]]=x["from"]
        got={};late=[p["title"] for p in j["pages"] if "revisions" not in p and "missing" not in p and "invalid" not in p]
        pages=j["pages"]+[x for t in late for x in get([t])["query"]["pages"]]
        for p in pages:
            t=p["title"]
            if "revisions" in p:got[t]=parse(p["revisions"][0]["slots"]["main"]["content"])
        for w in q:
            hit=got.get(w)
            for a,b in back.items():
                if b==w:hit=got.get(a,hit)
            cache[w]=hit
        tp=[w for w in q if cache.get(w) and cache[w]["transpage"]]
        if tp:
            for p in get([w+"/translations" for w in tp])["query"]["pages"]:
                if "revisions" in p:
                    x=parse(p["revisions"][0]["slots"]["main"]["content"]);w=p["title"].rsplit("/",1)[0]
                    if x and w in cache:cache[w]["ru"]+=x["ru"]
        C.write_text(json.dumps(cache,ensure_ascii=False),encoding="utf-8");print(i,flush=True)
    return cache
