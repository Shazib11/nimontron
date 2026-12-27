package com.digitalinvitationcard.app;
/** অ্যাপের সব পর্দা। মাপ dp তে */
public class App extends Prompt {
  static final String TEAL="#0d4a4d";
  static final String DEEP="#052527";
  static final String PINK="#d92070";
  static final String GOLD="#ecd096";
  static final String PAPER="#fdf4ec";
  static final String INK="#0a2c2f";
  static final String SOFT="#48676a";
  static final double HEAD=60;
  static final double NAV=66;

  static void hit(S s,String id,double x,double y,double w,double h){
    double a=y+s.oy; if(a+h<s.y0||a>s.y1||s.n>=160) return; double b=Math.min(a+h,s.y1); a=Math.max(a,s.y0);
    s.hid[s.n]=id; s.hx[s.n]=x; s.hy[s.n]=a; s.hw[s.n]=w; s.hh[s.n]=b-a; s.n=s.n+1;
  }
  static String find(S s,double x,double y){ for(int i=s.n-1;i>=0;i--) if(x>=s.hx[i]&&x<=s.hx[i]+s.hw[i]&&y>=s.hy[i]&&y<=s.hy[i]+s.hh[i]) return s.hid[i]; return ""; }
  static boolean on(S s,double y,double h){ double a=y+s.oy; return a+h>=s.y0-4&&a<=s.y1+4; }
  static void t(G g,String s,double x,double y,String f,double size,int al,String col){ g.font(f,size); g.tx(s,x,y,al,col); }
  static void tfit(G g,String s,double x,double y,String f,double size,double max,int al,String col){ g.font(f,size); double w=g.mw(s); if(w>max) g.font(f,size*max/w); g.tx(s,x,y,al,col); }
  static double txt(G g,S s,String q,double x,double y,double w,double size,double lh,String col,int most){
    g.font("body",size); String[] l=g.wrap(q,w); int n=l.length; if(most>0&&n>most) n=most;
    for(int i=0;i<n;i++) if(on(s,y+i*lh,lh)) g.tx(i==n-1&&n<l.length?l[i]+" ...":l[i],x,y+size+i*lh,0,col); return n*lh;
  }
  static void btn(G g,S s,String id,String lab,double x,double y,double w,double h,int k){
    hit(s,id,x,y,w,h); if(!on(s,y,h)) return; boolean p=s.press.equals(id); g.begin(); g.rr(x,y,w,h,h/2);
    if(k==0) g.fi(p?"#a81355":PINK); if(k==1){ g.fi(p?"#0d4a4d22":"#0d4a4d0c"); g.st(TEAL,1.6); } if(k==2) g.fi(p?"#d9b976":GOLD); if(k==3){ g.fi(p?"#ffffff33":"#ffffff18"); g.st(GOLD,1.4); }
    tfit(g,lab,x+w/2,y+h/2+6,"bold",16.5,w-20,1,k==0?"#ffffff":(k==3?GOLD:(k==2?DEEP:TEAL)));
  }
  static double chip(G g,S s,String id,String lab,double x,double y,boolean sel,String dot){
    g.font("bold",15); double w=g.mw(lab)+(len(dot)>0?(len(lab)>0?46:44):28); hit(s,id,x,y,w,44); if(on(s,y,44)){ g.begin(); g.rr(x,y,w,44,14); g.fi(sel?"#fbdcea":"#ffffff"); g.st(sel?PINK:"#0d4a4d33",sel?2:1.4);
      double tx=x+14; if(len(dot)>0){ g.begin(); g.circ(x+22,y+22,10); g.fi(dot); tx=x+38; } g.font("bold",15); g.tx(lab,tx,y+27.5,0,sel?"#a40f50":INK); }
    return w+8;
  }
  static double field(G g,S s,String id,String lab,String val,double x,double y,double w){
    hit(s,id,x,y,w,72); if(on(s,y,72)){ t(g,lab,x+2,y+14,"bold",13.5,0,TEAL); g.begin(); g.rr(x,y+21,w,48,12); g.fi(s.press.equals(id)?"#fbe6ee":"#ffffff"); g.st("#0d4a4d40",1.4);
      g.font("body",16); String v=val; while(len(v)>1&&g.mw(v)>w-28) v=v.substring(0,len(v)-1); if(len(v)<len(val)) v=v+".."; g.tx(len(val)>0?v:tr("লিখতে চাপুন"),x+14,y+51,0,len(val)>0?INK:"#48676a99"); }
    return 80;
  }
  static void icon(G g,String k,double x,double y,String c){
    g.save(); g.tr(x,y);
    if(k.equals("home")){ arch(g,0,11,20,23,5); g.st(c,2); g.begin(); g.mv(0,11); g.ln(0,-6); g.st(c,2); }
    if(k.equals("make")){ g.begin(); g.rr(-12,-9,24,19,4); g.st(c,2); g.begin(); g.mv(-11,-7); g.ln(0,3); g.ln(11,-7); g.st(c,2); }
    if(k.equals("toon")){ g.begin(); g.circ(0,0,11.5); g.st(c,2); g.begin(); g.circ(-4,-2.5,1.8); g.circ(4,-2.5,1.8); g.fi(c); g.begin(); g.mv(-5,3); g.qd(0,8.5,5,3); g.st(c,2); }
    if(k.equals("ai")){ g.begin(); g.mv(-2,-12); g.qd(0,-1,10,1); g.qd(0,3,-2,13); g.qd(-4,3,-13,1); g.qd(-4,-1,-2,-12); g.close(); g.st(c,2); g.begin(); g.circ(9,-9,2.4); g.fi(c); }
    if(k.equals("guest")){ g.begin(); g.circ(-4,-5,5); g.st(c,2); g.begin(); g.mv(-13,10); g.cb(-12,0,4,0,5,10); g.st(c,2); g.begin(); g.circ(8,-3,3.6); g.st(c,2); g.begin(); g.mv(8,4); g.qd(13,4,14,10); g.st(c,2); }
    g.restore();
  }
  static void show(G g,S s,double x,double y,double w,String c){
    double h=w*16/9; if(!on(s,y,h)) return; s.live=true; g.save(); g.begin(); g.rr(x,y,w,h,18); g.clip(); g.anim("live",x,y,w,s.d,s.t,false); g.restore(); g.begin(); g.rr(x,y,w,h,18); g.st(c,3);
  }
  static void app(G g,S s,double W,double H){
    s.n=0; s.live=false; double hd=HEAD+s.top; double nv=NAV+s.bot; s.y0=hd; s.y1=H-nv; s.oy=hd-s.sy;
    g.begin(); g.re(0,0,W,H); g.fi(PAPER);
    g.save(); g.begin(); g.re(0,hd,W,H-hd-nv); g.clip(); double e=out(s.sw/0.45); g.al(0.25+0.75*e); g.tr(0,s.oy+(1-e)*26); double y=0;
    if(s.scr.equals("home")) y=home(g,s,W); if(s.scr.equals("make")) y=make(g,s,W); if(s.scr.equals("toon")) y=toon(g,s,W); if(s.scr.equals("ai")) y=ai(g,s,W); if(s.scr.equals("guest")) y=guest(g,s,W);
    g.restore(); s.max=Math.max(0,y+24-(H-hd-nv)); if(s.sy>s.max) s.sy=s.max;
    g.begin(); g.re(0,0,W,hd); g.fi(DEEP); logo(g,16,s.top+8,42); tfit(g,C.BRAND,66,s.top+39,"logo",25,W-146,0,GOLD); hit(s,"ui",W-70,s.top+8,58,44); g.begin(); g.rr(W-66,s.top+13,50,34,17); g.st(GOLD,1.5); t(g,EN?"বাং":"EN",W-41,s.top+36,"bold",15,1,GOLD); g.begin(); g.re(0,hd-1.5,W,1.5); g.fi(a2(GOLD,0.7));
    s.oy=0; s.y0=0; s.y1=H;
    g.begin(); g.re(0,H-nv,W,nv); g.fi(DEEP); String[] k=new String[]{"home","make","toon","ai","guest"}; String[] l=new String[]{tr("হোম"),tr("বানান"),tr("কার্টুন"),tr("এআই"),tr("অতিথি")};
    for(int i=0;i<5;i++){ double cx=W*(i+0.5)/5; boolean o=s.scr.equals(k[i]); if(o){ g.begin(); g.rr(cx-28,H-nv+7,56,32,16); g.fi("#ffffff1f"); } icon(g,k[i],cx,H-nv+23,o?GOLD:"#b9cfce"); t(g,l[i],cx,H-nv+56,"bold",13,1,o?GOLD:"#b9cfce"); hit(s,"go:"+k[i],cx-W/10,H-nv,W/5,NAV); }
    if(s.age<2.3){ double q=ease((s.age-0.75)/1.35); s.n=0; hit(s,"none",0,0,W,H); double lw=W/2; double lh=lw*1350/370; double n=Math.ceil(H/lh);
      for(int j=0;j<2;j++){ g.save(); if(j==1){ g.tr(W,0); g.sc(-1,1); } double sx=Math.max(0.002,Math.cos(q*PI/2)); g.sc(sx,1+0.10*q); g.sc(lw/370,H/1350); String[] P=pal(0); if(g.lay("doorL",370,1350)) leaf(g,370,1350,P); g.end("doorL",370,1350); g.begin(); g.re(0,0,370,1350); g.fi(a2("#1a0408",0.55*q)); g.restore(); }
      double ks=out(s.age/0.6)*(1-ease((s.age-0.7)/0.35)); if(ks>0){ g.save(); g.al(ks); g.begin(); g.circ(W/2,H/2,96); g.fi(DEEP); g.st(GOLD,3); g.begin(); g.circ(W/2,H/2,87); g.st(a2(GOLD,0.5),1.2); logo(g,W/2-52,H/2-56,104); g.restore(); } }
    if(s.busy>=0){ s.n=0; hit(s,"none",0,0,W,H); g.begin(); g.re(0,0,W,H); g.fi("#052527e6"); double r=64; g.begin(); g.circ(W/2,H/2-30,r); g.st("#ffffff22",10); g.begin(); g.ar(W/2,H/2-30,r,-PI/2,-PI/2+TW*Math.max(0.01,s.busy)); g.st(GOLD,10); t(g,un(""+(int)(s.busy*100))+"%",W/2,H/2-19,"head",32,1,"#ffffff"); t(g,tr("ভিডিও তৈরি হচ্ছে, অ্যাপ খোলা রাখুন"),W/2,H/2+80,"bold",17,1,GOLD); }
  }
  static String un(String s){ return EN?s:bn(s); }
  static String[] live(S s){ String[] q=tpls(); String o=""; for(int i=0;i<q.length;i++) if((","+s.off+",").indexOf(","+q[i]+",")<0) o=o+(len(o)>0?",":"")+q[i]; return o.split(","); }
  static D demo(String k){ D e=fresh(EN); setTpl(e,k); e.pal=k.equals("nodi")?3:(k.equals("rickshaw")?2:(k.equals("kham")?1:0)); if(k.equals("chand")) setType(e,"eid"); return e; }
  static double poster(String k){ if(k.equals("mehedi")) return 8.2; if(k.equals("mondop")) return 7.6; if(k.equals("chand")) return 3.6; if(k.equals("fita")) return 2.0; return k.equals("dorja")?1.8:(k.equals("kham")?8.6:(k.equals("moyur")?8.4:(k.equals("nodi")?6.6:(k.equals("rickshaw")?3.4:(k.equals("jamdani")?7.4:(k.equals("jonmodin")?3.7:9.3)))))); }
  /** প্রতিদিন নিজে থেকে বদলায়: বাংলা তারিখ আর আজকের লেখা */
  static double today(G g,S s,double W,double y){
    String[] r=row(todayRow(s.yy,s.mm,s.dd)); String w=EN?(len(s.wen)>0?s.wen:r[2]):(len(s.wbn)>0?s.wbn:r[1]); g.font("body",16); int k=g.wrap(w,W-80).length; double h=132+k*25;
    if(on(s,y,h)){ g.begin(); g.rr(20,y,W-40,h,22); g.lin(0,y,0,y+h,"#ffffff,#fbeee0"); g.fg(); g.st(GOLD,2); tfit(g,tr("আজকের দাওয়াতের লেখা"),40,y+38,"head",22,W-80,0,INK); t(g,EN?s.dd+"/"+s.mm+"/"+s.yy:bangla(s.yy,s.mm,s.dd),40,y+60,"bold",14,0,PINK); txt(g,s,w,40,y+68,W-80,16,25,INK,0); }
    btn(g,s,"daily",tr("লেখাটা কপি"),40,y+h-56,W-80,44,1); return y+h+20;
  }
  static double home(G g,S s,double W){
    double w=Math.min(W*0.66,330); double h=w*16/9; double y=0;
    if(on(s,0,h+190)){ g.begin(); g.re(0,-900,W,h+900+176); g.lin(0,0,0,h+170,"#1d7f7f,"+TEAL+","+DEEP); g.fg(); }
    show(g,s,(W-w)/2,24,w,GOLD); y=h+46; tfit(g,names(s.d),W/2,y+34,"name",36,W-40,1,"#ffffff");
    btn(g,s,"go:make",tr("নিজের নামে বানান"),20,y+58,W-40,54,0); y=y+142;
    if(len(s.offer)>0){ g.font("body",15.5); int k=g.wrap(s.offer,W-76).length; double oh=26+k*23; if(on(s,y,oh)){ g.begin(); g.rr(20,y,W-40,oh,16); g.fi("#fff0cc"); g.st(GOLD,1.5); txt(g,s,s.offer,38,y+9,W-76,15.5,23,INK,0); } y=y+oh+16; }
    y=today(g,s,W,y);
    String[] q=live(s); if(on(s,y,60)) t(g,un(""+q.length)+tr("টা ডিজাইন"),20,y+38,"head",29,0,INK); y=y+60; double cw=(W-56)/2; double ch=cw*16/9;
    for(int i=0;i<q.length;i++){ double x=20+(i%2)*(cw+16); double yy=y+((i-i%2)/2)*(ch+74); hit(s,"tpl:"+q[i],x,yy,cw,ch+60);
      if(on(s,yy,ch+70)){ g.save(); g.begin(); g.rr(x,yy,cw,ch,16); g.clip(); g.anim("still"+q[i]+(EN?"e":"b"),x,yy,cw,demo(q[i]),poster(q[i]),true); g.restore(); g.begin(); g.rr(x,yy,cw,ch,16); g.st(s.press.equals("tpl:"+q[i])?PINK:"#0d4a4d33",s.press.equals("tpl:"+q[i])?4:1.5); tfit(g,tplInfo(q[i])[0],x+2,yy+ch+26,"head",20,cw-4,0,INK); t(g,tr("এটা দিয়ে বানান"),x+2,yy+ch+48,"bold",14,0,PINK); } }
    y=y+Math.ceil(q.length/2.0)*(ch+74)+8; g.begin(); g.rr(20,y,W-40,212,22); g.fi(PINK); t(g,tr("আমরা বানিয়ে দিই"),40,y+46,"head",26,0,"#ffffff"); txt(g,s,tr("আপনার ছবি থেকে আঁকা চরিত্র, নিজের গল্প, আসল কণ্ঠ। ৳")+un(""+C.PCUSTOM)+tr(" থেকে।"),40,y+62,W-80,16,24,"#ffffff",3); btn(g,s,"order:custom",tr("WhatsApp-এ কথা বলুন"),40,y+144,W-80,50,2); y=y+236; logo(g,W/2-26,y,52); t(g,C.BRAND,W/2,y+80,"logo",24,1,TEAL); if(len(C.PAY)>0) tfit(g,C.PAY,W/2,y+106,"body",14,W-40,1,SOFT); return y+118;
  }
  static double tools(G g,S s,double W){
    double w=W*0.46; double h=w*16/9; double x2=20+w+16; double bw=W-x2-20; g.begin(); g.re(0,-900,W,h+900+40); g.fi(TEAL); show(g,s,20,20,w,GOLD); double y=20;
    btn(g,s,"play",s.play?tr("থামান"):tr("চালান"),x2,y,bw,46,3); btn(g,s,"snd",s.snd?tr("চুপ"):tr("শব্দসহ দেখুন"),x2,y+54,bw,46,3); boolean o=paid(s.d,s.code);
    btn(g,s,"export",tr("ভিডিও বানান"),x2,y+h-(o?50:106),bw,50,0); if(!o) btn(g,s,"order:"+(s.d.tpl.equals("cartoon")?"toon":"video"),tr("নাম ছাড়া ৳")+un(""+(s.d.tpl.equals("cartoon")?C.PCARTOON:C.PVIDEO)),x2,y+h-46,bw,46,2);
    double hh=h-(o?160:216); if(hh>50) txt(g,s,o?tr("খোলা হয়েছে। ভিডিওতে আমাদের নাম থাকবে না।"):tr("ফ্রি ভিডিওর নিচে ছোট করে আমাদের নাম থাকে।"),x2+2,y+110,bw-4,13.5,19,"#dcebea",(int)(hh/19)); return h+40;
  }
  static double chips(G g,S s,double W,double y,String pre,String[] id,String[] lab,String cur,String[] dot){
    double x=20; for(int i=0;i<id.length;i++){ g.font("bold",15); double w=g.mw(lab[i])+(len(dot[i])>0?46:28); if(x+w>W-20){ x=20; y=y+52; } x=x+chip(g,s,pre+id[i],lab[i],x,y,id[i].equals(cur),dot[i]); } return y+58;
  }
  static double make(G g,S s,double W){
    D d=s.d; double y=tools(g,s,W)+16; String[] q=live(s); String[] n=new String[12]; String[] z=new String[12]; for(int i=0;i<q.length;i++){ n[i]=tplInfo(q[i])[0]; z[i]=""; }
    t(g,tr("ডিজাইন"),20,y+16,"bold",15,0,TEAL); y=chips(g,s,W,y+26,"tpl2:",q,n,d.tpl,z);
    t(g,tr("রং"),20,y+14,"bold",15,0,TEAL); y=chips(g,s,W,y+24,"pal:",new String[]{"0","1","2","3"},new String[]{palName(0),palName(1),palName(2),palName(3)},""+d.pal,new String[]{pal(0)[0],pal(1)[0],pal(2)[0],pal(3)[0]})+6;
    boolean c=couple(d); double hw=(W-52)/2; double x2=32+hw;
    field(g,s,"type",tr("অনুষ্ঠান"),typeBn(d.type),20,y,hw); y=y+field(g,s,"lang",tr("ভাষা"),d.lang.equals("en")?"English":tr("বাংলা"),x2,y,hw);
    if(c){ field(g,s,"f:a",tr("বরের নাম"),d.a,20,y,hw); y=y+field(g,s,"f:b",tr("কনের নাম"),d.b,x2,y,hw); y=y+field(g,s,"f:fa",tr("বরের পরিচয়"),d.fa,20,y,W-40); y=y+field(g,s,"f:fb",tr("কনের পরিচয়"),d.fb,20,y,W-40); }
    else { y=y+field(g,s,"f:a",labA(d),d.a,20,y,W-40); y=y+field(g,s,"f:fa",tr("এক লাইনে পরিচয়"),d.fa,20,y,W-40); }
    field(g,s,"date",tr("তারিখ"),un(""+num(d.date,8,10))+" "+month(d),20,y,hw); y=y+field(g,s,"time",tr("সময়"),clock(d),x2,y,hw);
    y=y+field(g,s,"f:venue",tr("জায়গার নাম"),d.venue,20,y,W-40); y=y+field(g,s,"f:area",tr("ঠিকানা"),d.area,20,y,W-40); y=y+field(g,s,"f:msg",tr("শেষ কথা"),d.msg,20,y,W-40); y=y+field(g,s,"f:host",tr("নিমন্ত্রণে"),d.host,20,y,W-40);
    y=y+6; btn(g,s,"photo",tr("ভিডিওতে ছবি বসান"),20,y,W-40,50,1); y=y+64; if(!paid(d,s.code)){ btn(g,s,"code",tr("টাকা দিয়েছি, কোড বসাব"),20,y,W-40,50,1); y=y+64; }
    if(len(C.SITE)>0){ btn(g,s,"link",tr("অতিথির লিংক বানান"),20,y,W-40,50,1); y=y+64; } btn(g,s,"export",tr("ভিডিও বানান"),20,y,W-40,54,0); return y+60;
  }
  static String typeBn(String k){ if(k.equals("holud")) return tr("গায়ে হলুদ"); if(k.equals("bou")) return tr("বউভাত"); if(k.equals("anniv")) return tr("বিবাহবার্ষিকী"); if(k.equals("birthday")) return tr("জন্মদিন"); if(k.equals("onno")) return tr("অন্নপ্রাশন"); if(k.equals("aqiqa")) return tr("আকিকা"); if(k.equals("mehendi")) return tr("মেহেদি"); if(k.equals("eid")) return tr("ঈদের দাওয়াত"); if(k.equals("event")) return tr("উদ্বোধন বা অনুষ্ঠান"); return tr("বিয়ে"); }
  static double toon(G g,S s,double W){
    D d=s.d; double y=tools(g,s,W)+14; t(g,tr("কে কী বলবে"),20,y+26,"head",26,0,INK); y=y+36; y=y+txt(g,s,tr("প্রতি লাইন একটা দৃশ্য। চাপ দিয়ে কথা বদলান।"),20,y,W-40,15,22,SOFT,2)+10;
    y=chips(g,s,W,y,"skin:",new String[]{"0","1","2","3"},new String[]{"","","",""},""+d.skin,new String[]{skinc(0),skinc(1),skinc(2),skinc(3)})+2;
    String[] l=script(d); for(int i=0;i<l.length;i++){ int c=l[i].indexOf(":"); String w=l[i].substring(0,c); String q=l[i].substring(c+1); g.font("body",16); int k=g.wrap(q,W-152).length; double h=Math.max(66,26+k*24);
      if(on(s,y,h)){ g.begin(); g.rr(20,y,W-40,h,16); g.fi("#ffffff"); g.st("#0d4a4d2b",1.4); g.begin(); g.rr(28,y+11,72,44,12); g.fi("#fbdcea"); tfit(g,whoName(w),64,y+38,"bold",15,64,1,"#a40f50"); txt(g,s,q,110,y+11,W-152,16,24,INK,0); t(g,"×",W-38,y+40,"bold",24,1,SOFT); }
      hit(s,"line:"+i,102,y,W-160,h); hit(s,"who:"+i,20,y,82,h); hit(s,"del:"+i,W-60,y,40,h); y=y+h+10; }
    btn(g,s,"add",tr("আরেকটা দৃশ্য"),20,y,(W-52)/2,48,1); btn(g,s,"auto",tr("আগের কথা ফেরান"),32+(W-52)/2,y,(W-52)/2,48,1); return y+58;
  }
  static double ai(G g,S s,double W){
    D d=s.d; double y=0; g.begin(); g.re(0,-900,W,900+214); g.fi(PINK); t(g,tr("নিজের চেহারার কার্টুন"),20,y+46,"head",28,0,"#ffffff"); txt(g,s,tr("প্রতি ধাপের প্রম্পট তৈরি আছে। কপি করুন, লেখা জায়গায় গিয়ে পেস্ট করুন। কথাগুলো আসে কার্টুন পাতা থেকে।"),20,y+60,W-40,16,24,"#ffffff",4); btn(g,s,"copyall",tr("সব ধাপ একসাথে কপি"),20,y+148,W-40,48,2); y=y+230;
    y=chips(g,s,W,y,"style:",new String[]{"3d","2d","rik"},new String[]{styleBn("3d"),styleBn("2d"),styleBn("rik")},d.style,new String[]{"","",""}); y=y+field(g,s,"f:looks",tr("চেহারার বর্ণনা (না দিলেও চলে)"),d.looks,20,y,W-40)+6;
    g.begin(); g.rr(20,y,W-40,104,16); g.fi("#fff0cc"); txt(g,s,tr("Google Flow-তে ফ্রি অ্যাকাউন্টে দিনে ৫০ ক্রেডিট, মোটামুটি ৫টা ছোট ক্লিপ। হিসাবটা ডিসেম্বর ২০২৬-এর, বদলাতে পারে।"),34,y+10,W-68,14.5,21,INK,4); y=y+118;
    int n=steps(d); for(int i=0;i<n;i++){ double h=306; if(on(s,y,h)){ String[] q=step(d,i); g.begin(); g.rr(20,y,W-40,h-14,20); g.fi("#ffffff"); g.st("#0d4a4d26",1.4); t(g,un(""+(i+1)),36,y+42,"name",34,0,PINK); tfit(g,q[0],78,y+40,"head",22,W-120,0,INK); tfit(g,tr("পেস্ট করবেন: ")+q[1],36,y+66,"bold",14,W-72,0,TEAL); txt(g,s,q[3],36,y+76,W-72,14,20,SOFT,3); g.begin(); g.rr(34,y+142,W-68,88,12); g.fi("#eaf4f3"); txt(g,s,q[4],46,y+149,W-92,13.5,19,INK,4); }
      double bw=(W-84)/2; btn(g,s,"copy:"+i,tr("প্রম্পট কপি"),34,y+238,bw,44,0); btn(g,s,"open:"+i,tr("সেখানে যান"),50+bw,y+238,bw,44,1); y=y+h; }
    return y;
  }
  static int count(String gs,String st){ int n=0; String[] l=gs.split("\n"); for(int i=0;i<l.length;i++){ String[] q=l[i].split("~"); if(q.length>2&&q[2].equals(st)) n=n+1; } return n; }
  /** ছোট লিংকে অতিথিরা যা জানিয়েছেন */
  static double online(G g,S s,double W,double y){
    if(len(s.inv)==0) return y; String[] l=s.rs.split("\n"); int n=len(s.rs)>0?l.length:0; int c=0; for(int i=0;i<n;i++){ String[] q=l[i].split("~"); if(q[1].equals("1")) c=c+Integer.parseInt(q[2]); }
    t(g,tr("লিংক থেকে উত্তর"),20,y+24,"head",23,0,INK); t(g,un(""+s.vw)+tr(" বার খোলা, ")+un(""+c)+tr(" জন আসছেন"),20,y+50,"bold",15,0,PINK); y=y+64; double bw=(W-52)/2; btn(g,s,"replies",tr("নতুন উত্তর আনুন"),20,y,bw,46,1); btn(g,s,"mypage",tr("ছবি, গান, প্রিন্ট"),32+bw,y,bw,46,1); y=y+60;
    for(int i=0;i<n&&i<40;i++){ String[] q=l[i].split("~"); String w=q.length>3?q[3]:""; double h=58; if(len(w)>0){ g.font("body",15); h=h+g.wrap(w,W-76).length*22; } if(on(s,y,h)){ g.begin(); g.rr(20,y,W-40,h-8,16); g.fi(q[1].equals("1")?"#e2f5ea":(q[1].equals("2")?"#fff0cc":"#fbe6ee")); tfit(g,q[0],38,y+31,"bold",17,W-190,0,INK); t(g,q[1].equals("1")?un(q[2])+tr(" জন আসছেন"):(q[1].equals("2")?tr("হয়তো"):tr("পারছেন না")),W-38,y+31,"bold",14.5,2,SOFT); if(len(w)>0) txt(g,s,w,38,y+38,W-76,15,22,INK,0); } y=y+h; }
    return y+18;
  }
  static double guest(G g,S s,double W){
    double y=0; g.begin(); g.re(0,-900,W,900+178); g.fi(TEAL); t(g,tr("অতিথির খাতা"),20,46,"head",28,0,"#ffffff"); String[] lb=new String[]{tr("পাঠানো"),tr("আসছেন"),tr("পারছেন না")}; for(int i=0;i<3;i++){ double cx=W*(i+0.5)/3; int c=count(s.guests,""+(i+1)); if(i==0) c=c+count(s.guests,"2")+count(s.guests,"3"); t(g,un(""+c),cx,112,"head",44,1,GOLD); t(g,lb[i],cx,142,"bold",15,1,"#dcebea"); } y=194;
    btn(g,s,"gadd",tr("অতিথি যোগ করুন"),20,y,W-40,52,0); y=y+68; y=online(g,s,W,y); if(len(s.guests)==0){ y=y+txt(g,s,tr("নাম আর ফোন নম্বর লিখে রাখুন। এক চাপে WhatsApp-এ দাওয়াতের লেখা চলে যাবে, আর কে আসছেন সেটা এখানেই দাগ দিয়ে রাখবেন। এই খাতা শুধু আপনার ফোনে থাকে।"),20,y,W-40,16.5,26,SOFT,0); return y+20; }
    String[] l=s.guests.split("\n"); String[] st=new String[]{tr("পাঠাইনি"),tr("পাঠিয়েছি"),tr("আসছেন"),tr("পারছেন না")}; String[] sc=new String[]{"#e6eeee","#fff0cc","#cdeedd","#fbdcea"};
    for(int i=0;i<l.length;i++){ String[] q=l[i].split("~"); int k=Integer.parseInt(q[2]); if(on(s,y,118)){ g.begin(); g.rr(20,y,W-40,110,18); g.fi("#ffffff"); g.st("#0d4a4d26",1.4); tfit(g,q[0],36,y+32,"bold",18,W-110,0,INK); t(g,un(q[1]),W-60,y+32,"body",14,2,SOFT); t(g,"×",W-38,y+33,"bold",22,1,SOFT); g.begin(); g.rr(36,y+52,(W-84)/2,44,22); g.fi(sc[k]); t(g,st[k],36+(W-84)/4,y+80,"bold",15.5,1,INK); }
      hit(s,"gst:"+i,36,y+52,(W-84)/2,44); hit(s,"gdel:"+i,W-58,y+4,40,42); btn(g,s,"gsend:"+i,"WhatsApp",48+(W-84)/2,y+52,(W-84)/2,44,2); y=y+122; }
    return y;
  }

  // ---------- কাজ ----------
  static String join(String[] l,int skip){ String o=""; for(int i=0;i<l.length;i++) if(i!=skip) o=o+(len(o)>0?"\n":"")+l[i]; return o; }
  static String phone(String p){ String o=""; for(int i=0;i<len(p);i++){ String c=p.substring(i,i+1); int k="০১২৩৪৫৬৭৮৯".indexOf(c); if(k>=0) c=""+k; if("0123456789".indexOf(c)>=0) o=o+c; } if(o.indexOf("01")==0) o="88"+o; return o; }
  static String invite(D d,String who){ String o=(len(who)>0?L(d,"প্রিয় "+who+",\n","Dear "+who+",\n"):"")+(d.lang.equals("en")?(d.type.equals("wedding")?"The wedding of ":heading(d)+": ")+names(d):(couple(d)?d.a+" ও "+poss(d.b):poss(d.a))+" "+fest(d))+L(d,"। আপনি সপরিবারে আমন্ত্রিত।\n",". You and your family are warmly invited.\n")+day(d)+", "+dnum(d)+" "+month(d)+", "+clock(d)+"\n"+d.venue+", "+d.area+"\n"+d.host; return o; }
  static void act(S s,String id,Host h){
    D d=s.d; int c=id.indexOf(":"); String k=c>0?id.substring(0,c):id; String v=c>0?id.substring(c+1):""; int i=len(v)>0&&"0123456789".indexOf(v.substring(0,1))>=0&&len(v)<4&&!k.equals("style")?Integer.parseInt(v):0;
    if(k.equals("go")){ if(!s.scr.equals(v)){ s.scr=v; s.sy=0; s.sw=0; if(v.equals("toon")&&!d.tpl.equals("cartoon")){ setTpl(d,"cartoon"); s.t=0; } if(s.snd){ s.snd=false; h.sound(false); } } }
    if(k.equals("tpl")){ setTpl(d,v); s.t=0; s.sy=0; s.sw=0; s.scr=v.equals("cartoon")?"toon":"make"; }
    if(k.equals("tpl2")){ setTpl(d,v); s.t=0; } if(k.equals("pal")) d.pal=i; if(k.equals("skin")) d.skin=i; if(k.equals("style")) d.style=v;
    if(k.equals("ui")){ h.lang(EN?"bn":"en"); return; } if(k.equals("daily")){ String[] r=row(todayRow(s.yy,s.mm,s.dd)); h.copy(EN?(len(s.wen)>0?s.wen:r[2]):(len(s.wbn)>0?s.wbn:r[1])); }
    if(k.equals("play")){ s.play=!s.play; if(s.snd){ s.snd=false; h.sound(false); } }
    if(k.equals("snd")){ s.snd=!s.snd; if(s.snd){ s.t=0; s.play=true; } h.sound(s.snd); }
    if(k.equals("type")) h.choose("type",tr("অনুষ্ঠান"),tr("wedding=বিয়ে|holud=গায়ে হলুদ|mehendi=মেহেদি|bou=বউভাত|anniv=বিবাহবার্ষিকী|birthday=জন্মদিন|onno=অন্নপ্রাশন|aqiqa=আকিকা|eid=ঈদের দাওয়াত|event=উদ্বোধন বা অনুষ্ঠান"));
    if(k.equals("lang")) h.choose("lang",tr("দাওয়াতের ভাষা"),tr("bn=বাংলা|en=English"));
    if(k.equals("date")) h.date(d.date); if(k.equals("time")) h.time(d.time); if(k.equals("photo")) h.photo(); if(k.equals("export")){ if(s.snd){ s.snd=false; h.sound(false); } h.export(); }
    if(k.equals("f")) h.input(v,v.equals("a")?tr("নাম"):(v.equals("b")?tr("কনের নাম"):(v.equals("venue")?tr("জায়গার নাম"):(v.equals("area")?tr("ঠিকানা"):(v.equals("msg")?tr("শেষ কথা"):(v.equals("host")?tr("নিমন্ত্রণে"):(v.equals("looks")?tr("চেহারার বর্ণনা"):tr("পরিচয়"))))))),get(d,v),"text");
    if(k.equals("line")){ String l=script(d)[i]; h.input("line:"+i,tr("কী বলবে"),l.substring(l.indexOf(":")+1),"long"); s.t=i*SAY+0.1; }
    if(k.equals("who")) h.choose("who:"+i,tr("কে বলবে"),tr("bor=বর|kone=কনে|bor+kone=বর ও কনে|baba=বাবা|ma=মা|bondhu=বন্ধু|apa=আপা|dada=দাদু|dadi=দাদি|khoka=খোকা|khuki=খুকি|mama=মামা"));
    if(k.equals("del")){ String[] l=script(d); if(l.length>1) d.lines=join(l,i); else h.toast(tr("একটা দৃশ্য তো থাকতেই হবে")); s.t=0; }
    if(k.equals("add")){ if(script(d).length<12) d.lines=join(script(d),-1)+"\nmama:আমিও যাব, রিকশা তৈরি!"; else h.toast(tr("১২টার বেশি দৃশ্য হলে ভিডিও বেশি লম্বা হয়")); }
    if(k.equals("auto")){ d.lines=""; s.t=0; }
    if(k.equals("copy")) h.copy(step(d,i)[4]); if(k.equals("copyall")) h.copy(allSteps(d)); if(k.equals("open")) h.open(step(d,i)[2]);
    if(k.equals("code")) h.input("code",tr("৮ অঙ্কের কোড"),"","num");
    if(k.equals("link")){ if(len(s.inv)>0) h.choose("link",tr("অতিথির লিংক"),tr("save=আগের লিংকেই সেভ করুন|new=নতুন লিংক বানান")); else h.publish(true); }
    if(k.equals("replies")) h.replies(); if(k.equals("mypage")) h.open(C.SITE+(EN?"/en/my-invitation":"/amar-dawat")+"#"+s.inv+"."+s.ikey);
    if(k.equals("order")){ s.okind=v.equals("custom")?"custom":(v.equals("toon")?"cartoon":"video"); if(v.equals("custom")&&len(C.WHATSAPP)>0) h.open("https://wa.me/"+C.WHATSAPP+"?text="+enc(C.BRAND+tr(": আমার ছবি দিয়ে কার্টুন দাওয়াত বানিয়ে দিন"))); else h.input("ophone",tr("আপনার WhatsApp নম্বর"),s.oph,"num"); }
    if(k.equals("gadd")) h.input("gname",tr("অতিথির নাম"),"","text");
    if(k.equals("gst")||k.equals("gsend")){ String[] l=s.guests.split("\n"); String[] q=l[i].split("~"); int st=Integer.parseInt(q[2]); if(k.equals("gst")) st=(st+1)%4; else { if(st==0) st=1; h.open("https://wa.me/"+phone(q[1])+"?text="+enc(invite(d,q[0])+(len(s.inv)>0?"\n"+C.SITE+"/d/"+s.inv+"?g="+enc(q[0]):(len(C.SITE)>0?"\n"+C.SITE+"/i.html#"+b64(pack(d)):"")))); } l[i]=q[0]+"~"+q[1]+"~"+st; s.guests=join(l,-1); }
    if(k.equals("gdel")) s.guests=join(s.guests.split("\n"),i);
    h.keep();
  }
  /** সার্ভারের উত্তর: kind খালি মানে মেলেনি, "net" মানে ইন্টারনেট নেই */
  static void checked(S s,String key,String kind,Host h){
    if(kind.equals("net")) h.toast(tr("ইন্টারনেট চালু করে আবার কোড দিন")); else if(len(kind)==0) h.toast(tr("কোড মেলেনি। নাম আর তারিখ অর্ডারের মতো আছে কি না দেখুন"));
    else { s.code=kind+"#"+key; h.toast(paid(s.d,s.code)?tr("খুলে গেছে, এবার ভিডিও বানান"):tr("কোড ঠিক আছে, তবে এটা কার্টুনের জন্য না")); h.keep(); }
  }
  static String get(D d,String k){ if(k.equals("a")) return d.a; if(k.equals("b")) return d.b; if(k.equals("fa")) return d.fa; if(k.equals("fb")) return d.fb; if(k.equals("venue")) return d.venue; if(k.equals("area")) return d.area; if(k.equals("msg")) return d.msg; if(k.equals("host")) return d.host; return d.looks; }
  static void given(S s,String k,String v0,Host h){
    D d=s.d; String v=rep(rep(v0,"\n"," "),"~","-").trim(); int c=k.indexOf(":"); int i=c>0?Integer.parseInt(k.substring(c+1)):0; String p=c>0?k.substring(0,c):k;
    if(p.equals("a")&&len(v)>0) d.a=v; if(p.equals("b")&&len(v)>0) d.b=v; if(p.equals("fa")) d.fa=v; if(p.equals("fb")) d.fb=v; if(p.equals("venue")) d.venue=v; if(p.equals("area")) d.area=v; if(p.equals("msg")) d.msg=v; if(p.equals("host")) d.host=v; if(p.equals("looks")) d.looks=v;
    if(p.equals("type")){ setType(d,v); s.t=0; } if(p.equals("lang")) setLang(d,v); if(p.equals("date")) d.date=v; if(p.equals("time")) d.time=v;
    if(p.equals("line")&&len(v)>0){ String[] l=script(d); l[i]=l[i].substring(0,l[i].indexOf(":")+1)+v; d.lines=join(l,-1); } if(p.equals("who")){ String[] l=script(d); l[i]=v+l[i].substring(l[i].indexOf(":")); d.lines=join(l,-1); s.t=i*SAY+0.1; }
    if(p.equals("code")){ String q=""; for(int j=0;j<len(v);j++){ int z="০১২৩৪৫৬৭৮৯".indexOf(v.substring(j,j+1)); q=q+(z>=0?""+z:v.substring(j,j+1)); } h.check(d.a.trim(),couple(d)?d.b.trim():"",d.date,q.trim()); }
    if(p.equals("link")) h.publish(v.equals("new"));
    if(p.equals("ophone")){ s.oph=v; if(len(phone(v))<13) h.toast(tr("ফোন নম্বরটা ঠিক না। যেমন 01712345678")); else if(len(C.PAY)>0&&!s.okind.equals("custom")) h.input("otrx",tr("টাকা পাঠান, তারপর TrxID দিন")+"\n"+C.PAY+"\n৳"+un(""+(s.okind.equals("cartoon")?C.PCARTOON:C.PVIDEO)),"","text"); else h.order(s.okind,phone(v),""); }
    if(p.equals("otrx")) h.order(s.okind,phone(s.oph),v);
    if(p.equals("gname")&&len(v)>0){ s.gn=v; h.input("gphone",v+tr(": WhatsApp নম্বর"),"","num"); } if(p.equals("gphone")) s.guests=s.guests+(len(s.guests)>0?"\n":"")+s.gn+"~"+(len(phone(v))>0?v:"-")+"~0";
    h.keep();
  }
}
