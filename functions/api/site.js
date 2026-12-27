/* অ্যাপ এখান থেকে দাম, নম্বর, ঘোষণা আর আজকের লেখা নেয় */
import { db, settings, json } from '../../lib/db.js';
import { trend } from '../../lib/fb.js';
import { today } from '../../lib/today.js';
export async function onRequestGet({ env }) {
  const D = await db(env), s = await settings(D), t = await today(D); delete s.GSC; delete s.PIXEL_ID;
  const tr = await trend(D, s); if (tr?.offer && !s.OFFER && !s.OFFER_EN) s.OFFER = s.OFFER_EN = tr.offer;
  return json({ ...s, DAY: { bn: t.bn, en: t.en, tpl: t.tpl, pal: t.pal } }, 200, { 'cache-control': 'public, max-age=300' });
}
