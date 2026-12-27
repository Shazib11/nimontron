/* অতিথির ছোট লিংক: দাওয়াত, RSVP, শুভেচ্ছা, ছবি */
import { mac, same, clean } from './db.js';
const TY = ['wedding', 'holud', 'mehendi', 'bou', 'anniv', 'birthday', 'onno', 'aqiqa', 'eid', 'event'];
export const TPL = ['dorja', 'kham', 'moyur', 'mehedi', 'mondop', 'chand', 'nodi', 'jamdani', 'rickshaw', 'jonmodin', 'fita', 'cartoon'];
/* অ্যাপ আর ওয়েব যেভাবে pack করে, ঠিক সেই ২২ ঘরের লেখা। মাপ আর ধরন মেলে না এমন কিছু জমা হয় না */
export function goodPack(p) {
  if (typeof p !== 'string' || p.length > 5000) return null; const q = p.normalize('NFC').split('~');
  if (q.length !== 22 || q[0] !== '1' || !TY.includes(q[1]) || !TPL.includes(q[2]) || !['bn', 'en'].includes(q[3]) || !/^[0-3]$/.test(q[4]) || !/^[0-3]$/.test(q[5]) || !/^\d{4}-\d\d-\d\d$/.test(q[10]) || !/^\d\d:\d\d$/.test(q[11])) return null;
  for (const i of [6, 7, 8, 9, 12, 13, 14, 15, 16]) q[i] = clean(q[i], 120); if (!q[6]) return null; if (!/^https:\/\/[^\s"'<>]{1,400}$/.test(q[17])) q[17] = ''; q[18] = q[18].slice(0, 2500); if (!['3d', '2d', 'rik'].includes(q[19])) q[19] = '3d'; q[20] = '';
  return q;
}
export const goodOpt = o => ({ rsvp: o?.rsvp === false ? 0 : 1, wish: o?.wish === false ? 0 : 1, thanks: clean(o?.thanks, 300) });
export const COUPLE = t => ['wedding', 'holud', 'mehendi', 'bou', 'anniv'].includes(t);
export const keyHash = (env, id, key) => mac(env.CODE_KEY, `inv|${id}|${key}`);
export async function owned(D, env, id, key) { if (!/^[a-z0-9]{8}$/.test(id || '') || !/^[a-z0-9]{20}$/.test(key || '')) return null; const r = await D.prepare('SELECT * FROM inv WHERE id=?').bind(id).first(); return r && same(r.key, await keyHash(env, id, key)) ? r : null; }
export const wipe = (D, id) => D.batch(['rsvp WHERE inv', 'media WHERE inv', 'inv WHERE id'].map(t => D.prepare(`DELETE FROM ${t}=?`).bind(id)));
