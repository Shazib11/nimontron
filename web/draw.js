'use strict';
/* G: canvas 2D */
const FONT={name:['700','"Noto Serif Bengali", serif'],head:['600','"Noto Serif Bengali", serif'],body:['500','"Noto Sans Bengali", sans-serif'],bold:['600','"Noto Sans Bengali", sans-serif'],logo:['600','"Cormorant Garamond", serif']};
class G2{
  constructor(ctx,res){this.x=ctx;this.res=res||1;this.L=new Map();this.st0=[];this.img=null;ctx.lineCap='round';ctx.lineJoin='round'}
  save(){this.x.save()}restore(){this.x.restore()}tr(a,b){this.x.translate(a,b)}rot(a){this.x.rotate(a)}sc(a,b){this.x.scale(a,b)}
  al(a){this.x.globalAlpha*=Math.max(0,Math.min(1,a))}add(on){this.x.globalCompositeOperation=on?'lighter':'source-over'}
  begin(){this.x.beginPath()}mv(a,b){this.x.moveTo(a,b)}ln(a,b){this.x.lineTo(a,b)}qd(a,b,c,d){this.x.quadraticCurveTo(a,b,c,d)}cb(a,b,c,d,e,f){this.x.bezierCurveTo(a,b,c,d,e,f)}close(){this.x.closePath()}
  circ(a,b,r){r=Math.max(0,r);this.x.moveTo(a+r,b);this.x.arc(a,b,r,0,TW)}el(a,b,p,q){this.x.moveTo(a+p,b);this.x.ellipse(a,b,Math.max(0,p),Math.max(0,q),0,0,TW)}
  re(a,b,w,h){this.x.rect(a,b,w,h)}rr(a,b,w,h,r){r=Math.max(0,Math.min(r,w/2,h/2));const x=this.x;x.moveTo(a+r,b);x.arcTo(a+w,b,a+w,b+h,r);x.arcTo(a+w,b+h,a,b+h,r);x.arcTo(a,b+h,a,b,r);x.arcTo(a,b,a+w,b,r);x.closePath()}
  ar(a,b,r,p,q){this.x.arc(a,b,r,p,q)}
  fi(c){this.x.fillStyle=c;this.x.fill()}st(c,w){this.x.strokeStyle=c;this.x.lineWidth=w;this.x.stroke()}
  gr(g,cols){const c=cols.split(',');c.forEach((k,i)=>g.addColorStop(c.length<2?0:i/(c.length-1),k));this.g=g}
  lin(a,b,c,d,s){this.gr(this.x.createLinearGradient(a,b,c,d),s)}rad(a,b,r,s){this.gr(this.x.createRadialGradient(a,b,0,a,b,Math.max(.01,r)),s)}
  fg(){this.x.fillStyle=this.g;this.x.fill()}sg(w){this.x.strokeStyle=this.g;this.x.lineWidth=w;this.x.stroke()}clip(){this.x.clip()}
  font(f,s){this.x.font=`${FONT[f][0]} ${s*(f==='body'||f==='bold'?.94:f==='logo'?1:.92)}px ${FONT[f][1]}`}mw(s){return this.x.measureText(s).width}
  tx(s,a,b,al,c){const x=this.x;x.textAlign=al===1?'center':al===2?'right':'left';x.fillStyle=c;x.fillText(s,a,b)}
  txg(s,a,b,al){const x=this.x;x.textAlign=al===1?'center':al===2?'right':'left';x.fillStyle=this.g;x.fillText(s,a,b)}
  wrap(s,w){const o=[];for(const para of String(s).split('\n')){let l='';for(const k of para.split(' ')){const n=l?l+' '+k:k;if(l&&this.mw(n)>w){o.push(l);l=k}else l=n}o.push(l)}return o}
  lay(k,w,h){const e=this.L.get(k);if(e){return false}const r=Math.max(.35,Math.min(1.5,this.res*(w<=400?1.4:1)));const c=document.createElement('canvas');c.width=Math.ceil(w*r);c.height=Math.ceil(h*r);const q=c.getContext('2d');q.scale(r,r);q.lineCap='round';q.lineJoin='round';this.st0.push(this.x);this.x=q;this.L.set(k,c);this.on=k;this.on0=(this.on0||[]).concat(k);return true}
  end(k,w,h){if(this.on0&&this.on0[this.on0.length-1]===k){this.on0.pop();this.x=this.st0.pop()}const c=this.L.get(k);this.x.drawImage(c,0,0,w,h);if(this.L.size>26){const f=this.L.keys().next().value;if(f!==k)this.L.delete(f)}}
  hasPhoto(){return !!this.img}photo(a,b,w,h){const i=this.img;if(!i)return false;const iw=i.width,ih=i.height,s=Math.max(w/iw,h/ih),sw=w/s,sh=h/s;this.x.drawImage(i,(iw-sw)/2,(ih-sh)*.32,sw,sh,a,b,w,h);return true}
}
function b64(s){const b=new TextEncoder().encode(s);let r='';b.forEach(c=>r+=String.fromCharCode(c));return btoa(r).replace(/\+/g,'-').replace(/\//g,'_').replace(/=+$/,'')}
function unb64(s){const r=atob(s.replace(/-/g,'+').replace(/_/g,'/'));return new TextDecoder().decode(Uint8Array.from(r,c=>c.charCodeAt(0)))}
