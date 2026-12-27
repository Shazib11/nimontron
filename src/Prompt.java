package com.digitalinvitationcard.app;
/** এআই কার্টুনের প্রম্পট নিজে থেকে লেখে। প্রতি ধাপ: নাম, কোথায়, লিংক, কী করবেন, প্রম্পট */
public class Prompt extends Bank {
  static String styleEn(D d){
    if(d.style.equals("2d")) return "hand-drawn 2D animated film style, clean ink lines, soft watercolor backgrounds, warm light";
    if(d.style.equals("rik")) return "Bangladeshi rickshaw-art style, bold outlines, saturated pink, yellow and peacock green, ornate floral borders";
    return "polished 3D animated family film style, soft rounded shapes, big expressive eyes, warm cinematic lighting";
  }
  static String pn(String s){ return EN?s:bn(s); }
  static String styleBn(String s){ if(s.equals("2d")) return tr("হাতে আঁকা 2D"); if(s.equals("rik")) return tr("রিকশা আর্ট"); return tr("3D অ্যানিমেশন"); }
  static String eventEn(D d){
    if(d.type.equals("holud")) return "a Bangladeshi Gaye Holud (turmeric) ceremony"; if(d.type.equals("bou")) return "a Bangladeshi wedding reception"; if(d.type.equals("birthday")) return "a child's birthday party in Bangladesh"; if(d.type.equals("anniv")) return "a Bangladeshi wedding anniversary"; if(d.type.equals("onno")) return "a Bengali Annaprashan (first rice) ceremony"; if(d.type.equals("aqiqa")) return "a Bangladeshi Aqiqah family gathering"; return "a Bangladeshi wedding";
  }
  static String whoEn(String w){
    if(w.equals("bor")) return "the groom, in an ivory sherwani with gold embroidery and a magenta turban"; if(w.equals("kone")) return "the bride, in a crimson Banarasi saree with gold border, tikli and jhumka earrings"; if(w.equals("dada")) return "the grandfather, white beard, round glasses, pale panjabi and white cap"; if(w.equals("dadi")) return "the grandmother, silver hair, soft lilac cotton saree"; if(w.equals("khoka")) return "a cheerful little boy in a teal panjabi"; if(w.equals("khuki")) return "a cheerful little girl in a pink frock with two hair buns"; if(w.equals("bor+kone")) return "the bride and the groom standing close together"; return "a friendly rickshaw driver with a red gamcha";
  }
  static String placeEn(D d,int i){ int k=couple(d)?i%4:(i+2)%4; if(k==0) return "a sunny village courtyard with a white alpona on the ground and marigold garlands"; if(k==1) return "a Dhaka rooftop at night, strings of fairy lights, city windows glowing behind"; if(k==2) return "a cosy Dhaka living room with a teal sofa and flower decorations"; return "a river ghat at sunset, clay lamps on the steps, paper lanterns rising"; }
  static String shotEn(int i){ int k=i%4; if(k==0) return "medium shot, slow push-in"; if(k==1) return "wide shot, gentle camera slide to the right"; if(k==2) return "medium close-up, handheld warmth"; return "low angle, slow crane up"; }
  static String moveEn(String w,int i){ if(w.equals("dada")) return "He does a small happy dance with both hands up, then points at the camera"; if(w.equals("dadi")) return "She wipes her hands on her saree, smiles and waves you in"; if(w.equals("bor+kone")) return "They look at each other, laugh, then wave at the camera together"; if(i%2==0) return "Natural blinking, a friendly wave, small head tilt while speaking"; return "Natural blinking, one hand gesture on the key word, a warm smile at the end"; }
  static int steps(D d){ return script(d).length+5; }
  static String[] step(D d,int i){
    String[] ls=script(d); int n=ls.length; String st=styleEn(d); String lk=len(d.looks)>0?" Their look, from the family: "+rep(d.looks,"\n"," ")+".":"";
    if(i==0) return new String[]{tr("চরিত্রের ছবি"),tr("Google Flow (ছবি), বা Gemini, বা ChatGPT"),"https://labs.google/fx/tools/flow",tr("নিজেদের পরিষ্কার একটা ছবি আপলোড করুন, নিচের লেখা পেস্ট করুন। যেটা চেহারার সঙ্গে সবচেয়ে মেলে সেটা রেখে দিন। পরের সব ধাপে এই ছবিটাই লাগবে।"),
      "Turn the people in the attached photo into cartoon characters. Keep each face recognisable: same face shape, eyes, nose, eyebrows, skin tone and hair.\nStyle: "+st+".\nCharacters: "+(couple(d)?whoEn("bor")+"; and "+whoEn("kone"):whoEn("khoka")+", named "+d.a)+"."+lk+"\nFull body, standing side by side, facing the camera, friendly smile, plain light background. Vertical 9:16. No text, no watermark."};
    if(i==1) return new String[]{tr("বাকি চরিত্রের ছবি"),tr("Google Flow (ছবি), বা Gemini, বা ChatGPT"),"https://labs.google/fx/tools/flow",tr("একই চ্যাটে বা প্রজেক্টে পেস্ট করুন, যাতে আঁকার ধরন একই থাকে। দাদু-দাদির আসল ছবি থাকলে সেটাও দিন।"),
      "In exactly the same style as the previous image, draw: "+whoEn("dada")+"; and "+whoEn(couple(d)?"dadi":"khuki")+".\nStyle: "+st+".\nFull body, side by side, plain light background, vertical 9:16. No text, no watermark."};
    if(i<n+2){
      int k=i-2; String ln=ls[k]; int c=ln.indexOf(":"); String w=c>0?ln.substring(0,c):"bor"; String say=c>0?ln.substring(c+1):ln;
      return new String[]{tr("দৃশ্য ")+pn(""+(k+1))+": "+whoName(w),tr("Google Flow (ভিডিও, 9:16, ৮ সেকেন্ড)"),"https://labs.google/fx/tools/flow",tr("চরিত্রের ছবিটা রেফারেন্স (Ingredients) হিসেবে দিন, তারপর পেস্ট করুন। মুখ বদলে গেলে আবার বানান, পরের দৃশ্যে যাবেন না।"),
        "Use the attached character image. Do not change the face, hair, clothes or colours at any point.\nScene: "+placeEn(d,k)+", during "+eventEn(d)+".\nCharacter: "+whoEn(w)+".\nAction: "+moveEn(w,k)+".\nCamera: "+shotEn(k)+". Style: "+st+".\nThe character says in natural Bangladeshi Bangla, lips in sync: \""+say+"\"\nSound: the voice, light room sound, soft festive music far behind.\nVertical 9:16, one continuous 8-second shot. No subtitles, no on-screen text, no extra people talking."}; }
    if(i==n+2){ String all=""; for(int k=0;k<n;k++){ int c=ls[k].indexOf(":"); all=all+(k>0?"\n":"")+whoName(c>0?ls[k].substring(0,c):"bor")+": "+ls[k].substring(c+1); }
      return new String[]{tr("আলাদা কণ্ঠ (না চাইলে বাদ দিন)"),"ElevenLabs","https://elevenlabs.io/app/speech-synthesis",tr("ভিডিওর কণ্ঠ পছন্দ না হলে এখানে বানান। প্রতি চরিত্রের জন্য আলাদা ভয়েস নিন, এক লাইন করে পেস্ট করুন। গ্রাহকের কাজে লাগালে টাকার প্ল্যান লাগবে, ফ্রি প্ল্যানে ব্যবসার অনুমতি নেই।"),all}; }
    if(i==n+3) return new String[]{tr("পেছনের সুর"),tr("ElevenLabs Music, বা Suno"),"https://elevenlabs.io/app/music",tr("গান ছাড়া শুধু সুর নিন, যাতে কথা পরিষ্কার শোনা যায়।"),
      "Instrumental only, no vocals. Festive Bangladeshi "+(couple(d)?"wedding tune: shehnai lead, light tabla, sitar plucks, warm strings":"party tune: playful flute, dotara, hand claps, light dhol")+". Joyful, 100 BPM, "+(n*8+6)+" seconds, soft ending."};
    return new String[]{tr("সব জোড়া দিন"),tr("CapCut (ফোনে ফ্রি)"),"https://www.capcut.com",tr("দৃশ্যগুলো নিচের ক্রমে বসান। একদম শেষে এখান থেকে বানানো যেকোনো অ্যানিমেশনের শেষ ৪ সেকেন্ড দিন, তাতে নাম, তারিখ, ঠিকানা থাকবে।"),
      tr("সাইজ: 9:16, 1080p\nক্রম: দৃশ্য ১ থেকে ")+pn(""+n)+tr(", তারপর শেষ কার্ড\nপ্রতি জোড়ায় হালকা ট্রানজিশন, ০.৩ সেকেন্ড\nসাবটাইটেল একদম নিচে\nসুরের ভলিউম ১৫%, কণ্ঠ ১০০%\nশেষ কার্ডের লেখা: ")+names(d)+" | "+day(d)+", "+dnum(d)+" "+month(d)+", "+clock(d)+" | "+d.venue+", "+d.area};
  }
  static String allSteps(D d){ String o=""; int n=steps(d); for(int i=0;i<n;i++){ String[] s=step(d,i); o=o+tr("ধাপ ")+pn(""+(i+1))+": "+s[0]+tr("\nকোথায়: ")+s[1]+"\n"+s[2]+tr("\nকী করবেন: ")+s[3]+"\n\n"+s[4]+"\n\n----------\n\n"; } return o; }
}
