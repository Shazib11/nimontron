'use strict';
/* প্রতিদিনের অংশ। সার্ভার আগে থেকে বসিয়ে দেয়; সার্ভার না পেলে ফোন নিজেই তারিখ ধরে হিসাব করে */
{const n=new Date(Date.now()+6*36e5),y=n.getUTCFullYear(),m=n.getUTCMonth()+1,d=n.getUTCDate(),W=document.querySelector('[data-day]'),B=document.querySelector('[data-bd]'),F=document.querySelector('[data-fri]');
const M=['January','February','March','April','May','June','July','August','September','October','November','December'],MB=['জানুয়ারি','ফেব্রুয়ারি','মার্চ','এপ্রিল','মে','জুন','জুলাই','আগস্ট','সেপ্টেম্বর','অক্টোবর','নভেম্বর','ডিসেম্বর'];
if(W&&!W.textContent.trim())W.textContent=row(todayRow(y,m,d))[EN?2:1];
if(B&&!B.textContent.trim())B.textContent=EN?`${d} ${M[m-1]} ${y}`:`${bn(''+d)} ${MB[m-1]} ${bn(''+y)}, ${bangla(y,m,d)}`;
if(F&&!F.children.length)for(let i=1,k=0;k<6;i++){const q=new Date(Date.UTC(y,m-1,d+i));if(q.getUTCDay()!==5)continue;k++;const l=document.createElement('li'),b=document.createElement('b'),yy=q.getUTCFullYear(),mm=q.getUTCMonth()+1,dd=q.getUTCDate();l.append(EN?`${dd} ${M[mm-1]} ${yy}`:`${bn(''+dd)} ${MB[mm-1]} ${bn(''+yy)}`);b.textContent=EN?`in ${i} days`:bangla(yy,mm,dd);l.append(b);F.append(l)}
const c=document.getElementById('day-c');if(c)c.onclick=async()=>{toast(await copy(W.textContent)?tr('লেখা কপি হয়েছে'):tr('হাতে কপি করুন'))}}
