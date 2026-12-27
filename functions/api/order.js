/* অর্ডার বোতাম চাপলে খাতায় এক লাইন ওঠে, যাতে অ্যাডমিন প্যানেলে দেখা যায় */
import { db, limit, clean, json, body } from '../../lib/db.js';
export async function onRequestPost({ request, env }) {
  const q = await body(request, 2000); if (!q) return json({ ok: false }, 400);
  const D = await db(env); if (!D) return json({ ok: false }, 503);
  if (!await limit(env, D, request, 'order', 12, 3600)) return json({ ok: false }, 429);
  const kind = ['video', 'cartoon', 'custom'].includes(q.kind) ? q.kind : 'video', date = /^\d{4}-\d\d-\d\d$/.test(q.date) ? q.date : '';
  await D.prepare('INSERT INTO orders(at,a,b,date,type,tpl,kind,lang,src,ref) VALUES(?,?,?,?,?,?,?,?,?,?)').bind(Math.floor(Date.now() / 1000), clean(q.a), clean(q.b), date, clean(q.type, 12), clean(q.tpl, 12), kind, q.lang === 'en' ? 'en' : 'bn', q.src === 'app' ? 'app' : 'web', clean(q.ref, 60)).run();
  return json({ ok: true });
}
