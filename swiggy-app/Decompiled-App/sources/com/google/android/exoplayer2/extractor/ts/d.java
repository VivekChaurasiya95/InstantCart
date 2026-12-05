package com.google.android.exoplayer2.extractor.ts;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.x f17572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.l f17573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17574f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17577i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f17570a = new e(true, null);
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(Barcode.FORMAT_PDF417);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17575g = -1;

    public d(int i2) {
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(10);
        this.f17571c = aVar;
        byte[] bArr = aVar.f15602a;
        this.f17572d = new com.google.android.exoplayer2.extractor.x(bArr, bArr.length);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17576h = false;
        this.f17570a.b();
        this.f17574f = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) throws EOFException, InterruptedIOException {
        com.bumptech.glide.util.a aVar;
        int i2 = 0;
        while (true) {
            aVar = this.f17571c;
            kVar.n(0, aVar.f15602a, 10);
            aVar.A(0);
            if (aVar.s() != 4801587) {
                break;
            }
            aVar.B(3);
            int iP = aVar.p();
            i2 += iP + 10;
            kVar.r(iP);
        }
        kVar.l();
        kVar.r(i2);
        if (this.f17575g == -1) {
            this.f17575g = i2;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = i2;
        do {
            com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
            gVar.i(aVar.f15602a, 0, 2, false);
            aVar.A(0);
            if ((aVar.v() & 65526) == 65520) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                gVar.i(aVar.f15602a, 0, 4, false);
                com.google.android.exoplayer2.extractor.x xVar = this.f17572d;
                xVar.o(14);
                int i6 = xVar.i(13);
                if (i6 <= 6) {
                    i5++;
                    gVar.f17293f = 0;
                    gVar.b(i5, false);
                } else {
                    gVar.b(i6 - 6, false);
                    i4 += i6;
                }
            } else {
                i5++;
                gVar.f17293f = 0;
                gVar.b(i5, false);
            }
            i3 = 0;
            i4 = 0;
        } while (i5 - i2 < 8192);
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f17573e = lVar;
        this.f17570a.e(lVar, new d0(0, 1));
        lVar.x();
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws EOFException, InterruptedIOException {
        com.google.android.exoplayer2.util.c.j(this.f17573e);
        long j2 = ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
        com.bumptech.glide.util.a aVar = this.b;
        int i2 = ((com.google.android.exoplayer2.extractor.g) kVar).read(aVar.f15602a, 0, Barcode.FORMAT_PDF417);
        boolean z = i2 == -1;
        if (!this.f17577i) {
            this.f17573e.v(new com.google.android.exoplayer2.extractor.n(-9223372036854775807L));
            this.f17577i = true;
        }
        if (z) {
            return -1;
        }
        aVar.A(0);
        aVar.z(i2);
        boolean z2 = this.f17576h;
        e eVar = this.f17570a;
        if (!z2) {
            eVar.g(4, this.f17574f);
            this.f17576h = true;
        }
        eVar.d(aVar);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
