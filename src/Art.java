package com.digitalinvitationcard.app;
/** Digital Invitation Card: অ্যানিমেশন ইঞ্জিন। এই এক ফাইল থেকে ওয়েব (engine.js) আর অ্যাপ দুটোই চলে। ফ্রেম ১০৮০×১৯২০ */
public class Art extends H {
  static final double PI=3.14159265358979;
  static final double TW=6.28318530717959;
  static final double DUR=20.0;
  static final double SAY=3.8;

  // ---------- অঙ্ক ----------
  static double c1(double x){ return x<0?0:(x>1?1:x); }
  static double ease(double x){ x=c1(x); return x*x*(3-2*x); }
  static double out(double x){ x=1-c1(x); return 1-x*x*x; }
  static double back(double x){ x=c1(x)-1; return x*x*(2.4*x+1.4)+1; }
  static double seg(double t,double a,double b){ return c1((t-a)/(b-a)); }
  static double mix(double a,double b,double k){ return a+(b-a)*k; }
  static double rnd(double i){ double v=Math.sin(i*127.1+3.3)*43758.5453; return v-Math.floor(v); }
  static double vis(double t,double a,double b,double f){ return ease(seg(t,a,a+f))*(1-ease(seg(t,b-f,b))); }

  // ---------- রঙ: 0 গাঢ়, 1 আরও গাঢ়, 2 উজ্জ্বল, 3 সোনালি, 4 কাগজ, 5 মাঝারি ----------
  static String[] pal(int i){
    if(i==1) return new String[]{"#7d1128","#3f0615","#e8743b","#f0cf8e","#fff3e6","#b3243f"};
    if(i==2) return new String[]{"#4a1c5c","#220a2e","#ef5d8f","#efd3a0","#fbf0f7","#7b3a94"};
    if(i==3) return new String[]{"#14456b","#081f38","#f2657a","#f1d79a","#f1f6fb","#2b74a8"};
    return new String[]{"#0d4a4d","#052527","#d92070","#ecd096","#fdf4ec","#1d7f7f"};
  }
  static String palName(int i){
    if(i==1) return tr("সিঁদুর"); if(i==2) return tr("জামরঙা"); if(i==3) return tr("নীলাম্বরী"); return tr("ময়ূরকণ্ঠী");
  }

  // ---------- লেখা ----------
  static String bn(String s){
    s=rep(s,"0","০"); s=rep(s,"1","১"); s=rep(s,"2","২"); s=rep(s,"3","৩"); s=rep(s,"4","৪");
    s=rep(s,"5","৫"); s=rep(s,"6","৬"); s=rep(s,"7","৭"); s=rep(s,"8","৮"); s=rep(s,"9","৯"); return s;
  }
  static String L(D d,String b,String e){ return d.lang.equals("en")?e:b; }
  static boolean couple(D d){ return !(d.type.equals("birthday")||d.type.equals("onno")||d.type.equals("aqiqa")||d.type.equals("eid")||d.type.equals("event")); }
  static String heading(D d){
    if(d.type.equals("mehendi")) return L(d,"মেহেদি রাত","Mehendi Night"); if(d.type.equals("eid")) return L(d,"ঈদ মোবারক","Eid Mubarak"); if(d.type.equals("event")) return L(d,"শুভ উদ্বোধন","Grand Opening");
    if(d.type.equals("holud")) return L(d,"গায়ে হলুদ","Gaye Holud");
    if(d.type.equals("bou")) return L(d,"বউভাত","Reception");
    if(d.type.equals("birthday")) return L(d,"শুভ জন্মদিন","Happy Birthday");
    if(d.type.equals("anniv")) return L(d,"বিবাহবার্ষিকী","Anniversary");
    if(d.type.equals("onno")) return L(d,"অন্নপ্রাশন","Annaprashan");
    if(d.type.equals("aqiqa")) return L(d,"আকিকা","Aqiqah");
    return L(d,"শুভ বিবাহ","The Wedding of");
  }
  static String sub(D d){
    if(d.type.equals("event")) return L(d,"আপনাকে সাদর আমন্ত্রণ","You are cordially invited"); if(d.type.equals("eid")) return L(d,"ঈদের আনন্দে আপনাকে চাই","Share the joy of Eid with us");
    if(couple(d)) return L(d,"আপনি সপরিবারে আমন্ত্রিত","You are warmly invited");
    return L(d,"আনন্দের দিনে আপনাকে চাই","Come celebrate with us");
  }
  static String names(D d){ return couple(d)?d.a+L(d," ও "," & ")+d.b:d.a; }
  static int num(String s,int from,int to){ return len(s)>=to?Integer.parseInt(s.substring(from,to)):1; }
  static int dow(int y,int m,int day){
    if(m<3){ m=m+12; y=y-1; }
    int h=(int)(day+Math.floor(13.0*(m+1)/5)+y+Math.floor(y/4.0)-Math.floor(y/100.0)+Math.floor(y/400.0));
    return h%7;
  }
  static String day(D d){
    String[] b=new String[]{"শনিবার","রবিবার","সোমবার","মঙ্গলবার","বুধবার","বৃহস্পতিবার","শুক্রবার"};
    String[] e=new String[]{"Saturday","Sunday","Monday","Tuesday","Wednesday","Thursday","Friday"};
    int k=dow(num(d.date,0,4),num(d.date,5,7),num(d.date,8,10));
    return d.lang.equals("en")?e[k]:b[k];
  }
  static String dnum(D d){ String s=""+num(d.date,8,10); return L(d,bn(s),s); }
  static String month(D d){
    String[] b=new String[]{"জানুয়ারি","ফেব্রুয়ারি","মার্চ","এপ্রিল","মে","জুন","জুলাই","আগস্ট","সেপ্টেম্বর","অক্টোবর","নভেম্বর","ডিসেম্বর"};
    String[] e=new String[]{"January","February","March","April","May","June","July","August","September","October","November","December"};
    int m=num(d.date,5,7)-1; String y=d.date.substring(0,4);
    return d.lang.equals("en")?e[m]+" "+y:b[m]+" "+bn(y);
  }
  /** বাংলাদেশের বর্তমান বাংলা পঞ্জিকা (২০১৯ সংস্কার): ১৪ এপ্রিল = ১ বৈশাখ */
  static int jdn(int y,int m,int d){ int a=(int)((14-m)/12.0); int yy=y+4800-a; int mm=m+12*a-3; return (int)(d+Math.floor((153*mm+2)/5.0)+365*yy+Math.floor(yy/4.0)-Math.floor(yy/100.0)+Math.floor(yy/400.0)-32045); }
  static String bangla(int y,int m,int d){
    int by=(m>4||(m==4&&d>=14))?y:y-1; int k=jdn(y,m,d)-jdn(by,4,14); boolean lp=((by+1)%4==0&&(by+1)%100!=0)||(by+1)%400==0;
    String[] n=new String[]{"বৈশাখ","জ্যৈষ্ঠ","আষাঢ়","শ্রাবণ","ভাদ্র","আশ্বিন","কার্তিক","অগ্রহায়ণ","পৌষ","মাঘ","ফাল্গুন","চৈত্র"}; int i=0;
    for(int q=0;q<11;q++){ int L=q<6?31:(q==10?(lp?30:29):30); if(k>=L&&i==q){ k=k-L; i=i+1; } }
    return bn(""+(k+1))+" "+n[i]+" "+bn(""+(by-593));
  }
  static String banglaOf(D d){ return bangla(num(d.date,0,4),num(d.date,5,7),num(d.date,8,10)); }
  static String clock(D d){
    int h=num(d.time,0,2); int m=num(d.time,3,5); int k=h%12; if(k==0) k=12;
    String mm=m<10?"0"+m:""+m;
    String p="রাত"; if(h>=4&&h<6) p="ভোর"; if(h>=6&&h<12) p="সকাল"; if(h>=12&&h<15) p="দুপুর"; if(h>=15&&h<18) p="বিকেল"; if(h>=18&&h<20) p="সন্ধ্যা";
    if(d.lang.equals("en")) return k+":"+mm+(h<12?" AM":" PM");
    return p+" "+bn(k+":"+mm);
  }
  static void fit(G g,String s,String f,double size,double max,double x,double y,String col){ if(f.equals("head")&&latin(s)){ f="logo"; size=size*1.14; }
    g.font(f,size); double w=g.mw(s); if(w>max){ g.font(f,size*max/w); } g.tx(s,x,y,1,col);
  }
  static double para(G g,String s,String f,double size,double max,double x,double y,double lh,String col){ if(f.equals("head")&&latin(s)){ f="logo"; size=size*1.14; }
    g.font(f,size); String[] q=g.wrap(s,max);
    for(int i=0;i<q.length;i++){ g.tx(q[i],x,y+i*lh,1,col); }
    return q.length*lh;
  }

  // ---------- অলংকার ----------
  static void petal(G g,double r0,double r1,double w){
    g.begin(); g.mv(0,-r0); g.cb(-w,-mix(r0,r1,0.35),-w*0.7,-mix(r0,r1,0.8),0,-r1); g.cb(w*0.7,-mix(r0,r1,0.8),w,-mix(r0,r1,0.35),0,-r0); g.close();
  }
  static void ring(G g,int n,double r0,double r1,double w,String fill,String line,double lw,double p){
    for(int i=0;i<n;i++){
      g.save(); g.rot(i*TW/n); double k=0.4+0.6*p; g.sc(k,k); petal(g,r0,r1,w);
      if(len(fill)>0) g.fi(fill); if(len(line)>0) g.st(line,lw); g.restore();
    }
  }
  static void mandala(G g,double x,double y,double R,double p,String c,double a){
    if(p<=0) return;
    g.save(); g.tr(x,y); g.al(a*c1(p*2)); g.sc(R/500,R/500);
    double q=c1(p*4); ring(g,8,20,120,34,a2(c,0.35),c,4,out(q));
    q=c1(p*4-0.8); if(q>0){ g.save(); g.rot(PI/8); g.al(q); ring(g,8,70,190,40,"",c,4,out(q)); g.restore(); }
    q=c1(p*4-1.6); if(q>0){ g.save(); g.al(q); ring(g,16,190,300,36,a2(c,0.16),c,4,out(q)); g.begin(); g.circ(0,0,196); g.st(c,4); g.restore(); }
    q=c1(p*4-2.4); if(q>0){ g.save(); g.al(q);
      for(int i=0;i<32;i++){ g.begin(); g.circ(Math.cos(i*TW/32)*328,Math.sin(i*TW/32)*328,8); g.fi(c); }
      g.begin(); g.circ(0,0,352); g.st(c,3);
      g.rot(PI/24); ring(g,24,352,470,34,a2(c,0.10),c,4,out(q)); g.restore(); }
    q=c1(p*4-3); if(q>0){ g.save(); g.al(q);
      for(int i=0;i<24;i++){ g.begin(); g.circ(Math.cos(i*TW/24)*498,Math.sin(i*TW/24)*498,9); g.fi(c); } g.restore(); }
    g.restore();
  }
  static void genda(G g,double x,double y,double r,double a,int hue){
    g.save(); g.tr(x,y); g.rot(a); g.sc(r/50,r/50); g.tr(-60,-60);
    String key="genda"+hue;
    if(g.lay(key,120,120)){
      String o=hue==0?"#e8730c":(hue==1?"#f5b51e":"#fff6e8"); String m=hue==0?"#ff9226":(hue==1?"#ffd04a":"#ffffff"); String n=hue==0?"#c9560a":(hue==1?"#d9920a":"#e9d9c0");
      g.tr(60,60);
      g.begin(); for(int i=0;i<11;i++) g.circ(Math.cos(i*TW/11)*36,Math.sin(i*TW/11)*36,14); g.fi(n);
      g.begin(); for(int i=0;i<11;i++) g.circ(Math.cos(i*TW/11+0.2)*31,Math.sin(i*TW/11+0.2)*31,13); g.fi(o);
      g.begin(); g.circ(0,0,30); g.fi(n);
      g.begin(); for(int i=0;i<8;i++) g.circ(Math.cos(i*TW/8)*18,Math.sin(i*TW/8)*18,11); g.fi(m);
      g.begin(); g.circ(0,0,15); g.fi(o);
      g.begin(); for(int i=0;i<5;i++) g.circ(Math.cos(i*TW/5)*7,Math.sin(i*TW/5)*7,6); g.fi(m);
    }
    g.end(key,120,120);
    g.restore();
  }
  static void mala(G g,double x,double y,double L,double r,double t,double ph,int hue){
    int n=(int)(L/(r*1.55));
    for(int i=0;i<n;i++){
      double k=(i+1.0)/n; double s=Math.sin(t*1.5+ph-k*0.8)*26*k*k;
      genda(g,x+s,y+i*r*1.55,r*(i==n-1?1.25:1),s*0.01+i,i%4==3?(hue+1)%2:hue);
    }
  }
  static void toran(G g,double x0,double x1,double y,double sag,double r,double t,int hue){
    double w=x1-x0; int n=(int)(w/(r*1.5));
    for(int i=0;i<=n;i++){
      double k=i*1.0/n; double yy=y+sag*4*k*(1-k)+Math.sin(t*1.4+k*5)*4;
      genda(g,x0+w*k,yy,r,i,i%5==2?(hue+1)%2:hue);
    }
  }
  static void diya(G g,double x,double y,double s,double t,double ph){
    g.save(); g.tr(x,y); g.sc(s,s);
    double f=1+0.12*Math.sin(t*11+ph)+0.07*Math.sin(t*17+ph*2);
    g.add(true); g.rad(0,-46,120*f,"#ffb84a88,#ff8a2030,#ff8a2000"); g.begin(); g.circ(0,-46,120*f); g.fg(); g.add(false);
    g.begin(); g.mv(-44,0); g.cb(-40,40,40,40,44,0); g.qd(0,16,-44,0); g.close(); g.lin(0,0,0,34,"#e08a4a,#8a3f1c"); g.fg();
    g.begin(); g.el(0,2,44,9); g.fi("#6b2e14"); g.begin(); g.el(0,3,34,5); g.fi("#f0b45c");
    g.save(); g.tr(Math.sin(t*9+ph)*2,-4); g.sc(1,f);
    g.begin(); g.mv(0,0); g.cb(-20,-18,-12,-40,0,-70); g.cb(12,-40,20,-18,0,0); g.fi("#ff9a2e");
    g.begin(); g.mv(0,-4); g.cb(-10,-16,-6,-28,0,-44); g.cb(6,-28,10,-16,0,-4); g.fi("#fff2b8");
    g.restore(); g.restore();
  }
  static void lantern(G g,double x,double y,double len,double s,double t,double ph,String col,String gold){
    double a=Math.sin(t*1.1+ph)*0.06;
    g.save(); g.tr(x,y); g.rot(a);
    g.begin(); g.mv(0,0); g.ln(0,len); g.st(gold,3);
    g.tr(0,len); g.sc(s,s);
    double f=0.9+0.1*Math.sin(t*6+ph);
    g.add(true); g.al(f); g.rad(0,80,230,"#ffc46a66,#ff9a3a22,#ff9a3a00"); g.begin(); g.circ(0,80,230); g.fg(); g.add(false);
    g.begin(); g.mv(-20,0); g.ln(20,0); g.ln(48,26); g.ln(-48,26); g.close(); g.fi(gold);
    g.begin(); g.mv(-48,26); g.cb(-86,60,-70,120,-30,146); g.ln(30,146); g.cb(70,120,86,60,48,26); g.close();
    g.lin(0,26,0,146,"#fff0c0,#ffc463,"+col); g.fg(); g.st(gold,5);
    g.begin(); g.mv(-16,26); g.cb(-34,60,-28,120,-10,146); g.mv(16,26); g.cb(34,60,28,120,10,146); g.mv(-70,84); g.ln(70,84); g.st(gold,4);
    g.begin(); g.re(-34,146,68,10); g.fi(gold); g.begin(); g.circ(0,166,8); g.fi(gold);
    g.begin(); g.mv(0,172); g.ln(0,214); g.st(col,8);
    g.restore();
  }
  static void petals(G g,double t,int n,String c,String c2,double a){
    for(int i=0;i<n;i++){
      double sp=70+rnd(i)*90; double y=(rnd(i+50)*2100+t*sp)%2100-90; double x=rnd(i+99)*1160-40+Math.sin(t*0.9+i)*50;
      g.save(); g.tr(x,y); g.rot(t*(rnd(i+7)-0.5)*3+i); double s=0.6+rnd(i+20)*0.7; g.sc(s,s*(0.5+0.5*Math.abs(Math.sin(t*1.6+i)))); g.al(a);
      g.begin(); g.mv(0,-24); g.cb(20,-20,20,10,0,24); g.cb(-20,10,-20,-20,0,-24); g.fi(i%2==0?c:c2); g.restore();
    }
  }
  /** খাঁজকাটা মোগল খিলান */
  static void arch(G g,double cx,double yb,double w,double h,int lobes){
    double hw=w/2; double rise=hw*1.2; double ys=yb-h+rise;
    g.begin(); g.mv(cx-hw,yb); g.ln(cx-hw,ys);
    for(int i=0;i<lobes;i++){
      double a0=PI-i*PI/lobes; double a1=PI-(i+1)*PI/lobes; double am=(a0+a1)/2; double k=1.24;
      double px=cx+hw*Math.cos(a1); double py=ys-rise*Math.sin(a1);
      if(i*2+1==lobes){ g.qd(cx-hw*0.12,ys-rise*1.02,cx,ys-rise*1.16); g.qd(cx+hw*0.12,ys-rise*1.02,px,py); }
      else g.qd(cx+hw*k*Math.cos(am),ys-rise*k*Math.sin(am),px,py);
    }
    g.ln(cx+hw,yb); g.close();
  }
  static void rosette(G g,double x,double y,double r,String c1,String c2){
    g.save(); g.tr(x,y); g.sc(r/100,r/100); ring(g,12,20,100,24,c1,"",0,1); g.rot(PI/12); ring(g,8,10,62,18,c2,"",0,1); g.begin(); g.circ(0,0,16); g.fi(c1); g.restore();
  }
  static void shapla(G g,double x,double y,double s,double t,double ph,String c){
    g.save(); g.tr(x,y+Math.sin(t*1.2+ph)*5); g.sc(s,s);
    g.begin(); g.el(0,20,130,26); g.fi("#0f4a3c"); g.begin(); g.el(10,16,112,20); g.fi("#1c6b52");
    for(int k=0;k<3;k++){
      int n=k==0?7:(k==1?5:3); double hh=k==0?92:(k==1?100:92); double sp=k==0?1.25:(k==1?0.75:0.35);
      for(int i=0;i<n;i++){ g.save(); g.tr(0,14); g.rot(mix(-sp,sp,i*1.0/(n-1))); petal(g,0,hh,k==0?26:24); g.lin(0,0,0,-hh,k==0?c+",#ffffff":"#ffd9e8,#ffffff"); g.fg(); g.st(a2(c,0.35),2); g.restore(); }
    }
    g.begin(); g.el(0,8,20,9); g.fi("#f7c545"); g.restore();
  }
  static void kolka(G g,double x,double y,double s,double a,String c,String c2){
    g.save(); g.tr(x,y); g.rot(a); g.sc(s,s);
    g.begin(); g.mv(0,60); g.cb(-60,50,-60,-20,-10,-50); g.cb(10,-66,34,-60,36,-42); g.cb(20,-48,14,-34,24,-16); g.cb(56,20,40,58,0,60); g.close(); g.fi(c);
    g.begin(); g.mv(0,42); g.cb(-36,34,-36,-10,-6,-28); g.cb(6,-10,34,20,0,42); g.close(); g.fi(c2);
    g.begin(); g.circ(0,14,9); g.fi(c); g.restore();
  }

  // ---------- মানুষ (কার্টুন) ----------
  static String skinc(int i){ return i==0?"#f3c9a5":(i==2?"#b97a4f":(i==3?"#8f5a39":"#dfa478")); }
  static String skind(int i){ return i==0?"#dfa27a":(i==2?"#96592f":(i==3?"#6e4024":"#c1804f")); }
  static void hand(G g,double x0,double y0,double x1,double y1,double x2,double y2,String sleeve,String cuff,String sk,double w){
    g.begin(); g.mv(x0,y0); g.qd(x1,y1,x2,y2); g.st(sleeve,w);
    double dx=x2-x1; double dy=y2-y1; double l=Math.sqrt(dx*dx+dy*dy)+0.01; dx=dx/l; dy=dy/l;
    g.begin(); g.circ(x2+dx*5,y2+dy*5,w*0.53); g.fi(cuff);
    g.save(); g.tr(x2+dx*w*0.62,y2+dy*w*0.62); g.rot(Math.atan2(dy,dx)); g.begin(); g.el(3,0,w*0.52,w*0.42); g.fi(sk); g.begin(); g.el(-2,-w*0.36,w*0.26,w*0.14); g.fi(sk); g.restore();
  }
  /** kind: bor kone dada dadi khoka khuki mama; মূল বিন্দু = থুতনির নিচ; দাঁড়ালে পা y≈395 */
  static void person(G g,String kind,double t,double talk,D d,double pose,boolean legs){
    String[] P=pal(d.pal); int sk=kind.equals("mama")?2:d.skin; String S=skinc(sk); String SD=skind(sk); String Y=P[3];
    boolean ma=kind.equals("ma"); boolean apa=kind.equals("apa"); boolean baba=kind.equals("baba"); boolean bon=kind.equals("bondhu"); boolean f=kind.equals("kone")||kind.equals("dadi")||kind.equals("khuki")||ma||apa; boolean old=kind.equals("dada")||kind.equals("dadi"); boolean kid=kind.equals("khoka")||kind.equals("khuki");
    String C=kind.equals("bor")?"#fbf1dc":(kind.equals("kone")?"#c9143f":(kind.equals("dada")?"#e9efe6":(kind.equals("dadi")?"#f2e9f5":(kind.equals("khoka")?P[5]:(kind.equals("khuki")?"#ff9ec0":"#f0a63a")))));
    String CD=kind.equals("bor")?"#dcc79c":(kind.equals("kone")?"#7f0a2a":(kind.equals("dada")?"#bccabf":(kind.equals("dadi")?"#cbb5d4":(kind.equals("khoka")?P[0]:(kind.equals("khuki")?"#d9628f":"#c4761a")))));
    if(ma){ C=P[5]; CD=P[1]; } if(apa){ C="#f28a2e"; CD="#b0521a"; } if(baba){ C="#e6eef6"; CD="#aebfd0"; } if(bon){ C="#3a7de0"; CD="#1f4fa0"; }
    double br=Math.sin(t*2.2)*4; double ph=len(kind)*1.7;
    double nod=Math.sin(t*1.7+ph)*0.035+talk*0.03*Math.sin(t*7);
    // পেছনের ওড়না
    if(kind.equals("kone")){ g.begin(); g.mv(0,-330+br); g.cb(-210,-330+br,-190,-60,-215,300); g.ln(215,300); g.cb(190,-60,210,-330+br,0,-330+br); g.close(); g.lin(0,-330,0,300,"#e3214e,#8d0c2f"); g.fg(); g.st(Y,9); }
    if(kind.equals("dadi")){ g.begin(); g.mv(0,-312+br); g.cb(-180,-312+br,-168,-60,-178,260); g.ln(178,260); g.cb(168,-60,180,-312+br,0,-312+br); g.close(); g.fi("#e6d6ec"); g.st(P[5],7); }
    // পা
    if(legs){
      if(f){ g.begin(); g.mv(-78,150); g.cb(-120,230,-170,330,-186,386); g.qd(0,424,186,386); g.cb(170,330,120,230,78,150); g.close(); g.lin(0,150,0,400,C+","+CD); g.fg();
        g.begin(); g.mv(-184,374); g.qd(0,412,184,374); g.st(Y,20); g.begin(); g.mv(-170,330); g.qd(0,366,170,330); g.st(Y,5);
        for(int i=-2;i<=2;i++){ g.begin(); g.circ(i*52,268-Math.abs(i)*6,8); g.fi(Y); g.begin(); g.circ(i*62,318-Math.abs(i)*7,6); g.fi(Y); }
        for(int i=-1;i<=1;i++){ g.begin(); g.mv(i*30,170); g.qd(i*50,260,i*82,380); g.st(a2(CD,0.45),5); }
      } else {
        String pc=kind.equals("mama")||bon?"#3b6ea5":(kind.equals("khoka")?"#f6ead2":"#f7f0e0");
        g.begin(); g.rr(-66,250,56,120,18); g.rr(10,250,56,120,18); g.fi(pc);
        g.begin(); g.mv(-78,366); g.cb(-92,392,-30,396,-6,388); g.qd(-4,362,-20,360); g.close(); g.mv(78,366); g.cb(92,392,30,396,6,388); g.qd(4,362,20,360); g.close(); g.fi(kind.equals("bor")?Y:"#5a2f1a");
      }
    }
    // হাত (পেছনে)
    double w1=Math.sin(t*5)*18*(pose>0.5?1:0);
    // শরীর
    double sh=kid?84:(f?92:112); double bt=f?170:300; double bw=f?88:(kid?104:134);
    g.begin(); g.mv(-30,-14+br); g.cb(-60,-6+br,-sh,2+br,-sh-6,60+br); g.ln(-bw,bt); g.qd(0,bt+16,bw,bt); g.ln(sh+6,60+br); g.cb(sh,2+br,60,-6+br,30,-14+br); g.close();
    g.lin(-sh,0,sh,60,C+","+C+","+CD); g.fg();
    if(kind.equals("bor")){
      g.begin(); g.mv(0,14); g.ln(0,300); g.st(Y,10); for(int i=0;i<6;i++){ g.begin(); g.circ(0,34+i*42,8); g.fi("#b8863a"); }
      for(int i=0;i<4;i++){ kolka(g,-62,70+i*58,0.32,0.2,a2("#c99a4a",0.75),C); kolka(g,62,70+i*58,0.32,-0.2,a2("#c99a4a",0.75),C); }
      g.begin(); g.mv(-126,292); g.qd(0,310,126,292); g.st(Y,14);
      g.begin(); g.mv(48,-12+br); g.cb(96,-4,122,30,124,80); g.ln(136,276); g.ln(84,280); g.cb(80,180,70,60,48,-12+br); g.close(); g.lin(50,0,130,280,P[2]+","+P[2]+",#8a1240"); g.fg();
      g.begin(); g.mv(86,262); g.ln(135,258); g.st(Y,12); g.begin(); g.mv(54,0); g.cb(76,60,84,180,87,278); g.st(Y,5);
    }
    if(kind.equals("dada")||kind.equals("khoka")){ g.begin(); g.mv(0,8); g.ln(0,130); g.st(a2(CD,0.9),6); for(int i=0;i<3;i++){ g.begin(); g.circ(0,34+i*36,6); g.fi(kind.equals("dada")?"#8d9a8f":Y); } }
    if(kind.equals("mama")){ g.begin(); g.mv(-70,-8); g.cb(-90,50,-70,130,-54,170); g.ln(-22,166); g.cb(-40,100,-50,40,-34,-14); g.close(); g.fi("#d3263a"); g.begin(); g.mv(-64,40); g.ln(-44,36); g.mv(-66,80); g.ln(-40,76); g.mv(-60,120); g.ln(-32,114); g.st("#fff4e0",6); }
    if(baba){ g.begin(); g.mv(-34,-12+br); g.cb(-80,0,-104,20,-108,60); g.ln(-120,262); g.ln(-12,268); g.ln(-6,110); g.close(); g.mv(34,-12+br); g.cb(80,0,104,20,108,60); g.ln(120,262); g.ln(12,268); g.ln(6,110); g.close(); g.fi("#26323c"); for(int i=0;i<4;i++){ g.begin(); g.circ(16,126+i*36,5); g.fi("#c9d3da"); } }
    if(bon){ g.begin(); g.re(-104,96,208,30); g.fi("#ffffff"); g.begin(); g.re(-106,134,212,12); g.fi("#ffd34a"); }
    if(apa){ g.begin(); g.mv(-78,0); g.cb(-60,70,-40,130,-62,250); g.ln(-24,250); g.cb(-6,130,-20,60,-40,-10); g.close(); g.fi(P[2]); g.begin(); g.mv(-40,-4); g.qd(0,44,40,-4); g.st(Y,8); }
    if(kind.equals("kone")||kind.equals("dadi")||ma){
      g.begin(); g.mv(-94,40); g.cb(-30,30,60,90,92,170); g.ln(-86,170); g.close(); g.fi(a2(CD,0.55));
      g.begin(); g.mv(-96,36); g.cb(-30,26,62,86,94,166); g.st(Y,11);
      if(kind.equals("kone")){ g.begin(); g.mv(-46,-6); g.qd(0,66,46,-6); g.st(Y,12); g.begin(); g.mv(-34,-8); g.qd(0,34,34,-8); g.st("#fff0c8",6); g.begin(); g.circ(0,40,12); g.fi(Y); g.begin(); g.circ(0,40,6); g.fi(P[2]); for(int i=-2;i<=2;i++){ g.begin(); g.circ(i*17,28-Math.abs(i)*8+8,5); g.fi("#fff6da"); } }
    }
    if(kind.equals("khuki")){ g.begin(); g.circ(-24,2,20); g.circ(24,2,20); g.fi(Y); g.begin(); g.circ(0,6,11); g.fi(P[2]); }
    // হাত
    double aw=kid?34:42;
    if(pose>1.5){ hand(g,-sh+4,40,-sh-70,20,-sh-56,-90+w1,C,Y,S,aw); hand(g,sh-4,40,sh+70,20,sh+56,-90-w1,C,Y,S,aw); }
    else if(pose<-0.5){ hand(g,sh-4,44,sh+34,110,44,150,C,Y,S,aw); hand(g,-sh+4,40,-sh-74,40,-sh-66-Math.sin(t*5)*18,-70,C,Y,S,aw); }
    else if(pose>0.5){ hand(g,-sh+4,44,-sh-34,110,-44,150,C,Y,S,aw); hand(g,sh-4,40,sh+74,40,sh+66+w1,-70,C,Y,S,aw); }
    else { hand(g,-sh+4,44,-sh-40,120,-26,158,C,Y,S,aw); hand(g,sh-4,44,sh+40,120,26,158,C,Y,S,aw); }
    if(kind.equals("kone")){ for(int i=0;i<3;i++){ g.begin(); g.circ(-46+i*3,150-i*2,3); g.fi("#8d2b12"); } }
    // মাথা
    g.save(); g.tr(0,-20+br); g.rot(nod); if(kid) g.sc(0.94,0.94);
    g.begin(); g.rr(-24,-30,48,46,14); g.fi(SD);
    String hair=old?"#e9e6e2":"#1d1216"; String hd=old?"#c9c4be":"#3a262b";
    if(f){ g.begin(); g.el(0,-150,134,140); g.fi(hair); if(kind.equals("khuki")){ g.begin(); g.circ(-128,-92,44); g.circ(128,-92,44); g.fi(hair); g.begin(); g.circ(-112,-118,15); g.circ(112,-118,15); g.fi(P[2]); } }
    else { g.begin(); g.el(0,-160,126,128); g.fi(hair); }
    g.begin(); g.el(-116,-128,20,28); g.el(116,-128,20,28); g.fi(S); g.begin(); g.el(-117,-126,10,16); g.el(117,-126,10,16); g.fi(SD);
    g.begin(); g.mv(0,-262); g.cb(-104,-262,-122,-180,-114,-116); g.cb(-106,-50,-54,-6,0,-6); g.cb(54,-6,106,-50,114,-116); g.cb(122,-180,104,-262,0,-262); g.close(); g.rad(-20,-170,190,S+","+S+","+SD); g.fg();
    if(apa){ g.begin(); g.circ(70,-262,46); g.fi(hair); g.begin(); for(int i=0;i<5;i++) g.circ(96+Math.cos(i*TW/5)*15,-232+Math.sin(i*TW/5)*15,12); g.fi("#ffffff"); g.begin(); g.circ(96,-232,9); g.fi("#ffd34a"); }
    // চুল সামনে
    if(f){ g.begin(); g.mv(0,-276); g.cb(-116,-280,-140,-190,-120,-112); g.cb(-112,-170,-70,-214,0,-238); g.cb(70,-214,112,-170,120,-112); g.cb(140,-190,116,-280,0,-276); g.close(); g.fi(hair); g.begin(); g.mv(-20,-254); g.cb(-70,-236,-104,-190,-112,-150); g.mv(20,-254); g.cb(70,-236,104,-190,112,-150); g.st(hd,4);
      if(kind.equals("khuki")){ for(int i=-2;i<=2;i++){ g.begin(); g.el(i*34,-222,20,34); g.fi(hair); } } }
    else if(kind.equals("dada")){ g.begin(); g.mv(-120,-120); g.cb(-140,-200,-110,-240,-96,-236); g.cb(-108,-200,-104,-160,-108,-120); g.close(); g.mv(120,-120); g.cb(140,-200,110,-240,96,-236); g.cb(108,-200,104,-160,108,-120); g.close(); g.fi(hair);
      g.begin(); g.mv(-112,-222); g.cb(-112,-306,112,-306,112,-222); g.qd(0,-256,-112,-222); g.close(); g.lin(0,-300,0,-220,"#ffffff,#dfe5e0"); g.fg(); g.begin(); g.mv(-110,-228); g.qd(0,-260,110,-228); g.st(P[5],6); }
    else { g.begin(); g.mv(-122,-128); g.cb(-150,-260,-60,-306,20,-292); g.cb(110,-296,146,-220,122,-128); g.cb(112,-176,96,-204,70,-222); g.cb(20,-196,-50,-200,-84,-226); g.cb(-106,-200,-112,-170,-122,-128); g.close(); g.fi(hair); }
    // চোখ
    double bk=(t+ph)%3.7; double op=bk<0.16?Math.abs(bk-0.08)/0.08:1; double lk=Math.sin(t*0.7+ph)*4;
    for(int i=-1;i<=1;i=i+2){
      double ex=i*48;
      g.save(); g.tr(ex,-124); g.sc(1,0.12+0.88*op);
      g.begin(); g.el(0,0,27,31); g.fi("#ffffff"); g.begin(); g.circ(lk,3,21); g.fi(old?"#5b4636":"#4a2817"); g.begin(); g.circ(lk,3,12); g.fi("#160a08"); g.begin(); g.circ(lk+7,-7,7.5); g.circ(lk-7,11,3.5); g.fi("#ffffff"); g.restore();
      g.begin(); g.mv(ex-30,-124-14*op); g.qd(ex,-124-42*op,ex+30,-124-14*op); g.st("#1a0d0f",f?9:7);
      if(f){ g.begin(); g.mv(ex+i*29,-126-14*op); g.ln(ex+i*40,-134-14*op); g.mv(ex+i*24,-133-18*op); g.ln(ex+i*31,-143-20*op); g.st("#1a0d0f",6); }
      double eb=-178-talk*7; g.begin(); g.mv(ex-i*22,eb+4); g.qd(ex+i*8,eb-14,ex+i*36,eb+6); g.st(old?"#d6d1ca":"#22130f",f?8:12);
      g.begin(); g.el(i*72,-74,24,15); g.fi(f||kid?"#ff5f7a55":"#f0705a3a");
    }
    g.begin(); g.mv(-4,-98); g.qd(-15,-74,2,-72); g.st(SD,7);
    // মুখ
    double mo=talk*(0.45+0.55*Math.abs(Math.sin(t*10.5)))*(0.7+0.3*Math.sin(t*4.3)); String lip=f?(kind.equals("kone")?"#c4123c":"#c2566a"):"#9a4a3c";
    if(mo>0.08){ g.begin(); g.mv(-30,-55); g.qd(0,-45,30,-55); g.cb(26,-50+48*mo,-26,-50+48*mo,-30,-55); g.close(); g.fi("#5c1020"); g.save(); g.begin(); g.mv(-30,-55); g.qd(0,-45,30,-55); g.cb(26,-50+48*mo,-26,-50+48*mo,-30,-55); g.close(); g.clip(); g.begin(); g.rr(-21,-58,42,17,5); g.fi("#ffffff"); g.begin(); g.el(0,-50+38*mo,17,11); g.fi("#ef6d7c"); g.restore(); g.begin(); g.mv(-30,-55); g.qd(0,-45,30,-55); g.cb(26,-50+48*mo,-26,-50+48*mo,-30,-55); g.st(lip,f?7:4); }
    else { g.begin(); g.mv(-28,-52); g.qd(0,-26,28,-52); g.st(lip,f?9:7); }
    // সাজ
    if(kind.equals("bor")){
      g.begin(); g.mv(-24,-64); g.qd(-10,-72,0,-64); g.qd(10,-72,24,-64); g.st("#2a1712",7);
      g.begin(); g.mv(-132,-196); g.cb(-160,-300,-90,-372,0,-366); g.cb(96,-372,160,-300,132,-196); g.cb(70,-238,-70,-238,-132,-196); g.close(); g.lin(-140,-360,120,-200,P[2]+",#f24d8e,#9c1450"); g.fg();
      g.begin(); g.mv(-128,-214); g.cb(-90,-300,20,-330,96,-342); g.mv(-114,-214); g.cb(-60,-280,60,-300,126,-306); g.mv(128,-214); g.cb(96,-270,0,-290,-70,-344); g.st(a2("#7a0f40",0.6),6);
      g.begin(); g.mv(-133,-198); g.cb(-70,-242,70,-242,133,-198); g.st(Y,17); for(int i=-4;i<=4;i++){ g.begin(); g.circ(i*27,-229+i*i*1.9,5); g.fi("#fff8e4"); }
      g.begin(); g.mv(8,-262); g.cb(-20,-340,10,-420,58,-436+Math.sin(t*3)*5); g.cb(48,-400,50,-330,26,-262); g.close(); g.lin(0,-262,40,-430,"#ffffff,"+Y); g.fg();
      g.begin(); g.circ(14,-262,24); g.fi(Y); g.begin(); g.circ(14,-262,13); g.fi(P[5]); g.begin(); g.circ(9,-267,4); g.fi("#ffffff");
      g.begin(); g.mv(110,-210); g.cb(150,-190,150,-120,136,-70); g.cb(128,-110,120,-150,104,-190); g.close(); g.fi(P[2]);
    }
    if(kind.equals("kone")){
      g.begin(); g.mv(0,-292); g.cb(-150,-296,-166,-170,-168,-20); g.cb(-150,-60,-140,-170,-112,-214); g.cb(-70,-254,-30,-262,0,-264); g.cb(30,-262,70,-254,112,-214); g.cb(140,-170,150,-60,168,-20); g.cb(166,-170,150,-296,0,-292); g.close(); g.lin(0,-290,0,-20,"#ec2f5a,#a30f36"); g.fg();
      g.begin(); g.mv(-166,-22); g.cb(-148,-64,-140,-168,-112,-214); g.cb(-70,-254,-30,-262,0,-264); g.cb(30,-262,70,-254,112,-214); g.cb(140,-168,148,-64,166,-22); g.st(Y,9);
      g.begin(); g.mv(0,-262); g.ln(0,-222); g.st(Y,6); g.begin(); g.circ(0,-208,16); g.fi(Y); g.begin(); g.circ(0,-208,8); g.fi(P[2]); g.begin(); g.circ(0,-186,5); g.fi("#fff6da");
      g.begin(); g.circ(0,-162,7); g.fi("#c4123c");
      g.begin(); g.circ(20,-68,13); g.st(Y,4); g.begin(); g.mv(32,-72); g.qd(80,-60,110,-108); g.st(Y,2.5);
    }
    if(kind.equals("kone")||kind.equals("khuki")){ for(int i=-1;i<=1;i=i+2){ double sw=Math.sin(t*2.4+i)*4; g.begin(); g.circ(i*116,-96,8); g.fi(Y); g.begin(); g.mv(i*116-15+sw,-66); g.qd(i*116+sw,-100,i*116+15+sw,-66); g.close(); g.fi(Y); g.begin(); g.circ(i*116-9+sw,-60,4); g.circ(i*116+sw,-58,4); g.circ(i*116+9+sw,-60,4); g.fi("#fff6da"); } }
    if(kind.equals("dada")){
      g.begin(); g.mv(-108,-96); g.cb(-104,-20,-70,56,0,62); g.cb(70,56,104,-20,108,-96); g.cb(84,-66,60,-66,38,-66); g.cb(34,-14,-34,-14,-38,-66); g.cb(-60,-66,-84,-66,-108,-96); g.close(); g.lin(0,-90,0,60,"#ffffff,#d9d6d0"); g.fg();
      g.begin(); g.mv(0,-70); g.cb(-16,-82,-44,-74,-54,-56); g.cb(-30,-52,-14,-54,0,-62); g.cb(14,-54,30,-52,54,-56); g.cb(44,-74,16,-82,0,-70); g.close(); g.fi("#f3f1ed");
    }
    if(ma||apa){ for(int i=-1;i<=1;i=i+2){ g.begin(); g.circ(i*116,-90,9); g.fi(Y); g.begin(); g.circ(i*116,-68,6); g.fi(P[2]); } }
    if(baba){ g.begin(); g.mv(0,-70); g.cb(-14,-82,-40,-76,-50,-58); g.cb(-28,-56,-12,-56,0,-62); g.cb(12,-56,28,-56,50,-58); g.cb(40,-76,14,-82,0,-70); g.close(); g.fi("#2a1a16"); }
    if(bon){ for(int i=-1;i<=1;i=i+2){ g.begin(); g.rr(i*50-40,-154,80,56,22); g.lin(0,-154,0,-98,"#1a2030,#3f5a80"); g.fg(); g.begin(); g.mv(i*50-20,-142); g.ln(i*50+2,-142); g.st("#ffffff88",5); } g.begin(); g.mv(-12,-134); g.qd(0,-142,12,-134); g.st("#1a2030",8); }
    if(old){ g.begin(); g.circ(-48,-122,39); g.circ(48,-122,39); g.st("#5b4030",6); g.begin(); g.mv(-10,-126); g.qd(0,-134,10,-126); g.st("#5b4030",6); }
    if(kind.equals("mama")){ g.begin(); g.mv(-24,-64); g.qd(0,-78,24,-64); g.st("#20120e",11); g.begin(); g.mv(-124,-206); g.cb(-60,-246,60,-246,124,-206); g.st("#d3263a",26); g.begin(); g.mv(-124,-206); g.cb(-60,-246,60,-246,124,-206); g.st("#fff4e0",5); }
    g.restore();
  }

  // ---------- তথ্যের লেখা, সব টেমপ্লেটে ----------
  static void rise(G g,double t,double at,double dy){ double k=out(seg(t,at,at+0.8)); g.al(k); g.tr(0,(1-k)*dy); }
  static void orn(G g,double x,double y,double w,double k,String c){
    g.save(); g.tr(x,y); g.begin(); g.mv(-28,0); g.ln(-28-w*k,0); g.mv(28,0); g.ln(28+w*k,0); g.st(c,3);
    g.begin(); g.mv(0,-15*k); g.ln(15*k,0); g.ln(0,15*k); g.ln(-15*k,0); g.close(); g.fi(c);
    g.begin(); g.circ(-28-w*k,0,6*k); g.circ(28+w*k,0,6*k); g.fi(c); g.restore();
  }
  static void nameText(G g,String s,double x,double y,double size,double max,String c0,String c1){
    String f=latin(s)?"logo":"name"; if(latin(s)) size=size*1.16; g.font(f,size); double w=g.mw(s); if(w>max) size=size*max/w; g.font(f,size);
    g.lin(0,y-size*0.8,0,y+size*0.3,c0+","+c1); g.txg(s,x,y,1);
  }
  /** cy = লেখার মাঝখান; s = শুরু (সেকেন্ড) */
  static void info(G g,double t,D d,double cy,double w,String ink,String soft,String n0,String n1,String acc,double s){
    double a=s; double b=s+(20-s)*0.33; double c=s+(20-s)*0.56; double e=s+(20-s)*0.80; double x=540;
    double v=vis(t,a,b,0.45);
    if(v>0){ g.save(); g.al(v); boolean ph=g.hasPhoto(); double y=cy-(ph?300:250);
      if(ph){ g.save(); rise(g,t,a,50); double r=150; g.save(); g.begin(); g.circ(x,y-10,r); g.clip(); g.photo(x-r,y-10-r,r*2,r*2); g.restore(); g.begin(); g.circ(x,y-10,r+7); g.st(acc,8); g.begin(); g.circ(x,y-10,r+22); g.st(a2(acc,0.5),2.5); g.restore(); y=y+235; }
      g.save(); rise(g,t,a+0.1,30); fit(g,heading(d),"head",60,w,x,y,acc); g.restore();
      if(couple(d)){
        g.save(); rise(g,t,a+0.4,50); nameText(g,d.a,x,y+175,ph?130:158,w,n0,n1); g.restore();
        if(!ph&&len(d.fa)>0){ g.save(); rise(g,t,a+0.7,20); fit(g,d.fa,"body",35,w,x,y+240,soft); g.restore(); }
        double q=ph?-60:0;
        g.save(); rise(g,t,a+0.8,20); orn(g,x,y+305+q,120,out(seg(t,a+0.8,a+1.6)),acc); g.restore();
        g.save(); rise(g,t,a+0.9,50); nameText(g,d.b,x,y+455+q,ph?130:158,w,n0,n1); g.restore();
        if(!ph&&len(d.fb)>0){ g.save(); rise(g,t,a+1.2,20); fit(g,d.fb,"body",35,w,x,y+538,soft); g.restore(); }
      } else {
        g.save(); rise(g,t,a+0.4,50); nameText(g,d.a,x,y+215,190,w,n0,n1); g.restore();
        g.save(); rise(g,t,a+0.8,20); orn(g,x,y+300,140,out(seg(t,a+0.8,a+1.6)),acc); g.restore();
        g.save(); rise(g,t,a+1.0,20); para(g,d.fa,"body",42,w,x,y+390,58,soft); g.restore();
      }
      g.restore(); }
    v=vis(t,b,c,0.45);
    if(v>0){ g.save(); g.al(v); double y=cy-230;
      g.save(); rise(g,t,b+0.1,30); fit(g,day(d),"head",68,w,x,y,acc); g.restore();
      g.save(); double k=back(seg(t,b+0.2,b+1.0)); g.tr(x,y+190); g.sc(k,k); nameText(g,dnum(d),0,75,290,w,n0,n1); g.restore();
      g.save(); rise(g,t,b+0.6,30); fit(g,month(d),"head",76,w,x,y+390,ink); g.restore();
      g.save(); rise(g,t,b+0.8,20); orn(g,x,y+450,130,out(seg(t,b+0.8,b+1.5)),acc); g.restore();
      g.save(); rise(g,t,b+1.0,30); fit(g,clock(d),"body",56,w,x,y+540,ink); g.restore();
      if(d.lang.equals("bn")){ g.save(); rise(g,t,b+1.2,20); fit(g,banglaOf(d),"body",36,w,x,y+602,soft); g.restore(); }
      g.restore(); }
    v=vis(t,c,e,0.45);
    if(v>0){ g.save(); g.al(v); double y=cy-170; double k=back(seg(t,c+0.1,c+0.8)); double hop=Math.abs(Math.sin(t*3))*12;
      g.save(); g.tr(x,y-60-hop); g.sc(k*1.25,k*1.25); g.begin(); g.mv(0,58); g.cb(-20,20,-50,0,-50,-34); g.cb(-50,-92,50,-92,50,-34); g.cb(50,0,20,20,0,58); g.close(); g.fi(acc); g.begin(); g.circ(0,-34,20); g.fi("#ffffff"); g.restore();
      g.save(); rise(g,t,c+0.3,40); double h=para(g,d.venue,"head",82,w,x,y+130,100,ink); g.restore();
      g.save(); rise(g,t,c+0.6,20); orn(g,x,y+88+h,130,out(seg(t,c+0.6,c+1.3)),acc); g.restore();
      g.save(); rise(g,t,c+0.8,30); para(g,d.area,"body",48,w,x,y+176+h,64,soft); g.restore();
      g.restore(); }
    v=ease(seg(t,e,e+0.45));
    if(v>0){ g.save(); g.al(v); double y=cy-130;
      g.save(); rise(g,t,e+0.1,40); double h=para(g,d.msg,"head",70,w,x,y,92,ink); g.restore();
      g.save(); rise(g,t,e+0.5,20); orn(g,x,y-30+h,130,out(seg(t,e+0.5,e+1.2)),acc); g.restore();
      g.save(); rise(g,t,e+0.7,30); nameText(g,names(d),x,y+90+h,96,w,n0,n1); g.restore();
      g.save(); rise(g,t,e+0.9,30); fit(g,d.host,"body",40,w,x,y+165+h,soft); g.restore();
      g.restore(); }
  }

  // ---------- ১. রাজদুয়ার ----------
  static void leaf(G g,double w,double h,String[] P){
    g.begin(); g.re(0,0,w,h); g.lin(0,0,w,0,"#4b1420,#8e2636,#6f1a2a"); g.fg();
    g.begin(); g.re(16,16,w-32,h-32); g.st(a2(P[3],0.9),6);
    double y=54; int n=4; double ph=(h-90)/n;
    for(int i=0;i<n;i++){ g.begin(); g.rr(46,y,w-92,ph-34,16); g.lin(0,y,0,y+ph,"#5d1524,#9d3040"); g.fg(); g.st(P[3],4);
      g.begin(); g.rr(60,y+14,w-120,ph-62,10); g.st(a2(P[3],0.45),2.5);
      rosette(g,w/2,y+(ph-34)/2,Math.min(w,ph)*0.29,P[3],"#a63242");
      for(int k=0;k<4;k++){ g.begin(); g.circ(k%2==0?76:w-76,k<2?y+30:y+ph-64,8); g.fi(P[3]); } y=y+ph; }
  }
  static void facade(G g,String[] P){
    if(g.lay("fac"+P[0],1080,1920)){
      g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,P[1]+","+P[0]+","+P[1]); g.fg();
      g.rad(540,900,1000,a2(P[5],0.75)+","+a2(P[5],0)); g.begin(); g.re(0,0,1080,1920); g.fg();
      for(int i=0;i<7;i++) for(int j=0;j<13;j++){ g.save(); g.tr(i*180+(j%2)*90,j*150); g.al(0.10); g.sc(0.42,0.42); ring(g,8,10,90,26,"",P[3],4,1); g.restore(); }
      for(int k=0;k<2;k++){ double x=k==0?20:950; g.begin(); g.re(x,300,110,1360); g.lin(x,0,x+110,0,P[1]+","+P[5]+","+P[0]); g.fg(); for(int i=0;i<3;i++){ g.begin(); g.mv(x+28+i*27,340); g.ln(x+28+i*27,1600); g.st(a2(P[1],0.6),5); }
        g.begin(); g.rr(x-18,240,146,70,14); g.fi(P[3]); g.begin(); g.rr(x-18,1620,146,90,14); g.fi(P[3]); rosette(g,x+55,275,28,P[0],P[2]); }
      arch(g,540,1720,800,1330,9); g.fi(P[3]); arch(g,540,1720,770,1300,9); g.fi(P[1]); arch(g,540,1720,740,1270,9); g.st(P[3],5);
      g.begin(); g.re(0,1700,1080,220); g.lin(0,1700,0,1920,P[5]+","+P[1]); g.fg(); g.begin(); g.re(0,1700,1080,10); g.re(0,1770,1080,6); g.fi(P[3]);
      for(int i=0;i<9;i++){ g.save(); g.tr(60+i*120,1846); g.sc(0.5,0.5); ring(g,8,10,90,28,a2(P[3],0.75),"",0,1); g.restore(); }
      rosette(g,150,420,70,a2(P[3],0.8),P[2]); rosette(g,930,420,70,a2(P[3],0.8),P[2]);
    }
    g.end("fac"+P[0],1080,1920);
  }
  static void hall(G g,double t,String[] P){
    if(g.lay("hall"+P[0],1080,1920)){
      g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,"#ffffff,"+P[4]+","+P[4]); g.fg();
      g.rad(540,800,900,"#ffffff,"+a2(P[3],0.38)); g.begin(); g.re(0,0,1080,1920); g.fg();
      g.begin(); g.re(0,1640,1080,280); g.lin(0,1640,0,1920,a2(P[3],0.55)+","+a2(P[2],0.28)); g.fg();
      for(int i=-6;i<=6;i++){ g.begin(); g.mv(540+i*70,1640); g.ln(540+i*190,1920); g.st(a2(P[0],0.16),3); } for(int i=0;i<4;i++){ g.begin(); g.mv(0,1662+i*i*26+i*14); g.ln(1080,1662+i*i*26+i*14); g.st(a2(P[0],0.16),3); }
    }
    g.end("hall"+P[0],1080,1920);
    mandala(g,540,860,600,1,P[3],0.17);
    if(g.lay("frame"+P[0],1080,1920)){
      // খিলানের বাইরের দেয়াল
      g.save(); g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,P[1]+","+P[0]+","+P[5]); g.fg();
      for(int i=0;i<7;i++) for(int j=0;j<12;j++){ g.save(); g.tr(i*180+(j%2)*90,j*160); g.al(0.16); g.sc(0.4,0.4); ring(g,8,10,90,26,"",P[3],4,1); g.restore(); }
      hole(g); arch(g,540,1960,960,1800,11); g.fi("#ffffff"); hole2(g);
      arch(g,540,1960,968,1808,11); g.st(P[3],16); arch(g,540,1960,1000,1840,11); g.st(a2(P[3],0.7),4); g.restore();
    }
    g.end("frame"+P[0],1080,1920);
  }
  static void dorja(G g,double t,D d,String[] P){
    double op=ease(seg(t,2.1,4.1)); double z=1+3.4*Math.pow(ease(seg(t,2.9,4.9)),1.6); double inn=ease(seg(t,3.25,4.1));
    if(inn<1){
      g.save(); g.tr(540,1120); g.sc(z,z); g.tr(-540,-1120);
      facade(g,P);
      g.save(); arch(g,540,1720,740,1270,9); g.clip();
      g.begin(); g.re(150,420,780,1320); g.lin(0,420,0,1720,"#fff8e6,#ffe2a6,#f7b267"); g.fg();
      g.add(true); g.rad(540,1050,640,"#fffbe8,#ffdf9a66,#ffdf9a00"); g.begin(); g.re(150,420,780,1320); g.fg(); g.add(false);
      double sx=Math.max(0.03,Math.cos(op*1.5)); 
      for(int k=0;k<2;k++){ g.save(); if(k==0) g.tr(170,372); else { g.tr(910,372); g.sc(-1,1); } g.sc(sx,1+0.05*op);
        if(g.lay("leaf"+P[0],370,1350)) leaf(g,370,1350,P); g.end("leaf"+P[0],370,1350);
        g.begin(); g.circ(336,650,26); g.st(P[3],10); g.begin(); g.circ(336,620,12); g.fi(P[3]);
        g.begin(); g.re(0,0,370,1350); g.fi(a2("#1a0408",0.6*op)); g.restore(); }
      g.restore();
      if(op>0){ g.save(); g.add(true); g.al(op*0.8); g.rad(540,1120,900,"#ffe9b0aa,#ffc86a33,#ffc86a00"); g.begin(); g.re(-200,0,1480,1920); g.fg(); g.restore(); }
      toran(g,150,540,470,90,34,t,0); toran(g,540,930,470,90,34,t,0);
      mala(g,165,480,760,32,t,0,0); mala(g,915,480,760,32,t,1.4,0); mala(g,540,470,150,32,t,0.7,0);
      for(int i=0;i<7;i++){ if(i!=3) diya(g,120+i*140,1706,0.95,t,i*1.7); }
      double v=vis(t,0.3,2.7,0.5); if(v>0){ g.save(); g.al(v); double k=out(seg(t,0.3,1.3)); g.tr(0,(1-k)*-30); fit(g,heading(d),"name",128,900,540,225,P[3]); fit(g,sub(d),"body",44,900,540,310,P[4]); g.restore(); }
      g.restore();
    }
    if(inn>0){
      g.save(); g.al(inn); double q=1.12-0.12*out(seg(t,3.7,6)); g.tr(540,960); g.sc(q,q); g.tr(-540,-960);
      hall(g,t,P);
      lantern(g,250,60,250,1.0,t,0,P[2],P[3]); lantern(g,830,60,250,1.0,t,2,P[2],P[3]); lantern(g,540,0,190,0.8,t,1,P[2],P[3]);
      mala(g,70,300,1050,30,t,0,0); mala(g,1010,300,1050,30,t,1.4,0);
      for(int i=0;i<5;i++) diya(g,180+i*180,1800+(i%2)*36,1.2,t,i*1.3);
      petals(g,t,16,P[2],"#ff8ab0",0.8*inn);
      info(g,t,d,980,760,P[1],a2(P[0],0.9),P[2],P[0],P[2],4.6);
      g.restore();
    }
  }

  // ---------- ২. জোছনার নৌকা ----------
  static void fanush(G g,double x,double y,double s,double t,double ph){
    g.save(); g.tr(x,y); g.rot(Math.sin(t*0.8+ph)*0.08); g.sc(s,s);
    g.add(true); g.rad(0,0,150,"#ffb95a77,#ff8a2a22,#ff8a2a00"); g.begin(); g.circ(0,0,150); g.fg(); g.add(false);
    g.begin(); g.mv(-26,56); g.cb(-60,10,-56,-66,0,-66); g.cb(56,-66,60,10,26,56); g.close(); g.lin(0,-66,0,56,"#e8703a,#ffb04a,#fff0b4"); g.fg();
    g.begin(); g.mv(-10,56); g.cb(-24,10,-22,-40,0,-66); g.cb(22,-40,24,10,10,56); g.st("#c9542a66",2.5); g.begin(); g.re(-26,54,52,6); g.fi("#8a3a1a"); g.restore();
  }
  static void boat(G g,double t,D d,String[] P,boolean ref){
    // পাল নয়, ছইওয়ালা নৌকা
    g.begin(); g.mv(-150,-60); g.cb(-150,-330,150,-330,150,-60); g.close(); g.lin(0,-270,0,-60,"#3a1a20,#120609"); g.fg();
    if(!ref){ g.save(); g.tr(-62,-108); g.sc(0.42,0.42); person(g,"bor",t,0,d,0,false); g.restore(); g.save(); g.tr(62,-100); g.sc(0.42,0.42); person(g,"kone",t+1,0,d,0,false); g.restore(); }
    g.begin(); g.mv(-196,-54); g.cb(-206,-372,206,-372,196,-54); g.ln(150,-54); g.cb(152,-322,-152,-322,-150,-54); g.close(); g.lin(-190,0,190,0,"#8a5a2a,#e0b066,#8a5a2a"); g.fg();
    for(int i=0;i<9;i++){ double a=PI+i*PI/8; g.begin(); g.mv(Math.cos(a)*152,-54+Math.sin(a)*202); g.ln(Math.cos(a)*192,-54+Math.sin(a)*238); g.st("#6a3f1a",4); }
    if(!ref) for(int i=0;i<11;i++){ double a=PI+i*PI/10; genda(g,Math.cos(a)*176,-54+Math.sin(a)*222,15,i,i%3==1?1:0); }
    g.begin(); g.mv(-440,-120); g.cb(-330,-40,-240,-46,0,-46); g.cb(240,-46,330,-40,440,-120); g.cb(400,20,280,66,0,66); g.cb(-280,66,-400,20,-440,-120); g.close(); g.lin(0,-110,0,66,"#7a3420,#4a1a14,#260a0c"); g.fg();
    g.begin(); g.mv(-436,-114); g.cb(-330,-36,-240,-42,0,-42); g.cb(240,-42,330,-36,436,-114); g.st(P[3],9);
    g.begin(); g.mv(-400,-54); g.cb(-300,10,-200,14,0,14); g.cb(200,14,300,10,400,-54); g.st(a2(P[2],0.9),12);
    for(int i=-4;i<=4;i++){ g.begin(); g.circ(i*70,14-i*i*1.6,9); g.fi(P[3]); }
    if(!ref){ g.begin(); g.mv(330,-70); g.ln(330,-200); g.qd(330,-226,300,-226); g.st("#5a2a18",9); lantern(g,300,-226,14,0.42,t,0,P[2],P[3]); }
  }
  static void nodi(G g,double t,D d,String[] P){
    if(g.lay("sky"+P[0],1080,1920)){
      g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1330,P[1]+","+P[0]+","+P[5]+","+a2(P[2],1)); g.fg();
      g.begin(); g.re(0,0,1080,1330); g.lin(0,0,0,1330,a2(P[1],0.7)+","+a2(P[1],0.25)+","+a2(P[1],0.0)); g.fg();
      for(int i=0;i<130;i++){ g.begin(); g.circ(rnd(i)*1080,rnd(i+400)*1000,0.8+rnd(i+30)*2.4); g.fi(a2("#ffffff",0.25+rnd(i+60)*0.6)); }
      for(int k=0;k<2;k++){ g.begin(); g.mv(0,1330); for(int i=0;i<=27;i++){ double x=i*40; double h=(k==0?120:64)*(0.45+rnd(i+k*70)); g.qd(x-20,1330-h*1.2-20,x+20,1330-h*0.75-10); } g.ln(1120,1330); g.close(); g.fi(k==0?a2(P[0],0.85):P[1]); }
      for(int i=0;i<4;i++){ double x=i<2?60+i*110:880+(i-2)*120; double h=210+rnd(i+5)*110; g.begin(); g.mv(x,1330); g.qd(x+14,1330-h/2,x+(i%2==0?18:-14),1330-h); g.st(P[1],10); for(int j=0;j<8;j++){ double a=PI*1.02+j*PI*0.98/7; double tx=x+(i%2==0?18:-14); g.begin(); g.mv(tx,1330-h); g.qd(tx+Math.cos(a)*56,1330-h+Math.sin(a)*56-16,tx+Math.cos(a)*92,1330-h+Math.sin(a)*46+34); g.st(P[1],11); } }
      g.begin(); g.re(0,1328,1080,592); g.lin(0,1328,0,1920,P[5]+","+P[0]+","+P[1]); g.fg();
    }
    g.end("sky"+P[0],1080,1920);
    double my=300-20*Math.sin(t*0.1); double mk=out(seg(t,0,2.2));
    g.save(); g.add(true); g.al(mk); g.rad(540,my,620,"#fff2cf88,#ffe2a522,#ffe2a500"); g.begin(); g.circ(540,my,620); g.fg(); g.add(false);
    g.begin(); g.circ(540,my,158); g.rad(500,my-40,240,"#fffdf2,#fff0c9,#eecb8a"); g.fg(); g.begin(); g.circ(590,my-46,26); g.circ(480,my+48,36); g.circ(612,my+58,16); g.fi("#d9b87a3a"); g.restore();
    // জলে চাঁদ
    for(int i=0;i<26;i++){ double y=1342+i*21; double w=(40+i*9)*(0.6+0.4*Math.sin(t*2.3+i*1.9)); g.begin(); g.rr(540-w+Math.sin(t*1.3+i)*14,y,w*2,6,3); g.fi(a2("#ffeec0",0.62-i*0.02)); }
    for(int i=0;i<34;i++){ double y=1345+rnd(i)*560; double x=(rnd(i+9)*1300+t*(14+rnd(i)*20))%1300-110; double w=40+rnd(i+3)*110; g.begin(); g.rr(x,y,w,4,2); g.fi(a2("#ffffff",0.05+0.10*Math.abs(Math.sin(t*1.2+i)))); }
    for(int i=0;i<11;i++){ double st=1.2+i*0.7; double q=t-st; if(q>0){ double sp=46+rnd(i)*34; double x=rnd(i+3)<0.5?40+rnd(i+31)*90:950+rnd(i+31)*90; double y=1290-q*sp-rnd(i+8)*160; double s=0.42+rnd(i+77)*0.5; g.save(); g.al(c1(q)); fanush(g,x+Math.sin(t*0.5+i)*16,y,s,t,i); g.restore(); } }
    double bx=540-820*(1-out(seg(t,0,4.4))); double bob=Math.sin(t*1.5)*9; double til=Math.sin(t*1.2)*0.018;
    g.save(); g.tr(bx,1560); g.sc(1.02,-0.5); g.al(0.2); boat(g,t,d,P,true); g.restore();
    g.save(); g.tr(bx,1470+bob); g.rot(til); g.sc(1.08,1.08); boat(g,t,d,P,false); g.restore();
    for(int i=0;i<5;i++){ g.begin(); g.rr(bx-460+i*30-t*6%30,1540+i*9,920-i*60,5,3); g.fi(a2("#ffffff",0.20-i*0.03)); }
    shapla(g,120,1790,1.15,t,0,P[2]); shapla(g,930,1830,1.35,t,2,P[2]); shapla(g,560,1880,0.9,t,3,P[2]);
    double v=vis(t,0.7,4.4,0.6); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,730,150,920,"#fff8e2",P[3]); fit(g,sub(d),"body",48,900,540,830,P[4]); orn(g,540,900,150,out(seg(t,1.2,2.2)),P[3]); g.restore(); }
    info(g,t,d,830,840,"#ffffff",a2("#fff3dc",0.92),"#fffbe9",P[3],P[3],4.4);
  }

  // ---------- ৩. রঙিন রিকশা ----------
  static void wheel(G g,double x,double y,double r,double a,String c){
    g.save(); g.tr(x,y); g.rot(a); g.begin(); for(int i=0;i<14;i++){ g.mv(0,0); g.ln(Math.cos(i*TW/14)*r,Math.sin(i*TW/14)*r); } g.st("#cfd6d8",3);
    g.begin(); g.circ(0,0,r); g.st("#1c1c22",15); g.begin(); g.circ(0,0,r-11); g.st("#e8eef0",5); g.begin(); g.circ(0,0,20); g.fi(c); for(int i=0;i<7;i++){ g.begin(); g.circ(Math.cos(i*TW/7)*r*0.52,Math.sin(i*TW/7)*r*0.52,9); g.fi(i%2==0?c:"#ffd34a"); } g.restore();
  }
  static void rick(G g,double t,D d,String[] P){
    double a=t*3.4; double leg=t*3.4;
    // সামনের দিক ডানে
    wheel(g,-150,0,122,a,P[2]); wheel(g,330,0,118,a,P[2]);
    g.begin(); g.mv(-150,0); g.ln(70,-6); g.ln(150,-190); g.mv(70,-6); g.ln(255,-180); g.ln(330,0); g.mv(150,-190); g.ln(255,-180); g.ln(246,-250); g.st("#c22338",15);
    g.begin(); g.mv(246,-250); g.qd(270,-272,214,-280); g.st("#d8dde0",11);
    // হুডের পেছন
    g.begin(); g.mv(-292,-170); g.cb(-330,-520,-60,-560,30,-430); g.ln(6,-170); g.close(); g.fi("#5c1230");
    g.save(); g.tr(-205,-262); g.sc(0.5,0.5); person(g,"bor",t,0,d,0,false); g.restore(); g.save(); g.tr(-76,-250); g.sc(0.5,0.5); person(g,"kone",t+1,0,d,1,false); g.restore();
    // বডি
    g.begin(); g.mv(-300,-176); g.ln(28,-176); g.cb(40,-110,20,-60,60,-40); g.ln(-40,-34); g.cb(-60,-130,-240,-130,-262,-34); g.cb(-300,-60,-316,-120,-300,-176); g.close(); g.lin(-300,-176,40,-40,P[2]+",#ff6b3d,#ffb02e"); g.fg(); g.st("#ffe27a",7);
    for(int i=0;i<5;i++){ rosette(g,-258+i*66,-146,21,i%2==0?"#fff3c8":"#7fe3d0",i%2==0?P[2]:P[0]); }
    // হুডের পাঁজর
    for(int i=0;i<4;i++){ double k=i/3.0; g.begin(); g.mv(-300,-176); g.cb(mix(-360,-340,k),mix(-330,-560,k),mix(-300,-60,k),mix(-430,-600,k),mix(-250,46,k),mix(-440,-428,k)); g.st(i%2==0?"#ffd34a":P[5],13); }
    g.begin(); g.mv(-250,-440); g.cb(-200,-530,-40,-560,46,-428); g.cb(20,-452,0,-462,-20,-468); g.cb(-90,-500,-190,-480,-250,-440); g.close(); g.lin(-250,0,46,0,P[5]+",#19b3a6,"+P[2]); g.fg();
    for(int i=0;i<8;i++){ double k=i/7.0; genda(g,mix(-248,44,k),-440-86*Math.sin(k*2.7),13,i,i%2); }
    // চালক
    g.begin(); g.rr(112,-214,78,22,11); g.fi("#2a1a1a");
    for(int k=0;k<2;k++){ double fa=leg+k*PI; double fx=70+Math.cos(fa)*36; double fy=2+Math.sin(fa)*36; g.begin(); g.mv(150,-206); g.qd(k==0?196:188,-116,fx,fy-6); g.st(k==0?"#2f5f94":"#3f78b5",40); g.begin(); g.rr(fx-18,fy-8,48,17,8); g.fi("#3a2014"); }
    g.save(); g.tr(150,-338); g.rot(0.06+Math.sin(leg*2)*0.02); g.sc(0.44,0.44); person(g,"mama",t,0,d,0,false); g.restore();
    g.begin(); g.mv(178,-300); g.qd(214,-256,232,-276); g.st("#f0a63a",20); g.begin(); g.circ(236,-277,12); g.fi(skinc(2));
    // ঝালর
    for(int i=0;i<4;i++){ double sw=Math.sin(t*6+i)*6; g.begin(); g.mv(246,-250+i*2); g.ln(228-i*7+sw,-206+i*3); g.st(i%2==0?P[2]:"#ffd34a",6); }
  }
  static void town(G g,double off,int row,String[] P){
    double W=1500; double base=row==0?1360:1450; double x0=-(off%W);
    for(int q=0;q<2;q++){ g.save(); g.tr(x0+q*W,0);
      if(g.lay("town"+row+P[0],W,1920)){ double x=0; int i=0;
        while(x<W-10){ double w=row==0?150+rnd(i+3)*50:210+rnd(i+11)*50; if(x+w>W-90) w=W-x; double h=row==0?330+rnd(i)*190:230+rnd(i+20)*180;
          String[] cs=new String[]{"#f39c7a","#f7c66b","#8fc7b5","#f08aa0","#b8a0d6"}; String cc=row==0?a2(cs[(i+2)%5],0.62):cs[i%5];
          g.begin(); g.re(x,base-h,w-4,h+120); g.fi(cc); g.begin(); g.re(x-6,base-h-16,w+8,22); g.fi(row==0?"#fff3df99":"#fff3df");
          for(int k=0;k*34<w-20;k++){ g.begin(); g.circ(x+16+k*34,base-h-22,9); g.fi(row==0?"#fff3df99":"#fff3df"); }
          int nc=w>230?3:2; for(int r=0;r<(int)((h-60)/120);r++) for(int c=0;c<nc;c++){ double wx=x+w*(c+0.5)/nc; double wy=base-h+118+r*120; arch(g,wx,wy,44,84,5); g.fi(row==0?"#7a3c5a77":(rnd(i*9+r*3+c)>0.4?"#7a2c4a":"#ffe39a")); arch(g,wx,wy,44,84,5); g.st("#fff3df",4); if(row==1){ g.begin(); g.re(wx-34,wy,68,8); g.fi("#fff3df"); g.begin(); for(int m=-2;m<=2;m++){ g.mv(wx+m*12,wy); g.ln(wx+m*12,wy-24); } g.st("#1f8a80",3); } }
          x=x+w; i=i+1; }
      }
      g.end("town"+row+P[0],W,1920); g.restore(); }
  }
  static void sign(G g,String[] P){
    if(g.lay("sign"+P[0],1080,1920)){
      g.begin(); g.rr(76,250,928,840,56); g.fi("#00000022"); g.begin(); g.rr(70,236,940,840,56); g.fi(P[2]); g.begin(); g.rr(84,250,912,812,46); g.fi("#ffd34a"); g.begin(); g.rr(96,262,888,788,40); g.fi(P[0]);
      g.begin(); g.rr(136,302,808,708,28); g.lin(0,302,0,1010,"#fffaf0,"+P[4]); g.fg(); g.st("#ffd34a",7);
      for(int i=0;i<13;i++){ double x=150+i*65; g.begin(); g.circ(x,282,12); g.circ(x,1030,12); g.fi(i%2==0?"#ffd34a":"#ff7aa5"); } for(int i=0;i<10;i++){ double y=346+i*69; g.begin(); g.circ(116,y,12); g.circ(964,y,12); g.fi(i%2==0?"#ffd34a":"#ff7aa5"); }
      for(int k=0;k<4;k++){ double x=k%2==0?116:964; double y=k<2?282:1030; rosette(g,x,y,62,"#ff5f93","#ffe27a"); for(int j=0;j<3;j++){ g.save(); g.tr(x,y); g.rot((k==0?2.35:(k==1?3.93:(k==2?0.78:5.5)))+(j-1)*0.55); g.tr(0,-52); petal(g,0,62,17); g.fi("#2ba37a"); g.restore(); } }
    }
    g.end("sign"+P[0],1080,1920);
  }
  static void rickshaw(G g,double t,D d,String[] P){
    if(g.lay("day"+P[0],1080,1920)){ g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1400,"#ff8f7a,#ffb48a,#ffe0ae"); g.fg(); }
    g.end("day"+P[0],1080,1920);
    g.save(); g.tr(540,900); g.rot(t*0.05); for(int i=0;i<18;i++){ g.begin(); g.mv(0,0); g.ln(Math.cos(i*TW/18)*1500,Math.sin(i*TW/18)*1500); g.ln(Math.cos((i+0.5)*TW/18)*1500,Math.sin((i+0.5)*TW/18)*1500); g.close(); g.fi("#fff2c43d"); } g.restore();
    for(int i=0;i<3;i++){ double x=(i*470+t*16)%1400-160; g.begin(); g.el(x,150+i*46,90,30); g.el(x+50,128+i*46,60,36); g.el(x-46,136+i*46,46,26); g.fi("#ffffffb0"); }
    town(g,t*46,0,P); town(g,t*110,1,P);
    g.begin(); g.re(0,1566,1080,354); g.lin(0,1566,0,1920,"#7a5a78,#4d3654"); g.fg(); g.begin(); g.re(0,1548,1080,26); g.fi("#f6dcb8"); for(int i=0;i<16;i++){ g.begin(); g.re((i*90-t*190%90),1548,45,26); g.fi(P[2]); }
    for(int i=0;i<6;i++){ g.begin(); g.rr(i*260-t*190%260-60,1826,140,15,7); g.fi("#ffe7b0b0"); }
    // ঝুলন্ত পতাকা
    for(int r=0;r<2;r++) for(int i=0;i<14;i++){ double k=i/13.0; double x=-20+k*1120; double y=(r==0?28:92)+(r==0?100:70)*4*k*(1-k)*0.8; g.save(); g.tr(x,y); g.rot(Math.sin(t*3+i)*0.18); g.begin(); g.mv(-30,0); g.ln(30,0); g.ln(0,54); g.close(); g.fi((i+r)%3==0?P[2]:((i+r)%3==1?"#ffd34a":P[5])); g.restore(); }
    double rx=mix(-620,490,out(seg(t,0,3.6))); double bo=Math.abs(Math.sin(t*6.5))*5;
    g.begin(); g.el(rx+90,1748,520,26); g.fi("#2a163055"); g.save(); g.tr(rx,1622-bo); g.sc(1.04,1.04); rick(g,t,d,P); g.restore();
    double dr=back(seg(t,0.5,1.5)); g.save(); g.tr(0,(dr-1)*1200); g.begin(); g.mv(300,0); g.ln(300,240); g.mv(780,0); g.ln(780,240); g.st("#8a4a2a",9); sign(g,P);
    double v=vis(t,0.9,4.3,0.4); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,640,150,730,P[2],P[0]); orn(g,540,720,130,out(seg(t,1.3,2.2)),P[2]); fit(g,sub(d),"body",46,730,540,820,P[0]); g.restore(); }
    info(g,t,d,650,730,P[1],a2(P[0],0.95),P[2],P[0],P[2],4.3); g.restore();
  }

  // ---------- ৪. জামদানি ----------
  static void buti(G g,double s,String c,String c2){
    g.save(); g.sc(s,s); g.begin(); g.mv(0,-60); g.ln(14,-40); g.ln(0,-20); g.ln(-14,-40); g.close(); g.mv(0,60); g.ln(14,40); g.ln(0,20); g.ln(-14,40); g.close(); g.mv(-60,0); g.ln(-40,14); g.ln(-20,0); g.ln(-40,-14); g.close(); g.mv(60,0); g.ln(40,14); g.ln(20,0); g.ln(40,-14); g.close(); g.fi(c);
    g.begin(); g.mv(0,-14); g.ln(14,0); g.ln(0,14); g.ln(-14,0); g.close(); g.fi(c2); g.begin(); for(int i=0;i<4;i++){ double a=PI/4+i*PI/2; g.mv(Math.cos(a)*18,Math.sin(a)*18); g.ln(Math.cos(a)*50,Math.sin(a)*50); } g.st(c,5); g.restore();
  }
  static void paar(G g,double w,double h,String[] P){
    g.begin(); g.re(0,0,w,h); g.lin(0,0,w,0,P[1]+","+P[0]); g.fg(); g.begin(); g.re(w-12,0,6,h); g.re(12,0,5,h); g.fi(P[3]);
    int n=(int)(h/96); for(int i=0;i<=n;i++){ g.save(); g.tr(w*0.46,48+i*96); if(i%2==0) kolka(g,0,0,0.62,0,P[3],P[2]); else buti(g,0.6,P[3],P[2]); g.restore(); }
    g.begin(); for(int i=0;i<h/24;i++){ g.mv(w,i*24); g.ln(w+22,i*24+12); g.ln(w,i*24+24); } g.fi(P[3]);
  }
  static void jamdani(G g,double t,D d,String[] P){
    if(g.lay("weave"+P[0],1080,1920)){ g.begin(); g.re(0,0,1080,1920); g.lin(0,0,1080,1920,P[2]+","+P[2]+",#8f1048"); g.fg(); g.begin(); for(int i=0;i<240;i++){ g.mv(0,i*8); g.ln(1080,i*8); } g.st("#ffffff12",2); g.begin(); for(int i=0;i<135;i++){ g.mv(i*8,0); g.ln(i*8,1920); } g.st("#00000014",2); }
    g.end("weave"+P[0],1080,1920);
    for(int j=0;j<14;j++) for(int i=0;i<7;i++){ double k=back(seg(t,0.2+(i+j)*0.11,0.9+(i+j)*0.11)); if(k>0){ double x=i*180+(j%2)*90; double y=70+j*140; g.save(); g.tr(x-60*k,y-60*k); g.sc(k,k); if(g.lay("buti"+P[0],120,120)){ g.tr(60,60); buti(g,0.92,P[3],"#ffffff"); } g.end("buti"+P[0],120,120); g.restore(); } }
    // কাপড়ের ঢেউ
    for(int i=0;i<5;i++){ double x=i*300-150+Math.sin(t*0.6+i)*60; g.begin(); g.re(x,0,240,1920); g.lin(x,0,x+240,0,"#ffffff00,#ffffff1c,#00000018,#00000000"); g.fg(); }
    double s=out(seg(t,0.4,2.0)); for(int k=0;k<2;k++){ g.save(); if(k==1){ g.tr(1080,0); g.sc(-1,1); } g.tr(-150*(1-s),0); if(g.lay("paar"+P[0],150,1920)) paar(g,124,1920,P); g.end("paar"+P[0],150,1920); g.restore(); }
    double o=out(seg(t,1.4,2.8)); if(o>0){ double hh=1240*o; double y=960-hh/2; g.save(); g.begin(); g.rr(170,y+16,740,hh,30); g.fi("#3a061c44"); g.begin(); g.rr(170,y,740,hh,30); g.lin(0,y,0,y+hh,"#ffffff,"+P[4]); g.fg(); g.st(P[3],10); g.clip();
      g.begin(); g.rr(194,y+24,692,Math.max(10,hh-48),20); g.st(a2(P[2],0.8),3);
      g.save(); g.rot(0); mandala(g,540,960,520,seg(t,2,5),P[3],0.24); g.restore();
      for(int k=0;k<4;k++){ double cx=k%2==0?250:830; double cy=k<2?y+92:y+hh-92; kolka(g,cx,cy,0.8,k==0?2.4:(k==1?-2.4:(k==2?0.75:-0.75)),P[2],P[3]); }
      double v=vis(t,2.4,5.2,0.5); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,950,140,620,P[2],P[0]); orn(g,540,1025,130,out(seg(t,2.7,3.5)),P[2]); para(g,sub(d),"body",42,600,540,1115,58,P[0]); g.restore(); }
      info(g,t,d,965,610,P[1],a2(P[0],0.95),P[2],P[0],P[2],5.2); g.restore(); }
    // সোনালি সুতো
    double q=seg(t,0,2.4); if(q<1){ double yy=q*1920; for(int k=0;k<3;k++){ double x=540+Math.sin(q*24+k)*560; g.begin(); g.mv(0,yy-k*26); g.ln(x,yy-k*26); g.st(P[3],4); g.begin(); g.el(x,yy-k*26,46,11); g.fi("#fff3cf"); } }
    petals(g,t,8,P[3],"#ffffff",0.6*seg(t,3,5));
  }

  // ---------- ৫. জন্মদিন ----------
  static void balloon(G g,double x,double y,double s,String c,double t,double ph){
    g.save(); g.tr(x,y); g.rot(Math.sin(t*1.1+ph)*0.09); g.sc(s,s); g.begin(); g.mv(0,96); g.cb(-18,160,20,220,-6,300); g.st("#ffffff88",3);
    g.begin(); g.mv(0,92); g.cb(-60,60,-84,10,-84,-26); g.cb(-84,-120,84,-120,84,-26); g.cb(84,10,60,60,0,92); g.close(); g.rad(-28,-50,170,"#ffffffcc,"+c+","+c); g.fg(); g.begin(); g.mv(-11,104); g.ln(11,104); g.ln(0,88); g.close(); g.fi(c); g.begin(); g.el(-36,-52,13,24); g.fi("#ffffffaa"); g.restore();
  }
  static void confetti(G g,double t,int n,String[] P){
    for(int i=0;i<n;i++){ double y=(rnd(i+5)*2000+t*(130+rnd(i)*170))%2000-40; double x=rnd(i+40)*1080+Math.sin(t*2+i)*30; g.save(); g.tr(x,y); g.rot(t*3+i); g.sc(1,Math.cos(t*5+i)); g.begin(); if(i%3==0) g.circ(0,0,9); else g.re(-8,-13,16,26); g.fi(i%4==0?P[2]:(i%4==1?"#ffd34a":(i%4==2?"#5ee0c8":"#ffffff"))); g.restore(); }
  }
  static void cake(G g,double t,D d,String[] P){
    double[] w=new double[]{620,450,290}; String[] c=new String[]{"#ffb3cf","#fff3e2","#ff8fb8"}; double y=0;
    g.begin(); g.el(0,14,390,40); g.fi("#ffffff"); g.begin(); g.el(0,26,390,40); g.fi("#ffffff66");
    for(int i=0;i<3;i++){ double k=back(seg(t,0.5+i*0.4,1.2+i*0.4)); double h=170-i*14; double yy=y-(1-k)*900; if(k>0){ double hw=w[i]/2; double sq=1+0.06*Math.sin(seg(t,1.1+i*0.4,1.8+i*0.4)*PI*3)*(1-seg(t,1.1+i*0.4,1.8+i*0.4));
        g.save(); g.tr(0,yy); g.sc(1/sq,sq); g.begin(); g.mv(-hw,-h); g.ln(-hw,0); g.cb(-hw,34,hw,34,hw,0); g.ln(hw,-h); g.close(); g.lin(-hw,0,hw,0,c[i]+",#ffffff,"+c[i]); g.fg();
        g.begin(); g.el(0,-h,hw,28); g.fi(i==1?"#ffd0e0":"#fffaf3");
        int n=(int)(w[i]/62); g.begin(); g.mv(-hw,-h); for(int j=0;j<n;j++){ double dx=w[i]/n; double x=-hw+j*dx; double dp=30+rnd(i*9+j)*44; double cv=22*Math.sin((j+0.5)*PI/n); g.ln(x,-h+dp*0.5+cv); g.qd(x+dx/2,-h+dp+34+cv,x+dx,-h+dp*0.5+cv); } g.ln(hw,-h); g.cb(hw*0.6,-h+34,-hw*0.6,-h+34,-hw,-h); g.close(); g.fi(i==1?P[2]:"#fff7ea");
        for(int j=0;j<n+1;j++){ double u=j*1.0/n; g.begin(); g.circ(-hw+w[i]*u,8+24*Math.sin(u*PI),14); g.fi(j%2==0?"#ffd34a":"#ffffff"); }
        g.restore(); } y=y-(170-i*14)+6; }
    double kk=back(seg(t,2.0,2.7)); if(kk>0){ for(int i=-2;i<=2;i++){ g.save(); g.tr(i*50,y+10-Math.abs(i)*-3); g.sc(kk,kk); g.begin(); g.rr(-8,-86,16,86,6); g.fi(i%2==0?"#5ee0c8":"#ffd34a"); g.begin(); g.mv(-8,-66); g.ln(8,-76); g.mv(-8,-42); g.ln(8,-52); g.mv(-8,-18); g.ln(8,-28); g.st("#ffffff",5); if(t>2.7){ g.tr(0,-84); double f=1+0.14*Math.sin(t*12+i*2); g.add(true); g.rad(0,-20,90,"#ffcf6a88,#ff9a3a00"); g.begin(); g.circ(0,-20,90); g.fg(); g.add(false); g.sc(0.8,f*0.8); g.begin(); g.mv(0,0); g.cb(-18,-16,-10,-36,0,-58); g.cb(10,-36,18,-16,0,0); g.fi("#ff9a2e"); g.begin(); g.mv(0,-4); g.cb(-8,-14,-5,-22,0,-34); g.cb(5,-22,8,-14,0,-4); g.fi("#fff4bd"); } g.restore(); } }
  }
  static void jonmodin(G g,double t,D d,String[] P){
    if(g.lay("bd"+P[0],1080,1920)){ g.rad(540,760,1250,P[5]+","+P[0]+","+P[1]); g.begin(); g.re(0,0,1080,1920); g.fg(); g.begin(); g.el(540,1960,900,300); g.fi(a2(P[2],0.9)); }
    g.end("bd"+P[0],1080,1920);
    g.save(); g.tr(540,760); g.rot(t*0.06); for(int i=0;i<16;i++){ g.begin(); g.mv(0,0); g.ln(Math.cos(i*TW/16)*1500,Math.sin(i*TW/16)*1500); g.ln(Math.cos((i+0.5)*TW/16)*1500,Math.sin((i+0.5)*TW/16)*1500); g.close(); g.fi("#ffffff0f"); } g.restore();
    String[] bc=new String[]{"#ff5f93","#ffb52e","#38c9b0","#a77bf0","#ff7a59"};
    for(int i=0;i<12;i++){ double side=i%2==0?70+rnd(i)*120:890+rnd(i)*120; double sp=out(seg(t,0.2+i*0.16,3+i*0.16)); double y=mix(2200,180+(int)(i/2)*215,sp)+Math.sin(t*0.9+i)*16; balloon(g,side,y,0.86+rnd(i+4)*0.4,bc[i%5],t,i); }
    for(int i=0;i<15;i++){ double k=i/14.0; g.save(); g.tr(-10+k*1100,30+120*4*k*(1-k)*0.7); g.rot(Math.sin(t*3+i)*0.15); g.begin(); g.mv(-32,0); g.ln(32,0); g.ln(0,60); g.close(); g.fi(bc[i%5]); g.restore(); }
    g.save(); g.tr(540,1760); g.sc(0.92,0.92); cake(g,t,d,P); g.restore();
    for(int k=0;k<2;k++){ double q=back(seg(t,2.6+k*0.3,3.4+k*0.3)); if(q>0){ g.save(); g.tr(k==0?170:910,1520+(1-q)*700-Math.abs(Math.sin(t*4+k))*16); g.sc(0.78,0.78); person(g,k==0?"khoka":"khuki",t+k,0.5+0.5*Math.sin(t*2),d,2,true); g.restore(); } }
    confetti(g,t,46,P);
    double v=vis(t,0.7,4.2,0.5); if(v>0){ g.save(); g.al(v); double z=back(seg(t,0.7,1.5)); g.tr(540,620); g.sc(z,z); nameText(g,heading(d),0,0,158,860,"#ffffff",P[3]); fit(g,sub(d),"body",48,820,0,100,P[4]); g.restore(); }
    info(g,t,d,660,740,"#ffffff",a2("#fff3dc",0.95),"#ffffff",P[3],"#ffd34a",4.2);
  }

  // ---------- ৭. সোনার খাম ----------
  static void goldp(G g,double x0,double y0,double x1,double y1){ g.lin(x0,y0,x1,y1,"#8a6428,#f6e2ae,#c79a4b,#fff4d0,#b98a3c,#f0d596"); }
  static void velvet(G g,String[] P){
    if(g.lay("velvet"+P[0],1080,1920)){
      g.rad(540,860,1250,P[5]+","+P[0]+","+P[1]); g.begin(); g.re(0,0,1080,1920); g.fg();
      for(int j=0;j<9;j++) for(int i=0;i<6;i++){ g.save(); g.tr(i*216+(j%2)*108,j*230+20); g.al(0.13); g.sc(0.82,0.82); ring(g,8,14,60,18,P[3],"",0,1); for(int k=0;k<4;k++){ g.save(); g.rot(k*PI/2); kolka(g,0,-88,0.42,0,P[3],P[0]); g.restore(); } g.restore(); }
      g.rad(540,860,1200,"#00000000,#00000000,"+a2(P[1],0.95)); g.begin(); g.re(0,0,1080,1920); g.fg();
    }
    g.end("velvet"+P[0],1080,1920);
  }
  static void dust(G g,double t,int n){
    g.save(); g.add(true); for(int i=0;i<n;i++){ double x=rnd(i)*1080+Math.sin(t*0.5+i)*46; double y=1960-(rnd(i+60)*2000+t*(26+rnd(i+9)*60))%2000; double tw=0.35+0.65*Math.abs(Math.sin(t*2.2+i*1.7)); double z=3+rnd(i+5)*8; g.rad(x,y,z*3.2,a2("#ffe6a0",0.6*tw)+",#ffcf6a00"); g.begin(); g.circ(x,y,z*3.2); g.fg(); g.begin(); g.circ(x,y,z*0.34); g.fi(a2("#fffbe6",tw)); } g.restore();
  }
  static void seal(G g,double s,String[] P,int half,double op){
    g.save(); g.sc(s,s); g.al(op);
    if(half!=0){ g.begin(); if(half<0){ g.mv(-160,-160); g.ln(6,-160); g.ln(-14,-60); g.ln(16,-10); g.ln(-12,50); g.ln(8,160); g.ln(-160,160); } else { g.mv(160,-160); g.ln(6,-160); g.ln(-14,-60); g.ln(16,-10); g.ln(-12,50); g.ln(8,160); g.ln(160,160); } g.close(); g.clip(); }
    g.begin(); for(int i=0;i<13;i++) g.circ(Math.cos(i*TW/13)*82,Math.sin(i*TW/13)*82,25+rnd(i)*10); g.circ(0,0,92); g.rad(-30,-40,170,"#ff6fa8,"+P[2]+",#7d0f42"); g.fg();
    g.begin(); g.circ(0,0,74); g.st("#7d0f4299",6); g.begin(); g.circ(0,0,71); g.st("#ff9cc4aa",2.5);
    ring(g,10,16,62,15,"#ffb3d2","#8a1048",2,1); g.save(); g.rot(PI/10); ring(g,10,8,40,11,"#ffd9e8","",0,1); g.restore(); g.begin(); g.circ(0,0,10); g.fi("#8a1048"); g.restore();
  }
  static void envBack(G g,String[] P){ g.begin(); g.rr(-430,-280,860,560,26); g.lin(0,-280,0,280,P[1]+","+P[0]); g.fg(); g.begin(); g.rr(-404,-256,808,512,18); g.fi(a2(P[2],0.35)); for(int i=0;i<9;i++) for(int j=0;j<5;j++){ g.save(); g.tr(-360+i*90,-206+j*102); g.sc(0.26,0.26); ring(g,8,10,90,26,a2(P[3],0.5),"",0,1); g.restore(); } }
  static void envFront(G g,String[] P){
    g.begin(); g.mv(-430,-262); g.ln(0,60); g.ln(430,-262); g.ln(430,254); g.qd(430,280,404,280); g.ln(-404,280); g.qd(-430,280,-430,254); g.close(); g.lin(0,-262,0,280,"#fffdf6,"+P[4]+",#ead9bd"); g.fg();
    g.begin(); g.mv(-424,272); g.ln(-40,-14); g.qd(0,-42,40,-14); g.ln(424,272); g.st("#c9ab72",3);
    g.begin(); g.mv(-430,-262); g.ln(0,60); g.ln(430,-262); goldp(g,-430,-262,430,60); g.sg(9);
    g.begin(); g.mv(-430,-262); g.ln(-430,254); g.qd(-430,280,-404,280); g.ln(404,280); g.qd(430,280,430,254); g.ln(430,-262); goldp(g,-430,-280,430,280); g.sg(6);
  }
  static void kham(G g,double t,D d,String[] P){
    velvet(g,P); dust(g,t,40); mandala(g,540,860,780,seg(t,0,3),P[3],0.13);
    double inn=out(seg(t,0.1,1.3)); double op=ease(seg(t,1.9,2.9)); double up=ease(seg(t,2.7,3.9)); double full=ease(seg(t,3.5,4.7)); double sink=ease(seg(t,3.5,4.7)); double cy=980+(1-inn)*1300+sink*760+Math.sin(t*1.5)*8*(1-op); double z=mix(0.7,1.08,inn);
    g.save(); g.al(0.5*inn*(1-sink)); g.rad(540,1360,520,"#00000099,#00000000"); g.save(); g.tr(540,1330); g.sc(1,0.16); g.begin(); g.circ(0,0,520); g.rad(0,0,520,"#000000aa,#00000000"); g.fg(); g.restore(); g.restore();
    g.save(); g.tr(540,cy); g.rot((1-inn)*0.5); g.sc(z,z); envBack(g,P);
    if(op>=0.5){ g.save(); g.tr(0,-270); g.sc(1,-(op-0.5)*2); g.begin(); g.mv(-430,0); g.ln(-34,330); g.qd(0,356,34,330); g.ln(430,0); g.close(); g.lin(0,0,0,340,a2(P[2],1)+",#9c1450"); g.fg(); goldp(g,-430,0,430,340); g.sg(8); g.restore(); }
    g.restore();
    double cw=mix(720,860,full); double ch=mix(500,1330,full); double ccy=mix(cy,mix(cy-420,880,full),up);
    if(op>=0.5){
      g.save(); g.tr(540,ccy); g.begin(); g.rr(-cw/2+10,-ch/2+18,cw,ch,34); g.fi("#00000040"); g.begin(); g.rr(-cw/2,-ch/2,cw,ch,34); g.lin(0,-ch/2,0,ch/2,"#ffffff,"+P[4]+",#f8e8d4"); g.fg(); goldp(g,-cw/2,-ch/2,cw/2,ch/2); g.sg(10); g.begin(); g.rr(-cw/2+26,-ch/2+26,cw-52,ch-52,22); goldp(g,cw/2,-ch/2,-cw/2,ch/2); g.sg(3);
      if(full>0){ g.save(); g.al(full); g.begin(); g.rr(-cw/2,-ch/2,cw,ch,34); g.clip(); mandala(g,0,-40,520,seg(t,3.9,6),P[3],0.22);
        for(int k=0;k<4;k++){ g.save(); g.tr(k%2==0?-cw/2+26:cw/2-26,k<2?-ch/2+26:ch/2-26); double q=out(seg(t,4.0+k*0.12,5.2+k*0.12)); g.sc((k%2==0?1:-1)*q,(k<2?1:-1)*q); for(int i=0;i<5;i++){ g.save(); g.rot(PI/2+i*PI/8+0.0); g.tr(0,0); petal(g,26,190-Math.abs(i-2)*26,26); g.fi(i%2==0?a2(P[2],0.9):a2(P[0],0.9)); g.restore(); } for(int i=0;i<4;i++){ g.begin(); g.circ(Math.cos(PI/16+i*PI/8+0.12)*196,Math.sin(PI/16+i*PI/8+0.12)*196,9); g.fi(P[3]); } g.begin(); g.circ(0,0,30); g.fi(P[3]); g.restore(); }
        double sh=(t*0.22)%1.6-0.3; g.save(); g.rot(0.35); g.begin(); g.re(-900+sh*1800,-1200,150,2400); g.lin(-900+sh*1800,0,-750+sh*1800,0,"#ffffff00,#ffffff70,#ffffff00"); g.fg(); g.restore(); g.restore(); }
      g.restore(); }
    g.save(); g.tr(540,cy); g.rot((1-inn)*0.5); g.sc(z,z); envFront(g,P);
    if(op<0.5){ g.save(); g.tr(0,-270); g.sc(1,1-op*2); g.begin(); g.mv(-430,0); g.ln(-34,330); g.qd(0,356,34,330); g.ln(430,0); g.close(); g.lin(0,0,0,340,"#fffaf0,"+P[4]+",#e2cda8"); g.fg(); goldp(g,-430,0,430,340); g.sg(8); g.restore(); }
    double cr=seg(t,1.5,2.4); double pr=1+0.05*Math.sin(t*6)*(1-seg(t,1.2,1.5)); if(cr<1){ if(cr<=0){ g.save(); g.tr(0,66); seal(g,pr,P,0,1); g.restore(); } else for(int k=-1;k<=1;k=k+2){ g.save(); g.tr(k*cr*150,66+cr*cr*420); g.rot(k*cr*0.9); seal(g,1,P,k,1-cr*cr); g.restore(); } }
    g.restore();
    double v=vis(t,0.5,2.7,0.5); if(v>0){ g.save(); g.al(v); g.tr(0,(1-out(seg(t,0.5,1.4)))*-40); nameText(g,heading(d),540,400,138,900,"#fff6da",P[3]); orn(g,540,470,150,out(seg(t,0.8,1.8)),P[3]); fit(g,sub(d),"body",44,900,540,548,P[4]); g.restore(); }
    if(full>0) info(g,t,d,870,720,P[1],a2(P[0],0.95),P[2],P[0],P[2],4.6);
    petals(g,t,9,P[2],"#ffc2da",0.75*full);
  }

  // ---------- ৮. ময়ূর মহল ----------
  static void pakha(G g,String key,double L){
    if(g.lay(key,170,L)){
      g.tr(85,L); g.begin(); g.mv(0,0); g.qd(5,-L*0.5,0,-L+70); g.st("#d9c06a",4.5);
      for(int i=0;i<30;i++){ double y=-L*0.30-i*(L*0.58)/30; double w=26+i*1.35; g.begin(); g.mv(0,y); g.qd(-w*0.7,y-8,-w,y-36); g.mv(0,y); g.qd(w*0.7,y-8,w,y-36); g.st(i%3==0?"#7fd6a0":(i%3==1?"#2f9f86":"#1b7f7c"),3.4); }
      g.tr(0,-L+92);
      g.begin(); g.mv(0,74); g.cb(-84,40,-80,-70,0,-88); g.cb(80,-70,84,40,0,74); g.close(); g.lin(0,-88,0,74,"#b9d65a,#3fae6d,#1c7c6c"); g.fg();
      g.begin(); g.mv(0,58); g.cb(-60,30,-58,-50,0,-64); g.cb(58,-50,60,30,0,58); g.close(); g.lin(0,-64,0,58,"#f3cf6b,#c98a2e"); g.fg();
      g.begin(); g.mv(0,46); g.cb(-44,24,-42,-36,0,-46); g.cb(42,-36,44,24,0,46); g.close(); g.fi("#19b3b8");
      g.begin(); g.mv(0,38); g.cb(-30,18,-28,-18,-8,-26); g.qd(0,-14,8,-26); g.cb(28,-18,30,18,0,38); g.close(); g.lin(0,-26,0,38,"#2b2a86,#14134a"); g.fg(); g.begin(); g.el(-9,4,5,8); g.fi("#ffffff55");
    }
    g.end(key,170,L);
  }
  static void moyur(G g,double t,D d,String[] P){
    if(g.lay("mbg"+P[0],1080,1920)){ g.rad(540,1180,1500,P[5]+","+P[0]+","+P[1]+","+P[1]); g.begin(); g.re(0,0,1080,1920); g.fg(); for(int i=0;i<90;i++){ g.begin(); g.circ(rnd(i)*1080,rnd(i+80)*1000,1+rnd(i+4)*2.2); g.fi(a2("#fff3cf",0.2+rnd(i+7)*0.5)); } g.begin(); g.el(540,1930,960,190); g.lin(0,1740,0,1920,"#1c6b52,#0a332d"); g.fg(); }
    g.end("mbg"+P[0],1080,1920);
    double[] L=new double[]{1530,1330,1120}; int[] n=new int[]{17,15,13};
    for(int k=0;k<3;k++) for(int i=0;i<n[k];i++){ double u=i*1.0/(n[k]-1); double c=Math.abs(u-0.5)*2; double q=out(seg(t,0.35+k*0.16+c*0.7,1.8+k*0.16+c*0.9)); if(q>0){ double a=mix(-1.42,1.42,u)*q+Math.sin(t*1.3+u*7+k)*0.012; g.save(); g.tr(540,1560); g.rot(a); double z=0.55+0.45*q; g.sc(z,z); g.al(c1(q*2)); g.tr(-85,-L[k]); pakha(g,"pakh"+k,L[k]); g.restore(); } }
    dust(g,t,34);
    // লেখার খিলান
    double o=back(seg(t,2.0,3.2)); if(o>0){ g.save(); g.tr(540,1300); g.sc(o,o); g.tr(-540,-1300); if(g.lay("marc"+P[0],1080,1920)){ arch(g,540,1256,732,968,9); g.fi("#00000055"); arch(g,540,1236,712,948,9); g.lin(0,250,0,1236,"#ffffff,"+P[4]+",#f6e6d2"); g.fg(); goldp(g,140,200,940,1310); g.sg(16); arch(g,540,1212,660,892,9); goldp(g,940,200,140,1310); g.sg(4); }
      g.end("marc"+P[0],1080,1920); g.save(); arch(g,540,1236,712,948,9); g.clip(); mandala(g,540,770,380,seg(t,2.8,5),P[3],0.22); g.restore(); g.restore(); }
    // ময়ূর
    double b=out(seg(t,0.1,1.1)); double nk=Math.sin(t*1.4)*0.05; g.save(); g.tr(540,1706+(1-b)*500); g.sc(0.98,0.98);
    for(int k=-1;k<=1;k=k+2){ g.begin(); g.mv(k*24,40); g.ln(k*28,122); g.mv(k*28,122); g.ln(k*62,136); g.mv(k*28,122); g.ln(k*4,138); g.st("#c98a4a",9); }
    g.begin(); g.mv(0,-270); g.cb(-60,-200,-132,-110,-104,-10); g.cb(-84,62,84,62,104,-10); g.cb(132,-110,60,-200,0,-270); g.close(); g.lin(-120,-200,120,60,"#1fa7c4,#1657a8,#1c2f86"); g.fg();
    for(int j=0;j<5;j++) for(int i=0;i<5-(j%2);i++){ double x=(i-(4-(j%2))/2.0)*36; double y=-116+j*32; g.begin(); g.mv(x-17,y); g.qd(x,y+26,x+17,y); g.st("#6fe0e6aa",4); }
    g.save(); g.tr(0,-200); g.rot(nk); g.begin(); g.mv(-46,30); g.cb(-34,-60,-40,-120,-34,-160); g.cb(-30,-214,30,-214,34,-160); g.cb(40,-120,34,-60,46,30); g.close(); g.lin(-40,0,40,0,"#1a86c0,#27b6cf,#1450a0"); g.fg();
    for(int i=0;i<7;i++){ double a=(i-3)*0.24; g.save(); g.tr(0,-198); g.rot(a); g.begin(); g.mv(0,0); g.ln(0,-66); g.st("#1b6fb0",3.5); g.begin(); g.circ(0,-72,9); g.fi("#27c4cf"); g.begin(); g.circ(0,-72,4); g.fi("#f3cf6b"); g.restore(); }
    for(int k=-1;k<=1;k=k+2){ g.begin(); g.el(k*17,-160,12,15); g.fi("#ffffff"); double bk=(t%4.1)<0.14?0.15:1; g.begin(); g.el(k*16,-158,7,9*bk); g.fi("#120c1c"); g.begin(); g.circ(k*16+2,-162,2.6); g.fi("#ffffff"); g.begin(); g.mv(k*6,-180); g.qd(k*18,-188,k*30,-176); g.st("#ffffff",4); }
    g.begin(); g.mv(-10,-146); g.ln(10,-146); g.ln(0,-118); g.close(); g.fi("#f3b23c"); g.begin(); g.mv(-44,6); g.qd(0,46,44,6); goldp(g,-44,0,44,40); g.sg(10); g.begin(); g.circ(0,32,13); g.fi(P[2]); g.restore(); g.restore();
    for(int i=0;i<4;i++) shapla(g,70+i*313,1868-(i%2)*34,0.86,t,i,P[2]); for(int i=0;i<3;i++) diya(g,235+i*305,1846,0.9,t,i*1.9);
    double v=vis(t,2.7,5.0,0.45); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,730,124,580,P[2],P[0]); orn(g,540,800,130,out(seg(t,3.0,3.8)),P[2]); fit(g,sub(d),"body",40,560,540,874,P[0]); g.restore(); }
    g.save(); g.tr(540,770); g.sc(0.88,0.88); g.tr(-540,-790); info(g,t,d,790,640,P[1],a2(P[0],0.95),P[2],P[0],P[2],5.0); g.restore();
  }

  // ---------- ৯. মেহেদি রাত ----------
  /** হাতের তালু; p = মেহেদি কতটা আঁকা হয়েছে */
  static void palm(G g,D d,double p,String gold){
    String S=skinc(d.skin); String SD=skind(d.skin); String M="#7d2410"; double[] fl=new double[]{205,250,238,180};
    g.begin(); g.rr(-78,60,156,560,46); g.lin(-78,0,78,0,S+","+S+","+SD); g.fg();
    g.save(); g.tr(92,46); g.rot(0.72); g.begin(); g.rr(-30,-186,60,240,30); g.lin(-30,0,30,0,S+","+SD); g.fg(); g.restore();
    for(int i=0;i<4;i++){ g.save(); g.tr(-81+i*54,-78); g.rot((i-1.5)*0.075); g.begin(); g.rr(-25,-fl[i],50,fl[i]+90,25); g.lin(-25,0,25,0,S+","+S+","+SD); g.fg(); g.restore(); }
    g.begin(); g.rr(-112,-120,224,262,86); g.lin(-112,0,112,0,S+","+S+","+SD); g.fg();
    for(int i=0;i<3;i++){ g.begin(); g.mv(-54+i*54,-84); g.ln(-54+i*54,-120); g.st(a2(SD,0.9),4); }
    mandala(g,0,8,98,p,M,1); g.begin(); g.circ(0,8,16*c1(p*2)); g.fi(M);
    for(int i=0;i<4;i++){ double q=c1(p*2.2-0.5-i*0.16); if(q>0){ g.save(); g.tr(-81+i*54,-78); g.rot((i-1.5)*0.075); g.al(q); g.begin(); g.rr(-24,-fl[i]+1,48,58,24); g.fi(M); g.begin(); g.re(-24,-fl[i]+40,48,9); g.re(-24,-fl[i]+66,48,6); g.fi(M); for(int k=0;k<3;k++){ g.begin(); g.mv(0,-fl[i]+84+k*28); g.ln(12,-fl[i]+96+k*28); g.ln(0,-fl[i]+108+k*28); g.ln(-12,-fl[i]+96+k*28); g.close(); g.fi(M); } g.restore(); } }
    double w=c1(p*2.2-1); if(w>0){ g.save(); g.al(w); g.begin(); g.re(-78,176,156,12); g.re(-78,300,156,12); g.fi(M); for(int i=0;i<4;i++) kolka(g,-57+i*38,244,0.5,i%2==0?0.2:-0.2,M,S); for(int i=0;i<7;i++){ g.begin(); g.circ(-66+i*22,328,6); g.fi(M); } for(int i=0;i<2;i++){ g.begin(); g.rr(-88,372+i*44,176,30,15); goldp(g,-88,0,88,0); g.fg(); for(int k=0;k<6;k++){ g.begin(); g.circ(-66+k*26,387+i*44,6); g.fi(i==0?"#c4143f":"#1c7c6c"); } } g.restore(); }
  }
  static void mehedi(G g,double t,D d,String[] P){
    if(g.lay("mhd"+P[0],1080,1920)){ g.rad(540,800,1300,"#8a9a2c,#4b661c,#1f3310"); g.begin(); g.re(0,0,1080,1920); g.fg(); for(int j=0;j<12;j++) for(int i=0;i<7;i++){ g.save(); g.tr(i*180+(j%2)*90,j*170+20); g.al(0.16); g.sc(0.4,0.4); ring(g,8,14,96,26,"#f6d56a","",0,1); g.restore(); } g.rad(540,800,1250,"#00000000,#00000000,#0d1a06cc"); g.begin(); g.re(0,0,1080,1920); g.fg(); }
    g.end("mhd"+P[0],1080,1920); dust(g,t,26);
    for(int i=0;i<7;i++) mala(g,60+i*160,0,i%2==0?300:190,24,t,i*0.8,i%2); toran(g,0,1080,10,40,26,t,0);
    double inn=out(seg(t,0,1.1)); double dn=ease(seg(t,3.6,4.8)); double p=seg(t,0.8,3.6);
    for(int k=-1;k<=1;k=k+2){ g.save(); g.tr(mix(540+k*210,540+k*395,dn),mix(1180,1640,dn)+(1-inn)*900+Math.sin(t*1.3+k)*8); g.rot(k*mix(0.06,-0.20,dn)); g.sc(-k*mix(1.38,1.12,dn),mix(1.38,1.12,dn)); palm(g,d,p,P[3]); g.restore(); }
    double v=vis(t,0.4,3.8,0.5); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,540,150,940,"#fff6da","#f6d56a"); fit(g,sub(d),"body",46,900,540,622,"#fdf4d8"); g.restore(); }
    double o=back(seg(t,3.9,4.9)); if(o>0){ g.save(); g.tr(540,790); g.sc(o,o); g.tr(-540,-790); g.begin(); g.rr(148,352,784,1000,392); g.fi("#00000044"); g.begin(); g.rr(150,336,780,1000,390); g.lin(0,336,0,1336,"#fffdf2,#fbf0cf"); g.fg(); goldp(g,150,336,930,1336); g.sg(12); g.begin(); g.rr(176,362,728,948,364); g.st("#7d241066",3); mandala(g,540,836,350,seg(t,4.4,6.4),"#c98a2e",0.18); g.restore();
      g.save(); g.tr(540,836); g.sc(0.84,0.84); g.tr(-540,-836); info(g,t,d,836,700,"#3a2208","#6a4418","#b5341a","#5c1608","#8a6a10",4.7); g.restore(); }
    petals(g,t,12,"#ffb52e","#ff7a2e",0.8);
  }

  // ---------- ১০. ছাদনাতলা ----------
  static void projapoti(G g,double x,double y,double s,double t,double a){
    double f=0.35+0.65*Math.abs(Math.sin(t*5)); g.save(); g.tr(x,y); g.rot(a); g.sc(s,s);
    for(int k=-1;k<=1;k=k+2){ g.save(); g.sc(k*f,1); g.begin(); g.mv(4,-6); g.cb(40,-120,170,-130,150,-40); g.cb(140,6,60,14,4,4); g.close(); g.lin(0,-100,150,0,"#ffcf4a,#ff7a2e,#d3263a"); g.fg(); g.st("#7a1020",5); g.begin(); g.mv(4,4); g.cb(60,10,120,40,96,92); g.cb(70,130,20,80,4,14); g.close(); g.lin(0,0,90,100,"#ffe9a0,#ef5d8f"); g.fg(); g.st("#7a1020",5); g.begin(); g.circ(104,-66,17); g.fi("#ffffff"); g.begin(); g.circ(104,-66,9); g.fi("#7a1020"); g.begin(); g.circ(62,62,12); g.fi("#ffffff"); g.restore(); }
    g.begin(); g.el(0,6,9,48); g.fi("#4a1420"); g.begin(); g.mv(-2,-38); g.qd(-14,-74,-34,-84); g.mv(2,-38); g.qd(14,-74,34,-84); g.st("#4a1420",4); g.begin(); g.circ(-34,-84,5); g.circ(34,-84,5); g.fi("#4a1420"); g.restore();
  }
  static void kolosh(G g,double x,double y,double s){
    g.save(); g.tr(x,y); g.sc(s,s); for(int i=0;i<5;i++){ g.save(); g.tr(0,-150); g.rot((i-2)*0.55); petal(g,0,130,30); g.lin(0,0,0,-130,"#1c6b3a,#5fb04c"); g.fg(); g.restore(); }
    g.begin(); g.circ(0,-178,46); g.lin(0,-224,0,-132,"#8fbf4a,#3f7a2c"); g.fg(); g.begin(); g.mv(-9,-222); g.ln(0,-250); g.ln(9,-222); g.fi("#6b4a24"); g.begin(); g.circ(0,-176,11); g.fi("#d3263a");
    g.begin(); g.mv(-56,-142); g.ln(56,-142); g.cb(46,-120,120,-100,112,-40); g.cb(106,20,50,30,0,30); g.cb(-50,30,-106,20,-112,-40); g.cb(-120,-100,-46,-120,-56,-142); g.close(); g.lin(-112,0,112,0,"#a8622a,#f3bf6a,#a8622a"); g.fg(); g.begin(); g.rr(-66,-152,132,18,9); g.fi("#f6d08a");
    rosette(g,0,-58,40,"#d3263a","#ffe9b0"); for(int i=0;i<9;i++){ g.begin(); g.circ(-80+i*20,2-Math.abs(i-4)*3,5); g.fi("#fff6e2"); } g.restore();
  }
  static void agni(G g,double x,double y,double s,double t){
    g.save(); g.tr(x,y); g.sc(s,s); g.add(true); g.rad(0,-90,330,"#ffb84a88,#ff7a2030,#ff7a2000"); g.begin(); g.circ(0,-90,330); g.fg(); g.add(false);
    for(int i=0;i<7;i++){ double h=150+rnd(i)*120+Math.sin(t*(7+i)+i*2)*34; double u=(i-3)*30; double sw=Math.sin(t*5+i)*16; g.begin(); g.mv(u-32,0); g.cb(u-42,-h*0.4,u-6+sw,-h*0.6,u+sw,-h); g.cb(u+12+sw,-h*0.6,u+42,-h*0.4,u+32,0); g.close(); g.lin(0,0,0,-h,i%2==0?"#fff0a8,#ffb02e,#ff5a1f00":"#ffd35a,#ff7a1f,#e0301f00"); g.fg(); }
    g.begin(); g.mv(-150,-8); g.ln(150,-8); g.ln(120,74); g.ln(-120,74); g.close(); g.lin(0,-8,0,74,"#c4552e,#7a2a18"); g.fg(); g.begin(); g.rr(-166,-20,332,24,8); g.fi("#e08a4a"); for(int i=0;i<7;i++){ g.begin(); g.mv(-108+i*36,18); g.ln(-94+i*36,36); g.ln(-108+i*36,54); g.ln(-122+i*36,36); g.close(); g.fi("#fff2dc"); }
    for(int i=0;i<12;i++){ double q=(t*0.5+rnd(i))%1; g.begin(); g.circ((rnd(i+9)-0.5)*170+Math.sin(t*3+i)*20,-120-q*420,4*(1-q)+1); g.fi(a2("#ffd36a",1-q)); } g.restore();
  }
  static void mondop(G g,double t,D d,String[] P){
    if(g.lay("mnd"+P[0],1080,1920)){ g.rad(540,900,1350,"#b3243f,#7d1128,#3f0615"); g.begin(); g.re(0,0,1080,1920); g.fg(); for(int j=0;j<11;j++) for(int i=0;i<7;i++){ g.save(); g.tr(i*180+(j%2)*90,j*170+300); g.al(0.13); buti(g,0.7,"#f0cf8e","#ffffff"); g.restore(); }
      g.begin(); g.re(0,1640,1080,280); g.lin(0,1640,0,1920,"#8a2a1c,#4a120c"); g.fg(); g.save(); g.tr(540,1800); g.sc(1,0.26); ring(g,18,170,500,52,"#fff6e2dd","",0,1); ring(g,10,30,160,34,"#ffe0b8","",0,1); g.begin(); g.circ(0,0,520); g.st("#fff6e2",9); g.restore();
      for(int k=0;k<2;k++){ g.save(); if(k==1){ g.tr(1080,0); g.sc(-1,1); } g.begin(); g.re(26,230,86,1470); g.lin(26,0,112,0,"#d8c98a,#fff6d8,#b99f58"); g.fg(); for(int i=0;i<16;i++){ g.begin(); g.mv(26,260+i*92); g.ln(112,300+i*92); g.st("#c4143f",14); g.begin(); g.mv(26,290+i*92); g.ln(112,330+i*92); g.st("#f6d08a",4); } g.begin(); g.rr(6,1670,126,60,12); g.fi("#f0cf8e");
        for(int i=0;i<4;i++){ g.save(); g.tr(124,420); g.rot(0.35+i*0.42); petal(g,10,330-i*24,46); g.lin(0,0,0,-330,"#1f6b34,#7cc05a"); g.fg(); g.restore(); } g.restore(); }
      g.begin(); g.mv(0,0); g.ln(1080,0); g.ln(1080,210); for(int i=0;i<6;i++) g.qd(1080-i*180-90,340,1080-(i+1)*180,210); g.close(); g.lin(0,0,0,300,"#d3263a,#8d0c2f"); g.fg(); goldp(g,0,0,1080,300); g.sg(12); for(int i=0;i<6;i++) rosette(g,90+i*180,170,44,"#f0cf8e","#fff6e2"); }
    g.end("mnd"+P[0],1080,1920);
    for(int i=0;i<7;i++) mala(g,i*180,196,i%2==0?250:150,22,t,i,0); mala(g,70,300,900,26,t,2,0); mala(g,1010,300,900,26,t,3,0);
    double o=back(seg(t,2.3,3.3)); if(o>0){ g.save(); g.tr(540,1420); g.sc(o,o); g.tr(-540,-1420); if(g.lay("mpan"+P[0],1080,1920)){ arch(g,540,1440,704,1010,9); g.fi("#00000055"); arch(g,540,1424,690,1000,9); g.lin(0,420,0,1424,"#fffdf6,#fff1dc"); g.fg(); goldp(g,190,420,890,1424); g.sg(14); arch(g,540,1402,640,944,9); g.st("#c4143f88",4); } g.end("mpan"+P[0],1080,1920); mandala(g,540,950,300,seg(t,3,5),"#c4143f",0.12); g.restore(); }
    kolosh(g,196,1770,0.92); kolosh(g,884,1770,0.92); agni(g,540,1716,0.92,t); for(int i=0;i<2;i++) diya(g,350+i*380,1822,1,t,i*2);
    double v=vis(t,0.3,2.6,0.5); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,800,176,900,"#ffffff","#f6d08a"); fit(g,sub(d),"body",46,880,540,890,"#fff1dc"); g.restore(); }
    double q=ease(seg(t,0.3,3.0)); projapoti(g,mix(-120,540,q)+Math.sin(t*2.1)*(1-q)*170,mix(1500,470,q)+Math.cos(t*2.7)*(1-q)*120,mix(1.5,0.86,q),q<1?t*1.7:t*0.5,Math.sin(t*2)*0.15*(1.2-q));
    if(o>0){ g.save(); g.tr(540,960); g.sc(0.86,0.86); g.tr(-540,-960); info(g,t,d,985,640,"#4a0f1c","#7a3a3a","#c4143f","#7d1128","#b0641c",4.0); g.restore(); }
    petals(g,t,14,"#ff4f6f","#ffd36a",0.8);
  }

  // ---------- ১১. চাঁদের রাত ----------
  static void dome(G g,double x,double y,double w,double h,String c,String gold){ g.begin(); g.mv(x-w/2,y); g.cb(x-w*0.72,y-h*0.55,x-w*0.16,y-h*0.72,x,y-h); g.cb(x+w*0.16,y-h*0.72,x+w*0.72,y-h*0.55,x+w/2,y); g.close(); g.fi(c); g.begin(); g.mv(x,y-h+4); g.ln(x,y-h-34); g.st(gold,5); g.begin(); g.circ(x,y-h-46,13); g.fi(gold); }
  static void chand(G g,double t,D d,String[] P){
    if(g.lay("cnd"+P[0],1080,1920)){ g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,P[1]+","+P[0]+","+P[5]+",#f3c98a"); g.fg(); for(int i=0;i<150;i++){ g.begin(); g.circ(rnd(i)*1080,rnd(i+300)*1300,1+rnd(i+5)*2.6); g.fi(a2("#fff7d8",0.25+rnd(i+8)*0.6)); } } g.end("cnd"+P[0],1080,1920);
    for(int i=0;i<9;i++){ double tw=Math.abs(Math.sin(t*1.3+i*1.9)); double x=90+rnd(i+31)*900; double y=80+rnd(i+77)*900; g.save(); g.tr(x,y); g.rot(PI/4); g.sc(tw,tw); for(int k=0;k<4;k++){ g.rot(PI/2); petal(g,0,34,7); g.fi("#fff3c0"); } g.restore(); }
    double r=ease(seg(t,0.2,2.6)); double top=ease(seg(t,3.6,4.8)); double my=mix(1500,mix(640,330,top),r); double R=mix(330,190,top); g.save(); g.add(true); g.rad(540,my,R*2.3,"#ffeeb077,#ffd87a22,#ffd87a00"); g.begin(); g.circ(540,my,R*2.3); g.fg(); g.add(false); g.restore();
    g.save(); g.tr(540,my); g.rot(-0.55+Math.sin(t*0.7)*0.04); g.begin(); g.mv(Math.cos(0.75)*R,Math.sin(0.75)*R); g.ar(0,0,R,0.75,TW-0.75); g.cb(-R*0.80,-R*0.80,-R*0.80,R*0.80,Math.cos(0.75)*R,Math.sin(0.75)*R); g.close(); g.lin(-R,-R,R,R,"#fffbe6,#ffe9a0,#e9b95a"); g.fg(); g.restore();
    double u=out(seg(t,0,1.4)); g.save(); g.tr(0,(1-u)*500);
    if(g.lay("msj"+P[0],1080,1920)){ String c=P[1]; for(int k=0;k<2;k++){ double x=k==0?96:984; g.begin(); g.re(x-30,1230,60,700); g.fi(c); g.begin(); g.rr(x-46,1330,92,24,8); g.rr(x-42,1520,84,20,8); g.fi(P[3]); dome(g,x,1232,78,110,c,P[3]); } dome(g,540,1594,430,350,c,P[3]); dome(g,270,1600,220,180,c,P[3]); dome(g,810,1600,220,180,c,P[3]); g.begin(); g.re(130,1590,820,340); g.fi(c); g.begin(); g.re(130,1590,820,10); g.fi(P[3]);
      for(int i=0;i<5;i++){ double w=i==2?170:104; double h=i==2?270:180; arch(g,220+i*160,1890,w,h,7); g.lin(0,1890-h,0,1890,"#ffe9a8,#ffb35a"); g.fg(); g.st(P[3],5); } g.begin(); g.re(0,1886,1080,40); g.fi(c); } g.end("msj"+P[0],1080,1920); g.restore();
    for(int i=0;i<4;i++) lantern(g,i<2?90+i*150:990-(i-2)*150,0,i%2==0?330:170,0.86,t,i*1.4,P[2],P[3]); dust(g,t,30);
    double v=vis(t,1.4,3.9,0.5); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,1096,140,940,"#ffffff","#ffe9a0"); fit(g,sub(d),"body",44,900,540,1166,"#fff3d6"); g.restore(); }
    info(g,t,d,930,860,"#ffffff",a2("#fff3d6",0.95),"#ffffff","#ffe9a0","#ffd36a",4.6);
  }

  // ---------- ১২. ফিতা কাটা ----------
  static void kechi(G g,double x,double y,double s,double op){
    g.save(); g.tr(x,y); g.sc(s,s); for(int k=-1;k<=1;k=k+2){ g.save(); g.rot(k*op); g.begin(); g.mv(-14,0); g.ln(-4,-230); g.qd(6,-252,12,-226); g.ln(14,0); g.close(); g.lin(-14,0,14,0,"#ffffff,#a8b8c4"); g.fg(); g.begin(); g.mv(0,0); g.ln(k*-26,110); g.st("#d9b45a",20); g.begin(); g.el(k*-44,164,42,58); g.st("#d9b45a",20); g.restore(); } g.begin(); g.circ(0,0,13); g.fi("#8a6428"); g.restore();
  }
  static void fita(G g,double t,D d,String[] P){
    double cut=seg(t,2.5,2.8); double op=ease(seg(t,3.0,4.6)); double full=ease(seg(t,3.7,4.9));
    g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,"#fffdf6,"+P[4]+",#ffe2b0"); g.fg(); g.save(); g.tr(540,820); g.rot(t*0.05); for(int i=0;i<18;i++){ g.begin(); g.mv(0,0); g.ln(Math.cos(i*TW/18)*1500,Math.sin(i*TW/18)*1500); g.ln(Math.cos((i+0.5)*TW/18)*1500,Math.sin((i+0.5)*TW/18)*1500); g.close(); g.fi(a2(P[3],0.2*op)); } g.restore();
    info(g,t,d,930,800,P[1],a2(P[0],0.95),P[2],P[0],P[2],4.6);
    // পর্দা
    if(op<1) for(int k=0;k<2;k++){ g.save(); if(k==1){ g.tr(1080,0); g.sc(-1,1); } double w=mix(552,70,op); for(int i=0;i<8;i++){ double x=i*w/8; g.begin(); g.mv(x,300); g.ln(x+w/8+1,300); g.qd(x+w/8+Math.sin(t*2+i)*4,1000,x+w/8+1,1760); g.ln(x,1760); g.close(); g.lin(x,0,x+w/8,0,"#7a1034,"+P[2]+",#8f1048"); g.fg(); } g.restore(); }
    else for(int k=0;k<2;k++){ g.begin(); g.re(k==0?0:1010,300,70,1460); g.lin(k==0?0:1010,0,k==0?70:1080,0,"#7a1034,"+P[2]+",#8f1048"); g.fg(); }
    // দোকানের ছাউনি আর নাম
    g.begin(); g.re(0,0,1080,250); g.lin(0,0,0,250,P[1]+","+P[0]); g.fg(); for(int i=0;i<9;i++){ g.begin(); g.mv(i*120,230); g.ln(i*120+120,230); g.ln(i*120+120,320); g.qd(i*120+60,390,i*120,320); g.close(); g.fi(i%2==0?P[2]:"#ffffff"); } g.begin(); g.rr(120,56,840,140,26); g.fi(P[4]); goldp(g,120,56,960,196); g.sg(8); fit(g,names(d),"name",84,780,540,152,P[2]); for(int i=0;i<13;i++){ double b=0.4+0.6*Math.abs(Math.sin(t*4+i*0.9)); g.begin(); g.circ(60+i*80,28,9); g.fi(a2("#ffd34a",b)); }
    g.begin(); g.re(0,1756,1080,164); g.lin(0,1756,0,1920,P[5]+","+P[1]); g.fg(); g.begin(); g.re(0,1756,1080,10); g.fi(P[3]);
    String[] bc=new String[]{P[2],"#ffb52e",P[5],"#ffffff","#ff7a59"}; for(int i=0;i<10;i++) balloon(g,(i%2==0?40:1040)+(rnd(i)-0.5)*120,1560-(i-i%2)/2*150+Math.sin(t*1.1+i)*12,0.62+rnd(i+3)*0.25,bc[i%5],t,i);
    // ফিতা
    double fall=ease(seg(t,2.7,3.7)); if(fall<1){ g.save(); g.al(1-fall*fall); for(int k=-1;k<=1;k=k+2){ g.save(); g.tr(540+k*560,1080); g.rot(-k*fall*1.1); g.begin(); g.mv(0,-34); g.qd(-k*280,-34+20*(1-cut)+Math.sin(t*3)*5,-k*560,-34); g.ln(-k*(cut>0?536:560),34); g.qd(-k*280,34+20*(1-cut)+Math.sin(t*3)*5,0,34); g.close(); g.lin(0,-34,0,34,"#ff5f7f,#c4143f,#8d0c2f"); g.fg(); g.restore(); }
      if(cut<=0) for(int k=-1;k<=1;k=k+2){ g.save(); g.tr(540,1080); g.sc(k,1); g.begin(); g.mv(0,0); g.cb(60,-150,230,-120,190,-10); g.cb(170,50,60,30,0,0); g.lin(0,-100,200,20,"#ff7a95,#c4143f"); g.fg(); g.begin(); g.mv(6,10); g.qd(70,120,60,230); g.ln(100,200); g.ln(120,240); g.qd(120,110,30,6); g.close(); g.fi("#b01038"); g.begin(); g.circ(0,0,34); g.fi("#ff5f7f"); g.restore(); } g.restore(); }
    double kin=out(seg(t,1.0,2.1))*(1-ease(seg(t,3.0,3.7))); if(kin>0) kechi(g,540,1300+(1-kin)*900,1.25,t<2.1?0.36+0.08*Math.sin(t*8):mix(0.36,0.02,cut));
    double v=vis(t,0.3,2.5,0.4); if(v>0){ g.save(); g.al(v); nameText(g,heading(d),540,640,170,900,"#ffffff",P[3]); fit(g,sub(d),"body",46,860,540,730,"#ffffff"); g.restore(); }
    if(t>2.7) confetti(g,t,54,P);
  }

  // ---------- ৬. কার্টুন গল্প ----------
  static String[] script(D d){
    String s=d.lines; if(len(s)==0) s=autoLines(d); return s.split("\n");
  }
  static String[] cast(){ return new String[]{"bor","kone","bor+kone","baba","ma","dada","dadi","bondhu","apa","khoka","khuki","mama"}; }
  static String autoLines(D d){
    String n=names(d); String when=day(d)+", "+dnum(d)+" "+month(d); boolean en=d.lang.equals("en");
    if(!couple(d)) return en?
      "khoka:Hey! Guess what? I have big news!\nkhuki:It is the big day of "+d.a+"!\ndada:I have started practising my dance already!\nkhuki:Save the date! "+when+", "+clock(d)+"\nkhoka:The place is "+d.venue+", "+d.area+"\ndadi:Bring your appetite, I am cooking!\nkhuki:If you miss it, we will be very sad!"
      :"khoka:এই যে, শুনছেন? একটা খুশির খবর আছে!\nkhuki:আমাদের "+poss(d.a)+" "+fest(d)+"!\ndada:আমি তো নাচের প্র্যাকটিস শুরু করে দিয়েছি!\nkhuki:তারিখটা লিখে রাখুন: "+when+", "+clock(d)+"\nkhoka:জায়গাটা হলো "+d.venue+", "+d.area+"\ndadi:পেট খালি রেখে আসবেন, আমি নিজে রান্না করছি!\nkhuki:না এলে কিন্তু আড়ি!";
    return en?
      "bor:Hello! I am "+d.a+". I have some big news!\nkone:And I am "+d.b+". Yes, we are getting married!\ndada:My grandson is getting married! I am already dancing!\nbor:Save the date: "+when+", "+clock(d)+"\nkone:The place is "+d.venue+", "+d.area+"\ndadi:Come hungry, the kacchi will be special!\nbor+kone:We will be waiting for you!"
      :"bor:এই যে, শুনছেন? আমি "+d.a+"। একটা সুখবর আছে!\nkone:আমি "+d.b+"। হ্যাঁ, আমাদের "+fest(d)+"!\ndada:নাতির বিয়ে বলে কথা! আমি তো নাচের প্র্যাকটিস শুরু করে দিয়েছি!\nbor:তারিখটা লিখে রাখুন: "+when+", "+clock(d)+"\nkone:জায়গা: "+d.venue+", "+d.area+"\ndadi:পেট খালি রেখে আসবেন, কাচ্চিটা কিন্তু স্পেশাল!\nbor+kone:আপনি না এলে কিন্তু খুব রাগ করব!";
  }
  static String whoName(String k){
    if(k.equals("bor")) return tr("বর"); if(k.equals("kone")) return tr("কনে"); if(k.equals("dada")) return tr("দাদু"); if(k.equals("dadi")) return tr("দাদি"); if(k.equals("khoka")) return tr("খোকা"); if(k.equals("khuki")) return tr("খুকি"); if(k.equals("bor+kone")) return tr("বর ও কনে"); if(k.equals("baba")) return tr("বাবা"); if(k.equals("ma")) return tr("মা"); if(k.equals("bondhu")) return tr("বন্ধু"); if(k.equals("apa")) return tr("আপা"); return tr("মামা");
  }
  /** রাফি -> রাফির, নুসরাত -> নুসরাতের */
  static String poss(String n){ n=n.trim(); if(len(n)==0) return n; String z=n.substring(len(n)-1); if("ািীুূৃেৈোৌ".indexOf(z)>=0) return n+"র"; return n+"ের"; }
  static String fest(D d){ if(d.type.equals("wedding")) return "বিয়ে"; if(d.type.equals("birthday")) return "জন্মদিন"; if(d.type.equals("eid")) return "ঈদের দাওয়াত"; return heading(d); }
  static double dur(D d){ return d.tpl.equals("cartoon")?script(d).length*SAY+4.0:DUR; }
  static void tree(G g,double x,double y,double s,double t,double ph){
    g.save(); g.tr(x,y); g.sc(s,s); g.begin(); g.mv(-24,0); g.cb(-12,-120,-20,-200,0,-260); g.cb(16,-200,14,-120,28,0); g.close(); g.fi("#6b3f24"); g.rot(Math.sin(t*0.9+ph)*0.015);
    g.begin(); g.circ(-90,-300,96); g.circ(84,-310,100); g.circ(0,-390,120); g.circ(0,-280,96); g.fi("#2c7a4b"); g.begin(); g.circ(-70,-330,66); g.circ(60,-350,70); g.circ(-10,-420,80); g.fi("#48a060"); for(int i=0;i<12;i++){ g.begin(); g.circ(-120+rnd(i+ph*9)*240,-440+rnd(i+30)*200,11); g.fi(i%2==0?"#ff5f7f":"#ffd34a"); } g.restore();
  }
  static void set(G g,int k,double t,String[] P){
    String key="set"+k+P[0];
    if(g.lay(key,1080,1920)){
      if(k==0){ // উঠোন, দিন
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1300,"#7fd3e6,#c9f0ec,#fff0cf"); g.fg(); g.begin(); g.el(300,1330,520,150); g.el(860,1340,460,130); g.fi("#8fcf8a");
        g.begin(); g.re(150,860,780,480); g.lin(0,860,0,1340,"#fbe3bd,#efc58e"); g.fg(); g.begin(); g.mv(90,880); g.ln(300,640); g.ln(780,640); g.ln(990,880); g.close(); g.lin(0,640,0,880,"#d6563c,#a8382c"); g.fg(); for(int i=0;i<12;i++){ g.begin(); g.mv(310+i*42,644); g.ln(110+i*79,878); g.st("#8a2c2455",6); }
        for(int i=0;i<4;i++){ arch(g,250+i*193,1340,120,330,7); g.fi(i==1?"#7a2c3a":"#a9683f"); arch(g,250+i*193,1340,120,330,7); g.st("#fff3df",10); }
        g.begin(); g.re(0,1330,1080,590); g.lin(0,1330,0,1920,"#e9b57c,#c98a55"); g.fg(); g.begin(); g.el(540,1620,470,150); g.st("#fff6e2",8); g.save(); g.tr(540,1620); g.sc(1,0.32); ring(g,16,150,420,44,"#fff6e2cc","",0,1); ring(g,8,20,140,30,"#ffffffcc","",0,1); g.restore();
      }
      if(k==1){ // ছাদ, রাত
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1300,P[1]+","+P[0]+","+P[5]); g.fg(); for(int i=0;i<90;i++){ g.begin(); g.circ(rnd(i)*1080,rnd(i+200)*820,1+rnd(i+9)*2.4); g.fi("#ffffffbb"); } g.begin(); g.circ(830,300,92); g.fi("#fff3cc"); g.begin(); g.circ(796,284,84); g.fi(a2(P[0],0.9));
        for(int i=0;i<9;i++){ double h=180+rnd(i+3)*330; g.begin(); g.re(i*125-10,1300-h,122,h+60); g.fi(a2(P[1],0.92)); for(int r=0;r<(int)(h/70);r++) for(int c=0;c<3;c++) if(rnd(i*31+r*7+c)>0.45){ g.begin(); g.re(i*125+10+c*34,1320-h+r*66,18,30); g.fi("#ffd879"); } }
        g.begin(); g.re(0,1290,1080,630); g.lin(0,1290,0,1920,"#a35a6b,#6b3350"); g.fg(); g.begin(); g.re(0,1230,1080,26); g.re(0,1310,1080,18); g.fi("#ffe3c4"); for(int i=0;i<18;i++){ g.begin(); g.rr(i*62+8,1250,24,66,10); g.fi("#f3c9a8"); }
      }
      if(k==2){ // বসার ঘর
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1400,"#ffd9c2,#ffc2a8"); g.fg(); for(int i=0;i<10;i++) for(int j=0;j<11;j++){ g.save(); g.tr(i*120+(j%2)*60,j*130+30); g.al(0.2); g.sc(0.3,0.3); ring(g,6,10,90,28,"#e0607a","",0,1); g.restore(); }
        arch(g,270,1060,330,560,9); g.fi(P[0]); arch(g,270,1060,330,560,9); g.st("#fff6e2",16); g.begin(); g.circ(320,700,56); g.fi("#fff3cc"); g.begin(); g.mv(270,520); g.ln(270,1060); g.mv(110,820); g.ln(430,820); g.st("#fff6e2",10);
        g.begin(); g.rr(640,520,320,380,14); g.fi(P[3]); g.begin(); g.rr(664,544,272,332,8); g.fi(P[4]); g.save(); g.tr(800,710); g.sc(0.26,0.26); mandala(g,0,0,500,1,P[2],1); g.restore();
        g.begin(); g.re(0,1330,1080,590); g.lin(0,1330,0,1920,"#b0583f,#7f3a30"); g.fg(); g.begin(); g.re(0,1310,1080,26); g.fi("#fff0dc"); g.begin(); g.el(540,1690,520,150); g.fi(P[2]); g.begin(); g.el(540,1690,480,130); g.st(P[3],10); g.begin(); g.el(540,1690,300,80); g.st(P[3],6);
        g.begin(); g.rr(90,1130,900,250,60); g.fi(P[5]); g.begin(); g.rr(50,1220,130,240,46); g.rr(900,1220,130,240,46); g.rr(110,1300,860,130,30); g.fi(P[0]); g.begin(); g.rr(220,1170,150,140,30); g.fi(P[3]); g.begin(); g.rr(710,1170,150,140,30); g.fi(P[2]);
      }
      if(k==3){ // ঘাট, গোধূলি
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1200,"#5b3a86,#e8637a,#ffb36b"); g.fg(); g.begin(); g.circ(540,1060,150); g.fi("#ffe9a8"); g.begin(); g.mv(0,1180); for(int i=0;i<=14;i++) g.qd(i*80-40,1180-60-rnd(i)*110,i*80,1180-30-rnd(i+4)*30); g.ln(1120,1200); g.ln(0,1200); g.close(); g.fi("#4a2450"); g.begin(); g.re(0,1180,1080,260); g.lin(0,1180,0,1440,"#ff9f6b,#a9486f"); g.fg(); for(int i=0;i<14;i++){ g.begin(); g.rr(540-150+rnd(i)*60,1190+i*17,240-rnd(i+4)*120,6,3); g.fi("#ffeebb99"); }
        for(int i=0;i<4;i++){ g.begin(); g.re(0,1420+i*130,1080,140); g.fi(i%2==0?"#d98a5a":"#c4734a"); g.begin(); g.re(0,1420+i*130,1080,14); g.fi("#f3b483"); }
      }
      if(k==4){ // হলুদের মঞ্চ
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1340,"#ffd45a,#ffb02e,#ff8f3a"); g.fg(); for(int i=0;i<14;i++){ g.begin(); g.re(i*78,0,39,1340); g.fi("#ffffff1c"); }
        arch(g,540,1340,860,1130,11); g.fi("#fff6dc"); arch(g,540,1340,860,1130,11); g.st("#d3563a",14); g.save(); g.tr(540,860); g.sc(0.8,0.8); mandala(g,0,0,430,1,"#ff8f3a",0.6); g.restore(); g.begin(); g.re(0,1330,1080,590); g.lin(0,1330,0,1920,"#4b8a3a,#2c5c26"); g.fg(); g.begin(); g.el(540,1650,500,140); g.fi("#ffd45a"); g.begin(); g.el(540,1650,460,122); g.st("#d3563a",9); for(int i=0;i<2;i++) kolosh(g,120+i*840,1500,0.8); }
      if(k==5){ // মেলা
        g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1300,"#2a2f7a,#8a4a9a,#ff9f7a"); g.fg(); for(int i=0;i<60;i++){ g.begin(); g.circ(rnd(i)*1080,rnd(i+90)*700,1+rnd(i+4)*2); g.fi("#ffffffaa"); }
        for(int i=0;i<4;i++){ double x=i*290-40; g.begin(); g.re(x+20,1110,220,240); g.fi("#fff1dc"); g.begin(); g.mv(x-10,1120); g.ln(x+130,960); g.ln(x+270,1120); g.close(); g.fi(i%2==0?"#d3263a":"#1d7f7f"); for(int j=0;j<3;j++){ g.begin(); g.mv(x+40+j*62,1120); g.ln(x+130,960); g.ln(x+72+j*62,1120); g.close(); g.fi("#ffffffcc"); } }
        g.begin(); g.re(0,1330,1080,590); g.lin(0,1330,0,1920,"#c98a55,#8a5530"); g.fg(); }
    }
    g.end(key,1080,1920);
    if(k==4){ for(int i=0;i<9;i++) mala(g,60+i*120,0,i%2==0?330:210,24,t,i,i%2); }
    if(k==5){ g.save(); g.tr(790,900); g.rot(t*0.35); for(int i=0;i<8;i++){ g.begin(); g.mv(0,0); g.ln(Math.cos(i*TW/8)*290,Math.sin(i*TW/8)*290); g.st("#ffe3a0",7); } g.begin(); g.circ(0,0,290); g.st("#ffe3a0",10); g.begin(); g.circ(0,0,30); g.fi("#ffd34a"); g.restore(); for(int i=0;i<8;i++){ double a=t*0.35+i*TW/8; g.begin(); g.rr(790+Math.cos(a)*290-34,900+Math.sin(a)*290,68,54,14); g.fi(i%2==0?"#ff5f93":"#38c9b0"); } g.begin(); g.mv(790,900); g.ln(650,1330); g.mv(790,900); g.ln(930,1330); g.st("#ffe3a0",14); }
    if(k==0){ tree(g,90,1350,1.25,t,1); tree(g,1010,1360,1.1,t,4); toran(g,150,540,850,60,24,t,0); toran(g,540,930,850,60,24,t,0); }
    if(k==1){ for(int r=0;r<3;r++) for(int i=0;i<16;i++){ double q=i/15.0; double x=q*1080; double y=420+r*150+110*4*q*(1-q); double f=0.55+0.45*Math.sin(t*4+i*2+r); g.add(true); g.rad(x,y,36,a2(i%3==0?"#ff7aa5":"#ffd87a",0.7*f)+",#ffd87a00"); g.begin(); g.circ(x,y,36); g.fg(); g.add(false); g.begin(); g.circ(x,y,8); g.fi("#fff6d8"); } }
    if(k==2){ lantern(g,540,0,300,1.1,t,0,P[2],P[3]); toran(g,0,1080,60,90,30,t,0); }
    if(k==3){ for(int i=0;i<4;i++) fanush(g,130+i*270,700-t*24%300-i%2*160,0.7,t,i); for(int i=0;i<6;i++) diya(g,90+i*180,1436,0.9,t,i); }
  }
  static void bubble(G g,String s,double k,double tail,String[] P,double shown){
    g.font("body",60); String[] q=g.wrap(s,800); double fs=60; if(q.length>4){ fs=48; g.font("body",48); q=g.wrap(s,800); } double lh=fs*1.36; double h=q.length*lh+92; double y=190;
    g.save(); g.tr(tail,y+h); g.sc(k,k); g.tr(-tail,-y-h);
    g.begin(); g.rr(76,y+12,928,h,60); g.fi("#00000026"); g.begin(); g.rr(76,y,928,h,60); g.fi("#ffffff"); g.st(P[2],8); g.begin(); g.mv(tail-44,y+h-8); g.ln(tail+10,y+h+74); g.ln(tail+44,y+h-8); g.close(); g.fi("#ffffff"); g.begin(); g.mv(tail-44,y+h); g.ln(tail+10,y+h+74); g.ln(tail+44,y+h); g.st(P[2],8);
    g.font("body",fs); int total=0; for(int i=0;i<q.length;i++) total=total+len(q[i]); 
    for(int i=0;i<q.length;i++){ double al=c1(shown*(q.length+0.6)-i); g.save(); g.al(al); g.tx(q[i],540,y+56+fs*0.68+i*lh,1,P[1]); g.restore(); }
    g.restore();
  }
  static void cartoon(G g,double t,D d,String[] P){
    String[] ls=script(d); int n=ls.length; int i=(int)(t/SAY); double end=n*SAY;
    if(t<end){
      double q=t-i*SAY; String ln=ls[i]; int c=ln.indexOf(":"); String who=c>0?ln.substring(0,c):"bor"; String say=c>0?ln.substring(c+1):ln;
      int k=couple(d)?(i%6):((i+2)%6); double z=1.04+0.05*q/SAY; double cam=(i%2==0?-1:1)*18*(q/SAY-0.5);
      double sp=0.75+Math.min(1.6,len(say)*0.045); double talk=q>0.35&&q<0.35+sp*1.25?1:0; double inn=back(seg(q,0,0.55));
      g.save(); g.tr(540+cam,1200); g.sc(z,z); g.tr(-540,-1200); set(g,k,t,P);
      boolean two=who.indexOf("+")>0; double S=1.5; double base=1190; double px=540;
      if(two){ g.save(); g.tr(320,base+60-Math.abs(Math.sin(t*4))*18+(1-inn)*900); g.sc(1.3,1.3); person(g,"bor",t,talk,d,-1,true); g.restore(); g.save(); g.tr(760,base+60-Math.abs(Math.sin(t*4+1))*18+(1-inn)*900); g.sc(1.3,1.3); person(g,"kone",t+0.4,talk,d,1,true); g.restore(); }
      else {
        boolean old=who.equals("dada")||who.equals("dadi"); boolean solo=i%3==2||old; String other=who.equals("bor")?"kone":(who.equals("kone")?"bor":(who.equals("khoka")?"khuki":"khoka"));
        double dance=old&&who.equals("dada")?Math.sin(t*6)*0.10:0; double hop=old&&who.equals("dada")?Math.abs(Math.sin(t*6))*34:0;
        if(!solo){ px=i%2==0?350:730; S=1.36; g.save(); g.tr(1080-px,base+40); g.sc(1.2,1.2); person(g,other,t+0.7,0,d,0,true); g.restore(); }
        double kid=who.equals("khoka")||who.equals("khuki")?0.88:1;
        g.save(); g.tr(px,base+(1-kid)*560-hop+(1-inn)*900); g.rot(dance); g.sc(S*kid,S*kid); person(g,who,t,talk,d,who.equals("dada")?2:(px>540?1:-1),true); g.restore();
      }
      g.restore();
      bubble(g,say,back(seg(q,0.15,0.6)),two?540:px+40,P,seg(q,0.3,0.3+sp));
      // দৃশ্য বদল: রঙিন পর্দা
      double w=seg(q,0,0.28); if(i>0&&w<1){ g.begin(); g.re(1080*out(w),0,1080,1920); g.fi(P[2]); g.begin(); g.re(1080*out(w)-22,0,22,1920); g.fi(P[3]); }
      double w2=seg(q,SAY-0.25,SAY); if(w2>0){ g.begin(); g.re(-1080+1080*w2*w2,0,1080,1920); g.fi(P[2]); g.begin(); g.re(1080*w2*w2,0,22,1920); g.fi(P[3]); }
    } else {
      double q=t-end; if(g.lay("ce"+P[0],1080,1920)){ g.begin(); g.re(0,0,1080,1920); g.lin(0,0,0,1920,P[1]+","+P[0]+","+P[5]); g.fg(); } g.end("ce"+P[0],1080,1920);
      g.save(); g.tr(540,820); g.rot(t*0.05); mandala(g,0,0,640,seg(q,0,1.6),P[3],0.4); g.restore();
      g.save(); g.al(out(seg(q,0.2,0.9))); fit(g,heading(d),"head",76,900,540,500,P[3]); nameText(g,names(d),540,680,150,920,"#ffffff",P[3]); orn(g,540,770,150,out(seg(q,0.5,1.4)),P[3]); fit(g,day(d)+", "+dnum(d)+" "+month(d),"head",62,900,540,880,"#ffffff"); fit(g,clock(d),"body",52,900,540,962,P[4]); fit(g,d.venue,"head",60,900,540,1070,"#ffffff"); fit(g,d.area,"body",44,900,540,1140,P[4]); g.restore();
      String l=couple(d)?"bor":"khoka"; String r=couple(d)?"kone":"khuki"; double z=back(seg(q,0.3,1)); g.save(); g.tr(330,1575+(1-z)*700); g.sc(0.9,0.9); person(g,l,t,0,d,-1,true); g.restore(); g.save(); g.tr(750,1575+(1-z)*700); g.sc(0.9,0.9); person(g,r,t+0.6,0,d,1,true); g.restore();
      confetti(g,t,34,P); double w=seg(q,0,0.28); if(w<1){ g.begin(); g.re(1080*out(w),0,1080,1920); g.fi(P[2]); }
    }
  }
  static void frame(G g,double t,D d){
    String[] P=pal(d.pal); g.save();
    if(d.tpl.equals("mehedi")) mehedi(g,t,d,P); else if(d.tpl.equals("mondop")) mondop(g,t,d,P); else if(d.tpl.equals("chand")) chand(g,t,d,P); else if(d.tpl.equals("fita")) fita(g,t,d,P); else if(d.tpl.equals("kham")) kham(g,t,d,P); else if(d.tpl.equals("moyur")) moyur(g,t,d,P); else if(d.tpl.equals("nodi")) nodi(g,t,d,P); else if(d.tpl.equals("rickshaw")) rickshaw(g,t,d,P); else if(d.tpl.equals("jamdani")) jamdani(g,t,d,P); else if(d.tpl.equals("jonmodin")) jonmodin(g,t,d,P); else if(d.tpl.equals("cartoon")) cartoon(g,t,d,P); else dorja(g,t,d,P);
    g.restore();
  }
  static String[] tpls(){ return new String[]{"dorja","kham","moyur","mehedi","mondop","chand","nodi","jamdani","rickshaw","jonmodin","fita","cartoon"}; }
  static String[] tplInfo(String k){
    if(k.equals("mehedi")) return new String[]{tr("মেহেদি রাত"),tr("দুই হাতে চোখের সামনে মেহেদির নকশা ফুটে ওঠে")};
    if(k.equals("mondop")) return new String[]{tr("ছাদনাতলা"),tr("ফুলের মণ্ডপ, কলস আর যজ্ঞের আগুন, উড়ে আসে প্রজাপতি")};
    if(k.equals("chand")) return new String[]{tr("চাঁদের রাত"),tr("মিনারের ওপরে বাঁকা চাঁদ ওঠে, দোলে রঙিন লণ্ঠন")};
    if(k.equals("fita")) return new String[]{tr("ফিতা কাটা"),tr("কাঁচি ফিতা কাটে, পর্দা সরে, উদ্বোধনের দাওয়াত আসে")};
    if(k.equals("kham")) return new String[]{tr("সোনার খাম"),tr("মোমের সিল ভেঙে খাম খোলে, ভেতর থেকে উঠে আসে সোনালি কার্ড")};
    if(k.equals("moyur")) return new String[]{tr("ময়ূর মহল"),tr("ময়ূর পেখম মেলে, তার মাঝখানে ফুটে ওঠে আপনাদের নাম")};
    if(k.equals("nodi")) return new String[]{tr("জোছনার নৌকা"),tr("চাঁদের আলোয় ছইওয়ালা নৌকায় বর আর কনে, আকাশে ফানুস")};
    if(k.equals("rickshaw")) return new String[]{tr("রঙিন রিকশা"),tr("ফুল সাজানো রিকশায় শহর ঘুরে দাওয়াত")};
    if(k.equals("jamdani")) return new String[]{tr("জামদানি"),tr("সোনালি সুতোয় চোখের সামনে বোনা হয় শাড়ির নকশা")};
    if(k.equals("jonmodin")) return new String[]{tr("জন্মদিনের আসর"),tr("তিনতলা কেক, বেলুন আর নাচতে থাকা খোকা-খুকি")};
    if(k.equals("cartoon")) return new String[]{tr("কার্টুন গল্প"),tr("বর, কনে, দাদু, দাদি নিজের মুখে দাওয়াত দেন")};
    return new String[]{tr("রাজদুয়ার"),tr("কারুকাজ করা দরজা খুলে যায়, ভেতরে আলোয় ভরা মহল")};
  }

  // ---------- সুর: নিজেদের বানানো, কপিরাইট নেই ----------
  static void note(double[] o,int sr,double at,double f,double L,double v,int kind){
    int s=(int)(at*sr); int n=(int)(L*sr); int m=o.length;
    for(int i=0;i<n;i++){ int p=s+i; if(p>=m) break; double x=i*1.0/sr; double e; double y;
      if(kind==0){ e=Math.exp(-x*3.2)*c1(x*400); double w=TW*f*x; y=Math.sin(w)+0.5*Math.sin(2*w)*Math.exp(-x*3)+0.32*Math.sin(3*w)*Math.exp(-x*5)+0.18*Math.sin(5*w)*Math.exp(-x*9); }
      else if(kind==1){ double k=c1(x/0.09)*c1((L-x)/0.16); double w=TW*f*x+0.35*Math.sin(TW*5.4*x)*c1(x*2.5); e=k; y=0.55*Math.sin(w)+0.42*Math.sin(2*w)+0.34*Math.sin(3*w)+0.2*Math.sin(4*w)+0.12*Math.sin(6*w); }
      else if(kind==2){ e=Math.exp(-x*9); y=Math.sin(TW*(f*x+f*0.9*(1-Math.exp(-x*16))/16)); }
      else if(kind==3){ e=Math.exp(-x*34); y=Math.sin(TW*f*x)+0.5*Math.sin(TW*f*2.7*x)+0.5*(rnd(i)-0.5); }
      else { double k=c1(x/0.02)*c1((L-x)/0.03); double w=TW*f*x*(1+0.06*x/L); e=k; y=0.5*Math.sin(w)+0.35*Math.sin(2*w)+0.4*Math.sin(3*w+0.6)+0.16*Math.sin(5*w); }
      o[p]=o[p]+y*e*v; }
  }
  static double hz(int deg){ int[] s=new int[]{0,2,4,7,9}; int oc=(int)Math.floor(deg/5.0); int k=deg-oc*5; return 293.66*Math.pow(2,oc+s[k]/12.0); }
  static double[] tune(D d,int sr){
    double L=dur(d); double[] o=new double[(int)(L*sr)]; boolean ct=d.tpl.equals("cartoon")||d.tpl.equals("rickshaw")||d.tpl.equals("jonmodin"); double b=ct?0.30:0.42;
    int[] m=ct?new int[]{5,7,8,7,5,4,5,-9,5,7,8,10,8,7,5,-9,4,5,7,5,4,2,4,-9,2,4,5,7,5,4,2,-9}:new int[]{5,-9,7,8,-9,7,5,4,5,-9,-9,2,4,-9,5,-9,7,-9,8,10,-9,8,7,5,4,-9,5,-9,2,-9,0,-9};
    int n=(int)(L/b);
    for(int i=0;i<n;i++){ double at=i*b; int k=m[i%32]; double v=ct?0.15:0.17;
      if(k>-9) note(o,sr,at,hz(k),ct?0.7:1.5,v,0);
      if(!ct&&i%2==0) note(o,sr,at,hz(i%8==0?-5:-3),1.6,0.05,0);
      if(!ct&&k>-9&&(int)(i/32)%2==1) note(o,sr,at,hz(k),b*1.7,0.028,1);
      if(ct&&(int)(i/32)%2==1&&k>-9) note(o,sr,at,hz(k+5),b*0.9,0.018,1);
      int r=i%8; if(r==0||r==3||r==6) note(o,sr,at,ct?88:74,0.36,ct?0.24:0.2,2); if(r==2||r==4||r==7||(ct&&r==5)) note(o,sr,at,ct?420:380,0.12,0.06,3);
    }
    int nn=o.length; double w0=TW*146.83/sr; for(int i=0;i<nn;i++) o[i]=o[i]+0.016*(Math.sin(w0*i)+0.6*Math.sin(w0*1.5*i)+0.3*Math.sin(w0*2.003*i))*(0.7+0.3*Math.sin(i*2.1/sr));
    if(d.tpl.equals("cartoon")){ String[] ls=script(d); for(int i=0;i<ls.length;i++){ int c=ls[i].indexOf(":"); String w=c>0?ls[i].substring(0,c):"bor"; int ln=len(ls[i])-c; double sp=0.75+Math.min(1.6,ln*0.045); double f=w.equals("kone")?300:(w.equals("dada")?118:(w.equals("dadi")?215:(w.indexOf("kh")==0?400:165))); int cnt=(int)(sp*1.25/0.115); for(int j=0;j<cnt;j++) if(rnd(i*31+j)>0.14) note(o,sr,i*SAY+0.36+j*0.115,f*(0.9+0.32*rnd(i*17+j*3)),0.10,0.10,4); } }
    for(int i=0;i<nn;i++){ double x=i*1.0/sr; double k=c1(x*2)*c1((L-x)/1.2); double y=o[i]*k*1.25; o[i]=y/(1+Math.abs(y)*0.5); }
    return o;
  }

  /** লোগো: খামের ভেতর থেকে ওঠা খিলান আর ফুল */
  static void logo(G g,double x,double y,double k){
    g.save(); g.tr(x,y); g.sc(k/100,k/100);
    arch(g,50,78,56,74,7); g.fi("#ecd096"); arch(g,50,78,49,68,7); g.fi("#fff6e4"); rosette(g,50,38,16,"#d92070","#ff9cc3");
    g.begin(); g.mv(8,50); g.ln(50,78); g.ln(92,50); g.ln(92,90); g.qd(92,96,86,96); g.ln(14,96); g.qd(8,96,8,90); g.close(); g.fi("#d92070");
    g.begin(); g.mv(9,95); g.ln(42,70); g.mv(91,95); g.ln(58,70); g.st("#ff8ab8",2.4); g.begin(); g.mv(8,50); g.ln(50,78); g.ln(92,50); g.st("#ecd096",4); g.restore();
  }

  // ---------- ফ্রি ভিডিওর ছাপ আর খোলার কোড ----------
  /** যে নাম আর তারিখের জন্য কোড, সেটা */
  static String orderKey(D d){ return d.a.trim()+"|"+(couple(d)?d.b.trim():"")+"|"+d.date; }
  /** ok = "cartoon#..." বা "video#..."; কার্টুনের কোডে সব ডিজাইন খোলে */
  static boolean paid(D d,String ok){ return ok.equals("cartoon#"+orderKey(d))||(!d.tpl.equals("cartoon")&&ok.equals("video#"+orderKey(d))); }
  static void mark(G g,String brand,D d){ g.save(); g.font("body",34); String s=d.lang.equals("en")?"Made with "+brand:brand+" দিয়ে তৈরি"; double w=g.mw(s)+56; g.begin(); g.rr(540-w/2,1838,w,58,29); g.fi("#00000066"); g.tx(s,540,1878,1,"#ffffff"); g.restore(); }

  // ---------- নতুন দাওয়াতের নমুনা ----------
  static D fresh(boolean en){ D d=new D(); if(en){ d.lang="en"; d.a="Rafi"; d.b="Nusrat"; d.fa="Son of Mr. & Mrs. Abdul Karim"; d.fb="Daughter of Mr. & Mrs. Hasan Mahmud"; d.venue="Ruposhi Convention Hall"; d.area="Pragati Sarani, Dhaka"; d.host="With love, from both families"; d.msg="Your presence will complete our joy"; } return d; }
  /** অনুষ্ঠানের দল: 0 বর-কনে, 1 সন্তান, 2 ঈদ, 3 উদ্বোধন */
  static int group(String k){ if(k.equals("birthday")||k.equals("onno")||k.equals("aqiqa")) return 1; if(k.equals("eid")) return 2; if(k.equals("event")) return 3; return 0; }
  static boolean suits(String t,String k){ int q=group(k); if(t.equals("nodi")||t.equals("rickshaw")||t.equals("mehedi")||t.equals("mondop")) return q==0; if(t.equals("jonmodin")) return q==1; if(t.equals("fita")) return q==3; return true; }
  static String home(String k){ int q=group(k); if(k.equals("mehendi")) return "mehedi"; return q==1?"jonmodin":(q==2?"chand":(q==3?"fita":"dorja")); }
  static void setType(D d,String k){
    boolean was=group(d.type)==group(k); d.type=k; if(!was){ d.lines=""; D z=fresh(d.lang.equals("en")); int q=group(k); d.host=z.host; if(q==0){ d.a=z.a; d.b=z.b; d.fa=z.fa; d.fb=z.fb; } else { d.b=""; d.fb="";
        if(q==1){ d.a=L(d,"আয়ান","Ayaan"); d.fa=k.equals("birthday")?L(d,"আমাদের সোনামণির পাঁচ বছর","Our little star turns five"):L(d,"আমাদের আদরের সন্তান","Our beloved child"); d.host=L(d,"মা ও বাবা","Mum and Dad"); }
        if(q==2){ d.a=L(d,"করিম পরিবার","Karim Family"); d.fa=L(d,"ঈদের দিনে আমাদের বাসায় দাওয়াত","Join us at home on Eid day"); d.host=L(d,"পরিবারের সবার পক্ষ থেকে","From all of us"); }
        if(q==3){ d.a=L(d,"রূপসী ফ্যাশন","Ruposhi Fashion"); d.fa=L(d,"নতুন শোরুমের দরজা খুলছে","Our new showroom is opening"); d.host=L(d,"কর্তৃপক্ষ","The Management"); } } }
    if(!suits(d.tpl,k)||((k.equals("mehendi")||k.equals("eid")||k.equals("event"))&&!d.tpl.equals("cartoon")&&!was)) d.tpl=home(k);
  }
  static void setTpl(D d,String k){ if(!suits(k,d.type)) setType(d,k.equals("jonmodin")?"birthday":(k.equals("fita")?"event":(k.equals("mehedi")?"mehendi":"wedding"))); d.tpl=k; }
  static String labA(D d){ int q=group(d.type); return q==0?tr("বরের নাম"):(q==1?tr("সন্তানের নাম"):(q==2?tr("পরিবারের নাম"):tr("প্রতিষ্ঠানের নাম"))); }
  static String labF(D d){ return couple(d)?tr("বরের পরিচয়"):tr("এক লাইনে পরিচয়"); }
  /** ভাষা বদলালে নমুনার লেখাগুলোও বদলায়, নিজের লেখা থাকে */
  static void setLang(D d,String k){ D o=fresh(d.lang.equals("en")); d.lang=k; D n=fresh(k.equals("en")); if(d.a.equals(o.a)) d.a=n.a; if(d.b.equals(o.b)) d.b=n.b; if(d.fa.equals(o.fa)) d.fa=n.fa; if(d.fb.equals(o.fb)) d.fb=n.fb; if(d.venue.equals(o.venue)) d.venue=n.venue; if(d.area.equals(o.area)) d.area=n.area; if(d.host.equals(o.host)) d.host=n.host; if(d.msg.equals(o.msg)) d.msg=n.msg; }

  // ---------- লিংকে তথ্য ভরা ----------
  static String pack(D d){ String z="~"; return "1"+z+d.type+z+d.tpl+z+d.lang+z+d.pal+z+d.skin+z+cln(d.a)+z+cln(d.b)+z+cln(d.fa)+z+cln(d.fb)+z+d.date+z+d.time+z+cln(d.venue)+z+cln(d.area)+z+cln(d.host)+z+cln(d.msg)+z+cln(d.phone)+z+cln(d.map)+z+cln(d.lines)+z+d.style+z+cln(d.looks)+z+"."; }
  static String cln(String s){ return rep(s,"~","-"); }
  static D unpack(String s){ D d=new D(); String[] q=s.split("~"); if(q.length<22) return d; d.type=q[1]; d.tpl=q[2]; d.lang=q[3]; d.pal=Integer.parseInt(q[4]); d.skin=Integer.parseInt(q[5]); d.a=q[6]; d.b=q[7]; d.fa=q[8]; d.fb=q[9]; d.date=q[10]; d.time=q[11]; d.venue=q[12]; d.area=q[13]; d.host=q[14]; d.msg=q[15]; d.phone=q[16]; d.map=q[17]; d.lines=q[18]; d.style=q[19]; d.looks=q[20]; return d; }
}
