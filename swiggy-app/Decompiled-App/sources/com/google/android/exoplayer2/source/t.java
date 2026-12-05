package com.google.android.exoplayer2.source;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements com.google.android.exoplayer2.upstream.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f18913a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f18914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f18915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18916e;

    public t(com.google.android.exoplayer2.upstream.j jVar, int i2, u0 u0Var) {
        com.google.android.exoplayer2.util.c.e(i2 > 0);
        this.f18913a = jVar;
        this.b = i2;
        this.f18914c = u0Var;
        this.f18915d = new byte[1];
        this.f18916e = i2;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(com.google.android.exoplayer2.upstream.q qVar) {
        qVar.getClass();
        this.f18913a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f18913a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        return this.f18913a.k();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.f18916e;
        com.google.android.exoplayer2.upstream.j jVar = this.f18913a;
        if (i4 == 0) {
            byte[] bArr2 = this.f18915d;
            int i5 = 0;
            if (jVar.read(bArr2, 0, 1) != -1) {
                int i6 = (bArr2[0] & 255) << 4;
                if (i6 != 0) {
                    byte[] bArr3 = new byte[i6];
                    int i7 = i6;
                    while (i7 > 0) {
                        int i8 = jVar.read(bArr3, i5, i7);
                        if (i8 != -1) {
                            i5 += i8;
                            i7 -= i8;
                        }
                    }
                    while (i6 > 0 && bArr3[i6 - 1] == 0) {
                        i6--;
                    }
                    if (i6 > 0) {
                        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(bArr3, i6);
                        u0 u0Var = this.f18914c;
                        long jMax = !u0Var.f18932m ? u0Var.f18928i : Math.max(u0Var.n.q(), u0Var.f18928i);
                        int iA = aVar.a();
                        d1 d1Var = u0Var.f18931l;
                        d1Var.getClass();
                        d1Var.c(iA, aVar);
                        d1Var.e(jMax, 1, iA, 0, null);
                        u0Var.f18932m = true;
                    }
                }
                this.f18916e = this.b;
            }
            return -1;
        }
        int i9 = jVar.read(bArr, i2, Math.min(this.f18916e, i3));
        if (i9 != -1) {
            this.f18916e -= i9;
        }
        return i9;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(com.google.android.exoplayer2.upstream.m mVar) {
        throw new UnsupportedOperationException();
    }
}
