/* অর্ডার: টাকা পাঠিয়ে TrxID দিলে খাতায় ওঠে; অ্যাডমিন "টাকা পেয়েছি" চাপলে গ্রাহকের পাতা নিজে কোড নিয়ে নেয় */
import { db, settings, limit, clean, json, body, rid, now, phone, refOf, makeCode } from '../../lib/db.js';
export async function onRequestPost({ request, env }) {
  const q = await body(request, 3000); if (!q) return json({ ok: false }, 400);
  const D = await db(env); if (!D) return json({ ok: false }, 503);
  if (!await limit(env, D, request, 'order', 12, 3600)) return json({ ok: false, error: 'wait' }, 429);
  const s = await settings(D), kind = ['video', 'cartoon', 'custom'].includes(q.kind) ? q.kind : 'video', date = /^\d{4}-\d\d-\d\d$/.test(q.date) ? q.date : '', r = await refOf(D, s, q.refc), amount = Math.round(s.PRICE[kind] * (1 - (r?.off || 0) / 100)), token = rid(28), ph = phone(q.phone);
  if (q.phone && !ph) return json({ ok: false, error: 'phone' }, 400);
  const x = await D.prepare('INSERT INTO ord(token,at,a,b,date,type,tpl,kind,lang,src,ref,refc,phone,trx,amount) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)').bind(token, now(), clean(q.a), clean(q.b), date, clean(q.type, 12), clean(q.tpl, 12), kind, q.lang === 'en' ? 'en' : 'bn', q.src === 'app' ? 'app' : 'web', clean(q.ref, 60), r?.code || '', ph, clean(q.trx, 40).toUpperCase(), amount).run();
  return json({ ok: true, token, amount, id: x.meta.last_row_id });
}
export async function onRequestGet({ request, env }) {
  const u = new URL(request.url).searchParams, D = await db(env); if (!D) return json({ ok: false }, 503);
  if (u.has('ref')) { if (!await limit(env, D, request, 'ref', 40, 3600)) return json({ ok: false, error: 'wait' }, 429); const r = await refOf(D, await settings(D), u.get('ref')); return json(r ? { ok: true, code: r.code, off: r.off } : { ok: false }); }
  const t = u.get('t') || ''; if (!/^[a-z0-9]{28}$/.test(t)) return json({ ok: false }, 400);
  const o = await D.prepare('SELECT * FROM ord WHERE token=?').bind(t).first(); if (!o) return json({ ok: false }, 404);
  const paid = o.status === 'paid' || o.status === 'done', share = paid ? (await D.prepare('SELECT code,off FROM refs WHERE name=? AND live=1').bind('order:' + o.id).first()) : null;
  return json({ ok: true, status: o.status, kind: o.kind, amount: o.amount, a: o.a, b: o.b, date: o.date, code: paid && o.kind !== 'custom' && o.a && o.date ? await makeCode(env.CODE_KEY, o.kind, o.a, o.b, o.date) : '', share });
}
