# Session: Digital Invitation Card

নতুন চ্যাট বা নতুন ডেভেলপার এই ফাইলটা আগে পড়ুন। গোপন কোনো চাবি এখানে নেই।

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
