package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19643a;
    public final com.google.android.exoplayer2.upstream.cache.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19645d;

    public p0(j jVar, com.google.android.exoplayer2.upstream.cache.a aVar) {
        jVar.getClass();
        this.f19643a = jVar;
        aVar.getClass();
        this.b = aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
        qVar.getClass();
        this.f19643a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() throws CacheDataSink$CacheDataSinkException {
        com.google.android.exoplayer2.upstream.cache.a aVar = this.b;
        try {
            this.f19643a.close();
        } finally {
            if (this.f19644c) {
                this.f19644c = false;
                aVar.a();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19643a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        return this.f19643a.k();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws CacheDataSink$CacheDataSinkException {
        if (this.f19645d == 0) {
            return -1;
        }
        int i4 = this.f19643a.read(bArr, i2, i3);
        if (i4 > 0) {
            this.b.e(bArr, i2, i4);
            long j2 = this.f19645d;
            if (j2 != -1) {
                this.f19645d = j2 - ((long) i4);
            }
        }
        return i4;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws CacheDataSink$CacheDataSinkException {
        long jU = this.f19643a.u(mVar);
        this.f19645d = jU;
        if (jU == 0) {
            return 0L;
        }
        if (mVar.f19617g == -1 && jU != -1) {
            mVar = mVar.d(0L, jU);
        }
        this.f19644c = true;
        this.b.c(mVar);
        return this.f19645d;
    }
}
