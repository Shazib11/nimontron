/* শুধু এই ফাইলটা বদলালেই পুরো সাইট আপনার হয়ে যাবে */
const CONFIG={
  BRAND:'Digital Invitation Card',
  WHATSAPP:'',            // দেশের কোডসহ, + ছাড়া। যেমন 8801XXXXXXXXX
  FACEBOOK:'',            // পেজের লিংক
  PAY:'',                 // যেমন 'বিকাশ/নগদ (সেন্ড মানি): 01XXXXXXXXX'
  PIXEL_ID:'',            // Meta Pixel ID, অ্যাডের হিসাব রাখতে
  APK:'',                 // অ্যাপের লিংক (Play Store, বা digital-invitation-card.apk)
  PRICE:{video:499,cartoon:999,custom:2499}
};
/* অ্যাডমিন প্যানেলে যা সেভ করবেন, সেটা এগুলোর ওপরে বসে */
if(typeof window!=='undefined'&&window.SITE)Object.assign(CONFIG,window.SITE);
