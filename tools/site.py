"""সাইটের পাতা বানায়: বাংলা web/, ইংরেজি web/en/। অনুবাদ tools/en.tsv থেকে। রিপোর মূল ফোল্ডার থেকে: python3 tools/site.py"""
import re,os,json,html,sys,datetime
sys.path.insert(0,os.path.dirname(__file__)); from content import OCC
BASE='https://digital-invitation-card.pages.dev'; NAME='Digital Invitation Card'; BN=re.compile(r'[\u0980-\u09ff]'); TODAY=(datetime.datetime.utcnow()+datetime.timedelta(hours=6)).date()
D={}
for l in open('tools/en.tsv',encoding='utf-8'):
    l=l.rstrip('\n')
    if '\t' in l: a,b=l.split('\t',1); D[a]=b
miss=[]
def T(s):
    k=s.strip()
    if not BN.search(k): return s
    if k not in D:
        if k not in miss: miss.append(k)
        return s
    return s.replace(k,D[k])
def en(h):
    out=[]
    for part in re.split(r'(<script.*?</script>|<style.*?</style>)',h,flags=re.S):
        if part.startswith(('<script','<style')): out.append(part); continue
        part=re.sub(r'((?:aria-label|placeholder|alt|title|content|value|data-ord)=")([^"]*)(")',lambda m:m[1]+html.escape(T(html.unescape(m[2])),quote=True)+m[3],part)
        part=re.sub(r'>([^<]+)<',lambda m:'>'+T(m[1])+'<',part); out.append(part)
    return ''.join(out)
rows=re.findall(r'^"(\w+)#(.*?)#(.*?)"',open('src/Bank.java',encoding='utf-8').read(),re.M)
def url(p): return BASE+p
def head(lang,title,desc,pb,pe,ld=(),img='/og.jpg',index=True,extra=''):
    me=pe if lang=='en' else pb; e=html.escape
    h=f'<!DOCTYPE html>\n<html lang="{lang}"><head><meta charset="utf-8"><title>{e(title)}</title><meta name="viewport" content="width=device-width,initial-scale=1"><meta name="description" content="{e(desc,quote=True)}">'
    if index: h+=f'<link rel="canonical" href="{url(me)}"><link rel="alternate" hreflang="bn" href="{url(pb)}"><link rel="alternate" hreflang="en" href="{url(pe)}"><link rel="alternate" hreflang="x-default" href="{url(pb)}">'
    else: h+='<meta name="robots" content="noindex,follow">'
    h+=f'<meta property="og:type" content="website"><meta property="og:site_name" content="{NAME}"><meta property="og:title" content="{e(title,quote=True)}"><meta property="og:description" content="{e(desc,quote=True)}"><meta property="og:url" content="{url(me)}"><meta property="og:image" content="{BASE}{img}"><meta property="og:locale" content="{"en_US" if lang=="en" else "bn_BD"}"><meta name="twitter:card" content="summary_large_image"><meta name="theme-color" content="#052527">'
    h+='<link rel="icon" href="/icon.png"><link rel="apple-touch-icon" href="/icon.png"><link rel="preload" href="/fonts/noto-serif-bengali-bengali-600-normal.woff2" as="font" type="font/woff2" crossorigin>' if lang=='bn' else '<link rel="icon" href="/icon.png"><link rel="apple-touch-icon" href="/icon.png"><link rel="preload" href="/fonts/cormorant-garamond-latin-600-normal.woff2" as="font" type="font/woff2" crossorigin>'
    h+='<link rel="stylesheet" href="/fonts.css"><link rel="stylesheet" href="/style.css">'+extra
    for x in ld: h+='<script type="application/ld+json">'+json.dumps(x,ensure_ascii=False).replace('<','\\u003c')+'</script>'
    return h+'</head><body>\n'
def nav(lang,other,home):
    H='/en/' if lang=='en' else '/'; p='' if home else H
    sw=f'<a class="lang" href="{other}" hreflang="{"bn" if lang=="en" else "en"}" lang="{"bn" if lang=="en" else "en"}"><span class="l">{"বাংলা" if lang=="en" else "English"}</span><span class="s">{"বাং" if lang=="en" else "EN"}</span></a>'
    n=f'<header class="nav" id="nav"><div class="w"><a class="brand" href="{H}"><img src="/logo.png" width="46" height="46" alt="{NAME}"><span data-brand>{NAME}</span></a>\n<nav id="menu"><a href="{p}#designs">ডিজাইন</a><a href="{p}#cartoon">কার্টুন</a><a href="{p}#studio">নিজে বানান</a><a href="{p}#price">দাম</a><a href="{lekha(lang)}">দাওয়াতের লেখা</a></nav>@@<a class="btn" href="{p}#studio">ফ্রিতে বানান</a><button id="mb" aria-expanded="false" aria-controls="menu" aria-label="মেনু"><i></i><i></i></button></div><b id="bar"></b></header>'
    return (en(n) if lang=='en' else n).replace('@@',sw)+'<div id="offer" hidden></div>\n'
def lekha(lang): return '/en/invitation-wording' if lang=='en' else '/dawater-lekha'
def oc_url(o,lang): return ('/en/' if lang=='en' else '/')+o[lang]['slug']
FCSS=re.search(r'<style>\nfooter\{.*?</style>',open('web/index.html',encoding='utf-8').read() if not os.path.exists('site/foot.css') else '<style>\nfooter{}</style>',re.S)
if not os.path.exists('site/foot.css'): open('site/foot.css','w').write(FCSS[0])
FCSS=open('site/foot.css').read()
def foot(lang,home):
    H='/en/' if lang=='en' else '/'; p='' if home else H
    f=f'''{FCSS}
<footer><canvas id="riv" role="img" aria-label="রাতের নদীতে বর-কনের নৌকা ভাসছে, আকাশে ফানুস"></canvas><div class="w ft"><div><a class="brand" href="{H}"><img src="/logo.png" width="52" height="52" alt=""><span data-brand>{NAME}</span></a><p>প্রতিটি আয়োজনের জন্য একটা চলন্ত দাওয়াত। নিজে বানান, অথবা আমাদের দিয়ে বানিয়ে নিন।</p></div>
<div><h3>আয়োজন</h3>@OCC@</div><div><h3>জানুন</h3><a href="{lekha(lang)}">দাওয়াতের লেখা</a><a href="{"/en/news" if lang=="en" else "/khobor"}">পেজের লেখা</a><a href="{"/en/my-invitation" if lang=="en" else "/amar-dawat"}">আমার দাওয়াত</a><a href="{p}#price">দাম</a><a href="{p}#faq">সাধারণ প্রশ্ন</a><a href="{"/en/privacy" if lang=="en" else "/privacy"}">গোপনীয়তা ও শর্ত</a></div><div><h3>যোগাযোগ</h3><span id="ft"></span></div></div><div class="w"><p class="end">&copy; {TODAY.year} <span data-brand>{NAME}</span></p></div></footer>
'''
    f=en(f) if lang=='en' else f
    return f.replace('@OCC@',''.join(f'<a href="{oc_url(o,lang)}">{o[lang]["nav"]}</a>' for o in OCC))
def scripts(lang,*x): return ('<script src="/tr.js"></script>' if lang=='en' else '')+''.join(f'<script src="/{s}.js"></script>' for s in x)+'</body></html>'
def save(p,h):
    f='web'+(p+'index.html' if p.endswith('/') else p+'.html'); os.makedirs(os.path.dirname(f),exist_ok=True); open(f,'w',encoding='utf-8').write(h)
ORG={"@type":"Organization","@id":BASE+"/#org","name":NAME,"url":BASE+"/","logo":BASE+"/icon.png"}
def faqld(q): return {"@context":"https://schema.org","@type":"FAQPage","mainEntity":[{"@type":"Question","name":a,"acceptedAnswer":{"@type":"Answer","text":b}} for a,b in q]}
def crumbs(lang,name,p): return {"@context":"https://schema.org","@type":"BreadcrumbList","itemListElement":[{"@type":"ListItem","position":1,"name":NAME,"item":url('/en/' if lang=='en' else '/')},{"@type":"ListItem","position":2,"name":name,"item":url(p)}]}
home=open('site/home.html',encoding='utf-8').read(); land=open('site/landing.html',encoding='utf-8').read(); priv=open('site/privacy.html',encoding='utf-8').read()
hf=re.findall(r'<summary>(.*?)</summary><p>(.*?)</p>',home)
PG=[]
OCSS='''<style>
.oh{background:radial-gradient(90% 120% at 80% 40%,#1d7f7f,#0d4a4d 46%,#052527);color:#fff}.oh .w{display:grid;grid-template-columns:minmax(0,1.2fr) minmax(0,.8fr);gap:30px 70px;align-items:center;padding-top:56px;padding-bottom:64px}.oh h1{font-size:clamp(34px,4.8vw,60px);font-weight:700}.oh p{font-size:20px;color:#dcebea;margin:20px 0 26px;max-width:34em}.oh .pic{position:relative;width:min(100%,350px);justify-self:center;border-radius:28px;overflow:hidden;box-shadow:0 40px 90px #0009,0 0 0 4px #ecd096}.oh .pic img{display:block;width:100%;height:auto}.oh .pic canvas{position:absolute;inset:0}
.wd{padding:80px 0}.wd h2,.tp h2,.qa h2{margin-bottom:26px}.wl{display:grid;grid-template-columns:repeat(auto-fill,minmax(min(100%,340px),1fr));gap:22px}.wl>div{background:#fff;border-radius:22px;padding:26px;box-shadow:0 14px 34px #052b2d17;display:flex;flex-direction:column;gap:16px;align-items:start}.wl p{font:600 20px/1.75 "Noto Serif Bengali",serif;color:var(--teal);flex:1}.wl .btn{min-height:44px;font-size:16px;padding:6px 20px}
.tp{background:var(--gold);padding:76px 0}.tp .g{display:grid;grid-template-columns:repeat(3,minmax(0,1fr));gap:36px}.tp h3{color:#a40f50;margin-bottom:8px}.qa{padding:76px 0}.qa .w{max-width:900px}.oth{display:flex;flex-wrap:wrap;gap:10px;margin-top:34px}.oth a{border:1.5px solid #0d4a4d44;border-radius:99px;padding:9px 18px;text-decoration:none;font-weight:600}.oth a:hover{background:var(--teal);color:#fff}
@media(max-width:820px){.oh .w,.tp .g{grid-template-columns:minmax(0,1fr)}.oh .pic{width:min(74vw,310px)}}
</style>'''
for L in ('bn','en'):
    f=(lambda s:T(s)) if L=='en' else (lambda s:s); x=(lambda h:en(h)) if L=='en' else (lambda h:h); H='/en/' if L=='en' else '/'; suf='-en' if L=='en' else ''
    price=[("ফ্রি",0),("পরিষ্কার ভিডিও",499),("কার্টুন দাওয়াত",999)]
    ld=[{"@context":"https://schema.org","@graph":[ORG,{"@type":"WebSite","@id":BASE+"/#site","name":NAME,"url":BASE+"/","inLanguage":["bn","en"],"publisher":{"@id":BASE+"/#org"}},{"@type":"Service","name":f("চলন্ত ডিজিটাল দাওয়াত কার্ড"),"provider":{"@id":BASE+"/#org"},"areaServed":"BD","offers":[{"@type":"Offer","name":f(a),"price":b,"priceCurrency":"BDT"} for a,b in price]}]},faqld([(f(a),f(b)) for a,b in hf])]
    mq=''.join(f'<a href="{oc_url(o,L)}">{o[L]["nav"]}</a>' for o in OCC); mq2=mq.replace('<a ','<a tabindex="-1" aria-hidden="true" ')
    og=''.join(f'<a href="{oc_url(o,L)}"><img src="/img/{o["tpl"]}{suf}.jpg" width="540" height="960" alt="" loading="lazy">{o[L]["nav"]}</a>' for o in OCC)
    b=x(home).replace('{{MARQUEE}}',mq+mq2).replace('{{OCC}}',og).replace('{{LEKHA}}',lekha(L)).replace('{{MINE}}','/en/my-invitation' if L=='en' else '/amar-dawat').replace('{{NEWS}}','/en/news' if L=='en' else '/khobor')
    save(H,head(L,f("ডিজিটাল দাওয়াত কার্ড ও ভিডিও, নিজে বানান")+' | '+NAME,f("বিয়ে, গায়ে হলুদ, জন্মদিন, আকিকার ডিজিটাল দাওয়াত কার্ড ও কার্টুন ভিডিও। নাম লিখে ফ্রিতে দেখুন, বাংলা বা ইংরেজিতে বানান, WhatsApp-এ পাঠান।"),'/','/en/',ld)+nav(L,'/' if L=='en' else '/en/',True)+b+foot(L,True)+scripts(L,'config','engine','draw','mp4-muxer.min','studio','pay','host','lux','day','home')); PG.append(('/','/en/',1))
    for o in OCC:
        c=o[L]; p=oc_url(o,L); w=[r[2 if L=='en' else 1] for r in rows if r[0]==o['k']]; W=x('<p><b>দাওয়াতের লেখা, কপি করে নিজের মতো বদলান</b></p>')
        t=f'''{OCSS}<section class="oh"><div class="w"><div><h1>{c["title"]}</h1><p>{c["intro"]}</p><div class="cta"><a class="btn" href="{H}#studio">{f("ফ্রিতে বানিয়ে দেখুন")}</a><a class="btn line" style="color:var(--gold)" href="#lekha">{f("লেখার নমুনা")}</a></div></div><div class="pic"><img src="/img/{o["tpl"]}{suf}.jpg" width="540" height="960" alt="{html.escape(c["title"],quote=True)}" fetchpriority="high"><canvas id="oc" data-type="{o["k"]}" data-tpl="{o["tpl"]}" data-pal="{o["pal"]}"></canvas></div></div></section>
<section class="wd" id="lekha"><div class="w"><h2>{f("কপি করে নিন, তারপর নিজের মতো বদলান")}</h2><div class="wl">'''+''.join(f'<div><p>{html.escape(q)}</p><button class="btn line" data-copy>{f("লেখাটা কপি")}</button></div>' for q in w)+f'''</div></div></section>
<section class="tp"><div class="w"><h2>{f("যেটুকু মাথায় রাখলে সহজ হয়")}</h2><div class="g">'''+''.join(f'<div><h3>{a}</h3><p>{b_}</p></div>' for a,b_ in c['tips'])+f'''</div></div></section>
<section class="qa"><div class="w"><h2>{f("প্রশ্ন আর উত্তর")}</h2>'''+''.join(f'<details open><summary>{a}</summary><p>{b_}</p></details>' for a,b_ in c['faq'])+f'''<div class="cta"><a class="btn" href="{H}#studio">{f("নিজে বানান")}</a><a class="btn line" data-ord="{html.escape(c["nav"],quote=True)}" href="#">{f("আমাদের দিয়ে বানিয়ে নিন")}</a></div><div class="oth">'''+''.join(f'<a href="{oc_url(z,L)}">{z[L]["nav"]}</a>' for z in OCC if z is not o)+'</div></div></section>'
        save(p,head(L,c['title']+' | '+NAME,c['desc'],oc_url(o,'bn'),oc_url(o,'en'),[crumbs(L,c['nav'],p),faqld(c['faq'])],img=f'/img/{o["tpl"]}{suf}.jpg')+nav(L,oc_url(o,'bn' if L=='en' else 'en'),False)+t+foot(L,False)+scripts(L,'config','engine','draw','studio','pay','lux','page')); PG.append((oc_url(o,'bn'),oc_url(o,'en'),0))
    # লেখার পাতা
    p=lekha(L); t=f'''{OCSS}<section class="oh"><div class="w" style="grid-template-columns:minmax(0,1fr)"><div><h1>{f("দাওয়াতের লেখা: বিয়ে, হলুদ, জন্মদিন, আকিকা")}</h1><p>{f("কার্ডে কী লিখবেন ভেবে আটকে গেলে এখান থেকে নিন। বন্ধনীর জায়গায় নিজের নাম আর তারিখ বসালেই হলো। রোজ একটা লেখা সবার ওপরে আসে।")}</p></div></div></section><section class="day" style="padding:60px 0"><div class="w"><p class="bd" data-bd style="color:var(--pink);font-weight:600;font-size:19px"></p><blockquote data-day style="margin:14px 0 20px;font:600 27px/1.7 'Noto Serif Bengali',serif;color:var(--teal)"></blockquote><button class="btn" id="day-c">{f("আজকের লেখাটা কপি")}</button></div></section>'''
    for o in OCC:
        w=[r[2 if L=='en' else 1] for r in rows if r[0]==o['k']]
        t+=f'<section class="wd" style="padding:44px 0" id="{o["k"]}"><div class="w"><h2><a href="{oc_url(o,L)}" style="text-decoration:none">{o[L]["nav"]}</a></h2><div class="wl">'+''.join(f'<div><p>{html.escape(q)}</p><button class="btn line" data-copy>{f("লেখাটা কপি")}</button></div>' for q in w)+'</div></div></section>'
    t+='<section class="wd" id="more" hidden></section>'
    save(p,head(L,f("দাওয়াতের লেখা: ৩৬টি নমুনা, বাংলা ও ইংরেজি")+' | '+NAME,f("বিয়ের কার্ডের লেখা, গায়ে হলুদ, বউভাত, জন্মদিন, অন্নপ্রাশন, আকিকা আর বিবাহবার্ষিকীর দাওয়াতের লেখা। কপি করে নাম বসান, সঙ্গে সঙ্গে পাঠান।"),lekha('bn'),lekha('en'),[crumbs(L,f("দাওয়াতের লেখা"),p)])+nav(L,lekha('bn' if L=='en' else 'en'),False)+t+foot(L,False)+scripts(L,'config','engine','draw','studio','pay','lux','day','page')); PG.append((lekha('bn'),lekha('en'),1))
    lp=H+'landing'; save(lp,head(L,f("আপনাদের নামে দাওয়াত ভিডিও, এখনই দেখুন"),f("নাম লিখুন, আপনাদের দাওয়াত ভিডিও এখনই দেখুন।"),'/landing','/en/landing',index=False)+x(land).replace('{{HOME}}',H).replace('/privacy"','/en/privacy"' if L=='en' else '/privacy"')+scripts(L,'config','engine','draw','studio','pay','land'))
    save(H+'privacy',head(L,f("গোপনীয়তা আর শর্ত")+' | '+NAME,f("Digital Invitation Card ওয়েবসাইট আর অ্যাপে আপনার তথ্য কীভাবে রাখা হয়।"),'/privacy','/en/privacy')+'<style>main.w{max-width:760px;padding-top:50px;padding-bottom:90px}h1{font-size:40px}main h2{font-size:28px;margin:34px 0 10px}main p{margin:0 0 12px}</style>'+nav(L,'/privacy' if L=='en' else '/en/privacy',False)+x(priv)+foot(L,False)+scripts(L,'config','engine','draw','studio','lux')); PG.append(('/privacy','/en/privacy',0))
for L in ('bn','en'):
    f=(lambda s:T(s)) if L=='en' else (lambda s:s); mb,me='/amar-dawat','/en/my-invitation'; nb,ne='/khobor','/en/news'
    save(me if L=='en' else mb,head(L,f("আমার দাওয়াত")+' | '+NAME,f("কে আসছেন দেখুন, তথ্য বদলান, ছবি বসান, ছাপার কার্ড নামান।"),mb,me,index=False).replace('</head>','<meta name="referrer" content="no-referrer"></head>')+nav(L,mb if L=='en' else me,False)+'<main class="w" id="host"></main>'+foot(L,False)+scripts(L,'config','engine','draw','mp4-muxer.min','qr','studio','pay','host','lux'))
    h=head(L,f("পেজের লেখা আর খবর")+' | '+NAME,f("দাওয়াত, বিয়ে আর আয়োজন নিয়ে আমাদের পেজের নতুন লেখা।"),nb,ne).replace('</title>','</title><meta name="robots" content="noindex,follow">',1)
    save('/en/news-shell' if L=='en' else '/khobor-shell',h+nav(L,nb if L=='en' else ne,False)+f'<main class="w fp" id="feedp"><h1>{f("পেজের লেখা আর খবর")}</h1><div class="pf" id="feed"></div></main>'+foot(L,False)+scripts(L,'config','engine','draw','studio','pay','lux'))
json.dump({'pages':sorted(set(PG),key=lambda q:(-q[2],q[0])),'built':str(TODAY)},open('lib/pages.json','w'))
# অনুবাদ: ওয়েবের tr.js আর অ্যাপের Tr.java
def lits(files,pat):
    o=[]
    for fn in files:
        for s in re.findall(pat,open(fn,encoding='utf-8').read()):
            if s not in o: o.append(s)
    return o
J=lits(['src/MainActivity.java','src/App.java','src/Prompt.java','src/Art.java','src/Bank.java'],r'tr\("((?:[^"\\]|\\.)*)"\)'); K=lits(['web/home.js','web/land.js','web/page.js','web/day.js','web/lux.js','web/pay.js','web/host.js'],r"tr\('((?:[^'\\]|\\.)*)'\)")
SH=lits(['src/Prompt.java','src/Art.java','src/Bank.java'],r'tr\("((?:[^"\\]|\\.)*)"\)')
for s in J+K:
    if s not in D and s not in miss: miss.append(s)
un=lambda s:s.replace('\\n','\n')
json_=json.dumps([[un(s),un(D[s])] for s in dict.fromkeys(K+SH) if s in D],ensure_ascii=False)
open('web/tr.js','w',encoding='utf-8').write('// tools/site.py দিয়ে তৈরি\nconst DICT='+json_+';\n')
q=lambda s:'"'+s.replace('"','\\"').replace('\\\\"','\\"')+'"'
open('src/Tr.java','w',encoding='utf-8').write('package com.digitalinvitationcard.app;\n/** tools/site.py দিয়ে তৈরি, হাতে বদলাবেন না */\npublic class Tr {\n  static final String[] DICT={\n'+',\n'.join(q(s)+','+q(D[s]) for s in J if s in D)+'\n  };\n}\n')
print('missing',len(miss)); open('/tmp/miss.txt','w').write('\n'.join(miss)); print('\n'.join(miss))
