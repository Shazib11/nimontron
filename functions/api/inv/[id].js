/* দাওয়াতের মালিকের কাজ। চাবি থাকে শুধু তাঁর লিংকে, আমাদের কাছে থাকে চাবির ছাপ */
import { db, json, body, limit, clean, settings, now, addMedia } from '../../../lib/db.js';
import { goodPack, goodOpt, owned, wipe } from '../../../lib/inv.js';
export async function onRequestPost({ request, env, params }) {
  const D = await db(env); if (!D) return json({ error: 'setup' }, 503); const id = params.id, up = /^(image|audio)\//.test(request.headers.get('content-type') || '');
  const q = up ? { act: 'media', key: request.headers.get('x-key') } : await body(request, 24000); if (!q) return json({ error: 'bad' }, 400);
  const v = await owned(D, env, id, q.key); if (!v) return await limit(env, D, request, 'ikey', 40, 3600) ? json({ error: 'key' }, 403) : json({ error: 'wait' }, 429);
  if (q.act === 'list') {
    const [r, m, w] = await D.batch([D.prepare('SELECT id,name,n,yes,wish,hide,at FROM rsvp WHERE inv=? ORDER BY id DESC LIMIT 1000').bind(id), D.prepare('SELECT id,kind FROM media WHERE inv=? ORDER BY at,id').bind(id), D.prepare('SELECT id FROM reviews WHERE src=?').bind('inv:' + id)]);
    return json({ ok: true, d: v.d, opt: JSON.parse(v.opt), views: v.views, seen: v.seen, rsvp: r.results, media: m.results, reviewed: !!w.results.length });
  }
  if (q.act === 'save') { const p = goodPack(q.d); if (!p) return json({ error: 'bad' }, 400); await D.prepare('UPDATE inv SET d=?, opt=?, date=? WHERE id=?').bind(p.join('~'), JSON.stringify(goodOpt(q.opt)), p[10], id).run(); return json({ ok: true }); }
  if (q.act === 'hide') { await D.prepare('UPDATE rsvp SET hide=? WHERE id=? AND inv=?').bind(q.hide ? 1 : 0, +q.rid | 0, id).run(); return json({ ok: true }); }
  if (q.act === 'rsvp-delete') { await D.prepare('DELETE FROM rsvp WHERE id=? AND inv=?').bind(+q.rid | 0, id).run(); return json({ ok: true }); }
  if (q.act === 'media-delete') { await D.prepare('DELETE FROM media WHERE id=? AND inv=?').bind(String(q.mid), id).run(); return json({ ok: true }); }
  if (q.act === 'delete') { await wipe(D, id); return json({ ok: true }); }
  if (q.act === 'review') { const s = await settings(D), n = clean(q.name, 50), t = clean(q.body, 400), z = Math.min(5, Math.max(1, +q.stars | 0)); if (!s.SW.review || !n || t.length < 5) return json({ error: 'bad' }, 400); await D.prepare('INSERT INTO reviews(src,name,body,stars,at) VALUES(?,?,?,?,?) ON CONFLICT(src) DO UPDATE SET name=excluded.name, body=excluded.body, stars=excluded.stars, ok=0, at=excluded.at').bind('inv:' + id, n, t, z, now()).run(); return json({ ok: true }); }
  if (q.act === 'media') {
    if (!(await settings(D)).SW.photo) return json({ error: 'off' }, 403);
    const kind = request.headers.get('content-type').startsWith('audio') ? 'audio' : 'photo', max = kind === 'audio' ? 15e5 : 6e5; if (+request.headers.get('content-length') > max) return json({ error: 'big' }, 413);
    if (!await limit(env, D, request, 'media', 60, 86400)) return json({ error: 'wait' }, 429);
    const n = (await D.prepare('SELECT COUNT(*) n FROM media WHERE inv=? AND kind=?').bind(id, kind).first()).n; if (kind === 'photo' && n >= 8) return json({ error: 'full' }, 400);
    const m = await addMedia(D, id, kind, await request.arrayBuffer()); if (!m) return json({ error: 'type' }, 400); if (kind === 'audio') await D.prepare("DELETE FROM media WHERE inv=? AND kind='audio' AND id<>?").bind(id, m).run(); return json({ ok: true, id: m });
  }
  return json({ error: 'none' }, 404);
}
