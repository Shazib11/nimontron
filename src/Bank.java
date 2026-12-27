package com.digitalinvitationcard.app;
/** প্রতিদিনের বদল: তারিখ ধরে হিসাব হয়, তাই কেউ কিছু না করলেও রোজ নতুন কিছু আসে। সারি: অনুষ্ঠান#বাংলা#English */
public class Bank extends Art {
  static String[] ROWS=new String[]{
"wedding#পরম করুণাময়ের অশেষ রহমতে [তারিখ], [সময়] আমাদের ছেলে [বর] ও [কনে]-এর শুভ বিবাহ। আপনার দোয়া আর উপস্থিতি ছাড়া এই আনন্দ পূর্ণ হবে না। সপরিবারে আসবেন, ইনশাআল্লাহ।#By the grace of the Almighty, our son [groom] will marry [bride] on [date] at [time]. Our joy will not be complete without your prayers and your presence. Please come with your family.",
"holud#হলুদের রঙে, গানের তালে, হাসির রোলে আমাদের একটা সন্ধ্যা চাই। [তারিখ], [কনে]-এর গায়ে হলুদ। হলুদ বা কমলা পোশাক পরে চলে আসুন।#We want one evening of yellow, music and laughter. Join us for the Gaye Holud of [bride] on [date]. Wear yellow or orange, and come ready to dance.",
"birthday#আমাদের ছোট্ট [নাম] [বয়স] বছরে পা দিচ্ছে! কেক কাটা [সময়], তার আগেই চলে আসবেন। উপহার নয়, আপনার আদরটাই ওর সবচেয়ে দরকার।#Our little [name] is turning [age]! We cut the cake at [time], so please come a little early. No gifts needed, your love is what matters most.",
"bou#আমাদের ঘরে নতুন বউ এসেছে। [তারিখ], [সময়] বউভাতের আয়োজনে আপনি সপরিবারে এসে নতুন জীবনের জন্য দোয়া করে যাবেন।#Our home has welcomed a new bride. Please join us with your family for the reception on [date] at [time], and bless the couple as they begin their life together.",
"onno#আমাদের [নাম]-এর মুখে প্রথম ভাত উঠবে [তারিখ]। বড়দের আশীর্বাদে শুরু হোক ওর নতুন স্বাদের পথচলা। আপনার উপস্থিতি একান্ত কামনা করি।#Our [name] will taste rice for the first time on [date]. May this new journey begin with the blessings of the elders. We warmly look forward to seeing you.",
"wedding#প্রজাপতির আশীর্বাদে [তারিখ] গোধূলি লগ্নে [বর] ও [কনে]-এর শুভ পরিণয়। আপনার আশীর্বাদে ওদের নতুন জীবন সুন্দর হোক।#With the blessings of Prajapati, [groom] and [bride] will be married at dusk on [date]. May your good wishes make their new life beautiful.",
"aqiqa#আলহামদুলিল্লাহ, আমাদের ঘর আলো করে এসেছে [নাম]। [তারিখ] ওর আকিকা উপলক্ষে আপনি সপরিবারে আমন্ত্রিত। ওর জন্য দোয়া করবেন।#Alhamdulillah, [name] has filled our home with light. You and your family are invited to the Aqiqah on [date]. Please keep our child in your prayers.",
"anniv#একসঙ্গে [সংখ্যা] বছর! ঝগড়া, অভিমান, চা আর হাসি মিলিয়ে দারুণ একটা পথ। [তারিখ] সন্ধ্যায় আমাদের সঙ্গে সেই গল্পে বসবেন।#[number] years together! Small fights, long talks, endless tea and a lot of laughter. Come and share the story with us on the evening of [date].",
"holud#বাটা হলুদ তৈরি, গানের তালিকা তৈরি, শুধু আপনি বাকি। [তারিখ] সন্ধ্যা [সময়] থেকে [বর]-এর গায়ে হলুদ, [জায়গা]।#The turmeric is ground and the playlist is ready. Only you are missing. [groom]'s Holud night starts at [time] on [date], at [venue].",
"wedding#দুই পরিবার, এক উঠোন, একটা নতুন গল্প। [তারিখ] [বর] ও [কনে]-এর বিয়েতে আপনার জন্য একটা আসন রাখা আছে।#Two families, one courtyard, one new story. A seat is waiting for you at the wedding of [groom] and [bride] on [date].",
"birthday#সুপারহিরো [নাম]-এর জন্মদিনে সব বন্ধুদের ডাক পড়েছে! [তারিখ], [সময়], [জায়গা]। খেলা হবে, কেক হবে, আর হবে অনেক হইচই।#Calling all friends of superhero [name]! [date], [time], [venue]. There will be games, cake and plenty of noise.",
"bou#বিয়ের ব্যস্ততায় ঠিকমতো কথা হয়নি অনেকের সঙ্গে। বউভাতের দিন, [তারিখ], একসঙ্গে বসে খাব আর গল্প করব। আসবেন কিন্তু।#In the rush of the wedding we could not talk to everyone properly. At the reception on [date] we will sit, eat and catch up. Do come.",
"onno#ছয় মাসের [নাম] এখন ভাত খেতে শিখবে! [তারিখ] দুপুরে মামার কোলে বসে প্রথম পায়েস। এই মিষ্টি মুহূর্তে আপনাকে পাশে চাই।#Six-month-old [name] is ready for a first taste of payesh, sitting on uncle's lap at noon on [date]. We want you beside us for this sweet moment.",
"wedding#কার্ড ছোট, কিন্তু দাওয়াতটা অনেক বড় মন থেকে। [বর] ও [কনে]-এর বিয়ে [তারিখ], [জায়গা]। আপনি এলে আমাদের দিনটা সুন্দর হবে।#The card is small, but the invitation comes from a full heart. [groom] and [bride] are getting married on [date] at [venue]. Your presence will make our day.",
"anniv#বাবা-মায়ের বিয়ের [সংখ্যা] বছর পূর্ণ হলো। ওঁদের না জানিয়ে আমরা একটা আয়োজন করছি। [তারিখ] ঠিক [সময়] চলে আসবেন, আগে থেকে কিছু বলবেন না!#Our parents complete [number] years of marriage, and we are planning a surprise. Please be there at [time] sharp on [date], and do not tell them!",
"aqiqa#নতুন অতিথির নাম রাখা হবে [তারিখ]। আকিকার দাওয়াতে এসে নামটা প্রথম শুনবেন আপনারাই। দুপুরের খাবার একসঙ্গে খাব।#We will announce our baby's name on [date]. Come to the Aqiqah and be the first to hear it. Lunch is on us.",
"holud#আলপনা আঁকা উঠোনে বসবে হলুদের আসর। মেহেদি শুরু বিকেল [সময়], গান তার পরে। [কনে]-এর জন্য এক চিমটি হলুদ আপনার হাত থেকেও চাই।#The Holud will sit in a courtyard painted with alpona. Mehendi begins at [time], music follows. We want a pinch of turmeric for [bride] from your hands too.",
"wedding#সবাই বলে বিয়ে মানে অনেক কাজ। আমরা বলি, বিয়ে মানে আপনাদের সঙ্গে দেখা হওয়া। [তারিখ], [সময়], [জায়গা]। অপেক্ষায় থাকব।#People say a wedding is a lot of work. We say it is a chance to see you all. [date], [time], [venue]. We will be waiting.",
"birthday#এক বছর আগে এই দিনে [নাম] প্রথম আমাদের দিকে তাকিয়েছিল। [তারিখ] ওর প্রথম জন্মদিন। ওর হাসিটা দেখতে চলে আসুন।#One year ago today, [name] looked at us for the first time. The first birthday is on [date]. Come and see that smile.",
"bou#[বর] ও [কনে]-এর বউভাতে আপনার নিমন্ত্রণ। শুক্রবার দুপুর [সময়], [জায়গা]। কাচ্চি গরম থাকতে থাকতে চলে আসবেন।#You are invited to the reception of [groom] and [bride]. Friday at [time], [venue]. Come while the kacchi is still hot.",
"wedding#লাল শাড়ি, সাদা শেরওয়ানি, আর আপনাদের দোয়া। এই তিনটা হলেই আমাদের বিয়ে সম্পূর্ণ। [তারিখ] দেখা হচ্ছে।#A red saree, an ivory sherwani and your prayers. With these three, our wedding is complete. See you on [date].",
"onno#ঠাকুরের প্রসাদ আর গুরুজনদের আশীর্বাদ নিয়ে [তারিখ] শুভ অন্নপ্রাশন। আমাদের [নাম]-কে আশীর্বাদ করতে সবান্ধবে আসবেন।#With prasad and the blessings of our elders, we celebrate the Annaprashan of [name] on [date]. Please come with your loved ones and bless our child.",
"anniv#প্রথম বিবাহবার্ষিকী! এক বছরে শিখেছি, ভালোবাসা মানে শেষ সিঙাড়াটা ছেড়ে দেওয়া। [তারিখ] সন্ধ্যায় সিঙাড়া থাকবে সবার জন্য।#Our first anniversary! One year has taught us that love means giving away the last singara. On the evening of [date] there will be enough for everyone.",
"holud#দুই বাড়ির হলুদ এবার এক ছাদে। [তারিখ] রাতে [বর] আর [কনে]-এর হলুদ সন্ধ্যা। নাচের দল এখনো একজন কম, আপনি কি আসছেন?#Two Holuds under one roof this time. [groom] and [bride] celebrate together on the night of [date]. The dance group is one person short. Are you coming?",
"birthday#ডাইনোসর, রকেট আর অনেক বেলুন! [নাম]-এর জন্মদিনের আসর [তারিখ] বিকেল [সময়]। বড়দের জন্য চা থাকবে।#Dinosaurs, rockets and a lot of balloons! [name]'s birthday party is at [time] on [date]. There will be tea for the grown-ups.",
"wedding#দাদু বলতেন, ভালো খবর দেরি করে দিতে নেই। তাই আগেভাগে জানাই, [তারিখ] আমাদের [কনে]-এর বিয়ে [বর]-এর সঙ্গে। তারিখটা খালি রাখবেন।#Grandpa used to say good news should never wait. So we are telling you early: our [bride] is marrying [groom] on [date]. Please keep the day free.",
"aqiqa#আল্লাহর রহমতে আমাদের কন্যা [নাম]-এর আকিকা [তারিখ] বাদ জোহর। আপনার দোয়াই ওর সবচেয়ে বড় উপহার।#By the mercy of Allah, the Aqiqah of our daughter [name] will be held after Zuhr on [date]. Your prayers are the greatest gift for her.",
"bou#শহরের বন্ধু, গ্রামের আত্মীয়, অফিসের সহকর্মী, সবাইকে একসঙ্গে পাওয়ার দিন এটাই। [তারিখ] বউভাত, [জায়গা]।#Friends from the city, family from the village, colleagues from work: this is the day we get everyone together. Reception on [date], [venue].",
"anniv#পঁচিশ বছর আগে যাঁরা আমাদের বিয়েতে ছিলেন, তাঁদের আবার একসঙ্গে দেখতে চাই। রজতজয়ন্তীর আয়োজন [তারিখ], [জায়গা]।#We want to see everyone who stood with us twenty-five years ago. Our silver jubilee is on [date], at [venue].",
"wedding#ঘরোয়া আয়োজনে, কাছের মানুষদের নিয়ে আমাদের আকদ [তারিখ]। ছোট তালিকায় আপনার নামটা সবার আগে লিখেছি।#Our Akd will be a small gathering of close people on [date]. It is a short list, and your name was the first one on it."
  };
  static String[] row(int i){ return ROWS[i].split("#"); }
  static int dayNo(int y,int m,int d){ return jdn(y,m,d)-jdn(2026,12,27); }
  static int pick(int n,int len){ int k=n%len; return k<0?k+len:k; }
  /** আজকের লেখা, নকশা, রং, নাম */
  static int todayRow(int y,int m,int d){ return pick(dayNo(y,m,d),ROWS.length); }
  static String todayTpl(int y,int m,int d){ String[] q=new String[]{"kham","moyur","dorja","jamdani","nodi","rickshaw"}; return q[pick(dayNo(y,m,d),6)]; }
  static int todayPal(int y,int m,int d){ return pick(dayNo(y,m,d)*3,4); }
  static String[] todayNames(int y,int m,int d,boolean en){
    String[] b=new String[]{"রাফি#নুসরাত","তানভীর#মিম","অর্ণব#তিথি","সাকিব#জারিন","ফাহিম#লামিয়া","দীপ্ত#প্রিয়া","ইমন#সাদিয়া","নাঈম#তাসনিম","রোহান#ঐশী","আবির#মেহজাবিন","জুনায়েদ#ফারিহা"};
    String[] e=new String[]{"Rafi#Nusrat","Tanvir#Mim","Arnab#Tithi","Sakib#Zarin","Fahim#Lamia","Dipto#Priya","Imon#Sadia","Nayeem#Tasnim","Rohan#Oishi","Abir#Mehzabin","Junaid#Fariha"};
    int k=pick(dayNo(y,m,d),11); return (en?e[k]:b[k]).split("#");
  }
  static String occ(String k){ if(k.equals("holud")) return tr("গায়ে হলুদ"); if(k.equals("bou")) return tr("বউভাত"); if(k.equals("anniv")) return tr("বিবাহবার্ষিকী"); if(k.equals("birthday")) return tr("জন্মদিন"); if(k.equals("onno")) return tr("অন্নপ্রাশন"); if(k.equals("aqiqa")) return tr("আকিকা"); return tr("বিয়ে"); }
}
