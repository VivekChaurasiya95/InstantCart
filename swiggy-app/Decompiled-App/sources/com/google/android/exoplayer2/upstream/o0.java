package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19636a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f19637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f19638d;

    public o0(j jVar) {
        jVar.getClass();
        this.f19636a = jVar;
        this.f19637c = Uri.EMPTY;
        this.f19638d = Collections.EMPTY_MAP;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
        qVar.getClass();
        this.f19636a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        this.f19636a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19636a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        return this.f19636a.k();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f19636a.read(bArr, i2, i3);
        if (i4 != -1) {
            this.b += (long) i4;
        }
        return i4;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) {
        this.f19637c = mVar.f19612a;
        this.f19638d = Collections.EMPTY_MAP;
        j jVar = this.f19636a;
        long jU = jVar.u(mVar);
        Uri uri = jVar.getUri();
        uri.getClass();
        this.f19637c = uri;
        this.f19638d = jVar.k();
        return jU;
    }
}
