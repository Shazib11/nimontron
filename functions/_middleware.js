/* প্রতিটা পাতা দেওয়ার আগে: অ্যাডমিনের সেটিংস, আজকের লেখা আর দর্শকের গোনা বসে। কিছু ভুল হলে সাধারণ পাতাটাই যায় */
import { db, settings, dhaka, iso } from '../lib/db.js';
import { today } from '../lib/today.js';
const esc = s => String(s).replace(/[&<>"]/g, c => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' })[c]);
export async function onRequest(c) {
  const { request, env, next } = c, u = new URL(request.url), p = u.pathname;
  const res = await next();
  if (request.method !== 'GET' || p.startsWith('/api/') || p.startsWith('/admin') || !/text\/html/.test(res.headers.get('content-type') || '') || res.status !== 200) return res;
  try {
    const D = await db(env), s = await settings(D), en = p === '/en' || p.startsWith('/en/'), g = s.GSC; delete s.GSC;
    if (D && !/bot|crawl|spider|slurp|preview|facebookexternalhit/i.test(request.headers.get('user-agent') || '')) c.waitUntil(D.prepare('INSERT INTO stats(day,path,n) VALUES(?,?,1) ON CONFLICT(day,path) DO UPDATE SET n=n+1').bind(iso(dhaka()), p.length > 60 ? '/other' : p).run().catch(() => {}));
    let t; const T = async () => t ||= await today(D);
    const r = new HTMLRewriter()
      .on('head', { element(e) { if (g) e.append(`<meta name="google-site-verification" content="${esc(g)}">`, { html: true }); e.append('<script>window.SITE=' + JSON.stringify(s).replace(/</g, '\\u003c') + '</script>', { html: true }); } })
      .on('#offer', { element(e) { const m = en ? s.OFFER_EN : s.OFFER; if (m) { e.removeAttribute('hidden'); e.setInnerContent(m); } } })
      .on('[data-bd]', { async element(e) { const q = await T(); e.setInnerContent(en ? q.den : q.dbn); } })
      .on('[data-day]', { async element(e) { const q = await T(); e.setInnerContent(en ? q.en : q.bn); } })
      .on('[data-fri]', { async element(e) { const q = await T(); e.setInnerContent(q.fri.map(f => en ? `<li>${f.en}<b>in ${f.days} days</b></li>` : `<li>${f.bn}<b>${f.bd}</b></li>`).join(''), { html: true }); } })
      .on('#more', { async element(e) { const q = await T(), l = q.mine.filter(x => en ? x.en : x.bn); if (l.length) { e.removeAttribute('hidden'); e.setInnerContent(`<div class="w"><h2>${en ? 'New additions' : 'নতুন যোগ হওয়া লেখা'}</h2><div class="wl">` + l.reverse().map(x => `<div><p>${esc(en ? x.en : x.bn)}</p><button class="btn line" data-copy>${en ? 'Copy the wording' : 'লেখাটা কপি'}</button></div>`).join('') + '</div></div>', { html: true }); } } })
      .transform(res);
    const h = new Headers(r.headers); h.set('cache-control', 'public, max-age=0, must-revalidate'); h.delete('etag'); return new Response(r.body, { status: 200, headers: h });
  } catch (e) { console.error('middleware', e); return res; }
}
