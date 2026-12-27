/* D1: সব টেবিল দরকার হলে নিজে থেকে তৈরি হয় */
let ready = null;
export function db(env) {
  if (!env.DB) return Promise.resolve(null);
  ready ||= env.DB.batch([
    'CREATE TABLE IF NOT EXISTS settings(k TEXT PRIMARY KEY, v TEXT NOT NULL)',
    "CREATE TABLE IF NOT EXISTS orders(id INTEGER PRIMARY KEY AUTOINCREMENT, at INTEGER NOT NULL, a TEXT, b TEXT, date TEXT, type TEXT, tpl TEXT, kind TEXT, lang TEXT, src TEXT, ref TEXT, status TEXT NOT NULL DEFAULT 'new', note TEXT NOT NULL DEFAULT '')",
    'CREATE TABLE IF NOT EXISTS stats(day TEXT NOT NULL, path TEXT NOT NULL, n INTEGER NOT NULL, PRIMARY KEY(day,path))',
    'CREATE TABLE IF NOT EXISTS words(id INTEGER PRIMARY KEY AUTOINCREMENT, occ TEXT NOT NULL, bn TEXT NOT NULL, en TEXT NOT NULL, at INTEGER NOT NULL)',
    'CREATE TABLE IF NOT EXISTS hits(k TEXT NOT NULL, at INTEGER NOT NULL)',
    'CREATE INDEX IF NOT EXISTS hits_k ON hits(k,at)',
    "CREATE TABLE IF NOT EXISTS ord(id INTEGER PRIMARY KEY AUTOINCREMENT, token TEXT NOT NULL, at INTEGER NOT NULL, a TEXT, b TEXT, date TEXT, type TEXT, tpl TEXT, kind TEXT, lang TEXT, src TEXT, ref TEXT, refc TEXT NOT NULL DEFAULT '', phone TEXT NOT NULL DEFAULT '', trx TEXT NOT NULL DEFAULT '', amount INTEGER NOT NULL DEFAULT 0, status TEXT NOT NULL DEFAULT 'new', note TEXT NOT NULL DEFAULT '')",
    'CREATE UNIQUE INDEX IF NOT EXISTS ord_t ON ord(token)',
    "CREATE TABLE IF NOT EXISTS inv(id TEXT PRIMARY KEY, key TEXT NOT NULL, d TEXT NOT NULL, opt TEXT NOT NULL DEFAULT '{}', date TEXT NOT NULL, at INTEGER NOT NULL, views INTEGER NOT NULL DEFAULT 0, seen INTEGER NOT NULL DEFAULT 0)",
    "CREATE TABLE IF NOT EXISTS rsvp(id INTEGER PRIMARY KEY AUTOINCREMENT, inv TEXT NOT NULL, name TEXT NOT NULL, n INTEGER NOT NULL, yes INTEGER NOT NULL, wish TEXT NOT NULL DEFAULT '', hide INTEGER NOT NULL DEFAULT 0, at INTEGER NOT NULL)",
    'CREATE INDEX IF NOT EXISTS rsvp_i ON rsvp(inv,id)',
    'CREATE TABLE IF NOT EXISTS media(id TEXT PRIMARY KEY, inv TEXT NOT NULL, kind TEXT NOT NULL, mime TEXT NOT NULL, data BLOB NOT NULL, at INTEGER NOT NULL)',
    'CREATE INDEX IF NOT EXISTS media_i ON media(inv)',
    'CREATE TABLE IF NOT EXISTS reviews(id INTEGER PRIMARY KEY AUTOINCREMENT, src TEXT NOT NULL UNIQUE, name TEXT NOT NULL, body TEXT NOT NULL, stars INTEGER NOT NULL, ok INTEGER NOT NULL DEFAULT 0, at INTEGER NOT NULL)',
    "CREATE TABLE IF NOT EXISTS posts(id TEXT PRIMARY KEY, src TEXT NOT NULL, title TEXT NOT NULL, body TEXT NOT NULL, img TEXT NOT NULL DEFAULT '', link TEXT NOT NULL DEFAULT '', occ TEXT NOT NULL DEFAULT '', score INTEGER NOT NULL DEFAULT 0, ok INTEGER NOT NULL DEFAULT 1, at INTEGER NOT NULL)",
    "CREATE TABLE IF NOT EXISTS refs(code TEXT PRIMARY KEY, name TEXT NOT NULL, kind TEXT NOT NULL, off INTEGER NOT NULL, live INTEGER NOT NULL DEFAULT 1, at INTEGER NOT NULL)"
  ].map(q => env.DB.prepare(q))).catch(e => { ready = null; throw e; });
  return ready.then(() => env.DB);
}
export const dhaka = () => { const n = new Date(Date.now() + 6 * 36e5); return [n.getUTCFullYear(), n.getUTCMonth() + 1, n.getUTCDate()]; };
export const iso = d => d[0] + '-' + String(d[1]).padStart(2, '0') + '-' + String(d[2]).padStart(2, '0');
/* SW: অ্যাডমিন থেকে চালু-বন্ধ করা যায় এমন অংশ */
export const SW = { link: 1, wish: 1, photo: 1, review: 1, posts: 1, ref: 1, auto: 1 };
export const DEFAULTS = { WHATSAPP: '', FACEBOOK: '', PAY: '', PIXEL_ID: '', APK: '', OFFER: '', OFFER_EN: '', HERO: '', GSC: '', OFF: [], REFOFF: 10, PRICE: { video: 499, cartoon: 999, custom: 2499 }, SW };
export async function settings(D) { const r = D && await D.prepare("SELECT v FROM settings WHERE k='site'").first(); let s = {}; try { s = r ? JSON.parse(r.v) : {}; } catch {} return { ...DEFAULTS, ...s, PRICE: { ...DEFAULTS.PRICE, ...(s.PRICE || {}) }, SW: { ...SW, ...(s.SW || {}) } }; }
export const get = async (D, k) => { const r = await D.prepare('SELECT v FROM settings WHERE k=?').bind(k).first(); return r ? JSON.parse(r.v) : null; };
export const put = (D, k, v) => D.prepare('INSERT INTO settings(k,v) VALUES(?,?) ON CONFLICT(k) DO UPDATE SET v=excluded.v').bind(k, JSON.stringify(v)).run();
export const now = () => Math.floor(Date.now() / 1000);
const AB = 'abcdefghijkmnpqrstuvwxyz23456789';
export const rid = n => [...crypto.getRandomValues(new Uint8Array(n))].map(x => AB[x % 32]).join('');
export const esc = s => String(s ?? '').replace(/[&<>"]/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' })[c]);
export const digits = s => String(s ?? '').replace(/[০-৯]/g, c => '০১২৩৪৫৬৭৮৯'.indexOf(c)).replace(/\D/g, '');
export const phone = s => { s = digits(s); if (/^01\d{9}$/.test(s)) s = '88' + s; return /^\d{10,15}$/.test(s) ? s : ''; };
export async function refOf(D, s, c) { c = String(c || '').toUpperCase().replace(/[^A-Z0-9]/g, '').slice(0, 16); if (!c || !s.SW.ref) return null; return D.prepare('SELECT code,off,kind FROM refs WHERE code=? AND live=1').bind(c).first(); }
/* ছবি আর শব্দের আসল ধরন ফাইলের প্রথম কয়টা অক্ষর দেখে চিনি, নাম দেখে না */
export function sniff(b) { const h = [...b.slice(0, 12)], t = String.fromCharCode(...h); if (h[0] === 255 && h[1] === 216 && h[2] === 255) return 'image/jpeg'; if (t.startsWith('RIFF') && t.slice(8) === 'WEBP') return 'image/webp'; if (t.startsWith('RIFF') && t.slice(8) === 'WAVE') return 'audio/wav'; if (t.startsWith('\x89PNG')) return 'image/png'; if (t.slice(4, 8) === 'ftyp') return 'audio/mp4'; if (t.startsWith('ID3') || (h[0] === 255 && (h[1] & 224) === 224)) return 'audio/mpeg'; return ''; }
export async function addMedia(D, inv, kind, buf) { const b = new Uint8Array(buf), mime = sniff(b); if (!mime || !mime.startsWith(kind === 'audio' ? 'audio/' : 'image/') || b.length > (kind === 'audio' ? 15e5 : 6e5)) return ''; const id = rid(16); await D.prepare('INSERT INTO media(id,inv,kind,mime,data,at) VALUES(?,?,?,?,?,?)').bind(id, inv, kind, mime, b, now()).run(); return id; }
const hex = b => [...new Uint8Array(b)].map(x => x.toString(16).padStart(2, '0')).join('');
export async function hmac(key, msg) { const e = new TextEncoder(), k = await crypto.subtle.importKey('raw', e.encode(key), { name: 'HMAC', hash: 'SHA-256' }, false, ['sign']); return crypto.subtle.sign('HMAC', k, e.encode(msg)); }
export const mac = async (key, msg) => hex(await hmac(key, msg));
export function same(a, b) { if (typeof a !== 'string' || typeof b !== 'string' || a.length !== b.length) return false; let r = 0; for (let i = 0; i < a.length; i++) r |= a.charCodeAt(i) ^ b.charCodeAt(i); return r === 0; }
/* ঠিকানা (IP) জমা রাখি না, শুধু তার গোপন ছাপ, এক দিনের জন্য */
export async function limit(env, D, request, name, max, secs) {
  const k = name + ':' + (await mac(env.CODE_KEY || 'x', 'ip|' + (request.headers.get('cf-connecting-ip') || ''))).slice(0, 24), now = Math.floor(Date.now() / 1000);
  const r = await D.prepare('SELECT COUNT(*) n FROM hits WHERE k=? AND at>?').bind(k, now - secs).first();
  if (r.n >= max) return false;
  await D.batch([D.prepare('INSERT INTO hits(k,at) VALUES(?,?)').bind(k, now), D.prepare('DELETE FROM hits WHERE at<?').bind(now - 86400)]);
  return true;
}
export const clean = (s, n = 80) => String(s ?? '').normalize('NFC').replace(/[\u0000-\u001f]+/g, ' ').trim().replace(/\s+/g, ' ').slice(0, n);
export async function makeCode(key, kind, a, b, date) { return String(new DataView(await hmac(key, ['v1', kind, a, b, date].join('|'))).getUint32(0) % 90000000 + 10000000); }
export const json = (o, status = 200, h = {}) => new Response(JSON.stringify(o), { status, headers: { 'content-type': 'application/json; charset=utf-8', 'cache-control': 'no-store', ...h } });
export async function body(request, max = 4000) { if (!/^application\/json/.test(request.headers.get('content-type') || '')) return null; const t = await request.text(); if (t.length > max) return null; try { const o = JSON.parse(t); return o && typeof o === 'object' ? o : null; } catch { return null; } }
