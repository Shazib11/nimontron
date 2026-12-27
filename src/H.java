package com.digitalinvitationcard.app;
public class H {
  static String rep(String s,String a,String b){ return s.replace(a,b); }
  static int len(String s){ return s.length(); }
  static String a2(String c,double a){ int v=(int)Math.round(Math.max(0,Math.min(1,a))*255); String h=Integer.toHexString(v); return c.substring(0,7)+(h.length()<2?"0"+h:h); }
  static void hole(G g){ g.erase=true; } static void hole2(G g){ g.erase=false; }
  static String b64(String s){ try{ return android.util.Base64.encodeToString(s.getBytes("UTF-8"),android.util.Base64.URL_SAFE|android.util.Base64.NO_WRAP|android.util.Base64.NO_PADDING); }catch(Exception e){ return ""; } }
  static String enc(String s){ try{ return java.net.URLEncoder.encode(s,"UTF-8").replace("+","%20"); }catch(Exception e){ return ""; } }
}
