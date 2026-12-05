package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.d;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.a f17249a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.b f17250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17251d;

    public b(com.google.android.exoplayer2.extractor.c cVar, e eVar, long j2, long j3, long j4, long j5, long j6, int i2) {
        this.b = eVar;
        this.f17251d = i2;
        this.f17249a = new com.google.android.exoplayer2.extractor.a(cVar, j2, j3, j4, j5, j6);
    }

    public static int a(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public static int c(k kVar, long j2, m mVar) {
        if (j2 == kVar.getPosition()) {
            return 0;
        }
        mVar.f17312a = j2;
        return 1;
    }

    public final int b(k kVar, m mVar) {
        while (true) {
            com.google.android.exoplayer2.extractor.b bVar = this.f17250c;
            com.google.android.exoplayer2.util.c.j(bVar);
            long j2 = bVar.f17236f;
            long j3 = bVar.f17237g;
            long j4 = bVar.f17238h;
            long j5 = j3 - j2;
            long j6 = this.f17251d;
            e eVar = this.b;
            if (j5 <= j6) {
                this.f17250c = null;
                eVar.k();
                return c(kVar, j2, mVar);
            }
            long position = j4 - kVar.getPosition();
            if (position < 0 || position > 262144) {
                return c(kVar, j4, mVar);
            }
            kVar.w((int) position);
            kVar.l();
            d dVarD = eVar.d(kVar, bVar.b);
            int i2 = dVarD.f17240a;
            long j7 = dVarD.b;
            long j8 = dVarD.f17241c;
            if (i2 == -3) {
                this.f17250c = null;
                eVar.k();
                return c(kVar, j4, mVar);
            }
            if (i2 == -2) {
                bVar.f17234d = j7;
                bVar.f17236f = j8;
                bVar.f17238h = com.google.android.exoplayer2.extractor.b.a(bVar.b, j7, bVar.f17235e, j8, bVar.f17237g, bVar.f17233c);
            } else {
                if (i2 != -1) {
                    if (i2 != 0) {
                        defpackage.e.f("Invalid case");
                        return 0;
                    }
                    long position2 = j8 - kVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        kVar.w((int) position2);
                    }
                    this.f17250c = null;
                    eVar.k();
                    return c(kVar, j8, mVar);
                }
                bVar.f17235e = j7;
                bVar.f17237g = j8;
                bVar.f17238h = com.google.android.exoplayer2.extractor.b.a(bVar.b, bVar.f17234d, j7, bVar.f17236f, j8, bVar.f17233c);
            }
        }
    }

    public final void d(long j2) {
        com.google.android.exoplayer2.extractor.b bVar = this.f17250c;
        if (bVar == null || bVar.f17232a != j2) {
            com.google.android.exoplayer2.extractor.a aVar = this.f17249a;
            this.f17250c = new com.google.android.exoplayer2.extractor.b(j2, aVar.f17215a.c(j2), aVar.f17216c, aVar.f17217d, aVar.f17218e, aVar.f17219f);
        }
    }
}
