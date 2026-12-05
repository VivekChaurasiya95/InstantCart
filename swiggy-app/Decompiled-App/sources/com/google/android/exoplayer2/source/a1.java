package com.google.android.exoplayer2.source;

import android.media.MediaCodec;
import androidx.compose.animation.core.d2;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18152a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f18153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d2 f18154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d2 f18155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d2 f18156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18157g;

    public a1(com.google.android.exoplayer2.upstream.n nVar) {
        this.f18152a = nVar;
        int i2 = nVar.b;
        this.b = i2;
        this.f18153c = new com.bumptech.glide.util.a(32);
        d2 d2Var = new d2(0L, i2);
        this.f18154d = d2Var;
        this.f18155e = d2Var;
        this.f18156f = d2Var;
    }

    public static d2 d(d2 d2Var, long j2, ByteBuffer byteBuffer, int i2) {
        while (j2 >= d2Var.b) {
            d2Var = (d2) d2Var.f2507d;
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (d2Var.b - j2));
            com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) d2Var.f2506c;
            byteBuffer.put(aVar.f19485a, ((int) (j2 - d2Var.f2505a)) + aVar.b, iMin);
            i2 -= iMin;
            j2 += (long) iMin;
            if (j2 == d2Var.b) {
                d2Var = (d2) d2Var.f2507d;
            }
        }
        return d2Var;
    }

    public static d2 e(d2 d2Var, long j2, byte[] bArr, int i2) {
        while (j2 >= d2Var.b) {
            d2Var = (d2) d2Var.f2507d;
        }
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (d2Var.b - j2));
            com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) d2Var.f2506c;
            System.arraycopy(aVar.f19485a, ((int) (j2 - d2Var.f2505a)) + aVar.b, bArr, i2 - i3, iMin);
            i3 -= iMin;
            j2 += (long) iMin;
            if (j2 == d2Var.b) {
                d2Var = (d2) d2Var.f2507d;
            }
        }
        return d2Var;
    }

    public static d2 f(d2 d2Var, com.google.android.exoplayer2.decoder.e eVar, androidx.camera.core.impl.w wVar, com.bumptech.glide.util.a aVar) {
        if (eVar.c(1073741824)) {
            long j2 = wVar.b;
            int iV = 1;
            aVar.x(1);
            d2 d2VarE = e(d2Var, j2, aVar.f15602a, 1);
            long j3 = j2 + 1;
            byte b = aVar.f15602a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & 127;
            com.google.android.exoplayer2.decoder.b bVar = eVar.f17155c;
            byte[] bArr = bVar.f17135a;
            if (bArr == null) {
                bVar.f17135a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            d2Var = e(d2VarE, j3, bVar.f17135a, i2);
            long j4 = j3 + ((long) i2);
            if (z) {
                aVar.x(2);
                d2Var = e(d2Var, j4, aVar.f15602a, 2);
                j4 += 2;
                iV = aVar.v();
            }
            int[] iArr = bVar.f17137d;
            if (iArr == null || iArr.length < iV) {
                iArr = new int[iV];
            }
            int[] iArr2 = bVar.f17138e;
            if (iArr2 == null || iArr2.length < iV) {
                iArr2 = new int[iV];
            }
            if (z) {
                int i3 = iV * 6;
                aVar.x(i3);
                d2Var = e(d2Var, j4, aVar.f15602a, i3);
                j4 += (long) i3;
                aVar.A(0);
                for (int i4 = 0; i4 < iV; i4++) {
                    iArr[i4] = aVar.v();
                    iArr2[i4] = aVar.t();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = wVar.f1635a - ((int) (j4 - wVar.b));
            }
            com.google.android.exoplayer2.extractor.u uVar = (com.google.android.exoplayer2.extractor.u) wVar.f1636c;
            int i5 = com.google.android.exoplayer2.util.x.f19759a;
            byte[] bArr2 = uVar.b;
            byte[] bArr3 = bVar.f17135a;
            int i6 = uVar.f17771a;
            int i7 = uVar.f17772c;
            int i8 = uVar.f17773d;
            bVar.f17139f = iV;
            bVar.f17137d = iArr;
            bVar.f17138e = iArr2;
            bVar.b = bArr2;
            bVar.f17135a = bArr3;
            bVar.f17136c = i6;
            bVar.f17140g = i7;
            bVar.f17141h = i8;
            MediaCodec.CryptoInfo cryptoInfo = bVar.f17142i;
            cryptoInfo.numSubSamples = iV;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (com.google.android.exoplayer2.util.x.f19759a >= 24) {
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = bVar.f17143j;
                aVar2.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) aVar2.f73123c;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) aVar2.b).setPattern(pattern);
            }
            long j5 = wVar.b;
            int i9 = (int) (j4 - j5);
            wVar.b = j5 + ((long) i9);
            wVar.f1635a -= i9;
        }
        if (!eVar.c(268435456)) {
            eVar.h(wVar.f1635a);
            return d(d2Var, wVar.b, eVar.f17156d, wVar.f1635a);
        }
        aVar.x(4);
        d2 d2VarE2 = e(d2Var, wVar.b, aVar.f15602a, 4);
        int iT = aVar.t();
        wVar.b += 4;
        wVar.f1635a -= 4;
        eVar.h(iT);
        d2 d2VarD = d(d2VarE2, wVar.b, eVar.f17156d, iT);
        wVar.b += (long) iT;
        int i10 = wVar.f1635a - iT;
        wVar.f1635a = i10;
        ByteBuffer byteBuffer = eVar.f17159g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            eVar.f17159g = ByteBuffer.allocate(i10);
        } else {
            eVar.f17159g.clear();
        }
        return d(d2VarD, wVar.b, eVar.f17159g, wVar.f1635a);
    }

    public final void a(d2 d2Var) {
        if (((com.google.android.exoplayer2.upstream.a) d2Var.f2506c) == null) {
            return;
        }
        com.google.android.exoplayer2.upstream.n nVar = this.f18152a;
        synchronized (nVar) {
            d2 d2Var2 = d2Var;
            while (d2Var2 != null) {
                try {
                    com.google.android.exoplayer2.upstream.a[] aVarArr = nVar.f19626f;
                    int i2 = nVar.f19625e;
                    nVar.f19625e = i2 + 1;
                    com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) d2Var2.f2506c;
                    aVar.getClass();
                    aVarArr[i2] = aVar;
                    nVar.f19624d--;
                    d2Var2 = (d2) d2Var2.f2507d;
                    if (d2Var2 == null || ((com.google.android.exoplayer2.upstream.a) d2Var2.f2506c) == null) {
                        d2Var2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            nVar.notifyAll();
        }
        d2Var.f2506c = null;
        d2Var.f2507d = null;
    }

    public final void b(long j2) {
        d2 d2Var;
        if (j2 == -1) {
            return;
        }
        while (true) {
            d2Var = this.f18154d;
            if (j2 < d2Var.b) {
                break;
            }
            com.google.android.exoplayer2.upstream.n nVar = this.f18152a;
            com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) d2Var.f2506c;
            synchronized (nVar) {
                com.google.android.exoplayer2.upstream.a[] aVarArr = nVar.f19626f;
                int i2 = nVar.f19625e;
                nVar.f19625e = i2 + 1;
                aVarArr[i2] = aVar;
                nVar.f19624d--;
                nVar.notifyAll();
            }
            d2 d2Var2 = this.f18154d;
            d2Var2.f2506c = null;
            d2 d2Var3 = (d2) d2Var2.f2507d;
            d2Var2.f2507d = null;
            this.f18154d = d2Var3;
        }
        if (this.f18155e.f2505a < d2Var.f2505a) {
            this.f18155e = d2Var;
        }
    }

    public final int c(int i2) {
        com.google.android.exoplayer2.upstream.a aVar;
        d2 d2Var = this.f18156f;
        if (((com.google.android.exoplayer2.upstream.a) d2Var.f2506c) == null) {
            com.google.android.exoplayer2.upstream.n nVar = this.f18152a;
            synchronized (nVar) {
                try {
                    int i3 = nVar.f19624d + 1;
                    nVar.f19624d = i3;
                    int i4 = nVar.f19625e;
                    if (i4 > 0) {
                        com.google.android.exoplayer2.upstream.a[] aVarArr = nVar.f19626f;
                        int i5 = i4 - 1;
                        nVar.f19625e = i5;
                        aVar = aVarArr[i5];
                        aVar.getClass();
                        nVar.f19626f[nVar.f19625e] = null;
                    } else {
                        com.google.android.exoplayer2.upstream.a aVar2 = new com.google.android.exoplayer2.upstream.a(new byte[nVar.b], 0);
                        com.google.android.exoplayer2.upstream.a[] aVarArr2 = nVar.f19626f;
                        if (i3 > aVarArr2.length) {
                            nVar.f19626f = (com.google.android.exoplayer2.upstream.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                        }
                        aVar = aVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            d2 d2Var2 = new d2(this.f18156f.b, this.b);
            d2Var.f2506c = aVar;
            d2Var.f2507d = d2Var2;
        }
        return Math.min(i2, (int) (this.f18156f.b - this.f18157g));
    }
}
