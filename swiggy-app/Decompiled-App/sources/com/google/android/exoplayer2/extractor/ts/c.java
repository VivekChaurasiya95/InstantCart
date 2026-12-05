package com.google.android.exoplayer2.extractor.ts;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f17567a = new b(null, 1);
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17568c;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17568c = false;
        this.f17567a.b();
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) throws EOFException, InterruptedIOException {
        com.google.android.exoplayer2.extractor.g gVar;
        int i2;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(10);
        int i3 = 0;
        while (true) {
            gVar = (com.google.android.exoplayer2.extractor.g) kVar;
            gVar.i(aVar.f15602a, 0, 10, false);
            aVar.A(0);
            if (aVar.s() != 4801587) {
                break;
            }
            aVar.B(3);
            int iP = aVar.p();
            i3 += iP + 10;
            gVar.b(iP, false);
        }
        gVar.f17293f = 0;
        gVar.b(i3, false);
        int i4 = 0;
        int i5 = i3;
        while (true) {
            int i6 = 7;
            gVar.i(aVar.f15602a, 0, 7, false);
            aVar.A(0);
            int iV = aVar.v();
            if (iV == 44096 || iV == 44097) {
                i4++;
                if (i4 >= 4) {
                    return true;
                }
                byte[] bArr = aVar.f15602a;
                if (bArr.length < 7) {
                    i2 = -1;
                } else {
                    int i7 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i6 = 4;
                    }
                    if (iV == 44097) {
                        i6 += 2;
                    }
                    i2 = i7 + i6;
                }
                if (i2 == -1) {
                    break;
                }
                gVar.b(i2 - 7, false);
            } else {
                gVar.f17293f = 0;
                i5++;
                if (i5 - i3 >= 8192) {
                    break;
                }
                gVar.b(i5, false);
                i4 = 0;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f17567a.e(lVar, new d0(0, 1));
        lVar.x();
        lVar.v(new com.google.android.exoplayer2.extractor.n(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws EOFException, InterruptedIOException {
        com.bumptech.glide.util.a aVar = this.b;
        int i2 = ((com.google.android.exoplayer2.extractor.g) kVar).read(aVar.f15602a, 0, 16384);
        if (i2 == -1) {
            return -1;
        }
        aVar.A(0);
        aVar.z(i2);
        boolean z = this.f17568c;
        b bVar = this.f17567a;
        if (!z) {
            bVar.g(4, 0L);
            this.f17568c = true;
        }
        bVar.d(aVar);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
