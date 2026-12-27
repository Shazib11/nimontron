'use strict';
const $=s=>document.querySelector(s),$$=s=>[...document.querySelectorAll(s)];
const calm=matchMedia('(prefers-reduced-motion:reduce)').matches;
const inApp=/FBAN|FBAV|Instagram|Messenger/i.test(navigator.userAgent);
const fonts=Promise.all(['600 40px "Noto Serif Bengali"','700 40px "Noto Serif Bengali"','500 40px "Noto Sans Bengali"','600 40px "Noto Sans Bengali"','600 40px "Cormorant Garamond"'].flatMap(f=>[document.fonts.load(f,'শুভ'),document.fonts.load(f,'Ab')])).catch(()=>{});
function toast(m){let e=$('#toast');if(!e){e=document.createElement('div');e.id='toast';e.setAttribute('role','status');document.body.append(e)}e.textContent=m;e.classList.add('on');clearTimeout(toast.t);toast.t=setTimeout(()=>e.classList.remove('on'),3600)}
async function copy(t){try{await navigator.clipboard.writeText(t);return true}catch{const a=document.createElement('textarea');a.value=t;document.body.append(a);a.select();let ok=false;try{ok=document.execCommand('copy')}catch{}a.remove();return ok}}
function pixel(ev,p){if(window.fbq)fbq('track',ev,p||{})}
if(CONFIG.PIXEL_ID){!function(f,b,e,v,n,t,s){if(f.fbq)return;n=f.fbq=function(){n.callMethod?n.callMethod.apply(n,arguments):n.queue.push(arguments)};if(!f._fbq)f._fbq=n;n.push=n;n.loaded=!0;n.version='2.0';n.queue=[];t=b.createElement(e);t.async=!0;t.src=v;s=b.getElementsByTagName(e)[0];s.parentNode.insertBefore(t,s)}(window,document,'script','https://connect.facebook.net/en_US/fbevents.js');fbq('init',CONFIG.PIXEL_ID);fbq('track','PageView')}
const wa=t=>`https://wa.me/${CONFIG.WHATSAPP}?text=${encodeURIComponent(t)}`;
/* চলমান ছবি: শুধু চোখের সামনে থাকলে চলে */
class Player{
  constructor(c,d,o={}){this.c=c;this.d=d;this.o=o;this.t=o.at??0;this.play=!calm&&!o.still;this.seen=false;this.size(o.w||360);
    this.io=new IntersectionObserver(e=>{this.seen=e[0].isIntersecting;this.kick()},{threshold:.05});this.io.observe(c);fonts.then(()=>{this.g.L.clear();if(calm&&o.at==null)this.t=7.6;this.draw()})}
  size(w){this.c.width=w;this.c.height=Math.round(w*16/9);this.g=new G2(this.c.getContext('2d'),w/1080)}
  draw(){const x=this.c.getContext('2d');x.setTransform(this.c.width/1080,0,0,this.c.width/1080,0,0);x.globalAlpha=1;frame(this.g,this.t,this.d);if(this.o.after)this.o.after(this)}
  kick(){if(this.on||!this.seen||!this.play)return;this.on=true;let l=performance.now();const f=n=>{if(!this.seen||!this.play||document.hidden){this.on=false;return}
      if(n-l>=(this.o.fps?1000/this.o.fps:0)){this.t+=Math.min(.1,(n-l)/1000);l=n;const D=dur(this.d);if(this.t>=D){if(this.o.end){this.t=D-.01;this.play=false;this.draw();this.on=false;this.o.end(this);return}this.t=0}this.draw()}requestAnimationFrame(f)};requestAnimationFrame(f)}
  go(p){this.play=p;this.kick()}
  fresh(t){this.g.L.clear();if(t!=null)this.t=t;this.draw()}
}
document.addEventListener('visibilitychange',()=>{if(!document.hidden)(window.players||[]).forEach(p=>p.kick())});
/* সুর */
const Sound={own:null,async pcm(d,sr){if(this.own){const L=dur(d),o=new OfflineAudioContext(1,Math.ceil(L*sr),sr),s=o.createBufferSource(),v=o.createGain();s.buffer=this.own;s.connect(v).connect(o.destination);v.gain.setValueAtTime(1,Math.max(0,L-1));v.gain.linearRampToValueAtTime(0,L);s.start();return (await o.startRendering()).getChannelData(0)}return Float32Array.from(tune(d,sr))},
  async start(d,at){this.stop();const A=this.ctx||(this.ctx=new (window.AudioContext||webkitAudioContext)());A.resume();const id=this.id=(this.id||0)+1;await new Promise(r=>setTimeout(r,20));const p=await this.pcm(d,32000);if(id!==this.id)return;const b=A.createBuffer(1,p.length,32000);b.copyToChannel(p,0);const s=A.createBufferSource();s.buffer=b;s.connect(A.destination);s.start(0,Math.min(at||0,p.length/32000-.05));this.s=s},
  stop(){this.id=(this.id||0)+1;try{this.s&&this.s.stop()}catch{}this.s=null}};
/* ভিডিও বানানো */
async function makeVideo(d,img,clean,tick,want){
  await fonts;const L=dur(d),fps=30,sr=44100;
  if(!('VideoEncoder' in window))return record(d,img,clean,tick);
  let cfg=null;for(const [w,codec,br] of [[1080,'avc1.640028',7e6],[1080,'avc1.4d0028',7e6],[1080,'avc1.420028',7e6],[720,'avc1.4d001f',4e6],[720,'avc1.42001f',4e6]]){if(want&&w>want)continue;const c={codec,width:w,height:w*16/9,bitrate:br,framerate:fps};try{if((await VideoEncoder.isConfigSupported(c)).supported){cfg=c;break}}catch{}}
  if(!cfg)return record(d,img,clean,tick);
  let ac=null;if('AudioEncoder' in window)for(const [codec,m] of [['mp4a.40.2','aac'],['opus','opus']]){const c={codec,sampleRate:m==='opus'?48000:sr,numberOfChannels:1,bitrate:128000};try{if((await AudioEncoder.isConfigSupported(c)).supported){ac={c,m};break}}catch{}}
  const {Muxer,ArrayBufferTarget}=Mp4Muxer,mux=new Muxer({target:new ArrayBufferTarget(),fastStart:'in-memory',video:{codec:'avc',width:cfg.width,height:cfg.height},...(ac?{audio:{codec:ac.m,sampleRate:ac.c.sampleRate,numberOfChannels:1}}:{})});
  let bad=null;const ve=new VideoEncoder({output:(c,m)=>mux.addVideoChunk(c,m),error:e=>bad=e});ve.configure(cfg);
  const cv=document.createElement('canvas');cv.width=cfg.width;cv.height=cfg.height;const x=cv.getContext('2d',{alpha:false}),g=new G2(x,cfg.width/1080);g.img=img;const N=Math.floor(L*fps);
  for(let i=0;i<N;i++){if(bad)throw bad;x.setTransform(cfg.width/1080,0,0,cfg.width/1080,0,0);frame(g,i/fps,d);if(!clean)mark(g,CONFIG.BRAND,d);const f=new VideoFrame(cv,{timestamp:Math.round(i*1e6/fps),duration:Math.round(1e6/fps)});ve.encode(f,{keyFrame:i%60===0});f.close();while(ve.encodeQueueSize>6)await new Promise(r=>setTimeout(r,4));if(i%5===0){tick(i/N*.95);await new Promise(r=>setTimeout(r))}}
  await ve.flush();if(bad)throw bad;
  if(ac){const p=await Sound.pcm(d,ac.c.sampleRate);let ab=null;const ae=new AudioEncoder({output:(c,m)=>mux.addAudioChunk(c,m),error:e=>ab=e});ae.configure(ac.c);for(let i=0;i<p.length;i+=4800){const q=p.slice(i,i+4800);const a=new AudioData({format:'f32-planar',sampleRate:ac.c.sampleRate,numberOfFrames:q.length,numberOfChannels:1,timestamp:Math.round(i*1e6/ac.c.sampleRate),data:q});ae.encode(a);a.close()}await ae.flush();if(ab)throw ab}
  mux.finalize();tick(1);return {blob:new Blob([mux.target.buffer],{type:'video/mp4'}),ext:'mp4'};
}
async function record(d,img,clean,tick){ // পুরোনো ব্রাউজার: চলতে চলতে রেকর্ড
  if(!window.MediaRecorder)throw new Error('no recorder');const cv=document.createElement('canvas');cv.width=720;cv.height=1280;const x=cv.getContext('2d'),g=new G2(x,720/1080);g.img=img;const A=new (window.AudioContext||webkitAudioContext)();await A.resume();const p=await Sound.pcm(d,A.sampleRate),b=A.createBuffer(1,p.length,A.sampleRate);b.copyToChannel(p,0);const s=A.createBufferSource(),o=A.createMediaStreamDestination();s.buffer=b;s.connect(o);
  const st=cv.captureStream(30);o.stream.getAudioTracks().forEach(t=>st.addTrack(t));const type=['video/mp4','video/webm;codecs=vp9,opus','video/webm'].find(t=>MediaRecorder.isTypeSupported(t));const r=new MediaRecorder(st,{mimeType:type,videoBitsPerSecond:5e6}),ch=[];r.ondataavailable=e=>ch.push(e.data);const L=dur(d);
  await new Promise(done=>{r.onstop=done;r.start();s.start();const t0=performance.now();const f=()=>{const t=(performance.now()-t0)/1000;x.setTransform(720/1080,0,0,720/1080,0,0);frame(g,Math.min(t,L-.01),d);if(!clean)mark(g,CONFIG.BRAND,d);tick(Math.min(1,t/L));t<L?requestAnimationFrame(f):r.stop()};f()});A.close();return {blob:new Blob(ch,{type}),ext:type.includes('mp4')?'mp4':'webm'};
}
async function saveFile(blob,name){let dl=null;if(window.claude&&claude.use)dl=await Promise.race([claude.use('downloads'),new Promise(r=>setTimeout(()=>r(null),6000))]);if(dl){await dl.save({filename:name,data:blob});return}const u=URL.createObjectURL(blob),a=document.createElement('a');a.href=u;a.download=name;document.body.append(a);a.click();a.remove();setTimeout(()=>URL.revokeObjectURL(u),60000)}
const inviteUrl=d=>location.origin+'/i.html'+'#'+b64(pack(d));
$$('[data-brand]').forEach(e=>e.textContent=CONFIG.BRAND);

/* অর্ডার বোতাম চাপলে মালিকের খাতায় একটা লাইন ওঠে */
function order(d,kind){try{const u=new URLSearchParams(location.search);navigator.sendBeacon('/api/order',new Blob([JSON.stringify({a:d?d.a:'',b:d&&couple(d)?d.b:'',date:d?d.date:'',type:d?d.type:'',tpl:d?d.tpl:'',kind,lang:EN?'en':'bn',ref:(u.get('utm_campaign')||u.get('utm_source')||(u.get('fbclid')?'facebook':'')||'').slice(0,60)})],{type:'application/json'}))}catch{}}
