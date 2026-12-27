import P from '../lib/pages.json';
import { dhaka, iso, db, settings } from '../lib/db.js';
export async function onRequestGet({ request, env }) {
  let own = []; try { const D = await db(env); if (D && (await settings(D)).SW.posts) own = (await D.prepare('SELECT id,at FROM posts WHERE ok=1 AND length(body)>=200 ORDER BY at DESC LIMIT 500').all()).results; } catch (e) { console.error(e); }
  const o = new URL(request.url).origin, d = iso(dhaka()), x = p => o + p;
  const b = P.pages.flatMap(([a, e, day]) => [a, e].map(u => `<url><loc>${x(u)}</loc><lastmod>${day ? d : P.built}</lastmod><xhtml:link rel="alternate" hreflang="bn" href="${x(a)}"/><xhtml:link rel="alternate" hreflang="en" href="${x(e)}"/><xhtml:link rel="alternate" hreflang="x-default" href="${x(a)}"/></url>`)).concat(own.length ? [`<url><loc>${x('/khobor')}</loc><lastmod>${d}</lastmod></url>`] : [], own.map(p => `<url><loc>${x('/khobor/' + p.id)}</loc><lastmod>${new Date(p.at * 1000).toISOString().slice(0, 10)}</lastmod></url>`)).join('\n');
  return new Response(`<?xml version="1.0" encoding="UTF-8"?>\n<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9" xmlns:xhtml="http://www.w3.org/1999/xhtml">\n${b}\n</urlset>`, { headers: { 'content-type': 'application/xml; charset=utf-8', 'cache-control': 'public, max-age=3600' } });
}
