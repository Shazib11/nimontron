/* Facebook পেজ: নতুন পোস্ট আনে, পড়ে, আর সাইটকে জানায় এখন কোন আয়োজনের চাহিদা বেশি। কারও চালাতে হয় না, সাইটে কেউ এলেই ৩ ঘণ্টা পরপর নিজে দেখে */
import { get, put, now, addMedia, clean, hmac, digits } from './db.js';
const V = 'v25.0', EVERY = 3 * 3600;
const enc = new TextEncoder(), dec = new TextDecoder(), b6 = b => btoa(String.fromCharCode(...new Uint8Array(b))), un = s => Uint8Array.from(atob(s), c => c.charCodeAt(0));
const aes = async env => crypto.subtle.importKey('raw', await hmac(env.CODE_KEY, 'fb-token'), 'AES-GCM', false, ['encrypt', 'decrypt']);
const seal = async (env, t) => { const iv = crypto.getRandomValues(new Uint8Array(12)); return b6(iv) + '.' + b6(await crypto.subtle.encrypt({ name: 'AES-GCM', iv }, await aes(env), enc.encode(t))); };
const open = async (env, s) => { const [a, b] = s.split('.'); return dec.decode(await crypto.subtle.decrypt({ name: 'AES-GCM', iv: un(a) }, await aes(env), un(b))); };
async function graph(env, path, p) { const u = new URL((env.FB_API || 'https://graph.facebook.com') + '/' + V + '/' + path); for (const [k, v] of Object.entries(p)) u.searchParams.set(k, v); const r = await fetch(u, { signal: AbortSignal.timeout(12000) }), j = await r.json().catch(() => ({})); if (!r.ok || j.error) { const e = new Error(clean(j.error?.message || 'http ' + r.status, 200)); e.code = j.error?.code; throw e; } return j; }
/* কথায় কোন আয়োজন, সেটা চেনা। আগেরটা মিললে পরেরটা দেখি না */
const WORDS = [['mehendi', /মেহেদি|মেহেদী|mehe?ndi|henna/i], ['holud', /হলুদ|holud|haldi/i], ['bou', /বউভাত|বৌভাত|ওয়ালিমা|ওয়ালিমা|bou ?bhat|walima|reception/i], ['aqiqa', /আকিকা|aqiqa|akika/i], ['onno', /অন্নপ্রাশন|মুখে ভাত|annaprashan/i], ['birthday', /জন্মদিন|birthday|b'?day/i], ['anniv', /বিবাহবার্ষিকী|anniversary/i], ['eid', /ঈদ|\beid\b/i], ['event', /উদ্বোধন|opening|শোরুম|অফিস|corporate|seminar|সেমিনার/i], ['wedding', /বিয়ে|বিয়ে|বিবাহ|wedding|marriage|বর|কনে|bride|groom|biye/i]];
export const classify = t => (WORDS.find(([, r]) => r.test(t)) || [''])[0];
export const isOffer = t => /ছাড়|ছাড়|ডিসকাউন্ট|discount|\boffer\b|অফার|% ?off/i.test(t);
export const firstLine = (t, n = 110) => { const l = clean(String(t).split('\n').find(x => x.trim()) || '', 400).replace(/#\S+/g, '').trim(); return l.length > n ? l.slice(0, n).replace(/\s\S*$/, '') + '…' : l; };
export async function connect(D, env, q) {
  const app = digits(q.app), secret = String(q.secret || '').trim(), tok = String(q.token || '').trim(); if (!/^[\w.-]{20,600}$/.test(tok)) throw new Error('token'); let t = tok;
  if (app && /^[0-9a-f]{20,64}$/i.test(secret)) t = (await graph(env, 'oauth/access_token', { grant_type: 'fb_exchange_token', client_id: app, client_secret: secret, fb_exchange_token: tok })).access_token;
  let L = []; try { L = (await graph(env, 'me/accounts', { fields: 'id,name,access_token', limit: '100', access_token: t })).data || []; } catch (e) { if (app) throw e; }
  if (!L.length) { const me = await graph(env, 'me', { fields: 'id,name', access_token: t }); L = [{ id: me.id, name: me.name, access_token: t }]; } /* সরাসরি পেজের টোকেন দেওয়া হয়েছে */
  const want = String(q.page || '').trim(), pg = want ? L.find(x => x.id === want) : L.length === 1 ? L[0] : null; if (!pg) return { choose: L.map(x => ({ id: x.id, name: x.name })) };
  await graph(env, pg.id + '/posts', { fields: 'id', limit: '1', access_token: pg.access_token });
  await put(D, 'fb', { id: pg.id, name: clean(pg.name, 80), tok: await seal(env, pg.access_token), long: !!app, at: now() }); return { ok: true, name: pg.name };
}
export async function sync(D, env) {
  const f = await get(D, 'fb'); if (!f) return { error: 'off' }; const st = { at: now(), ok: true, n: 0, err: '' };
  try {
    const access_token = await open(env, f.tok), base = 'id,message,created_time,permalink_url,full_picture'; let r;
    try { r = await graph(env, f.id + '/posts', { fields: base + ',shares,reactions.summary(total_count).limit(0),comments.summary(total_count).limit(0)', limit: '25', access_token }); } catch (e) { if (e.code === 190) throw e; r = await graph(env, f.id + '/posts', { fields: base, limit: '25', access_token }); }
    const L = (r.data || []).filter(p => p.message || p.full_picture), old = new Map((await D.prepare("SELECT id,img,at FROM posts WHERE src='fb'").all()).results.map(x => [x.id, x]));
    for (const p of L) {
      const id = 'f' + p.id.replace(/\D+/g, '-'), at = Math.floor(Date.parse(p.created_time.replace(/([+-]\d\d)(\d\d)$/, '$1:$2')) / 1000) || now(), body = String(p.message || '').normalize('NFC').slice(0, 4000), score = (p.reactions?.summary?.total_count || 0) + 3 * (p.comments?.summary?.total_count || 0) + 5 * (p.shares?.count || 0); let img = old.get(id)?.img || '';
      if (!img && p.full_picture) try { const u = new URL(p.full_picture); if (env.FB_API || (u.protocol === 'https:' && /(^|\.)(fbcdn\.net|facebook\.com|cdninstagram\.com)$/.test(u.hostname))) { const m = await fetch(u, { signal: AbortSignal.timeout(12000) }); if (m.ok) img = await addMedia(D, 'post', 'photo', await m.arrayBuffer()); } } catch (e) { console.error('fb img', e); }
      const link = /^https:\/\/(www\.)?facebook\.com\//.test(p.permalink_url || '') ? p.permalink_url : '';
      await D.prepare("INSERT INTO posts(id,src,title,body,img,link,occ,score,at) VALUES(?,'fb',?,?,?,?,?,?,?) ON CONFLICT(id) DO UPDATE SET title=excluded.title, body=excluded.body, img=excluded.img, link=excluded.link, occ=excluded.occ, score=excluded.score").bind(id, firstLine(body) || f.name, body, img, link, classify(body), score, at).run(); old.delete(id); st.n++;
    }
    /* পেজ থেকে মুছে দেওয়া পোস্ট সাইট থেকেও যায় (শুধু যতদূর দেখা হলো, তার ভেতরে) */
    const low = !L.length ? Infinity : r.data.length < 25 ? 0 : Math.min(...L.map(p => Math.floor(Date.parse(p.created_time.replace(/([+-]\d\d)(\d\d)$/, '$1:$2')) / 1000))); for (const [id, x] of old) if (x.at >= low) await D.batch([D.prepare('DELETE FROM media WHERE id=?').bind(x.img), D.prepare('DELETE FROM posts WHERE id=?').bind(id)]);
  } catch (e) { st.ok = false; st.err = e.code === 190 ? 'expired' : clean(e.message, 200); }
  await put(D, 'fbst', st); await analyse(D); return st;
}
/* শেষ ৬০ দিনের পোস্ট: কোন আয়োজনের পোস্টে সাড়া বেশি। নতুন পোস্টের ওজন বেশি */
export async function analyse(D) {
  const n = now(), P = (await D.prepare('SELECT id,title,body,occ,score,at FROM posts WHERE ok=1 AND at>? ORDER BY at DESC LIMIT 100').bind(n - 60 * 86400).all()).results, m = {};
  for (const p of P) if (p.occ) { const o = m[p.occ] ||= { occ: p.occ, posts: 0, score: 0, w: 0 }; o.posts++; o.score += p.score; o.w += (1 + p.score / 10) * Math.pow(.5, (n - p.at) / (14 * 86400)); }
  const top = Object.values(m).sort((a, b) => b.w - a.w).map(({ w, ...x }) => x), off = P.find(p => isOffer(p.body) && p.at > n - 3 * 86400), best = P.reduce((a, b) => b.score > (a?.score || 0) ? b : a, null);
  const t = { at: n, posts: P.length, top, offer: off ? { text: firstLine(off.body, 150), until: off.at + 3 * 86400 } : null, best: best ? { title: best.title, score: best.score } : null }; await put(D, 'trend', t); return t;
}
/* প্রতি পাতা খোলার সময় ডাকা হয়; সময় হলে একজনই কাজটা নেয় */
export async function tick(D, env) {
  const n = now(); await D.prepare("INSERT OR IGNORE INTO settings(k,v) VALUES('tick','0')").run();
  const r = await D.prepare("UPDATE settings SET v=? WHERE k='tick' AND CAST(v AS INTEGER)<?").bind(String(n), n - EVERY).run(); if (!r.meta.changes) return false;
  /* অনুষ্ঠানের ৯০ দিন পরে অতিথির তথ্য মুছে যায় */
  const cut = new Date(Date.now() - 90 * 864e5).toISOString().slice(0, 10), gone = '(SELECT id FROM inv WHERE date<? AND at<?)', b = [cut, n - 90 * 86400]; await D.batch([D.prepare('DELETE FROM rsvp WHERE inv IN ' + gone).bind(...b), D.prepare('DELETE FROM media WHERE inv IN ' + gone).bind(...b), D.prepare('DELETE FROM inv WHERE date<? AND at<?').bind(...b)]);
  if (await get(D, 'fb')) await sync(D, env); else await analyse(D); return true;
}
export async function trend(D, s) { if (!D || !s.SW.auto) return null; const t = await get(D, 'trend'); if (!t) return null; return { occ: t.top?.[0]?.occ || '', offer: t.offer && t.offer.until > now() ? t.offer.text : '' }; }
