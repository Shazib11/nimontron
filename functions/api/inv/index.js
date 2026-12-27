/* নতুন ছোট লিংক */
import { db, settings, limit, json, body, rid, now } from '../../../lib/db.js';
import { goodPack, goodOpt, keyHash } from '../../../lib/inv.js';
export async function onRequestPost({ request, env }) {
  const D = await db(env); if (!D || !env.CODE_KEY) return json({ error: 'setup' }, 503);
  if (!(await settings(D)).SW.link) return json({ error: 'off' }, 403);
  const q = await body(request, 24000), p = goodPack(q?.d); if (!p) return json({ error: 'bad' }, 400);
  if (!await limit(env, D, request, 'inv', 12, 86400)) return json({ error: 'wait' }, 429);
  const id = rid(8), key = rid(20); await D.prepare('INSERT INTO inv(id,key,d,opt,date,at) VALUES(?,?,?,?,?,?)').bind(id, await keyHash(env, id, key), p.join('~'), JSON.stringify(goodOpt(q.opt)), p[10], now()).run();
  return json({ ok: true, id, key });
}
