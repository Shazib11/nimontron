# Digital Invitation Card

চলন্ত দাওয়াতের ওয়েবসাইট, Facebook অ্যাডের ল্যান্ডিং পেজ আর আলাদা নেটিভ Android অ্যাপ।

| ফোল্ডার | কী আছে |
|---|---|
| `web/` | পুরো ওয়েবসাইট। `index.html` মূল সাইট, `landing.html` অ্যাডের পাতা, `i.html` অতিথির পাতা |
| `web/config.js` | WhatsApp নম্বর, দাম, বিকাশ, Pixel ID |
| `src/` | অ্যানিমেশন, কার্টুন, প্রম্পট আর অ্যাপের কোড (Java) |
| `android/` | Android Studio প্রজেক্ট |
| `functions/`, `lib/` | সার্ভার: অ্যাডমিন, অর্ডার, কোড, রোজকার লেখা, sitemap |
| `android/store/` | Play Store-এর লেখা, স্ক্রিনশট, ব্যানার |

## রোজকার নিয়ন্ত্রণ
সবকিছু অ্যাডমিন প্যানেল থেকে: `/admin`। WhatsApp নম্বর, দাম, ঘোষণা, ডিজাইন চালু বা বন্ধ, অর্ডার, কোড, দাওয়াতের লেখা। কোডে হাত দিতে হয় না।

## সার্ভার (Cloudflare Pages)
- Build command খালি, Build output directory: `web`
- D1 ডেটাবেস বাইন্ডিং: `DB`
- গোপন চাবি: `CODE_KEY` (কোড আর লগ ইনের জন্য), `SETUP_KEY` (প্রথমবার পাসওয়ার্ড ঠিক করার জন্য)। রিপোতে কখনো রাখবেন না
- পাসওয়ার্ড ভুলে গেলে D1-এ `DELETE FROM settings WHERE k='admin'` চালিয়ে সেটআপ লিংক আবার খুলুন

## রোজ যা নিজে থেকে বদলায়
প্রথম পাতার ডিজাইন ও নাম, আজকের দাওয়াতের লেখা, বাংলা তারিখ, সামনের শুক্রবার আর sitemap-এর তারিখ। হিসাবটা তারিখ ধরে (`src/Bank.java`), তাই কিছু চালিয়ে রাখতে হয় না।

## কোড বদলালে
1. নকশা: `src/Art.java`, পাতার লেখা: `site/` আর `tools/content.py`, ইংরেজি অনুবাদ: `tools/en.tsv`
2. `python3 tools/site.py && python3 tools/build.py`

## Play Store
Android Studio দিয়ে `android/` খুলুন, তারপর Build > Generate Signed App Bundle. চাবির ফাইল (keystore) হারালে অ্যাপ আর আপডেট করা যায় না, তাই আলাদা জায়গায় রাখুন।

ফন্ট: Noto Serif Bengali, Noto Sans Bengali, Cormorant Garamond (SIL Open Font License)। ভিডিও প্যাকার: mp4-muxer (MIT)।
