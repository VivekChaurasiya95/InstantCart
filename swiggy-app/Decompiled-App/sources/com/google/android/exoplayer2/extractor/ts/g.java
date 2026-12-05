package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17604a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f17608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f17609g;

    public g(List list) {
        this.f17604a = 0;
        this.f17608f = list;
        this.f17609g = new com.google.android.exoplayer2.extractor.v[list.size()];
        this.f17605c = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        switch (this.f17604a) {
            case 0:
                this.b = false;
                this.f17605c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.f17605c = -9223372036854775807L;
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        boolean z;
        boolean z2;
        switch (this.f17604a) {
            case 0:
                if (this.b) {
                    if (this.f17606d == 2) {
                        if (aVar.a() == 0) {
                            z2 = false;
                        } else {
                            if (aVar.q() != 32) {
                                this.b = false;
                            }
                            this.f17606d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.f17606d == 1) {
                        if (aVar.a() == 0) {
                            z = false;
                        } else {
                            if (aVar.q() != 0) {
                                this.b = false;
                            }
                            this.f17606d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i2 = aVar.b;
                    int iA = aVar.a();
                    for (com.google.android.exoplayer2.extractor.v vVar : (com.google.android.exoplayer2.extractor.v[]) this.f17609g) {
                        aVar.A(i2);
                        vVar.c(iA, aVar);
                    }
                    this.f17607e += iA;
                }
                break;
            default:
                com.bumptech.glide.util.a aVar2 = (com.bumptech.glide.util.a) this.f17608f;
                com.google.android.exoplayer2.util.c.j((com.google.android.exoplayer2.extractor.v) this.f17609g);
                if (this.b) {
                    int iA2 = aVar.a();
                    int i3 = this.f17607e;
                    if (i3 < 10) {
                        int iMin = Math.min(iA2, 10 - i3);
                        System.arraycopy(aVar.f15602a, aVar.b, aVar2.f15602a, this.f17607e, iMin);
                        if (this.f17607e + iMin == 10) {
                            aVar2.A(0);
                            if (73 == aVar2.q() && 68 == aVar2.q() && 51 == aVar2.q()) {
                                aVar2.B(3);
                                this.f17606d = aVar2.p() + 10;
                            } else {
                                LogInstrumentation.w("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.f17606d - this.f17607e);
                    ((com.google.android.exoplayer2.extractor.v) this.f17609g).c(iMin2, aVar);
                    this.f17607e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        switch (this.f17604a) {
            case 0:
                com.google.android.exoplayer2.extractor.v[] vVarArr = (com.google.android.exoplayer2.extractor.v[]) this.f17609g;
                for (int i2 = 0; i2 < vVarArr.length; i2++) {
                    c0 c0Var = (c0) ((List) this.f17608f).get(i2);
                    d0Var.a();
                    d0Var.b();
                    com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 3);
                    n0 n0Var = new n0();
                    d0Var.b();
                    n0Var.f18058a = (String) d0Var.f17581e;
                    n0Var.f18067k = "application/dvbsubs";
                    n0Var.f18069m = Collections.singletonList(c0Var.b);
                    n0Var.f18059c = c0Var.f17569a;
                    vVarY.b(new o0(n0Var));
                    vVarArr[i2] = vVarY;
                }
                break;
            default:
                d0Var.a();
                d0Var.b();
                com.google.android.exoplayer2.extractor.v vVarY2 = lVar.y(d0Var.f17579c, 5);
                this.f17609g = vVarY2;
                n0 n0Var2 = new n0();
                d0Var.b();
                n0Var2.f18058a = (String) d0Var.f17581e;
                n0Var2.f18067k = "application/id3";
                vVarY2.b(new o0(n0Var2));
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
        int i2;
        switch (this.f17604a) {
            case 0:
                if (this.b) {
                    if (this.f17605c != -9223372036854775807L) {
                        for (com.google.android.exoplayer2.extractor.v vVar : (com.google.android.exoplayer2.extractor.v[]) this.f17609g) {
                            vVar.e(this.f17605c, 1, this.f17607e, 0, null);
                        }
                    }
                    this.b = false;
                }
                break;
            default:
                com.google.android.exoplayer2.util.c.j((com.google.android.exoplayer2.extractor.v) this.f17609g);
                if (this.b && (i2 = this.f17606d) != 0 && this.f17607e == i2) {
                    long j2 = this.f17605c;
                    if (j2 != -9223372036854775807L) {
                        ((com.google.android.exoplayer2.extractor.v) this.f17609g).e(j2, 1, i2, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        switch (this.f17604a) {
            case 0:
                if ((i2 & 4) != 0) {
                    this.b = true;
                    if (j2 != -9223372036854775807L) {
                        this.f17605c = j2;
                    }
                    this.f17607e = 0;
                    this.f17606d = 2;
                    break;
                }
                break;
            default:
                if ((i2 & 4) != 0) {
                    this.b = true;
                    if (j2 != -9223372036854775807L) {
                        this.f17605c = j2;
                    }
                    this.f17606d = 0;
                    this.f17607e = 0;
                    break;
                }
                break;
        }
    }

    public g() {
        this.f17604a = 1;
        this.f17608f = new com.bumptech.glide.util.a(10);
        this.f17605c = -9223372036854775807L;
    }
}
