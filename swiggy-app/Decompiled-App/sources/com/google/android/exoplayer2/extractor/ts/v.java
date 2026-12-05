package com.google.android.exoplayer2.extractor.ts;

import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f17736a;
    public final com.google.android.exoplayer2.extractor.x b = new com.google.android.exoplayer2.extractor.x(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17737c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.exoplayer2.util.w f17739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17746l;

    public v(h hVar) {
        this.f17736a = hVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void a(com.google.android.exoplayer2.util.w wVar, com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        this.f17739e = wVar;
        this.f17736a.e(lVar, d0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void b() {
        this.f17737c = 0;
        this.f17738d = 0;
        this.f17742h = false;
        this.f17736a.b();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.e0
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        int i3;
        int i4;
        int i5;
        com.google.android.exoplayer2.util.c.j(this.f17739e);
        int i6 = i2 & 1;
        h hVar = this.f17736a;
        int i7 = 2;
        int i8 = 0;
        if (i6 != 0) {
            int i9 = this.f17737c;
            if (i9 != 0 && i9 != 1) {
                if (i9 == 2) {
                    LogInstrumentation.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i9 != 3) {
                        kotlinx.io.a.z();
                        return;
                    }
                    int i10 = this.f17744j;
                    if (i10 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i10);
                        sb.append(" more bytes");
                        LogInstrumentation.w("PesReader", sb.toString());
                    }
                    hVar.f();
                }
            }
            this.f17737c = 1;
            this.f17738d = 0;
        }
        int i11 = i2;
        while (aVar.a() > 0) {
            int i12 = this.f17737c;
            if (i12 != 0) {
                com.google.android.exoplayer2.extractor.x xVar = this.b;
                if (i12 != 1) {
                    if (i12 == i7) {
                        if (d(aVar, xVar.f17811d, Math.min(10, this.f17743i)) && d(aVar, null, this.f17743i)) {
                            xVar.o(i8);
                            this.f17746l = -9223372036854775807L;
                            if (this.f17740f) {
                                xVar.r(4);
                                long jI = ((long) xVar.i(3)) << 30;
                                xVar.r(1);
                                long jI2 = ((long) (xVar.i(15) << 15)) | jI;
                                xVar.r(1);
                                long jI3 = jI2 | ((long) xVar.i(15));
                                xVar.r(1);
                                if (!this.f17742h && this.f17741g) {
                                    xVar.r(4);
                                    long jI4 = ((long) xVar.i(3)) << 30;
                                    xVar.r(1);
                                    long jI5 = jI4 | ((long) (xVar.i(15) << 15));
                                    xVar.r(1);
                                    long jI6 = jI5 | ((long) xVar.i(15));
                                    xVar.r(1);
                                    this.f17739e.b(jI6);
                                    this.f17742h = true;
                                }
                                this.f17746l = this.f17739e.b(jI3);
                            }
                            i11 |= this.f17745k ? 4 : 0;
                            hVar.g(i11, this.f17746l);
                            this.f17737c = 3;
                            this.f17738d = 0;
                            i8 = 0;
                            i7 = 2;
                        }
                    } else {
                        if (i12 != 3) {
                            kotlinx.io.a.z();
                            return;
                        }
                        int iA = aVar.a();
                        int i13 = this.f17744j;
                        int i14 = i13 == -1 ? i8 : iA - i13;
                        if (i14 > 0) {
                            iA -= i14;
                            aVar.z(aVar.b + iA);
                        }
                        hVar.d(aVar);
                        int i15 = this.f17744j;
                        if (i15 != -1) {
                            int i16 = i15 - iA;
                            this.f17744j = i16;
                            if (i16 == 0) {
                                hVar.f();
                                this.f17737c = 1;
                                this.f17738d = i8;
                            }
                        }
                    }
                    i3 = i7;
                    i4 = i8;
                } else {
                    i4 = i8;
                    if (d(aVar, xVar.f17811d, 9)) {
                        xVar.o(i4);
                        int i17 = xVar.i(24);
                        if (i17 != 1) {
                            a1.s(41, i17, "Unexpected start code prefix: ", "PesReader");
                            this.f17744j = -1;
                            i5 = 0;
                            i3 = 2;
                        } else {
                            xVar.r(8);
                            int i18 = xVar.i(16);
                            xVar.r(5);
                            this.f17745k = xVar.h();
                            i3 = 2;
                            xVar.r(2);
                            this.f17740f = xVar.h();
                            this.f17741g = xVar.h();
                            xVar.r(6);
                            int i19 = xVar.i(8);
                            this.f17743i = i19;
                            if (i18 == 0) {
                                this.f17744j = -1;
                            } else {
                                int i20 = (i18 - 3) - i19;
                                this.f17744j = i20;
                                if (i20 < 0) {
                                    a1.s(47, i20, "Found negative packet payload size: ", "PesReader");
                                    this.f17744j = -1;
                                }
                            }
                            i5 = 2;
                        }
                        this.f17737c = i5;
                        i4 = 0;
                        this.f17738d = 0;
                    } else {
                        i3 = 2;
                    }
                }
            } else {
                i3 = i7;
                i4 = i8;
                aVar.B(aVar.a());
            }
            i8 = i4;
            i7 = i3;
        }
    }

    public final boolean d(com.bumptech.glide.util.a aVar, byte[] bArr, int i2) {
        int iMin = Math.min(aVar.a(), i2 - this.f17738d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            aVar.B(iMin);
        } else {
            aVar.c(this.f17738d, bArr, iMin);
        }
        int i3 = this.f17738d + iMin;
        this.f17738d = i3;
        return i3 == i2;
    }
}
