package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.k;
import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17503a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f17507f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17508g = new com.bumptech.glide.util.a(255);

    public final boolean a(k kVar, boolean z) throws ParserException, EOFException {
        boolean zI;
        boolean zI2;
        this.f17503a = 0;
        this.b = 0L;
        this.f17504c = 0;
        this.f17505d = 0;
        this.f17506e = 0;
        com.bumptech.glide.util.a aVar = this.f17508g;
        aVar.x(27);
        try {
            zI = kVar.i(aVar.f15602a, 0, 27, z);
        } catch (EOFException e2) {
            if (!z) {
                throw e2;
            }
            zI = false;
        }
        if (zI && aVar.r() == 1332176723) {
            if (aVar.q() == 0) {
                this.f17503a = aVar.q();
                this.b = aVar.g();
                aVar.h();
                aVar.h();
                aVar.h();
                int iQ = aVar.q();
                this.f17504c = iQ;
                this.f17505d = iQ + 27;
                aVar.x(iQ);
                try {
                    zI2 = kVar.i(aVar.f15602a, 0, this.f17504c, z);
                } catch (EOFException e3) {
                    if (!z) {
                        throw e3;
                    }
                    zI2 = false;
                }
                if (zI2) {
                    for (int i2 = 0; i2 < this.f17504c; i2++) {
                        int iQ2 = aVar.q();
                        this.f17507f[i2] = iQ2;
                        this.f17506e += iQ2;
                    }
                    return true;
                }
            } else if (!z) {
                throw ParserException.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(k kVar, long j2) {
        boolean zI;
        com.google.android.exoplayer2.util.c.e(kVar.getPosition() == kVar.p());
        com.bumptech.glide.util.a aVar = this.f17508g;
        aVar.x(4);
        while (true) {
            if (j2 != -1 && kVar.getPosition() + 4 >= j2) {
                break;
            }
            try {
                zI = kVar.i(aVar.f15602a, 0, 4, true);
            } catch (EOFException unused) {
                zI = false;
            }
            if (!zI) {
                break;
            }
            aVar.A(0);
            if (aVar.r() == 1332176723) {
                kVar.l();
                return true;
            }
            kVar.w(1);
        }
        do {
            if (j2 != -1 && kVar.getPosition() >= j2) {
                break;
            }
        } while (kVar.t(1) != -1);
        return false;
    }
}
