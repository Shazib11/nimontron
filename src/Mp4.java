package com.digitalinvitationcard.app;
import android.graphics.*;
import android.media.*;
import java.nio.ByteBuffer;
/** ফোনেই MP4 বানায়: H.264 ভিডিও, AAC শব্দ */
class Mp4 {
  interface Tick { void at(double k); }
  static final int W=720,H=1280,FPS=25,SR=44100;
  static class Bit { byte[] b; MediaCodec.BufferInfo i; Bit(ByteBuffer s,MediaCodec.BufferInfo q){ b=new byte[q.size]; s.position(q.offset); s.limit(q.offset+q.size); s.get(b); i=new MediaCodec.BufferInfo(); i.set(0,q.size,q.presentationTimeUs,q.flags); } }
  static void make(D d,Bitmap img,boolean clean,String path,Tick tick) throws Exception {
    // আগে শব্দ, তারপর ভিডিও
    java.util.ArrayList<Bit> snd=new java.util.ArrayList<Bit>(); MediaFormat af=audio(d,snd);
    MediaFormat f=MediaFormat.createVideoFormat("video/avc",W,H); f.setInteger(MediaFormat.KEY_COLOR_FORMAT,MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible); f.setInteger(MediaFormat.KEY_BIT_RATE,4500000); f.setInteger(MediaFormat.KEY_FRAME_RATE,FPS); f.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL,2);
    MediaCodec c=MediaCodec.createEncoderByType("video/avc"); MediaMuxer m=new MediaMuxer(path,MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4); boolean started=false; int vt=-1;
    try{
      c.configure(f,null,null,MediaCodec.CONFIGURE_FLAG_ENCODE); c.start();
      Bitmap b=Bitmap.createBitmap(W,H,Bitmap.Config.ARGB_8888); Canvas k=new Canvas(b); AG g=new AG(W/1080.0); g.img=img; int[] px=new int[W*H]; int n=(int)(Art.dur(d)*FPS),i=0; boolean fed=false,done=false; MediaCodec.BufferInfo q=new MediaCodec.BufferInfo(); int si=0; boolean ready=false; long stuck=System.currentTimeMillis();
      while(!done){
        if(!fed){ if(!ready&&i<n){ k.save(); k.scale(W/1080f,W/1080f); g.on(k); Art.frame(g,i/(double)FPS,d); if(!clean) Art.mark(g,C.BRAND,d); k.restore(); b.getPixels(px,0,W,0,0,W,H); ready=true; }
          int in=c.dequeueInputBuffer(5000); if(in>=0){ long us=i*1000000L/FPS; if(i>=n){ c.queueInputBuffer(in,0,0,us,MediaCodec.BUFFER_FLAG_END_OF_STREAM); fed=true; } else { int size=c.getInputBuffer(in).capacity(); Image im=c.getInputImage(in); if(im==null) throw new Exception("no input image"); yuv(px,im); c.queueInputBuffer(in,0,Math.min(size,W*H*3/2),us,0); i++; ready=false; if(i%4==0) tick.at(0.05+0.93*i/n); } stuck=System.currentTimeMillis(); } }
        int o; while((o=c.dequeueOutputBuffer(q,fed?5000:0))!=MediaCodec.INFO_TRY_AGAIN_LATER){
          if(o==MediaCodec.INFO_OUTPUT_FORMAT_CHANGED){ vt=m.addTrack(c.getOutputFormat()); int at=af==null?-1:m.addTrack(af); m.start(); started=true; for(Bit z:snd) if(at>=0) m.writeSampleData(at,ByteBuffer.wrap(z.b),z.i); }
          else if(o>=0){ ByteBuffer u=c.getOutputBuffer(o); if((q.flags&MediaCodec.BUFFER_FLAG_CODEC_CONFIG)!=0) q.size=0; if(q.size>0&&started){ u.position(q.offset); u.limit(q.offset+q.size); m.writeSampleData(vt,u,q); } c.releaseOutputBuffer(o,false); stuck=System.currentTimeMillis(); if((q.flags&MediaCodec.BUFFER_FLAG_END_OF_STREAM)!=0){ done=true; break; } } }
        if(System.currentTimeMillis()-stuck>30000) throw new Exception("encoder stopped");
      }
      tick.at(1);
    } finally { try{ c.stop(); }catch(Exception e){} c.release(); try{ if(started) m.stop(); }finally{ m.release(); } }
  }
  /** RGB থেকে YUV 4:2:0 (BT.601) */
  static void yuv(int[] px,Image im){
    Image.Plane[] p=im.getPlanes(); ByteBuffer y=p[0].getBuffer(),u=p[1].getBuffer(),v=p[2].getBuffer(); int yr=p[0].getRowStride(),yp=p[0].getPixelStride(),ur=p[1].getRowStride(),up=p[1].getPixelStride(),vr=p[2].getRowStride(),vp=p[2].getPixelStride(); byte[] row=new byte[W];
    for(int j=0;j<H;j++){ int o=j*W; for(int i=0;i<W;i++){ int c=px[o+i]; row[i]=(byte)(((66*((c>>16)&255)+129*((c>>8)&255)+25*(c&255)+128)>>8)+16); } if(yp==1){ y.position(j*yr); y.put(row,0,W); } else for(int i=0;i<W;i++) y.put(j*yr+i*yp,row[i]); }
    for(int j=0;j<H/2;j++) for(int i=0;i<W/2;i++){ int a=j*2*W+i*2; int c0=px[a],c1=px[a+1],c2=px[a+W],c3=px[a+W+1]; int r=(((c0>>16)&255)+((c1>>16)&255)+((c2>>16)&255)+((c3>>16)&255))>>2,g=(((c0>>8)&255)+((c1>>8)&255)+((c2>>8)&255)+((c3>>8)&255))>>2,b=((c0&255)+(c1&255)+(c2&255)+(c3&255))>>2;
      u.put(j*ur+i*up,(byte)(((-38*r-74*g+112*b+128)>>8)+128)); v.put(j*vr+i*vp,(byte)(((112*r-94*g-18*b+128)>>8)+128)); }
  }
  static short[] pcm(D d,int sr){ double[] t=Art.tune(d,sr); short[] s=new short[t.length]; for(int i=0;i<s.length;i++) s[i]=(short)(Math.max(-1,Math.min(1,t[i]))*32000); return s; }
  static MediaFormat audio(D d,java.util.ArrayList<Bit> out) throws Exception {
    short[] s=pcm(d,SR); MediaFormat f=MediaFormat.createAudioFormat("audio/mp4a-latm",SR,1); f.setInteger(MediaFormat.KEY_AAC_PROFILE,MediaCodecInfo.CodecProfileLevel.AACObjectLC); f.setInteger(MediaFormat.KEY_BIT_RATE,128000); f.setInteger(MediaFormat.KEY_MAX_INPUT_SIZE,16384);
    MediaCodec c=MediaCodec.createEncoderByType("audio/mp4a-latm"); MediaFormat r=null; try{ c.configure(f,null,null,MediaCodec.CONFIGURE_FLAG_ENCODE); c.start(); int p=0; boolean fed=false; MediaCodec.BufferInfo q=new MediaCodec.BufferInfo(); long t0=System.currentTimeMillis();
      while(true){ if(!fed){ int in=c.dequeueInputBuffer(5000); if(in>=0){ ByteBuffer b=c.getInputBuffer(in); b.clear(); int n=Math.min(b.capacity()/2,Math.min(2048,s.length-p)); long us=p*1000000L/SR; if(n<=0){ c.queueInputBuffer(in,0,0,us,MediaCodec.BUFFER_FLAG_END_OF_STREAM); fed=true; } else { b.order(java.nio.ByteOrder.nativeOrder()).asShortBuffer().put(s,p,n); c.queueInputBuffer(in,0,n*2,us,0); p+=n; } } }
        int o=c.dequeueOutputBuffer(q,5000); if(o==MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) r=c.getOutputFormat(); else if(o>=0){ if((q.flags&MediaCodec.BUFFER_FLAG_CODEC_CONFIG)==0&&q.size>0) out.add(new Bit(c.getOutputBuffer(o),q)); boolean e=(q.flags&MediaCodec.BUFFER_FLAG_END_OF_STREAM)!=0; c.releaseOutputBuffer(o,false); if(e) break; } if(System.currentTimeMillis()-t0>60000) throw new Exception("audio stopped"); } } finally { try{ c.stop(); }catch(Exception e){} c.release(); }
    for(Bit z:out) z.i.flags&=~MediaCodec.BUFFER_FLAG_END_OF_STREAM; return r;
  }
}
