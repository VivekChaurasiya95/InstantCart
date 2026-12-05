package com.google.android.exoplayer2.mediacodec;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements com.google.common.base.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17902a;
    public final /* synthetic */ int b;

    public /* synthetic */ b(int i2, int i3) {
        this.f17902a = i3;
        this.b = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.f17902a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return new HandlerThread(c.c(i3, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(c.c(i3, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
