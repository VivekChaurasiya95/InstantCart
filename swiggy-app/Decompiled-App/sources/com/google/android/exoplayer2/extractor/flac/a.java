package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.d;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.o;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f17247a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f17248c = new m();

    public a(o oVar, int i2) {
        this.f17247a = oVar;
        this.b = i2;
    }

    public final long a(k kVar) {
        m mVar;
        o oVar;
        int iS;
        while (true) {
            long jP = kVar.p();
            long length = kVar.getLength() - 6;
            mVar = this.f17248c;
            oVar = this.f17247a;
            if (jP >= length) {
                break;
            }
            long jP2 = kVar.p();
            byte[] bArr = new byte[2];
            int i2 = 0;
            boolean zK = false;
            kVar.n(0, bArr, 2);
            int i3 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i4 = this.b;
            if (i3 != i4) {
                kVar.l();
                kVar.r((int) (jP2 - kVar.getPosition()));
            } else {
                com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(16);
                System.arraycopy(bArr, 0, aVar.f15602a, 0, 2);
                byte[] bArr2 = aVar.f15602a;
                while (i2 < 14 && (iS = kVar.s(2 + i2, bArr2, 14 - i2)) != -1) {
                    i2 += iS;
                }
                aVar.z(i2);
                kVar.l();
                kVar.r((int) (jP2 - kVar.getPosition()));
                zK = in.swiggy.android.instamart_widgets.di.a.k(aVar, oVar, i4, mVar);
            }
            if (zK) {
                break;
            }
            kVar.r(1);
        }
        if (kVar.p() < kVar.getLength() - 6) {
            return mVar.f17312a;
        }
        kVar.r((int) (kVar.getLength() - kVar.p()));
        return oVar.f17482j;
    }

    @Override // com.google.android.exoplayer2.extractor.e
    public final d d(k kVar, long j2) {
        long position = kVar.getPosition();
        long jA = a(kVar);
        long jP = kVar.p();
        kVar.r(Math.max(6, this.f17247a.f17475c));
        long jA2 = a(kVar);
        long jP2 = kVar.p();
        if (jA > j2 || jA2 <= j2) {
            return jA2 <= j2 ? new d(-2, jA2, jP2) : new d(-1, jA, position);
        }
        return new d(0, -9223372036854775807L, jP);
    }
}
