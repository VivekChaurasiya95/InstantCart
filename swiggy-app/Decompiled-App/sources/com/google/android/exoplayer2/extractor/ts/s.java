package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17709a;
    public final com.bumptech.glide.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.x f17710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o0 f17713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17720m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;
    public String u;

    public s(String str) {
        this.f17709a = str;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(1024);
        this.b = aVar;
        byte[] bArr = aVar.f15602a;
        this.f17710c = new com.google.android.exoplayer2.extractor.x(bArr, bArr.length);
        this.f17718k = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.f17714g = 0;
        this.f17718k = -9223372036854775807L;
        this.f17719l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) throws ParserException {
        int i2;
        boolean zH;
        com.google.android.exoplayer2.util.c.j(this.f17711d);
        while (aVar.a() > 0) {
            int i3 = this.f17714g;
            if (i3 != 0) {
                if (i3 != 1) {
                    com.bumptech.glide.util.a aVar2 = this.b;
                    com.google.android.exoplayer2.extractor.x xVar = this.f17710c;
                    if (i3 == 2) {
                        int iQ = ((this.f17717j & (-225)) << 8) | aVar.q();
                        this.f17716i = iQ;
                        if (iQ > aVar2.f15602a.length) {
                            aVar2.x(iQ);
                            byte[] bArr = aVar2.f15602a;
                            xVar.n(bArr.length, bArr);
                        }
                        this.f17715h = 0;
                        this.f17714g = 3;
                    } else {
                        if (i3 != 3) {
                            kotlinx.io.a.z();
                            return;
                        }
                        int iMin = Math.min(aVar.a(), this.f17716i - this.f17715h);
                        aVar.c(this.f17715h, xVar.f17811d, iMin);
                        int i4 = this.f17715h + iMin;
                        this.f17715h = i4;
                        if (i4 == this.f17716i) {
                            xVar.o(0);
                            if (xVar.h()) {
                                if (this.f17719l) {
                                }
                                this.f17714g = 0;
                            } else {
                                this.f17719l = true;
                                int i5 = xVar.i(1);
                                int i6 = i5 == 1 ? xVar.i(1) : 0;
                                this.f17720m = i6;
                                if (i6 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i5 == 1) {
                                    xVar.i((xVar.i(2) + 1) * 8);
                                }
                                if (!xVar.h()) {
                                    throw ParserException.a(null, null);
                                }
                                this.n = xVar.i(6);
                                int i7 = xVar.i(4);
                                int i8 = xVar.i(3);
                                if (i7 != 0 || i8 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i5 == 0) {
                                    int iG = xVar.g();
                                    int iB = xVar.b();
                                    in.swiggy.android.mxn.grid.helpers.i iVarF = com.google.android.exoplayer2.audio.a.f(xVar, true);
                                    this.u = (String) iVarF.f59419c;
                                    this.r = iVarF.f59418a;
                                    this.t = iVarF.b;
                                    int iB2 = iB - xVar.b();
                                    xVar.o(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    xVar.j(iB2, bArr2);
                                    n0 n0Var = new n0();
                                    n0Var.f18058a = this.f17712e;
                                    n0Var.f18067k = "audio/mp4a-latm";
                                    n0Var.f18064h = this.u;
                                    n0Var.x = this.t;
                                    n0Var.y = this.r;
                                    n0Var.f18069m = Collections.singletonList(bArr2);
                                    n0Var.f18059c = this.f17709a;
                                    o0 o0Var = new o0(n0Var);
                                    if (!o0Var.equals(this.f17713f)) {
                                        this.f17713f = o0Var;
                                        this.s = 1024000000 / ((long) o0Var.z);
                                        this.f17711d.b(o0Var);
                                    }
                                } else {
                                    int i9 = xVar.i((xVar.i(2) + 1) * 8);
                                    int iB3 = xVar.b();
                                    in.swiggy.android.mxn.grid.helpers.i iVarF2 = com.google.android.exoplayer2.audio.a.f(xVar, true);
                                    this.u = (String) iVarF2.f59419c;
                                    this.r = iVarF2.f59418a;
                                    this.t = iVarF2.b;
                                    xVar.r(i9 - (iB3 - xVar.b()));
                                }
                                int i10 = xVar.i(3);
                                this.o = i10;
                                if (i10 == 0) {
                                    xVar.r(8);
                                } else if (i10 == 1) {
                                    xVar.r(9);
                                } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                                    xVar.r(6);
                                } else {
                                    if (i10 != 6 && i10 != 7) {
                                        kotlinx.io.a.z();
                                        return;
                                    }
                                    xVar.r(1);
                                }
                                boolean zH2 = xVar.h();
                                this.p = zH2;
                                this.q = 0L;
                                if (zH2) {
                                    if (i5 == 1) {
                                        this.q = xVar.i((xVar.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = xVar.h();
                                            this.q = (this.q << 8) + ((long) xVar.i(8));
                                        } while (zH);
                                    }
                                }
                                if (xVar.h()) {
                                    xVar.r(8);
                                }
                            }
                            if (this.f17720m != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.n != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.o != 0) {
                                throw ParserException.a(null, null);
                            }
                            int i11 = 0;
                            do {
                                i2 = xVar.i(8);
                                i11 += i2;
                            } while (i2 == 255);
                            int iG2 = xVar.g();
                            if ((iG2 & 7) == 0) {
                                aVar2.A(iG2 >> 3);
                            } else {
                                xVar.j(i11 * 8, aVar2.f15602a);
                                aVar2.A(0);
                            }
                            this.f17711d.c(i11, aVar2);
                            long j2 = this.f17718k;
                            if (j2 != -9223372036854775807L) {
                                this.f17711d.e(j2, 1, i11, 0, null);
                                this.f17718k += this.s;
                            }
                            if (this.p) {
                                xVar.r((int) this.q);
                            }
                            this.f17714g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iQ2 = aVar.q();
                    if ((iQ2 & 224) == 224) {
                        this.f17717j = iQ2;
                        this.f17714g = 2;
                    } else if (iQ2 != 86) {
                        this.f17714g = 0;
                    }
                }
            } else if (aVar.q() == 86) {
                this.f17714g = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17711d = lVar.y(d0Var.f17579c, 1);
        d0Var.b();
        this.f17712e = (String) d0Var.f17581e;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17718k = j2;
        }
    }
}
