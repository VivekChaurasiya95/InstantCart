package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17901a;
    public final /* synthetic */ com.google.android.exoplayer2.video.g b;

    public /* synthetic */ a(k kVar, com.google.android.exoplayer2.video.g gVar, int i2) {
        this.f17901a = i2;
        this.b = gVar;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j2, long j3) {
        int i2 = this.f17901a;
        com.google.android.exoplayer2.video.g gVar = this.b;
        switch (i2) {
            case 0:
                Handler handler = gVar.f19810a;
                if (x.f19759a < 30) {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j2 >> 32), (int) j2));
                    break;
                } else {
                    com.google.android.exoplayer2.video.h hVar = gVar.b;
                    if (gVar == hVar.T2) {
                        if (j2 == Long.MAX_VALUE) {
                            hVar.f2 = true;
                        } else {
                            try {
                                hVar.m0(j2);
                                hVar.u0();
                                hVar.h2.f17147e++;
                                hVar.t0();
                                hVar.W(j2);
                            } catch (ExoPlaybackException e2) {
                                hVar.g2 = e2;
                                return;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                Handler handler2 = gVar.f19810a;
                if (x.f19759a < 30) {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j2 >> 32), (int) j2));
                    break;
                } else {
                    com.google.android.exoplayer2.video.h hVar2 = gVar.b;
                    if (gVar == hVar2.T2) {
                        if (j2 == Long.MAX_VALUE) {
                            hVar2.f2 = true;
                        } else {
                            try {
                                hVar2.m0(j2);
                                hVar2.u0();
                                hVar2.h2.f17147e++;
                                hVar2.t0();
                                hVar2.W(j2);
                            } catch (ExoPlaybackException e3) {
                                hVar2.g2 = e3;
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
