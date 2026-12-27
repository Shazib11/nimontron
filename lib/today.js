import { ROWS, row, todayRow, todayTpl, todayPal, bangla, bn, jdn } from './engine.mjs';
import { dhaka } from './db.js';
const M = ['January','February','March','April','May','June','July','August','September','October','November','December'], B = ['জানুয়ারি','ফেব্রুয়ারি','মার্চ','এপ্রিল','মে','জুন','জুলাই','আগস্ট','সেপ্টেম্বর','অক্টোবর','নভেম্বর','ডিসেম্বর'];
/* আজকের লেখা: তৈরি লেখার সঙ্গে মালিকের যোগ করা লেখাও পালা করে আসে */
export async function today(D, d = dhaka()) {
  const mine = D ? (await D.prepare('SELECT occ,bn,en FROM words ORDER BY id').all()).results : [], n = ROWS.length + mine.length, k = jdn(...d) - jdn(2026, 12, 27);
  let r; if (!mine.length) r = row(todayRow(...d)); else { const i = ((k % n) + n) % n; r = i < ROWS.length ? row(i) : [mine[i - ROWS.length].occ, mine[i - ROWS.length].bn, mine[i - ROWS.length].en || mine[i - ROWS.length].bn]; }
  const fri = []; for (let i = 1; fri.length < 6; i++) { const q = new Date(Date.UTC(d[0], d[1] - 1, d[2] + i)); if (q.getUTCDay() === 5) { const y = q.getUTCFullYear(), m = q.getUTCMonth(), dd = q.getUTCDate(); fri.push({ bn: `${bn('' + dd)} ${B[m]} ${bn('' + y)}`, en: `${dd} ${M[m]} ${y}`, bd: bangla(y, m + 1, dd), days: i }); } }
  return { occ: r[0], bn: r[1], en: r[2], tpl: todayTpl(...d), pal: todayPal(...d), dbn: `${bn('' + d[2])} ${B[d[1] - 1]} ${bn('' + d[0])}, ${bangla(...d)}`, den: `${d[2]} ${M[d[1] - 1]} ${d[0]}`, fri, mine };
}
