/* নাম ছাড়া ভিডিওর কোড মেলায়। গোপন চাবি CODE_KEY থাকে Cloudflare-এ, এই রিপোতে না */
import { db, limit, clean, makeCode, json, body } from '../../lib/db.js';
export async function onRequestPost({ request, env }) {
  if (!env.CODE_KEY) return json({ ok: false, error: 'setup' }, 503);
  const q = await body(request, 2000); if (!q) return json({ ok: false }, 400);
  const a = clean(q.a), b = clean(q.b), date = String(q.date ?? ''), code = String(q.code ?? '');
  if (!a || !/^\d{4}-\d\d-\d\d$/.test(date) || !/^\d{8}$/.test(code)) return json({ ok: false });
  try { const D = await db(env); if (D && !await limit(env, D, request, 'code', 30, 3600)) return json({ ok: false, error: 'wait' }, 429); } catch (e) { console.error(e); }
  for (const kind of ['cartoon', 'video']) if (code === await makeCode(env.CODE_KEY, kind, a, b, date)) return json({ ok: true, kind });
  return json({ ok: false });
}
