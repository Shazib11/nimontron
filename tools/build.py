import re,sys
T=r'(?:double|int|void|String|boolean|D|S|G|Host)(?:\[\])*'
def conv(src,cls):
    s=re.sub(r'^package.*$','',src,flags=re.M)
    s=re.sub(r'public class %s(?: extends \w+)?\s*\{'%cls,'',s,1); s=s[:s.rstrip().rfind('}')]
    def fn(m):
        args=', '.join(a.strip().split()[-1] for a in m[2].split(',')) if m[2].strip() else ''
        return f'function {m[1]}({args}){{'
    s=re.sub(r'static '+T+r' (\w+)\(([^)]*)\)\s*\{',fn,s)
    s=re.sub(r'static final '+T+r' ','const ',s); s=re.sub(r'static '+T+r' ','let ',s)
    s=re.sub(r'new (?:String|double|int|boolean)\[\]\{','ARR{',s)
    while 'ARR{' in s:
        i=s.index('ARR{');j=i+4;d=1;q=None
        while d:
            c=s[j]
            if q:
                if c=='\\': j+=1
                elif c==q: q=None
            elif c in '"\'': q=c
            elif c=='{': d+=1
            elif c=='}': d-=1
            j+=1
        s=s[:i]+'['+s[i+4:j-1]+']'+s[j:]
    s=re.sub(r'new double\[(\(int\).*?\))\];',r'new Float64Array(\1);',s)
    s=re.sub(r'new String\[(\w+)\]',r'new Array(\1).fill("")',s); s=re.sub(r'new double\[(\w+)\]',r'new Array(\1).fill(0)',s)
    s=re.sub(r'(?<![\w.])'+T+r' (\w+)(?=\s*[=;])',r'let \1',s)
    s=s.replace('(int)Math.floor(','Math.floor(').replace('(int)(','Math.floor(')
    assert '(int)' not in s
    return s
def dcls(src,c): 
    s=re.sub(r'^package.*$','',src,flags=re.M); return re.sub(r'public (static )?'+T+r' (\w+)=',lambda m:(m[1] or '')+m[2]+'=',s).replace('public class','class')
if __name__=='__main__':
    o="// build.py দিয়ে src/*.java থেকে তৈরি। হাতে বদলাবেন না।\n'use strict';\n"+dcls(open('src/D.java').read(),'D')+"\nString.prototype.equals=function(o){return String(this)===String(o)};\nconst Integer={parseInt:s=>parseInt(s,10)||0};\nfunction rep(s,a,b){return String(s).split(a).join(b)}\nfunction len(s){return s.length}\nfunction latin(s){return !/[\u0980-\u09ff]/.test(s)}\nlet EN=typeof document!=='undefined'&&document.documentElement.lang==='en';const TRM=new Map(typeof DICT==='undefined'?[]:DICT);function tr(s){return EN&&TRM.has(s)?TRM.get(s):s}\nfunction a2(c,a){return c.slice(0,7)+Math.round(Math.max(0,Math.min(1,a))*255).toString(16).padStart(2,'0')}\nfunction hole(g){g.x.globalCompositeOperation='destination-out'}\nfunction hole2(g){g.x.globalCompositeOperation='source-over'}\n"
    o+=conv(open('src/Art.java').read(),'Art')+conv(open('src/Bank.java').read(),'Bank')+conv(open('src/Prompt.java').read(),'Prompt'); open('web/engine.js','w').write(o); import os; os.makedirs('lib',exist_ok=True); open('lib/engine.mjs','w').write(o.replace("'use strict';\n",'',1)+'\nexport {bangla,row,ROWS,todayRow,todayTpl,todayPal,todayNames,bn,jdn,dow};\n')
    S=dcls(open('src/S.java').read(),'S'); S=re.sub(r'new String\[(\d+)\]',r'new Array(\1).fill("")',S); S=re.sub(r'new double\[(\d+)\]',r'new Array(\1).fill(0)',S)
    open('/tmp/app_test.js','w').write(dcls(open('src/C.java').read(),'C')+S+'\nfunction enc(s){return encodeURIComponent(s)}\n'+conv(open('src/App.java').read(),'App'))
