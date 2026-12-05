package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f19810a;
    public final /* synthetic */ h b;

    public g(h hVar, com.google.android.exoplayer2.mediacodec.k kVar) {
        this.b = hVar;
        Handler handlerL = x.l(this);
        this.f19810a = handlerL;
        kVar.l(this, handlerL);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i2 = message.arg1;
        int i3 = message.arg2;
        int i4 = x.f19759a;
        long j2 = ((((long) i2) & 4294967295L) << 32) | (4294967295L & ((long) i3));
        h hVar = this.b;
        if (this == hVar.T2) {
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
                }
            }
        }
        return true;
    }
}
