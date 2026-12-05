package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements h {
    public static final byte[] v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17582a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17587g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17592l;
    public int o;
    public boolean p;
    public int r;
    public com.google.android.exoplayer2.extractor.v t;
    public long u;
    public final com.google.android.exoplayer2.extractor.x b = new com.google.android.exoplayer2.extractor.x(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17583c = new com.bumptech.glide.util.a(Arrays.copyOf(v, 10));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17588h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17589i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17590j = 256;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17593m = -1;
    public int n = -1;
    public long q = -9223372036854775807L;
    public long s = -9223372036854775807L;

    public e(boolean z, String str) {
        this.f17582a = z;
        this.f17584d = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.s = -9223372036854775807L;
        this.f17592l = false;
        this.f17588h = 0;
        this.f17589i = 0;
        this.f17590j = 256;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01da  */
    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        byte b;
        int i2;
        int i3;
        char c2;
        int i4;
        char c3;
        int i5;
        int i6;
        int i7;
        this.f17586f.getClass();
        int i8 = com.google.android.exoplayer2.util.x.f19759a;
        while (aVar.a() > 0) {
            int i9 = this.f17588h;
            byte b2 = -1;
            com.bumptech.glide.util.a aVar2 = this.f17583c;
            int i10 = 3;
            com.google.android.exoplayer2.extractor.x xVar = this.b;
            int i11 = 4;
            int i12 = 1;
            int i13 = 0;
            if (i9 == 0) {
                byte[] bArr = aVar.f15602a;
                int i14 = aVar.b;
                int i15 = aVar.f15603c;
                while (true) {
                    if (i14 < i15) {
                        int i16 = i14 + 1;
                        int i17 = i10;
                        byte b3 = bArr[i14];
                        int i18 = b3 & 255;
                        if (this.f17590j == 512 && ((65280 | (((byte) i18) & 255)) & 65526) == 65520) {
                            if (!this.f17592l) {
                                int i19 = i14 - 1;
                                aVar.A(i14);
                                byte[] bArr2 = xVar.f17811d;
                                if (aVar.a() < i12) {
                                    b = -1;
                                } else {
                                    aVar.c(i13, bArr2, i12);
                                    xVar.o(i11);
                                    int i20 = xVar.i(i12);
                                    int i21 = this.f17593m;
                                    if (i21 == -1 || i20 == i21) {
                                        if (this.n != -1) {
                                            byte[] bArr3 = xVar.f17811d;
                                            if (aVar.a() >= i12) {
                                                aVar.c(i13, bArr3, i12);
                                                xVar.o(2);
                                                i5 = 4;
                                                if (xVar.i(4) != this.n) {
                                                    b = -1;
                                                } else {
                                                    aVar.A(i16);
                                                }
                                            }
                                        } else {
                                            i5 = 4;
                                        }
                                        byte[] bArr4 = xVar.f17811d;
                                        if (aVar.a() >= i5) {
                                            aVar.c(i13, bArr4, i5);
                                            xVar.o(14);
                                            int i22 = xVar.i(13);
                                            if (i22 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = aVar.f15602a;
                                                int i23 = aVar.f15603c;
                                                int i24 = i19 + i22;
                                                if (i24 < i23) {
                                                    byte b4 = bArr5[i24];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i25 = i24 + 1;
                                                        if (i25 != i23) {
                                                            byte b5 = bArr5[i25];
                                                            if (((65280 | (b5 & 255)) & 65526) == 65520 && ((b5 & 8) >> 3) == i20) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i6 = i24 + 1) == i23 || (bArr5[i6] == 68 && ((i7 = i24 + 2) == i23 || bArr5[i7] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i2 = 1;
                            }
                            this.o = (b3 & 8) >> 3;
                            this.f17591k = (b3 & 1) == 0;
                            if (this.f17592l) {
                                this.f17588h = i17;
                                this.f17589i = 0;
                            } else {
                                this.f17588h = 1;
                                this.f17589i = 0;
                            }
                            aVar.A(i16);
                        } else {
                            b = b2;
                            i2 = i12;
                        }
                        int i26 = this.f17590j;
                        int i27 = i18 | i26;
                        if (i27 == 329) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f17590j = 768;
                        } else if (i27 == 511) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f17590j = 512;
                        } else if (i27 == 836) {
                            i3 = 3;
                            c2 = 256;
                            i4 = 0;
                            c3 = 2;
                            this.f17590j = 1024;
                        } else if (i27 != 1075) {
                            c2 = 256;
                            if (i26 != 256) {
                                this.f17590j = 256;
                                i3 = 3;
                                i4 = 0;
                                c3 = 2;
                            } else {
                                i3 = 3;
                                i4 = 0;
                                c3 = 2;
                            }
                            i12 = i2;
                            b2 = b;
                            i11 = 4;
                            i13 = i4;
                            i10 = i3;
                        } else {
                            this.f17588h = 2;
                            this.f17589i = 3;
                            this.r = 0;
                            aVar2.A(0);
                            aVar.A(i16);
                        }
                        i14 = i16;
                        i12 = i2;
                        b2 = b;
                        i11 = 4;
                        i13 = i4;
                        i10 = i3;
                    } else {
                        aVar.A(i14);
                    }
                }
            } else if (i9 != 1) {
                if (i9 == 2) {
                    byte[] bArr6 = aVar2.f15602a;
                    int iMin = Math.min(aVar.a(), 10 - this.f17589i);
                    aVar.c(this.f17589i, bArr6, iMin);
                    int i28 = this.f17589i + iMin;
                    this.f17589i = i28;
                    if (i28 == 10) {
                        this.f17587g.c(10, aVar2);
                        aVar2.A(6);
                        com.google.android.exoplayer2.extractor.v vVar = this.f17587g;
                        int iP = aVar2.p() + 10;
                        this.f17588h = 4;
                        this.f17589i = 10;
                        this.t = vVar;
                        this.u = 0L;
                        this.r = iP;
                    }
                } else if (i9 == 3) {
                    int i29 = this.f17591k ? 7 : 5;
                    byte[] bArr7 = xVar.f17811d;
                    int iMin2 = Math.min(aVar.a(), i29 - this.f17589i);
                    aVar.c(this.f17589i, bArr7, iMin2);
                    int i30 = this.f17589i + iMin2;
                    this.f17589i = i30;
                    if (i30 == i29) {
                        xVar.o(0);
                        if (this.p) {
                            xVar.r(10);
                        } else {
                            int i31 = xVar.i(2) + 1;
                            if (i31 != 2) {
                                StringBuilder sb = new StringBuilder(61);
                                sb.append("Detected audio object type: ");
                                sb.append(i31);
                                sb.append(", but assuming AAC LC.");
                                LogInstrumentation.w("AdtsReader", sb.toString());
                                i31 = 2;
                            }
                            xVar.r(5);
                            byte[] bArrB = com.google.android.exoplayer2.audio.a.b(i31, this.n, xVar.i(3));
                            in.swiggy.android.mxn.grid.helpers.i iVarF = com.google.android.exoplayer2.audio.a.f(new com.google.android.exoplayer2.extractor.x(bArrB, 2), false);
                            n0 n0Var = new n0();
                            n0Var.f18058a = this.f17585e;
                            n0Var.f18067k = "audio/mp4a-latm";
                            n0Var.f18064h = (String) iVarF.f59419c;
                            n0Var.x = iVarF.b;
                            n0Var.y = iVarF.f59418a;
                            n0Var.f18069m = Collections.singletonList(bArrB);
                            n0Var.f18059c = this.f17584d;
                            o0 o0Var = new o0(n0Var);
                            this.q = 1024000000 / ((long) o0Var.z);
                            this.f17586f.b(o0Var);
                            this.p = true;
                        }
                        xVar.r(4);
                        int i32 = xVar.i(13);
                        int i33 = i32 - 7;
                        if (this.f17591k) {
                            i33 = i32 - 9;
                        }
                        com.google.android.exoplayer2.extractor.v vVar2 = this.f17586f;
                        long j2 = this.q;
                        this.f17588h = 4;
                        this.f17589i = 0;
                        this.t = vVar2;
                        this.u = j2;
                        this.r = i33;
                    }
                } else {
                    if (i9 != 4) {
                        kotlinx.io.a.z();
                        return;
                    }
                    int iMin3 = Math.min(aVar.a(), this.r - this.f17589i);
                    this.t.c(iMin3, aVar);
                    int i34 = this.f17589i + iMin3;
                    this.f17589i = i34;
                    int i35 = this.r;
                    if (i34 == i35) {
                        long j3 = this.s;
                        if (j3 != -9223372036854775807L) {
                            this.t.e(j3, 1, i35, 0, null);
                            this.s += this.u;
                        }
                        this.f17588h = 0;
                        this.f17589i = 0;
                        this.f17590j = 256;
                    }
                }
            } else if (aVar.a() != 0) {
                xVar.f17811d[0] = aVar.f15602a[aVar.b];
                xVar.o(2);
                int i36 = xVar.i(4);
                int i37 = this.n;
                if (i37 == -1 || i36 == i37) {
                    if (!this.f17592l) {
                        this.f17592l = true;
                        this.f17593m = this.o;
                        this.n = i36;
                    }
                    this.f17588h = 3;
                    this.f17589i = 0;
                } else {
                    this.f17592l = false;
                    this.f17588h = 0;
                    this.f17589i = 0;
                    this.f17590j = 256;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17585e = (String) d0Var.f17581e;
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 1);
        this.f17586f = vVarY;
        this.t = vVarY;
        if (!this.f17582a) {
            this.f17587g = new com.google.android.exoplayer2.extractor.i();
            return;
        }
        d0Var.a();
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY2 = lVar.y(d0Var.f17579c, 5);
        this.f17587g = vVarY2;
        n0 n0Var = new n0();
        d0Var.b();
        n0Var.f18058a = (String) d0Var.f17581e;
        n0Var.f18067k = "application/id3";
        vVarY2.b(new o0(n0Var));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.s = j2;
        }
    }
}
