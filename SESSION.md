# Session: Digital Invitation Card

নতুন চ্যাট বা নতুন ডেভেলপার এই ফাইলটা আগে পড়ুন। গোপন কোনো চাবি এখানে নেই।

## এখনকার অবস্থা (২৮ ডিসেম্বর ২০২৬)
দাওয়াত কার্ড এখন Design Masters ওয়েবসাইটের ভেতরে (repo `Shazib11/designmasters`, `src/invite/`)। বানানোর পাতা https://designmasters.pages.dev/dawat , একমাত্র অ্যাডমিন https://designmasters.pages.dev/admin । এই পুরোনো সাইটের সব পাতা আর `/admin` সেখানে চলে যায় (`functions/_middleware.js`)। নতুন কাজ সেখানেই করুন।

## কী জিনিস
nimontron.net-এর মতো ব্যবসা, নিজের নামে: বাংলা আর ইংরেজি ওয়েবসাইট, আলাদা নেটিভ Android অ্যাপ (WebView না), Facebook বুস্টের ল্যান্ডিং পেজ, অ্যাডমিন প্যানেল। মালিকের সঙ্গে Banglish-এ কথা বলতে হয়।

- Live: https://digital-invitation-card.pages.dev (`/en/` ইংরেজি, `/landing` বুস্টের পাতা, `/admin` প্যানেল)
- Repo: https://github.com/Shazib11/nimontron (branch `main`)
- Cloudflare account `59d65344d6baef39a4a696908cb8b0d2`, Pages project `digital-invitation-card`, output `web`, D1 `digital-invitation-card` (`baeac4de-bb39-4fcb-8023-928eb9d50965`, binding `DB`), secrets `CODE_KEY`, `SETUP_KEY`
- GitHub push করলে নিজে deploy হয় না। Cloudflare connector দিয়ে `POST /accounts/{id}/pages/projects/digital-invitation-card/deployments` (FormData, `branch=main`) দিতে হয়।

## কোড কোথায়
- `src/*.java`: আঁকার ইঞ্জিন আর অ্যাপ। `Art.java` ডিজাইন, `Bank.java` রোজের লেখা, `App.java` অ্যাপের পর্দা, `MainActivity.java` ফোনের কাজ
- `tools/build.py`: Java থেকে `web/engine.js` আর `lib/engine.mjs` বানায়। `tools/site.py`: সব পাতা আর অনুবাদ বানায় (`tools/en.tsv`, `tools/content.py`, `site/*.html`)
- `web/`: তৈরি সাইট। `functions/` আর `lib/`: Cloudflare-এর সার্ভার
- `android/`: Gradle প্রজেক্ট, `android/store/`: Play Store-এর লেখা আর ছবি
- বদলের পর: `python3 tools/site.py` তারপর `python3 tools/build.py`

## সাবধান
- `src/Art.java`, `Bank.java`, `Prompt.java`, `App.java` সীমিত Java-তে লেখা: lambda না, `in` নামের ভেরিয়েবল না, `split("|")` না, `g.lay`/`g.end` জোড়ায়
- দাম খোলার কোড সার্ভারে মেলে, `CODE_KEY` বদলালে আগের সব কোড অচল

## কী কী আছে (২৭ ডিসেম্বর ২০২৬)
- ১২টা ডিজাইন, ১০ রকম আয়োজন, ১২ রকম কার্টুন চরিত্র, ভিডিও নামানো, এআই প্রম্পট
- `/d/xxxxxxxx?g=নাম`: অতিথির ছোট লিংক (RSVP, শুভেচ্ছা, ছবি, গান, ম্যাপ, ক্যালেন্ডার, পরে ধন্যবাদ)। `/amar-dawat#id.key`: গ্রাহকের নিজের পাতা। চাবি শুধু # অংশে, D1-এ থাকে তার ছাপ
- অর্ডার: গ্রাহক TrxID দেন, অ্যাডমিন "টাকা পেয়েছি" চাপলে গ্রাহকের ফোনে নিজে খোলে। রেফার আর রিসেলার কোড আছে
- Facebook: `lib/fb.js`। অ্যাডমিনে App ID, Secret, Token দিলে ৩ ঘণ্টা পরপর (কেউ সাইটে এলে) পোস্ট আনে, কোন আয়োজনের পোস্টে সাড়া বেশি দেখে গ্যালারি সাজায়। Token `CODE_KEY` দিয়ে লুকানো
- ব্লগ আর পেজের পোস্ট: `/khobor`, `/en/news`। মতামত অ্যাডমিন দেখালে তবেই ওঠে
- D1 টেবিল নিজে তৈরি হয়: `lib/db.js`

## অন্য ওয়েবসাইটে ঢোকানো
পুরো সাইট iframe-এ চলে (`/admin` বাদে, ওটা নিরাপত্তার জন্য বন্ধ):
```html
<iframe src="https://digital-invitation-card.pages.dev/" style="width:100%;height:100vh;border:0" allow="autoplay; clipboard-write" title="Digital Invitation Card"></iframe>
```
নিজের কোডে মেশাতে চাইলে `web/`, `functions/`, `lib/` একসঙ্গে লাগে, সঙ্গে D1 `DB` আর `CODE_KEY`, `SETUP_KEY`। সবচেয়ে সহজ: নিজের ডোমেইনের সাবডোমেইন (যেমন invite.example.com) এই Pages project-এ যুক্ত করা।

## বাকি (মালিকের হাতে)
- অ্যাডমিন পাসওয়ার্ড ঠিক করা (সেটআপ লিংক আগের চ্যাটে দেওয়া। হারালে Cloudflare-এ নতুন `SETUP_KEY` বসিয়ে `/admin#setup-<key>` খুলুন; পাসওয়ার্ড হারালে D1-এর `settings` থেকে `admin` সারিটা মুছতে হবে)
- WhatsApp আর বিকাশ নম্বর, Facebook যুক্ত করা, Google Search Console, আসল ফোনে অ্যাপ পরীক্ষা, Play Store অ্যাকাউন্ট, নিজের ডোমেইন, বিকাশ মার্চেন্ট (পুরো অটো পেমেন্ট)
