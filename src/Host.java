package com.digitalinvitationcard.app;
/** ফোনের কাজ: লেখা নেওয়া, ছবি, ভিডিও, শেয়ার */
public interface Host {
  void input(String key,String title,String cur,String kind);
  void date(String cur); void time(String cur); void photo(); void export(); void sound(boolean on);
  void copy(String s); void open(String url); void toast(String s); void keep(); void lang(String l); void order(String kind,String phone,String trx); void publish(boolean fresh); void replies(); void check(String a,String b,String date,String code); void choose(String key,String title,String items);
}
