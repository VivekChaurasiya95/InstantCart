package com.google.android.exoplayer2.extractor.ts;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f17536a = new b(null, 0);
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17537c;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17537c = false;
        this.f17536a.b();
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) throws EOFException, InterruptedIOException {
        com.google.android.exoplayer2.extractor.g gVar;
        int iA;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(10);
        int i2 = 0;
        while (true) {
            gVar = (com.google.android.exoplayer2.extractor.g) kVar;
            gVar.i(aVar.f15602a, 0, 10, false);
            aVar.A(0);
            if (aVar.s() != 4801587) {
                break;
            }
            aVar.B(3);
            int iP = aVar.p();
            i2 += iP + 10;
            gVar.b(iP, false);
        }
        gVar.f17293f = 0;
        gVar.b(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            gVar.i(aVar.f15602a, 0, 6, false);
            aVar.A(0);
            if (aVar.v() != 2935) {
                gVar.f17293f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                gVar.b(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = aVar.f15602a;
                if (bArr.length < 6) {
                    iA = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iA = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iA = com.google.android.exoplayer2.audio.c.a((b & 192) >> 6, b & 63);
                }
                if (iA == -1) {
                    break;
                }
                gVar.b(iA - 6, false);
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f17536a.e(lVar, new d0(0, 1));
        lVar.x();
        lVar.v(new com.google.android.exoplayer2.extractor.n(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws EOFException, InterruptedIOException {
        com.bumptech.glide.util.a aVar = this.b;
        int i2 = ((com.google.android.exoplayer2.extractor.g) kVar).read(aVar.f15602a, 0, 2786);
        if (i2 == -1) {
            return -1;
        }
        aVar.A(0);
        aVar.z(i2);
        boolean z = this.f17537c;
        b bVar = this.f17536a;
        if (!z) {
            bVar.g(4, 0L);
            this.f17537c = true;
        }
        bVar.d(aVar);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
