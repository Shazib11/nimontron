/* নাম ছাড়া ভিডিওর কোড মেলায়। গোপন চাবি CODE_KEY থাকে Cloudflare-এ, এই রিপোতে না। কিছু জমা রাখে না। */
const clean = s => String(s ?? '').normalize('NFC').trim().replace(/\s+/g, ' ').slice(0, 80);
const H = { 'content-type': 'application/json; charset=utf-8', 'cache-control': 'no-store' };
async function make(key, kind, a, b, date) {
  const e = new TextEncoder(), k = await crypto.subtle.importKey('raw', e.encode(key), { name: 'HMAC', hash: 'SHA-256' }, false, ['sign']);
  const m = new DataView(await crypto.subtle.sign('HMAC', k, e.encode(['v1', kind, a, b, date].join('|'))));
  return String(m.getUint32(0) % 90000000 + 10000000);
}
export async function onRequestPost({ request, env }) {
  if (!env.CODE_KEY) return new Response('{"ok":false,"error":"setup"}', { status: 503, headers: H });
  let q; try { const t = await request.text(); if (t.length > 2000) throw 0; q = JSON.parse(t); } catch { return new Response('{"ok":false}', { status: 400, headers: H }); }
  const a = clean(q?.a), b = clean(q?.b), date = String(q?.date ?? ''), code = String(q?.code ?? '');
  if (!a || !/^\d{4}-\d\d-\d\d$/.test(date) || !/^\d{8}$/.test(code)) return new Response('{"ok":false}', { headers: H });
  for (const kind of ['cartoon', 'video']) if (code === await make(env.CODE_KEY, kind, a, b, date)) return new Response(JSON.stringify({ ok: true, kind }), { headers: H });
  return new Response('{"ok":false}', { headers: H });
}
