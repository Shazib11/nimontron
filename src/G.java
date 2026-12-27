package com.digitalinvitationcard.app;
/** ছবি আঁকার সাধারণ ভাষা: ওয়েবে canvas, অ্যাপে android.graphics.Canvas */
public abstract class G {
  boolean erase=false;
  abstract void save(); abstract void restore(); abstract void tr(double x,double y); abstract void rot(double a);
  abstract void sc(double x,double y); abstract void al(double a); abstract void add(boolean on);
  abstract void begin(); abstract void mv(double x,double y); abstract void ln(double x,double y);
  abstract void qd(double a,double b,double x,double y); abstract void cb(double a,double b,double c,double d,double x,double y);
  abstract void close(); abstract void circ(double x,double y,double r); abstract void el(double x,double y,double rx,double ry);
  abstract void re(double x,double y,double w,double h); abstract void rr(double x,double y,double w,double h,double r);
  abstract void ar(double x,double y,double r,double a0,double a1);
  abstract void fi(String c); abstract void st(String c,double w);
  abstract void lin(double x0,double y0,double x1,double y1,String cols); abstract void rad(double x,double y,double r,String cols);
  abstract void fg(); abstract void sg(double w); abstract void clip();
  abstract void font(String f,double size); abstract double mw(String s);
  abstract void tx(String s,double x,double y,int align,String col); abstract void txg(String s,double x,double y,int align);
  abstract String[] wrap(String s,double w);
  abstract boolean lay(String key,double w,double h); abstract void end(String key,double w,double h);
  abstract void anim(String tag,double x,double y,double w,D d,double t,boolean still);
  abstract boolean photo(double x,double y,double w,double h); abstract boolean hasPhoto();
}
