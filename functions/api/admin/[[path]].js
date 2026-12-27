/* অ্যাডমিন প্যানেলের সার্ভার। পাসওয়ার্ড কখনো এখানে আসে না, আসে তার থেকে বানানো চাবি; সেটাও ছাপ করে রাখা হয় */
import { db, settings, limit, clean, makeCode, json, body, mac, same, dhaka, iso, get, put, SW, rid, now, addMedia } from '../../../lib/db.js';
import { connect, sync, analyse, classify } from '../../../lib/fb.js';
import { TPL, keyHash, wipe } from '../../../lib/inv.js';
const OCC = ['wedding', 'holud', 'mehendi', 'bou', 'birthday', 'onno', 'aqiqa', 'anniv', 'eid', 'event'], DAYS = 30;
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
    const [o, s, t, w, c] = await D.batch([D.prepare('SELECT * FROM ord ORDER BY id DESC LIMIT 300'), D.prepare('SELECT day,SUM(n) n FROM stats WHERE day>=? GROUP BY day ORDER BY day').bind(d30), D.prepare('SELECT path,SUM(n) n FROM stats WHERE day>=? GROUP BY path ORDER BY n DESC LIMIT 12').bind(d30), D.prepare('SELECT * FROM words ORDER BY id DESC'), D.prepare('SELECT status,COUNT(*) n FROM ord GROUP BY status')]);
    return json({ today: from, site: await settings(D), orders: o.results, days: s.results, top: t.results, words: w.results, count: c.results });
  }
  if (M === 'GET' && act.startsWith('list/')) {
    const w = act.slice(5), all = async q => (await D.prepare(q).all()).results;
    if (w === 'inv') return json({ rows: await all("SELECT i.id,i.d,i.date,i.at,i.views,(SELECT COUNT(*) FROM rsvp r WHERE r.inv=i.id AND r.yes=1) yes,(SELECT COALESCE(SUM(n),0) FROM rsvp r WHERE r.inv=i.id AND r.yes=1) heads,(SELECT COUNT(*) FROM media m WHERE m.inv=i.id) files FROM inv i ORDER BY i.at DESC LIMIT 200") });
    if (w === 'reviews') return json({ rows: await all('SELECT * FROM reviews ORDER BY ok, at DESC LIMIT 200') });
    if (w === 'refs') return json({ rows: await all("SELECT r.*,(SELECT COUNT(*) FROM ord o WHERE o.refc=r.code) tried,(SELECT COUNT(*) FROM ord o WHERE o.refc=r.code AND o.status IN ('paid','done')) sold,(SELECT COALESCE(SUM(amount),0) FROM ord o WHERE o.refc=r.code AND o.status IN ('paid','done')) money FROM refs r ORDER BY r.at DESC LIMIT 300") });
    if (w === 'posts') { const f = await get(D, 'fb'); return json({ rows: await all('SELECT id,src,title,body,img,link,occ,score,ok,at FROM posts ORDER BY at DESC LIMIT 100'), fb: f && { id: f.id, name: f.name, long: f.long, at: f.at }, st: await get(D, 'fbst'), trend: await get(D, 'trend') }); }
    return json({ error: 'none' }, 404);
  }
  if (M !== 'POST') return json({ error: 'none' }, 404);
  if (act === 'photo') { const b = await request.arrayBuffer(), m = b.byteLength < 6e5 ? await addMedia(D, 'post', 'photo', b) : ''; return m ? json({ ok: true, id: m }) : json({ error: 'photo' }, 400); }
  const q = await body(request, 40000); if (!q) return json({ error: 'bad' }, 400);
  if (act === 'settings') {
    const url = s => { s = clean(s, 300); return /^https:\/\/[^\s"'<>]+$/.test(s) ? s : ''; }, num = (n, f) => Number.isFinite(+n) && +n >= 0 && +n < 1e7 ? Math.round(+n) : f, old = await settings(D);
    let wa = String(q.WHATSAPP || '').replace(/[০-৯]/g, c => '০১২৩৪৫৬৭৮৯'.indexOf(c)).replace(/\D/g, ''); if (/^01\d{9}$/.test(wa)) wa = '88' + wa; if (wa && !/^\d{10,15}$/.test(wa)) return json({ error: 'wa' }, 400);
    const s = { WHATSAPP: wa, FACEBOOK: url(q.FACEBOOK), PAY: clean(q.PAY, 120), PIXEL_ID: String(q.PIXEL_ID || '').replace(/\D/g, '').slice(0, 20), APK: url(q.APK), OFFER: clean(q.OFFER, 160), OFFER_EN: clean(q.OFFER_EN, 160), HERO: TPL.includes(q.HERO) ? q.HERO : '', GSC: clean(q.GSC, 100).replace(/[^\w-]/g, ''), REFOFF: Math.min(90, num(q.REFOFF, old.REFOFF)), SW: Object.fromEntries(Object.keys(SW).map(k => [k, q.SW && k in q.SW ? (q.SW[k] ? 1 : 0) : old.SW[k]])), OFF: Array.isArray(q.OFF) ? TPL.filter(k => q.OFF.includes(k)) : [], PRICE: { video: num(q.PRICE?.video, old.PRICE.video), cartoon: num(q.PRICE?.cartoon, old.PRICE.cartoon), custom: num(q.PRICE?.custom, old.PRICE.custom) } };
    if (s.OFF.length >= TPL.length) s.OFF = []; if (s.OFF.includes(s.HERO)) s.HERO = ''; await put(D, 'site', s); return json({ ok: true, site: s });
  }
  if (act === 'order') {
    if (!['new', 'paid', 'done', 'no'].includes(q.status)) return json({ error: 'bad' }, 400); const id = +q.id | 0; await D.prepare('UPDATE ord SET status=?, note=? WHERE id=?').bind(q.status, clean(q.note, 200), id).run();
    const s = await settings(D); if (q.status === 'paid' && s.SW.ref && s.REFOFF && !await D.prepare('SELECT 1 FROM refs WHERE name=?').bind('order:' + id).first()) await D.prepare("INSERT OR IGNORE INTO refs(code,name,kind,off,at) VALUES(?,?,'friend',?,?)").bind('DIC' + id + rid(3).toUpperCase(), 'order:' + id, s.REFOFF, now()).run();
    return json({ ok: true });
  }
  if (act === 'order-delete') { await D.prepare('DELETE FROM ord WHERE id=?').bind(+q.id | 0).run(); return json({ ok: true }); }
  if (act === 'inv-delete') { await wipe(D, String(q.id)); return json({ ok: true }); }
  if (act === 'inv-key') { const key = rid(20), r = await D.prepare('UPDATE inv SET key=? WHERE id=?').bind(await keyHash(env, String(q.id), key), String(q.id)).run(); return r.meta.changes ? json({ ok: true, key }) : json({ error: 'none' }, 404); }
  if (act === 'review') { await D.prepare('UPDATE reviews SET ok=? WHERE id=?').bind(q.ok ? 1 : 0, +q.id | 0).run(); return json({ ok: true }); }
  if (act === 'review-delete') { await D.prepare('DELETE FROM reviews WHERE id=?').bind(+q.id | 0).run(); return json({ ok: true }); }
  if (act === 'ref') { const code = String(q.code || '').toUpperCase().replace(/[^A-Z0-9]/g, '').slice(0, 16), name = clean(q.name, 60), off = +q.off; if (code.length < 3 || !name || name.startsWith('order:') || !(off >= 0 && off <= 90)) return json({ error: 'bad' }, 400); if (await D.prepare('SELECT 1 FROM refs WHERE code=?').bind(code).first()) return json({ error: 'dup' }, 409); await D.prepare('INSERT INTO refs(code,name,kind,off,at) VALUES(?,?,?,?,?)').bind(code, name, 'reseller', Math.round(off), now()).run(); return json({ ok: true }); }
  if (act === 'ref-live') { await D.prepare('UPDATE refs SET live=? WHERE code=?').bind(q.live ? 1 : 0, String(q.code)).run(); return json({ ok: true }); }
  if (act === 'post') { const title = clean(q.title, 140), text = String(q.body || '').normalize('NFC').trim().slice(0, 20000), old = q.id && await D.prepare("SELECT id,img FROM posts WHERE id=? AND src='own'").bind(String(q.id)).first(); if (!title || !text) return json({ error: 'bad' }, 400); const img = /^[a-z0-9]{16}$/.test(q.img || '') ? q.img : old?.img || '', occ = OCC.includes(q.occ) ? q.occ : classify(title + ' ' + text); if (old) await D.prepare('UPDATE posts SET title=?,body=?,img=?,occ=? WHERE id=?').bind(title, text, img, occ, old.id).run(); else await D.prepare("INSERT INTO posts(id,src,title,body,img,occ,at) VALUES(?,'own',?,?,?,?,?)").bind('p' + rid(7), title, text, img, occ, now()).run(); await analyse(D); return json({ ok: true }); }
  if (act === 'post-ok') { await D.prepare('UPDATE posts SET ok=? WHERE id=?').bind(q.ok ? 1 : 0, String(q.id)).run(); await analyse(D); return json({ ok: true }); }
  if (act === 'post-delete') { await D.batch([D.prepare("DELETE FROM media WHERE id=(SELECT img FROM posts WHERE id=? AND src='own')").bind(String(q.id)), D.prepare("DELETE FROM posts WHERE id=? AND src='own'").bind(String(q.id))]); await analyse(D); return json({ ok: true }); }
  if (act === 'fb-connect') { try { const r = await connect(D, env, q); if (r.ok) r.st = await sync(D, env); return json(r); } catch (e) { return json({ error: 'fb', why: clean(e.message, 200) }, 400); } }
  if (act === 'fb-sync') return json(await sync(D, env));
  if (act === 'fb-off') { await D.batch([D.prepare("DELETE FROM settings WHERE k IN ('fb','fbst')"), D.prepare("DELETE FROM media WHERE id IN (SELECT img FROM posts WHERE src='fb')"), D.prepare("DELETE FROM posts WHERE src='fb'")]); await analyse(D); return json({ ok: true }); }
  if (act === 'code') { const a = clean(q.a), b = clean(q.b), d = String(q.date || ''), k = q.kind === 'cartoon' ? 'cartoon' : 'video'; if (!a || !/^\d{4}-\d\d-\d\d$/.test(d)) return json({ error: 'bad' }, 400); return json({ ok: true, code: await makeCode(env.CODE_KEY, k, a, b, d) }); }
  if (act === 'word') { const bn = clean(q.bn, 500), en = clean(q.en, 500); if (!bn || !OCC.includes(q.occ)) return json({ error: 'bad' }, 400); await D.prepare('INSERT INTO words(occ,bn,en,at) VALUES(?,?,?,?)').bind(q.occ, bn, en, Math.floor(Date.now() / 1000)).run(); return json({ ok: true }); }
  if (act === 'word-delete') { await D.prepare('DELETE FROM words WHERE id=?').bind(+q.id | 0).run(); return json({ ok: true }); }
  if (act === 'password') { if (!okdk(q) || !/^[0-9a-f]{32}$/.test(q.salt) || !same(adm.hash, await mac(env.CODE_KEY, 'pw|' + q.old))) return json({ error: 'wrong' }, 403); const a = { salt: q.salt, hash: await mac(env.CODE_KEY, 'pw|' + q.dk), ver: crypto.randomUUID() }; await put(D, 'admin', a); return json({ ok: true }, 200, cookie(await token(env, a), DAYS * 86400)); }
  return json({ error: 'none' }, 404);
}
