package com.digitalinvitationcard.app;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.media.*;
import android.net.Uri;
import android.os.*;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import java.util.Calendar;
/** পুরো অ্যাপ নিজে আঁকা নেটিভ পর্দা। কোনো WebView নেই। ইন্টারনেট লাগে শুধু কোড মেলাতে */
public class MainActivity extends Activity implements Host {
  S s=new S(); Screen v; SharedPreferences sp; Bitmap photo; AudioTrack track; int turn=0; volatile boolean working=false; Uri made;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b); AG.fonts(getAssets()); sp=getSharedPreferences("dic",0); H.EN=sp.getString("ui","bn").equals("en"); s.d=Art.fresh(H.EN); apply(sp.getString("site","")); String p=sp.getString("d",""); try{ if(p.length()>0) s.d=Art.unpack(p); }catch(Exception e){ s.d=Art.fresh(H.EN); } s.guests=sp.getString("g",""); s.code=sp.getString("c",""); s.t=1.2; s.age=b==null?0:9;
    Window w=getWindow(); w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS); w.setStatusBarColor(0); w.setNavigationBarColor(0xff052527); v=new Screen(this); setContentView(v); v.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
  }
  @Override protected void onResume(){ super.onResume(); Calendar c=Calendar.getInstance(java.util.TimeZone.getTimeZone("Asia/Dhaka")); s.yy=c.get(Calendar.YEAR); s.mm=c.get(Calendar.MONTH)+1; s.dd=c.get(Calendar.DAY_OF_MONTH); if(!sp.getString("siteday","").equals(s.yy+"-"+s.mm+"-"+s.dd)){ s.wbn=""; s.wen=""; } refresh(); v.run=true; v.last=0; v.postInvalidateOnAnimation(); }
  @Override protected void onPause(){ super.onPause(); v.run=false; if(s.snd){ s.snd=false; sound(false); } keep(); }
  @Override public void onBackPressed(){ if(working) return; if(!s.scr.equals("home")){ App.act(s,"go:home",this); v.wake(); } else super.onBackPressed(); }
  // ---------- Host ----------
  int dp(int x){ return Math.round(x*getResources().getDisplayMetrics().density); }
  AlertDialog.Builder box(String t){ return new AlertDialog.Builder(this,android.R.style.Theme_Material_Light_Dialog_Alert).setTitle(t); }
  public void input(final String key,String title,String cur,String kind){
    final EditText e=new EditText(this); e.setText(cur); e.setSelection(e.length()); e.setTypeface(AG.FONTS.get("body")); e.setTextSize(18); if(kind.equals("num")) e.setInputType(InputType.TYPE_CLASS_PHONE); else if(kind.equals("long")) e.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_MULTI_LINE); else e.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_CAP_WORDS); e.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(110)});
    FrameLayout f=new FrameLayout(this); f.setPadding(dp(20),dp(8),dp(20),0); f.addView(e); AlertDialog a=box(title).setView(f).setNegativeButton(H.tr("থাক"),null).setPositiveButton(H.tr("ঠিক আছে"),new DialogInterface.OnClickListener(){ public void onClick(DialogInterface x,int i){ App.given(s,key,e.getText().toString(),MainActivity.this); v.wake(); } }).create(); a.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE); a.show(); e.requestFocus(); }
  public void choose(final String key,String title,String items){ final String[] q=items.split("\\|"); String[] l=new String[q.length]; for(int i=0;i<q.length;i++) l[i]=q[i].substring(q[i].indexOf("=")+1); box(title).setItems(l,new DialogInterface.OnClickListener(){ public void onClick(DialogInterface x,int i){ App.given(s,key,q[i].substring(0,q[i].indexOf("=")),MainActivity.this); v.wake(); } }).show(); }
  static String two(int x){ return x<10?"0"+x:""+x; }
  public void date(String c){ new DatePickerDialog(this,android.R.style.Theme_Material_Light_Dialog_Alert,new DatePickerDialog.OnDateSetListener(){ public void onDateSet(DatePicker p,int y,int m,int d){ App.given(s,"date",y+"-"+two(m+1)+"-"+two(d),MainActivity.this); v.wake(); } },Art.num(c,0,4),Art.num(c,5,7)-1,Art.num(c,8,10)).show(); }
  public void time(String c){ new TimePickerDialog(this,android.R.style.Theme_Material_Light_Dialog_Alert,new TimePickerDialog.OnTimeSetListener(){ public void onTimeSet(TimePicker p,int h,int m){ App.given(s,"time",two(h)+":"+two(m),MainActivity.this); v.wake(); } },Art.num(c,0,2),Art.num(c,3,5),false).show(); }
  public void photo(){ try{ startActivityForResult(new Intent(Intent.ACTION_GET_CONTENT).setType("image/*").addCategory(Intent.CATEGORY_OPENABLE),7); }catch(Exception e){ toast(H.tr("ছবির অ্যাপ পাওয়া গেল না")); } }
  @Override protected void onActivityResult(int r,int k,Intent i){ super.onActivityResult(r,k,i); if(r!=7||k!=RESULT_OK||i==null||i.getData()==null) return; try{
      BitmapFactory.Options o=new BitmapFactory.Options(); o.inJustDecodeBounds=true; java.io.InputStream a=getContentResolver().openInputStream(i.getData()); BitmapFactory.decodeStream(a,null,o); a.close(); o.inSampleSize=1; while(Math.max(o.outWidth,o.outHeight)/o.inSampleSize>1400) o.inSampleSize*=2; o.inJustDecodeBounds=false; a=getContentResolver().openInputStream(i.getData()); Bitmap b=BitmapFactory.decodeStream(a,null,o); a.close(); int rot=0;
      android.database.Cursor q=null; try{ q=getContentResolver().query(i.getData(),new String[]{"orientation"},null,null,null); if(q!=null&&q.moveToFirst()) rot=q.getInt(0); }catch(Exception e){} finally { if(q!=null) q.close(); }
      if(rot!=0){ Matrix m=new Matrix(); m.postRotate(rot); b=Bitmap.createBitmap(b,0,0,b.getWidth(),b.getHeight(),m,true); } photo=b; v.g.img=b; s.t=7.6; toast(H.tr("ছবি বসেছে, নামের দৃশ্যে দেখুন")); v.wake(); }catch(Exception e){ toast(H.tr("এই ছবিটা খোলা গেল না")); } }
  public void sound(boolean on){ final int id=++turn; if(track!=null){ try{ track.pause(); track.flush(); track.release(); }catch(Exception e){} track=null; } if(!on) return; final D d=Art.unpack(Art.pack(s.d));
    new Thread(){ public void run(){ final short[] p=Mp4.pcm(d,22050); runOnUiThread(new Runnable(){ public void run(){ if(id!=turn||!s.snd) return; try{ track=new AudioTrack(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build(),new AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_16BIT).setSampleRate(22050).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build(),p.length*2,AudioTrack.MODE_STATIC,AudioManager.AUDIO_SESSION_ID_GENERATE); track.write(p,0,p.length); s.t=0; track.play(); }catch(Exception e){ toast(H.tr("শব্দ চালানো গেল না")); } } }); } }.start(); }
  public void copy(String x){ ((ClipboardManager)getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("prompt",x)); toast(H.tr("কপি হয়েছে")); }
  public void open(String u){ try{ startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u))); }catch(Exception e){ toast(H.tr("খোলার মতো অ্যাপ পাওয়া গেল না")); } }
  public void toast(String x){ Toast.makeText(this,x,Toast.LENGTH_LONG).show(); }
  public void keep(){ sp.edit().putString("d",Art.pack(s.d)).putString("g",s.guests).putString("c",s.code).apply(); }
  /** অ্যাডমিন প্যানেলের দাম, নম্বর, ঘোষণা আর আজকের লেখা। ইন্টারনেট না থাকলে আগেরটাই চলে */
  void apply(String js){ if(js.length()==0) return; try{ org.json.JSONObject o=new org.json.JSONObject(js); C.WHATSAPP=o.optString("WHATSAPP"); C.PAY=o.optString("PAY"); org.json.JSONObject p=o.optJSONObject("PRICE"); if(p!=null){ C.PVIDEO=p.optInt("video",C.PVIDEO); C.PCARTOON=p.optInt("cartoon",C.PCARTOON); C.PCUSTOM=p.optInt("custom",C.PCUSTOM); }
      s.offer=H.EN?o.optString("OFFER_EN"):o.optString("OFFER"); org.json.JSONArray f=o.optJSONArray("OFF"); String z=""; if(f!=null) for(int i=0;i<f.length();i++) z+=(i>0?",":"")+f.optString(i); s.off=z; org.json.JSONObject d=o.optJSONObject("DAY"); if(d!=null){ s.wbn=d.optString("bn"); s.wen=d.optString("en"); } }catch(Exception e){ android.util.Log.w("DIC","site",e); } }
  static String net(String path,String post) throws Exception { java.net.HttpURLConnection c=(java.net.HttpURLConnection)new java.net.URL(C.SITE+path).openConnection(); try{ c.setConnectTimeout(12000); c.setReadTimeout(12000); if(post!=null){ c.setRequestMethod("POST"); c.setDoOutput(true); c.setRequestProperty("Content-Type","application/json; charset=utf-8"); java.io.OutputStream o=c.getOutputStream(); o.write(post.getBytes("UTF-8")); o.close(); }
      if(c.getResponseCode()!=200) throw new Exception("http "+c.getResponseCode()); java.io.InputStream i=c.getInputStream(); java.io.ByteArrayOutputStream z=new java.io.ByteArrayOutputStream(); byte[] q=new byte[4096]; int n; while((n=i.read(q))>0&&z.size()<65536) z.write(q,0,n); i.close(); return z.toString("UTF-8"); } finally { c.disconnect(); } }
  void refresh(){ new Thread(){ public void run(){ try{ final String js=net("/api/site",null); new org.json.JSONObject(js); runOnUiThread(new Runnable(){ public void run(){ if(isFinishing()) return; sp.edit().putString("site",js).putString("siteday",s.yy+"-"+s.mm+"-"+s.dd).apply(); apply(js); v.wake(); } }); }catch(Exception e){ android.util.Log.i("DIC","offline"); } } }.start(); }
  public void lang(String l){ H.EN=l.equals("en"); sp.edit().putString("ui",l).apply(); Art.setLang(s.d,l); s.t=0; s.sw=0; if(s.snd){ s.snd=false; sound(false); } v.g.anims.clear(); apply(sp.getString("site","")); keep(); v.wake(); }
  public void order(String kind){ final String js; try{ D d=s.d; js=new org.json.JSONObject().put("a",d.a).put("b",Art.couple(d)?d.b:"").put("date",d.date).put("type",d.type).put("tpl",d.tpl).put("kind",kind).put("lang",H.EN?"en":"bn").put("src","app").toString(); }catch(Exception e){ return; } new Thread(){ public void run(){ try{ net("/api/order",js); }catch(Exception e){} } }.start(); }
  public void check(String a,String b,String date,final String code){
    final String key=a+"|"+b+"|"+date; final String js; try{ js=new org.json.JSONObject().put("a",a).put("b",b).put("date",date).put("code",code).toString(); }catch(Exception e){ return; } toast(H.tr("কোড মেলানো হচ্ছে"));
    new Thread(){ public void run(){ String k="net"; try{ org.json.JSONObject r=new org.json.JSONObject(net("/api/code",js)); k=r.optBoolean("ok")?r.optString("kind"):""; }catch(Exception e){ android.util.Log.w("DIC","code",e); }
      final String kind=k; runOnUiThread(new Runnable(){ public void run(){ if(!isFinishing()){ App.checked(s,key,kind,MainActivity.this); v.wake(); } } }); } }.start(); }
  public void export(){
    if(working) return; working=true; s.busy=0.01; getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); final D d=Art.unpack(Art.pack(s.d)); final boolean clean=Art.paid(d,s.code); v.wake();
    new Thread(){ public void run(){ Uri u=null; String bad=null; ContentResolver r=getContentResolver(); try{
        ContentValues c=new ContentValues(); c.put("_display_name","dawat-"+d.date+"-"+System.currentTimeMillis()/1000+".mp4"); c.put("mime_type","video/mp4"); c.put("relative_path","Movies/Digital Invitation Card"); c.put("is_pending",1); u=r.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI,c);
        java.io.File tmp=new java.io.File(getCacheDir(),"v.mp4"); Mp4.make(d,photo,clean,tmp.getPath(),new Mp4.Tick(){ public void at(double k){ s.busy=Math.min(0.99,k); } });
        java.io.OutputStream o=r.openOutputStream(u); java.io.InputStream i=new java.io.FileInputStream(tmp); try{ byte[] q=new byte[65536]; int n; while((n=i.read(q))>0) o.write(q,0,n); }finally{ i.close(); o.close(); tmp.delete(); }
        c.clear(); c.put("is_pending",0); r.update(u,c,null,null); }catch(Throwable e){ android.util.Log.e("DIC","export",e); bad=""+e.getMessage(); if(u!=null) try{ r.delete(u,null,null); }catch(Exception x){} }
      final Uri ok=u; final String err=bad; runOnUiThread(new Runnable(){ public void run(){ working=false; s.busy=-1; getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); v.wake(); if(isFinishing()) return; if(err!=null){ box(H.tr("ভিডিও তৈরি হলো না")).setMessage(H.tr("আবার চেষ্টা করুন। না হলে এই লেখাটা আমাদের পাঠান: ")+err).setPositiveButton(H.tr("ঠিক আছে"),null).show(); return; }
        box(H.tr("ভিডিও তৈরি")).setMessage(H.tr("গ্যালারিতে Digital Invitation Card অ্যালবামে আছে।")).setPositiveButton(H.tr("পাঠান"),new DialogInterface.OnClickListener(){ public void onClick(DialogInterface x,int i){ startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("video/mp4").putExtra(Intent.EXTRA_STREAM,ok).putExtra(Intent.EXTRA_TEXT,App.invite(d,"")).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION),H.tr("দাওয়াত পাঠান"))); } }).setNegativeButton(H.tr("দেখুন"),new DialogInterface.OnClickListener(){ public void onClick(DialogInterface x,int i){ try{ startActivity(new Intent(Intent.ACTION_VIEW).setDataAndType(ok,"video/mp4").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)); }catch(Exception e){ toast(H.tr("ভিডিও চালানোর অ্যাপ নেই")); } } }).show(); } }); } }.start(); }
  /** পর্দা */
  class Screen extends View {
    final float den; final AG g; long last=0; boolean run=true; double vel=0,dy0,sy0,px,py; boolean drag=false; VelocityTracker vt; long still=0;
    Screen(Context c){ super(c); den=getResources().getDisplayMetrics().density; g=new AG(den); setContentDescription("Digital Invitation Card"); }
    void wake(){ still=0; postInvalidateOnAnimation(); }
    @Override public WindowInsets onApplyWindowInsets(WindowInsets i){ s.top=i.getSystemWindowInsetTop()/den; s.bot=i.getSystemWindowInsetBottom()/den; wake(); return i.consumeSystemWindowInsets(); }
    @Override protected void onDraw(Canvas c){
      long n=System.nanoTime(); double dt=last==0?0.016:Math.min(0.1,(n-last)/1e9); last=n; s.age+=dt; s.sw+=dt; if(s.play&&s.busy<0&&!(s.snd&&track==null)){ s.t+=dt; double L=Art.dur(s.d); if(s.t>=L){ s.t=0; if(s.snd){ s.snd=false; sound(false); } } }
      if(!drag&&Math.abs(vel)>4){ s.sy+=vel*dt; vel*=Math.pow(0.05,dt); if(s.sy<0){ s.sy=0; vel=0; } if(s.sy>s.max){ s.sy=s.max; vel=0; } } else if(!drag) vel=0;
      c.save(); c.scale(den,den); g.on(c); double y=s.sy; App.app(g,s,getWidth()/den,getHeight()/den); c.restore();
      boolean more=s.live&&s.play||s.busy>=0||s.age<2.5||s.sw<0.6||vel!=0||drag; if(run&&more){ if(s.busy>=0) postInvalidateDelayed(120); else postInvalidateOnAnimation(); } else last=0; }
    @Override public boolean onTouchEvent(MotionEvent e){
      double x=e.getX()/den,y=e.getY()/den; if(vt==null) vt=VelocityTracker.obtain(); vt.addMovement(e);
      switch(e.getActionMasked()){
        case MotionEvent.ACTION_DOWN: px=x; py=y; sy0=s.sy; drag=false; s.press=Math.abs(vel)>60?"":App.find(s,x,y); vel=0; wake(); return true;
        case MotionEvent.ACTION_MOVE: if(!drag&&Math.abs(y-py)>8&&s.busy<0){ drag=true; s.press=""; py=y; } if(drag){ s.sy=Math.max(0,Math.min(s.max,sy0+py-y)); wake(); } return true;
        case MotionEvent.ACTION_UP: vt.computeCurrentVelocity(1000); if(drag){ vel=-vt.getYVelocity()/den; vel=Math.max(-5000,Math.min(5000,vel)); } else if(s.press.length()>0&&s.press.equals(App.find(s,x,y))){ String id=s.press; playSoundEffect(SoundEffectConstants.CLICK); if(s.busy<0) App.act(s,id,MainActivity.this); } s.press=""; drag=false; vt.recycle(); vt=null; wake(); performClick(); return true;
        case MotionEvent.ACTION_CANCEL: s.press=""; drag=false; if(vt!=null){ vt.recycle(); vt=null; } wake(); return true; } return true; }
    @Override public boolean performClick(){ return super.performClick(); }
  }
}
