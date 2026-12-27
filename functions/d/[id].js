/* অতিথির পাতা: /d/xxxxxxxx?g=অতিথির নাম */
import { db, esc } from '../../lib/db.js';
import { COUPLE } from '../../lib/inv.js';
const BOT = /bot|crawl|spider|slurp|preview|facebookexternalhit|whatsapp|telegram/i;
export async function onRequestGet({ request, env, params, waitUntil, next }) {
  const u = new URL(request.url), D = await db(env), id = params.id, v = D && /^[a-z0-9]{8}$/.test(id) && await D.prepare('SELECT * FROM inv WHERE id=?').bind(id).first();
  if (!v) { const r = await env.ASSETS.fetch(new URL('/404', u)); return new Response(r.body, { status: 404, headers: { 'content-type': 'text/html; charset=utf-8' } }); }
  const q = v.d.split('~'), en = q[3] === 'en', opt = JSON.parse(v.opt), [m, w] = await D.batch([D.prepare('SELECT id,kind FROM media WHERE inv=? ORDER BY at,id').bind(id), D.prepare("SELECT name,wish FROM rsvp WHERE inv=? AND hide=0 AND wish<>'' ORDER BY id DESC LIMIT 60").bind(id)]);
  if (!u.searchParams.has('me') && !BOT.test(request.headers.get('user-agent') || '')) waitUntil(D.prepare('UPDATE inv SET views=views+1, seen=? WHERE id=?').bind(Math.floor(Date.now() / 1000), id).run());
  const n = COUPLE(q[1]) ? q[6] + (en ? ' & ' : ' ও ') + q[7] : q[6], title = en ? `${n}: you are invited` : `${n}: আপনার দাওয়াত`, desc = en ? 'Tap to open the invitation' : 'দাওয়াত খুলতে ছুঁয়ে দিন', img = `${u.origin}/img/${q[2]}${en ? '-en' : ''}.jpg`;
  const I = { id, d: v.d, opt, photos: m.results.filter(x => x.kind === 'photo').map(x => x.id), audio: m.results.find(x => x.kind === 'audio')?.id || '', wishes: opt.wish ? w.results : [] };
  const page = await env.ASSETS.fetch(new URL('/i', u));
  return new HTMLRewriter().on('html', { element(e) { e.setAttribute('lang', en ? 'en' : 'bn'); } }).on('title', { element(e) { e.setInnerContent(title); } })
    .on('meta[property="og:title"]', { element(e) { e.setAttribute('content', title); } }).on('meta[property="og:description"]', { element(e) { e.setAttribute('content', desc); } }).on('meta[property="og:image"]', { element(e) { e.setAttribute('content', img); } })
    .on('head', { element(e) { e.append('<script>window.INV=' + JSON.stringify(I).replace(/</g, '\\u003c') + '</script>', { html: true }); } }).transform(new Response(page.body, { headers: { 'content-type': 'text/html; charset=utf-8', 'cache-control': 'no-store', 'x-robots-tag': 'noindex' } }));
}
