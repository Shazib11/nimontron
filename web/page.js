'use strict';
/* অনুষ্ঠানের পাতা: চলন্ত ছবি আর কপি বোতাম */
{const c=$('#oc');if(c){const d=fresh(EN),t=c.dataset;setType(d,t.type);d.tpl=t.tpl;d.pal=+t.pal||0;if(couple(d)){const n=new Date(Date.now()+6*36e5);[d.a,d.b]=todayNames(n.getUTCFullYear(),n.getUTCMonth()+1,n.getUTCDate(),EN)}window.players=[new Player(c,d,{w:480})]}
$$('[data-copy]').forEach(b=>b.onclick=async()=>{const ok=await copy(b.previousElementSibling.textContent);const o=b.textContent;b.textContent=ok?tr('কপি হয়েছে'):tr('হাতে কপি করুন');setTimeout(()=>b.textContent=o,1600)});
$$('[data-ord]').forEach(a=>{a.href=wa(CONFIG.BRAND+': '+a.dataset.ord);a.target='_blank';a.rel='noopener';a.addEventListener('click',()=>{pixel('Contact');order(null,'custom')})})}
