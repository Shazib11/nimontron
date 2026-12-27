package com.digitalinvitationcard.app;
import android.content.res.AssetManager;
import android.graphics.*;
import java.util.*;
/** G-র অ্যান্ড্রয়েড রূপ: সরাসরি android.graphics.Canvas এ আঁকে */
public class AG extends G {
  static final Map<String,Typeface> FONTS=new HashMap<String,Typeface>();
  static void fonts(AssetManager a){ if(FONTS.isEmpty()) for(String k:new String[]{"name","head","body","bold","logo"}) FONTS.put(k,Typeface.createFromAsset(a,k+".ttf")); }
  private static final Xfermode ADD=new PorterDuffXfermode(PorterDuff.Mode.ADD), OUT=new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
  Canvas c; final double res; Bitmap img;
  final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG), tp=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.SUBPIXEL_TEXT_FLAG), bp=new Paint(Paint.FILTER_BITMAP_FLAG|Paint.ANTI_ALIAS_FLAG);
  Path path=new Path(); Shader sh; float alpha=1; boolean plus=false;
  final ArrayDeque<float[]> st=new ArrayDeque<float[]>();
  final LinkedHashMap<String,Bitmap> layers=new LinkedHashMap<String,Bitmap>(); final ArrayDeque<Object[]> open=new ArrayDeque<Object[]>();
  final Map<String,Object[]> anims=new HashMap<String,Object[]>();
  AG(double res){ this.res=res; p.setStrokeCap(Paint.Cap.ROUND); p.setStrokeJoin(Paint.Join.ROUND); }
  void on(Canvas c){ this.c=c; alpha=1; plus=false; erase=false; st.clear(); }
  void save(){ c.save(); st.push(new float[]{alpha,plus?1:0}); }
  void restore(){ c.restore(); if(!st.isEmpty()){ float[] f=st.pop(); alpha=f[0]; plus=f[1]>0; } }
  void tr(double x,double y){ c.translate((float)x,(float)y); } void rot(double a){ c.rotate((float)Math.toDegrees(a)); } void sc(double x,double y){ c.scale((float)x,(float)y); }
  void al(double a){ alpha*=(float)Math.max(0,Math.min(1,a)); } void add(boolean o){ plus=o; }
  void begin(){ path.rewind(); path.setFillType(Path.FillType.WINDING); }
  void mv(double x,double y){ path.moveTo((float)x,(float)y); } void ln(double x,double y){ path.lineTo((float)x,(float)y); }
  void qd(double a,double b,double x,double y){ path.quadTo((float)a,(float)b,(float)x,(float)y); }
  void cb(double a,double b,double d,double e,double x,double y){ path.cubicTo((float)a,(float)b,(float)d,(float)e,(float)x,(float)y); }
  void close(){ path.close(); }
  void circ(double x,double y,double r){ path.addCircle((float)x,(float)y,(float)Math.max(0,r),Path.Direction.CW); }
  void el(double x,double y,double rx,double ry){ path.addOval(new RectF((float)(x-rx),(float)(y-ry),(float)(x+rx),(float)(y+ry)),Path.Direction.CW); }
  void re(double x,double y,double w,double h){ path.addRect((float)x,(float)y,(float)(x+w),(float)(y+h),Path.Direction.CW); }
  void rr(double x,double y,double w,double h,double r){ float q=(float)Math.max(0,Math.min(r,Math.min(w/2,h/2))); path.addRoundRect(new RectF((float)x,(float)y,(float)(x+w),(float)(y+h)),q,q,Path.Direction.CW); }
  void ar(double x,double y,double r,double a0,double a1){ path.arcTo(new RectF((float)(x-r),(float)(y-r),(float)(x+r),(float)(y+r)),(float)Math.toDegrees(a0),(float)Math.toDegrees(a1-a0)); }
  private static final HashMap<String,Integer> COL=new HashMap<String,Integer>();
  static int col(String s){ synchronized(COL){ Integer v=COL.get(s); if(v!=null) return v; int rgb=(int)Long.parseLong(s.substring(1,7),16); int a=s.length()>7?Integer.parseInt(s.substring(7,9),16):255; int r=(a<<24)|rgb; if(COL.size()>4000) COL.clear(); COL.put(s,r); return r; } }
  private void solid(Paint q,String s){ int v=col(s); q.setShader(null); q.setColor(v); q.setAlpha(Math.round((v>>>24)*alpha)); mode(q); }
  private void grad(Paint q){ q.setColor(0xff000000); q.setShader(sh); q.setAlpha(Math.round(255*alpha)); mode(q); }
  private void mode(Paint q){ q.setXfermode(erase?OUT:(plus?ADD:null)); }
  void fi(String s){ p.setStyle(Paint.Style.FILL); solid(p,s); c.drawPath(path,p); }
  void st(String s,double w){ p.setStyle(Paint.Style.STROKE); p.setStrokeWidth((float)w); solid(p,s); c.drawPath(path,p); }
  private static int[] cols(String s){ String[] q=s.split(","); int[] o=new int[Math.max(2,q.length)]; for(int i=0;i<o.length;i++) o[i]=col(q[Math.min(i,q.length-1)]); return o; }
  void lin(double a,double b,double x,double y,String s){ sh=new LinearGradient((float)a,(float)b,(float)x,(float)y,cols(s),null,Shader.TileMode.CLAMP); }
  void rad(double x,double y,double r,String s){ sh=new RadialGradient((float)x,(float)y,(float)Math.max(0.01,r),cols(s),null,Shader.TileMode.CLAMP); }
  void fg(){ p.setStyle(Paint.Style.FILL); grad(p); c.drawPath(path,p); }
  void sg(double w){ p.setStyle(Paint.Style.STROKE); p.setStrokeWidth((float)w); grad(p); c.drawPath(path,p); }
  void clip(){ c.clipPath(path); }
  void font(String f,double z){ Typeface t=FONTS.get(f); tp.setTypeface(t); tp.setTextSize((float)(z*(f.equals("body")||f.equals("bold")?0.94:(f.equals("logo")?1:0.92)))); }
  double mw(String s){ return tp.measureText(s); }
  private void text(String s,double x,double y,int al){ tp.setTextAlign(al==1?Paint.Align.CENTER:(al==2?Paint.Align.RIGHT:Paint.Align.LEFT)); c.drawText(s,(float)x,(float)y,tp); }
  void tx(String s,double x,double y,int al,String k){ solid(tp,k); text(s,x,y,al); }
  void txg(String s,double x,double y,int al){ grad(tp); text(s,x,y,al); }
  String[] wrap(String s,double w){ ArrayList<String> o=new ArrayList<String>(); for(String para:s.split("\n",-1)){ String l=""; for(String k:para.split(" ")){ String n=l.length()>0?l+" "+k:k; if(l.length()>0&&mw(n)>w){ o.add(l); l=k; } else l=n; } o.add(l); } return o.toArray(new String[0]); }
  boolean lay(String k,double w,double h){
    if(layers.containsKey(k)) return false; double r=Math.max(0.3,Math.min(2.2,res*(w<=400?1.4:1))); Bitmap b=Bitmap.createBitmap((int)Math.ceil(w*r),(int)Math.ceil(h*r),Bitmap.Config.ARGB_8888);
    open.push(new Object[]{k,c,alpha,plus,new ArrayList<float[]>(st)}); layers.put(k,b); c=new Canvas(b); c.scale((float)r,(float)r); alpha=1; plus=false; st.clear(); return true; }
  @SuppressWarnings("unchecked") void end(String k,double w,double h){
    if(!open.isEmpty()&&open.peek()[0].equals(k)){ Object[] o=open.pop(); c=(Canvas)o[1]; alpha=(Float)o[2]; plus=(Boolean)o[3]; erase=false; st.clear(); for(float[] f:(ArrayList<float[]>)o[4]) st.addLast(f); }
    bp.setAlpha(Math.round(255*alpha)); bp.setXfermode(null); c.drawBitmap(layers.get(k),null,new RectF(0,0,(float)w,(float)h),bp);
    if(layers.size()>22&&open.isEmpty()){ Iterator<String> it=layers.keySet().iterator(); String f=it.next(); if(!f.equals(k)) it.remove(); } }
  void drop(){ layers.clear(); }
  boolean hasPhoto(){ return img!=null; }
  boolean photo(double x,double y,double w,double h){ if(img==null) return false; double s=Math.max(w/img.getWidth(),h/img.getHeight()); int sw=(int)(w/s),sh2=(int)(h/s); int l=(img.getWidth()-sw)/2,t=(int)((img.getHeight()-sh2)*0.32); bp.setAlpha(Math.round(255*alpha)); c.drawBitmap(img,new Rect(l,t,l+sw,t+sh2),new RectF((float)x,(float)y,(float)(x+w),(float)(y+h)),bp); return true; }
  void anim(String tag,double x,double y,double w,D d,double t,boolean still){
    double z=w/1080; Object[] o=anims.get(tag); boolean fresh=o==null||(Double)o[1]!=w;
    if(still){ if(fresh){ double r=z*res; Bitmap b=Bitmap.createBitmap((int)Math.ceil(w*res),(int)Math.ceil(w*16/9*res),Bitmap.Config.ARGB_8888); AG g=new AG(r); Canvas k=new Canvas(b); k.scale((float)r,(float)r); g.on(k); Art.frame(g,t,d); g.drop(); o=new Object[]{b,w}; anims.put(tag,o); } bp.setAlpha(Math.round(255*alpha)); c.drawBitmap((Bitmap)o[0],null,new RectF((float)x,(float)y,(float)(x+w),(float)(y+w*16/9)),bp); return; }
    if(fresh){ o=new Object[]{new AG(z*res),w}; anims.put(tag,o); } AG g=(AG)o[0]; g.img=img; g.on(c); g.alpha=alpha; c.save(); c.translate((float)x,(float)y); c.scale((float)z,(float)z); Art.frame(g,t,d); c.restore(); }
}
