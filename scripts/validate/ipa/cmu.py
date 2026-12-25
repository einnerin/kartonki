"""Сверка нашей IPA со словарём CMU (США). Возвращает эталон в нашей записи."""
import gzip,re
from pathlib import Path
V={"AA":"ɑ","AE":"æ","AH":"ʌ","AO":"ɔ","AW":"aʊ","AY":"aɪ","EH":"ɛ","ER":"ɜr","EY":"eɪ","IH":"ɪ","IY":"i","OW":"oʊ","OY":"ɔɪ","UH":"ʊ","UW":"u"}
K={"B":"b","CH":"ʧ","D":"d","DH":"ð","F":"f","G":"g","HH":"h","JH":"ʤ","K":"k","L":"l","M":"m","N":"n","NG":"ŋ","P":"p","R":"r","S":"s","SH":"ʃ","T":"t","TH":"θ","V":"v","W":"w","Y":"j","Z":"z","ZH":"ʒ"}
D={}
for l in gzip.open(Path(__file__).parent/"cmudict.dict.gz","rt",encoding="utf-8"):
    w,*p=l.split("#")[0].split();D.setdefault(re.sub(r"\(\d\)$","",w),[]).append(p)
def conv(p):
    o=""
    for x in p:
        if x[-1].isdigit():
            b,s=x[:-1],x[-1];v={"AH":"ə","ER":"ər"}.get(b,V[b]) if s=="0" else V[b];o+={"1":"ˈ","2":"ˌ","0":""}[s]+v
        else:o+=K[x]
    return o
def norm(t):
    t=t.strip("[]/ ").replace("ɹ","r").replace("ɡ","g").replace("tʃ","ʧ").replace("dʒ","ʤ").replace("ː","").replace("ɝ","ɜr").replace("ɚ","ər").replace("͡","").replace("e","ɛ").replace("ɛɪ","eɪ").replace("ɫ","l").replace("ɾ","t").replace("(","").replace(")","").replace("ɔr","ɔr").replace("n̩","ən").replace("l̩","əl").replace(" ","").replace(".","")
    t=t.replace("ɜr","ər").replace("ʌ","ə").replace("ɔ","ɑ").replace("ɑɪ","ɔɪ").replace("ɒ","ɑ").replace("ɨ","ɪ").replace("ɪŋ","iŋ").replace("hw","w").replace("ʊr","ər").replace("aɪər","aɪr").replace("aʊər","aʊr")
    # ударение: номер ударной гласной
    vs=re.findall(r"[^aeɛiɪoɔuʊəæɑ]*(?:aɪ|aʊ|eɪ|oʊ|ɔɪ|[aɛiɪouʊəæɑ])",t)
    st=[i for i,v in enumerate(vs) if "ˈ" in v]
    # безударные ɪ/ə/ʊ словари пишут по-разному (-nɪs/-nəs) — не различаем
    t="".join(v if len(vs)<2 or "ˈ" in v else re.sub("[ɪʊə]$","",v) for v in vs)+t[sum(map(len,vs)):]
    return re.sub("[ˈˌ]","",t).replace("ɪ","i").replace("ə","").replace("ɛr","ær"),st[:1],len(vs)
def refs(word):
    ps=[[]]
    for t in re.findall(r"[a-z']+",word.lower()):
        if t not in D:return None
        ps=[a+[b] for a in ps for b in D[t]][:12]
    return ["".join(conv(x) for x in a) for a in ps]
def check(word,ipa):
    r=refs(word)
    if r is None:return "нет в CMU"
    if re.search("[ -]",word):   # фраза: ударение и беглые гласные не сверяем
        k=lambda t:re.sub("[iɪʊə]","",norm(re.sub("[ˈˌ]","",t))[0])
        return None if any(k(ipa)==k(x) for x in r) else "звуки: "+" | ".join(r)
    m=norm(ipa or "");rs=[norm(x) for x in r]
    if any(m[0]==x[0] for x in rs):
        if " " in word or "-" in word or any(m[1]==x[1] or x[2]<2 or m[2]!=x[2] for x in rs):return None
        return "ударение: "+" | ".join(r)
    return "звуки: "+" | ".join(r)


def clean(ipa):
    """Привести запись к стилю базы: без долготы, ʧ ʤ g r, под ударением ʌ и ɜr вместо ə и ər."""
    t = ipa
    for a, b in (("ː", ""), ("ɡ", "g"), ("ɹ", "r"), ("tʃ", "ʧ"), ("dʒ", "ʤ"), ("ɝ", "ɜr"), ("ɚ", "ər"), ("ɐ", "ʌ"), ("ɒ", "ɑ"), ("ɨ", "ɪ"), ("ɾ", "t"), ("'", "ˈ"), ("eə", "ɛ")):
        t = t.replace(a, b)
    t = re.sub(r"(?<![aeɔ])ɪə(?=r)", "ɪ", t)
    t = re.sub(r"e(?!ɪ)", "ɛ", t)
    parts = re.split(r"( )", t)
    for i, p in enumerate(parts):
        if len(re.findall(r"aɪ|aʊ|eɪ|oʊ|ɔɪ|[ɑæɛəʌɪiʊuɔɜ]", p)) == 1 and "ˈ" not in p and p.strip("[]") not in ("ə", "ðə", "əv", "ənd", "ən", "tə", "fər", "ər"):
            p = p.replace("ər", "ɜr").replace("ə", "ʌ")      # односложное: sun, bird
        p = re.sub(r"(ˈ[^aeɛiɪoɔuʊəæɑʌɜˈˌ]*)ər", r"\1ɜr", p)
        parts[i] = re.sub(r"(ˈ[^aeɛiɪoɔuʊəæɑʌɜˈˌ]*)ə", r"\1ʌ", p)
    return "".join(parts)
