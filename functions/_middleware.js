/* প্রতিটা পাতা দেওয়ার আগে: অ্যাডমিনের সেটিংস, আজকের লেখা আর দর্শকের গোনা বসে। কিছু ভুল হলে সাধারণ পাতাটাই যায় */
import { db, settings, dhaka, iso, esc } from '../lib/db.js';
import { tick, trend } from '../lib/fb.js';
import { cards, latest } from '../lib/feed.js';
import { today } from '../lib/today.js';
export async function onRequest(c) {
  const { request, env, next } = c, u = new URL(request.url), p = u.pathname;
  // ২৮ ডিসেম্বর ২০২৬: মালিক চান একটাই ওয়েবসাইট আর একটাই অ্যাডমিন প্যানেল। সব পাতা এখন Design Masters-এ যায়।
  // অ্যাপের জন্য /api আর আগের অতিথির লিংক /d চালু আছে। আগের সাইট ফেরাতে এই ব্লকটা মুছলেই হবে।
  if ((request.method === 'GET' || request.method === 'HEAD') && !p.startsWith('/d/') && !(p.startsWith('/api/') && !p.startsWith('/api/admin')) && !/\.(js|css|woff2?|webp|png|jpe?g|svg|txt|json)$/.test(p)) {
    const to = 'https://designmasters.pages.dev', en = p === '/en' || p.startsWith('/en/');
    return Response.redirect(to + (p.startsWith('/admin') || p.startsWith('/api/admin') ? '/admin' : p.includes('privacy') ? (en ? '/privacy' : '/bn/privacy') : (en ? '' : '/bn') + '/invitation-maker'), 302);
  }
  if (p.startsWith('/api/admin')) return new Response('{"error":"moved"}', { status: 410, headers: { 'content-type': 'application/json' } });
  const res = await next();
  if (request.method !== 'GET' || p.startsWith('/api/') || p.startsWith('/admin') || !/text\/html/.test(res.headers.get('content-type') || '') || res.status !== 200) return res;
  try {
    const D = await db(env), s = await settings(D), en = p === '/en' || p.startsWith('/en/'), g = s.GSC, home = p === '/' || p === '/en/'; delete s.GSC;
    if (/^\/(en\/news|khobor)-shell/.test(p)) return new Response('', { status: 404 });
    const tr = await trend(D, s); if (tr) { s.TREND = tr.occ; if (tr.offer && !s.OFFER && !s.OFFER_EN) { s.OFFER = s.OFFER_EN = tr.offer; } }
    if (D) c.waitUntil(tick(D, env).catch(e => console.error('tick', e)));
    const posts = D && home && s.SW.posts ? await latest(D, 6) : [], revs = D && home && s.SW.review ? (await D.prepare('SELECT name,body,stars FROM reviews WHERE ok=1 ORDER BY at DESC LIMIT 9').all()).results : [];
    if (D && !/bot|crawl|spider|slurp|preview|facebookexternalhit/i.test(request.headers.get('user-agent') || '')) c.waitUntil(D.prepare('INSERT INTO stats(day,path,n) VALUES(?,?,1) ON CONFLICT(day,path) DO UPDATE SET n=n+1').bind(iso(dhaka()), p.startsWith('/d/') ? '/d (অতিথির লিংক)' : p.length > 60 ? '/other' : p).run().catch(() => {}));
    let t; const T = async () => t ||= await today(D);
    const r = new HTMLRewriter()
      .on('#posts', { element(e) { if (posts.length) e.removeAttribute('hidden'); } }).on('#feed6', { element(e) { if (posts.length) e.setInnerContent(cards(posts, en), { html: true }); } })
      .on('#revs', { element(e) { if (revs.length) e.removeAttribute('hidden'); } }).on('#rvl', { element(e) { if (revs.length) e.setInnerContent(revs.map(x => `<figure><i aria-label="${x.stars}/5">${'★'.repeat(x.stars)}</i><blockquote>${esc(x.body)}</blockquote><figcaption>${esc(x.name)}</figcaption></figure>`).join(''), { html: true }); } })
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
