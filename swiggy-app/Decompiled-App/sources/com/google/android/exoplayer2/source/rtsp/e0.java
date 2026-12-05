package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends com.google.android.exoplayer2.upstream.d implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedBlockingQueue f18712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f18714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18715h;

    public e0() {
        super(true);
        this.f18713f = 8000L;
        this.f18712e = new LinkedBlockingQueue();
        this.f18714g = new byte[0];
        this.f18715h = -1;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final String a() {
        com.google.android.exoplayer2.util.c.i(this.f18715h != -1);
        int i2 = this.f18715h;
        int i3 = this.f18715h + 1;
        int i4 = com.google.android.exoplayer2.util.x.f19759a;
        Locale locale = Locale.US;
        return defpackage.w.g(i2, i3, "RTP/AVP/TCP;unicast;interleaved=", "-");
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final int c() {
        return this.f18715h;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, this.f18714g.length);
        System.arraycopy(this.f18714g, 0, bArr, i2, iMin);
        byte[] bArr2 = this.f18714g;
        this.f18714g = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i3) {
            return iMin;
        }
        try {
            byte[] bArr3 = (byte[]) this.f18712e.poll(this.f18713f, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int iMin2 = Math.min(i3 - iMin, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i2 + iMin, iMin2);
            if (iMin2 < bArr3.length) {
                this.f18714g = Arrays.copyOfRange(bArr3, iMin2, bArr3.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(com.google.android.exoplayer2.upstream.m mVar) {
        this.f18715h = mVar.f19612a.getPort();
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final e0 q() {
        return this;
    }
}
