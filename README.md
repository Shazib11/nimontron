# Digital Invitation Card

চলন্ত দাওয়াতের ওয়েবসাইট, Facebook অ্যাডের ল্যান্ডিং পেজ আর আলাদা নেটিভ Android অ্যাপ।

| ফোল্ডার | কী আছে |
|---|---|
| `web/` | পুরো ওয়েবসাইট। `index.html` মূল সাইট, `landing.html` অ্যাডের পাতা, `i.html` অতিথির পাতা |
| `web/config.js` | WhatsApp নম্বর, দাম, বিকাশ, Pixel ID |
| `src/` | অ্যানিমেশন, কার্টুন, প্রম্পট আর অ্যাপের কোড (Java) |
| `android/` | Android Studio প্রজেক্ট |
| `functions/` | টাকা দেওয়া কোড মেলানোর সার্ভার (Cloudflare Pages Functions) |

## আগে যা বদলাবেন
1. `web/config.js`: `WHATSAPP`, `PAY`, `PRICE`, `PIXEL_ID`
2. `src/C.java`: একই তথ্য অ্যাপের জন্য।
3. সাইটের ঠিকানা: https://digital-invitation-card.pages.dev (`web/*.html` আর `src/C.java` এর `SITE` এ বসানো আছে)

## সাইট চালু (Cloudflare Pages)
Workers & Pages > Create > Pages > Connect to Git > এই রিপো। Build command খালি, Build output directory: `web`. গোপন চাবি `CODE_KEY` প্রজেক্টের Settings > Variables and Secrets-এ থাকে, রিপোতে কখনো রাখবেন না

## ডিজাইন বদলালে
`src/Art.java` বদলে রিপোর মূল ফোল্ডার থেকে `python3 tools/build.py` চালান। এতে `web/engine.js` নতুন হয়।

## Play Store
Android Studio দিয়ে `android/` খুলুন, তারপর Build > Generate Signed App Bundle. চাবির ফাইল (keystore) হারালে অ্যাপ আর আপডেট করা যায় না, তাই আলাদা জায়গায় রাখুন।

ফন্ট: Noto Serif Bengali, Noto Sans Bengali, Cormorant Garamond (SIL Open Font License)। ভিডিও প্যাকার: mp4-muxer (MIT)।
