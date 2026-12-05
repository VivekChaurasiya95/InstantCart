package com.google.android.exoplayer2.upstream.cache;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f19523a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.m f19524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f19526e = new byte[131072];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f19528g;

    public f(b bVar, com.google.android.exoplayer2.upstream.m mVar) {
        this.f19523a = bVar;
        this.b = bVar.b;
        this.f19524c = mVar;
        String str = mVar.f19618h;
        this.f19525d = str == null ? mVar.f19612a.toString() : str;
        this.f19527f = mVar.f19616f;
    }

    public final void a() {
        long j2;
        long j3;
        long jU;
        p pVar = this.b;
        String str = this.f19525d;
        com.google.android.exoplayer2.upstream.m mVar = this.f19524c;
        long j4 = mVar.f19616f;
        long j5 = mVar.f19617g;
        synchronized (pVar) {
            j2 = -1;
            j3 = Long.MAX_VALUE;
            long j6 = j5 == -1 ? Long.MAX_VALUE : j5 + j4;
            if (j6 < 0) {
                j6 = Long.MAX_VALUE;
            }
            long j7 = j4;
            while (j7 < j6) {
                long jG = pVar.g(j7, j6 - j7, str);
                if (jG <= 0) {
                    jG = -jG;
                }
                j7 += jG;
            }
        }
        com.google.android.exoplayer2.upstream.m mVar2 = this.f19524c;
        long j8 = mVar2.f19617g;
        if (j8 != -1) {
            this.f19528g = mVar2.f19616f + j8;
        } else {
            long jA = k.a(this.b.i(this.f19525d));
            if (jA == -1) {
                jA = -1;
            }
            this.f19528g = jA;
        }
        while (true) {
            long j9 = this.f19528g;
            if (j9 != j2 && this.f19527f >= j9) {
                return;
            }
            long jG2 = this.b.g(this.f19527f, j9 == j2 ? j3 : j9 - this.f19527f, this.f19525d);
            if (jG2 > 0) {
                this.f19527f += jG2;
            } else {
                long j10 = -jG2;
                if (j10 == j3) {
                    j10 = j2;
                }
                long j11 = this.f19527f;
                com.google.android.exoplayer2.upstream.m mVar3 = this.f19524c;
                b bVar = this.f19523a;
                boolean z = true;
                boolean z2 = j11 + j10 == this.f19528g || j10 == j2;
                if (j10 != j2) {
                    com.google.android.exoplayer2.upstream.l lVarA = mVar3.a();
                    lVarA.f19601f = j11;
                    lVarA.f19602g = j10;
                    try {
                        jU = bVar.u(lVarA.a());
                    } catch (IOException unused) {
                        in.swiggy.android.dovoucher.di.a.g(bVar);
                        jU = j2;
                        z = false;
                    }
                } else {
                    jU = j2;
                    z = false;
                }
                if (!z) {
                    com.google.android.exoplayer2.upstream.l lVarA2 = mVar3.a();
                    lVarA2.f19601f = j11;
                    lVarA2.f19602g = j2;
                    try {
                        jU = bVar.u(lVarA2.a());
                    } catch (IOException e2) {
                        in.swiggy.android.dovoucher.di.a.g(bVar);
                        throw e2;
                    }
                }
                if (z2 && jU != j2) {
                    long j12 = jU + j11;
                    try {
                        if (this.f19528g != j12) {
                            this.f19528g = j12;
                        }
                    } catch (IOException e3) {
                        in.swiggy.android.dovoucher.di.a.g(bVar);
                        throw e3;
                    }
                }
                int i2 = 0;
                int i3 = 0;
                while (i2 != -1) {
                    byte[] bArr = this.f19526e;
                    i2 = bVar.read(bArr, 0, bArr.length);
                    if (i2 != -1) {
                        i3 += i2;
                    }
                }
                if (z2) {
                    long j13 = ((long) i3) + j11;
                    if (this.f19528g != j13) {
                        this.f19528g = j13;
                    }
                }
                bVar.close();
                this.f19527f = j11 + ((long) i3);
            }
            j2 = -1;
            j3 = Long.MAX_VALUE;
        }
    }
}
