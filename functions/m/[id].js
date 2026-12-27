/* জমা রাখা ছবি আর শব্দ */
import { db } from '../../lib/db.js';
export async function onRequestGet({ request, env, params, waitUntil }) {
  if (!/^[a-z0-9]{16}$/.test(params.id)) return new Response('', { status: 404 }); const D = await db(env);
  const r = D && await D.prepare('SELECT mime,data FROM media WHERE id=?').bind(params.id).first(); if (!r) return new Response('', { status: 404 });
  const b = new Uint8Array(r.data), h = { 'content-type': r.mime, 'cache-control': 'public, max-age=3600', 'x-robots-tag': 'noindex', 'content-security-policy': "default-src 'none'", 'accept-ranges': 'bytes' };
  const m = (request.headers.get('range') || '').match(/^bytes=(\d+)-(\d*)$/); if (m) { const a = +m[1], z = Math.min(b.length - 1, m[2] ? +m[2] : b.length - 1); if (a > z) return new Response('', { status: 416, headers: { 'content-range': `bytes */${b.length}` } }); return new Response(b.slice(a, z + 1), { status: 206, headers: { ...h, 'content-range': `bytes ${a}-${z}/${b.length}`, 'content-length': String(z - a + 1) } }); }
  return new Response(b, { headers: { ...h, 'content-length': String(b.length) } });
}
