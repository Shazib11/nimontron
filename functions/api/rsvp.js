/* অতিথির উত্তর আর শুভেচ্ছা */
import { db, limit, clean, json, body, now } from '../../lib/db.js';
export async function onRequestPost({ request, env }) {
  const q = await body(request, 3000), D = await db(env), name = clean(q?.name, 50); if (!D || !name || !/^[a-z0-9]{8}$/.test(q.inv || '')) return json({ error: 'bad' }, 400);
  const v = await D.prepare('SELECT opt FROM inv WHERE id=?').bind(q.inv).first(); if (!v) return json({ error: 'none' }, 404); const o = JSON.parse(v.opt); if (!o.rsvp && !o.wish) return json({ error: 'off' }, 403);
  if (!await limit(env, D, request, 'rsvp', 20, 3600)) return json({ error: 'wait' }, 429);
  if ((await D.prepare('SELECT COUNT(*) n FROM rsvp WHERE inv=?').bind(q.inv).first()).n >= 1000) return json({ error: 'full' }, 400);
  const yes = q.yes === 2 ? 2 : q.yes ? 1 : 0, n = yes === 1 ? Math.min(50, Math.max(1, +q.n | 0)) : 0;
  await D.prepare('INSERT INTO rsvp(inv,name,n,yes,wish,at) VALUES(?,?,?,?,?,?)').bind(q.inv, name, n, yes, o.wish ? clean(q.wish, 300) : '', now()).run(); return json({ ok: true });
}
