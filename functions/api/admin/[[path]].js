/* অ্যাডমিন প্যানেলের সার্ভার। পাসওয়ার্ড কখনো এখানে আসে না, আসে তার থেকে বানানো চাবি; সেটাও ছাপ করে রাখা হয় */
import { db, settings, limit, clean, makeCode, json, body, mac, same, dhaka, iso } from '../../../lib/db.js';
const TPL = ['dorja', 'kham', 'moyur', 'nodi', 'jamdani', 'rickshaw', 'jonmodin', 'cartoon'], OCC = ['wedding', 'holud', 'bou', 'birthday', 'onno', 'aqiqa', 'anniv'], DAYS = 30;
const get = async (D, k) => { const r = await D.prepare('SELECT v FROM settings WHERE k=?').bind(k).first(); return r ? JSON.parse(r.v) : null; };
const put = (D, k, v) => D.prepare('INSERT INTO settings(k,v) VALUES(?,?) ON CONFLICT(k) DO UPDATE SET v=excluded.v').bind(k, JSON.stringify(v)).run();
const cookie = (v, age) => ({ 'set-cookie': `adm=${v}; Path=/api/admin; HttpOnly; Secure; SameSite=Strict; Max-Age=${age}` });
async function token(env, adm) { const x = Math.floor(Date.now() / 1000) + DAYS * 86400; return x + '.' + await mac(env.CODE_KEY, `adm|${x}|${adm.ver}`); }
async function signed(env, request, adm) { const m = (request.headers.get('cookie') || '').match(/(?:^|;\s*)adm=(\d+)\.([0-9a-f]{64})/); return !!(adm && m && +m[1] > Date.now() / 1000 && same(m[2], await mac(env.CODE_KEY, `adm|${m[1]}|${adm.ver}`))); }
const okdk = q => typeof q?.dk === 'string' && /^[0-9a-f]{64}$/.test(q.dk);
export async function onRequest({ request, env, params }) {
  if (!env.CODE_KEY || !env.DB) return json({ error: 'setup' }, 503);
  const D = await db(env), act = (params.path || []).join('/'), adm = await get(D, 'admin'), M = request.method;
  if (M === 'GET' && act === 'state') return json({ setup: !adm, salt: adm?.salt || null, in: await signed(env, request, adm) });
  if (M === 'POST') { const o = request.headers.get('origin'); if (!o || o !== new URL(request.url).origin) return json({ error: 'origin' }, 403); }
  if (M === 'POST' && act === 'setup') {
    if (adm) return json({ error: 'done' }, 409);
    if (!await limit(env, D, request, 'setup', 10, 3600)) return json({ error: 'wait' }, 429);
    const q = await body(request); if (!env.SETUP_KEY || !same(String(q?.token || ''), env.SETUP_KEY)) return json({ error: 'token' }, 403);
    if (!okdk(q) || !/^[0-9a-f]{32}$/.test(q.salt)) return json({ error: 'bad' }, 400);
    const a = { salt: q.salt, hash: await mac(env.CODE_KEY, 'pw|' + q.dk), ver: crypto.randomUUID() }; await put(D, 'admin', a); return json({ ok: true }, 200, cookie(await token(env, a), DAYS * 86400));
  }
  if (M === 'POST' && act === 'login') {
    if (!adm) return json({ error: 'setup' }, 409);
    if (!await limit(env, D, request, 'login', 8, 900)) return json({ error: 'wait' }, 429);
    const q = await body(request); if (!okdk(q) || !same(adm.hash, await mac(env.CODE_KEY, 'pw|' + q.dk))) return json({ error: 'wrong' }, 403);
    return json({ ok: true }, 200, cookie(await token(env, adm), DAYS * 86400));
  }
  if (M === 'POST' && act === 'logout') return json({ ok: true }, 200, cookie('x', 0));
  if (!await signed(env, request, adm)) return json({ error: 'login' }, 401);
  if (M === 'GET' && act === 'data') {
    const from = iso(dhaka()), d30 = new Date(Date.now() + 6 * 36e5 - 29 * 864e5).toISOString().slice(0, 10);
    const [o, s, t, w, c] = await D.batch([D.prepare('SELECT * FROM orders ORDER BY id DESC LIMIT 300'), D.prepare('SELECT day,SUM(n) n FROM stats WHERE day>=? GROUP BY day ORDER BY day').bind(d30), D.prepare('SELECT path,SUM(n) n FROM stats WHERE day>=? GROUP BY path ORDER BY n DESC LIMIT 12').bind(d30), D.prepare('SELECT * FROM words ORDER BY id DESC'), D.prepare('SELECT status,COUNT(*) n FROM orders GROUP BY status')]);
    return json({ today: from, site: await settings(D), orders: o.results, days: s.results, top: t.results, words: w.results, count: c.results });
  }
  if (M !== 'POST') return json({ error: 'none' }, 404);
  const q = await body(request, 12000); if (!q) return json({ error: 'bad' }, 400);
  if (act === 'settings') {
    const url = s => { s = clean(s, 300); return /^https:\/\/[^\s"'<>]+$/.test(s) ? s : ''; }, num = (n, f) => Number.isFinite(+n) && +n >= 0 && +n < 1e7 ? Math.round(+n) : f, old = await settings(D);
    let wa = String(q.WHATSAPP || '').replace(/[০-৯]/g, c => '০১২৩৪৫৬৭৮৯'.indexOf(c)).replace(/\D/g, ''); if (/^01\d{9}$/.test(wa)) wa = '88' + wa; if (wa && !/^\d{10,15}$/.test(wa)) return json({ error: 'wa' }, 400);
    const s = { WHATSAPP: wa, FACEBOOK: url(q.FACEBOOK), PAY: clean(q.PAY, 120), PIXEL_ID: String(q.PIXEL_ID || '').replace(/\D/g, '').slice(0, 20), APK: url(q.APK), OFFER: clean(q.OFFER, 160), OFFER_EN: clean(q.OFFER_EN, 160), HERO: TPL.includes(q.HERO) ? q.HERO : '', GSC: clean(q.GSC, 100).replace(/[^\w-]/g, ''), OFF: Array.isArray(q.OFF) ? TPL.filter(k => q.OFF.includes(k)) : [], PRICE: { video: num(q.PRICE?.video, old.PRICE.video), cartoon: num(q.PRICE?.cartoon, old.PRICE.cartoon), custom: num(q.PRICE?.custom, old.PRICE.custom) } };
    if (s.OFF.length >= TPL.length) s.OFF = []; if (s.OFF.includes(s.HERO)) s.HERO = ''; await put(D, 'site', s); return json({ ok: true, site: s });
  }
  if (act === 'order') { if (!['new', 'paid', 'done', 'no'].includes(q.status)) return json({ error: 'bad' }, 400); await D.prepare('UPDATE orders SET status=?, note=? WHERE id=?').bind(q.status, clean(q.note, 200), +q.id | 0).run(); return json({ ok: true }); }
  if (act === 'order-delete') { await D.prepare('DELETE FROM orders WHERE id=?').bind(+q.id | 0).run(); return json({ ok: true }); }
  if (act === 'code') { const a = clean(q.a), b = clean(q.b), d = String(q.date || ''), k = q.kind === 'cartoon' ? 'cartoon' : 'video'; if (!a || !/^\d{4}-\d\d-\d\d$/.test(d)) return json({ error: 'bad' }, 400); return json({ ok: true, code: await makeCode(env.CODE_KEY, k, a, b, d) }); }
  if (act === 'word') { const bn = clean(q.bn, 500), en = clean(q.en, 500); if (!bn || !OCC.includes(q.occ)) return json({ error: 'bad' }, 400); await D.prepare('INSERT INTO words(occ,bn,en,at) VALUES(?,?,?,?)').bind(q.occ, bn, en, Math.floor(Date.now() / 1000)).run(); return json({ ok: true }); }
  if (act === 'word-delete') { await D.prepare('DELETE FROM words WHERE id=?').bind(+q.id | 0).run(); return json({ ok: true }); }
  if (act === 'password') { if (!okdk(q) || !/^[0-9a-f]{32}$/.test(q.salt) || !same(adm.hash, await mac(env.CODE_KEY, 'pw|' + q.old))) return json({ error: 'wrong' }, 403); const a = { salt: q.salt, hash: await mac(env.CODE_KEY, 'pw|' + q.dk), ver: crypto.randomUUID() }; await put(D, 'admin', a); return json({ ok: true }, 200, cookie(await token(env, a), DAYS * 86400)); }
  return json({ error: 'none' }, 404);
}
