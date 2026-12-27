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
    'CREATE INDEX IF NOT EXISTS hits_k ON hits(k,at)'
  ].map(q => env.DB.prepare(q))).catch(e => { ready = null; throw e; });
  return ready.then(() => env.DB);
}
export const dhaka = () => { const n = new Date(Date.now() + 6 * 36e5); return [n.getUTCFullYear(), n.getUTCMonth() + 1, n.getUTCDate()]; };
export const iso = d => d[0] + '-' + String(d[1]).padStart(2, '0') + '-' + String(d[2]).padStart(2, '0');
export const DEFAULTS = { WHATSAPP: '', FACEBOOK: '', PAY: '', PIXEL_ID: '', APK: '', OFFER: '', OFFER_EN: '', HERO: '', GSC: '', OFF: [], PRICE: { video: 499, cartoon: 999, custom: 2499 } };
export async function settings(D) { const r = D && await D.prepare("SELECT v FROM settings WHERE k='site'").first(); let s = {}; try { s = r ? JSON.parse(r.v) : {}; } catch {} return { ...DEFAULTS, ...s, PRICE: { ...DEFAULTS.PRICE, ...(s.PRICE || {}) } }; }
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
