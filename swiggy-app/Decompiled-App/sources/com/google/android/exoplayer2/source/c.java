package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.v1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e0, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f18178a;
    public d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b[] f18179c = new b[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ClippingMediaSource$IllegalClippingException f18183g;

    public c(e0 e0Var, boolean z, long j2, long j3) {
        this.f18178a = e0Var;
        this.f18180d = z ? j2 : -9223372036854775807L;
        this.f18181e = j2;
        this.f18182f = j3;
    }

    public final boolean a() {
        return this.f18180d != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        long j3 = this.f18181e;
        if (j2 == j3) {
            return j3;
        }
        long j4 = com.google.android.exoplayer2.util.x.j(v1Var.f19778a, 0L, j2 - j3);
        long j5 = v1Var.b;
        long j6 = this.f18182f;
        long j7 = com.google.android.exoplayer2.util.x.j(j5, 0L, j6 == Long.MIN_VALUE ? Long.MAX_VALUE : j6 - j2);
        if (j4 != v1Var.f19778a || j7 != v1Var.b) {
            v1Var = new v1(j4, j7);
        }
        return this.f18178a.b(j2, v1Var);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        long jC = this.f18178a.c();
        if (jC != Long.MIN_VALUE) {
            long j2 = this.f18182f;
            if (j2 == Long.MIN_VALUE || jC < j2) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        this.f18180d = -9223372036854775807L;
        boolean z = false;
        for (b bVar : this.f18179c) {
            if (bVar != null) {
                bVar.b = false;
            }
        }
        long jD = this.f18178a.d(j2);
        if (jD == j2) {
            z = true;
        } else if (jD >= this.f18181e) {
            long j3 = this.f18182f;
            if (j3 == Long.MIN_VALUE || jD <= j3) {
                z = true;
            }
        }
        com.google.android.exoplayer2.util.c.i(z);
        return jD;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.f18178a.e();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        if (a()) {
            long j2 = this.f18180d;
            this.f18180d = -9223372036854775807L;
            long jG = g();
            return jG != -9223372036854775807L ? jG : j2;
        }
        long jG2 = this.f18178a.g();
        if (jG2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        com.google.android.exoplayer2.util.c.i(jG2 >= this.f18181e);
        long j3 = this.f18182f;
        com.google.android.exoplayer2.util.c.i(j3 == Long.MIN_VALUE || jG2 <= j3);
        return jG2;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.b = d0Var;
        this.f18178a.h(this, j2);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        long j3;
        androidx.compose.material.f1 f1VarF;
        int iA;
        this.f18179c = new b[e1VarArr.length];
        e1[] e1VarArr2 = new e1[e1VarArr.length];
        int i2 = 0;
        while (true) {
            e1 e1Var = null;
            if (i2 >= e1VarArr.length) {
                break;
            }
            b[] bVarArr = this.f18179c;
            b bVar = (b) e1VarArr[i2];
            bVarArr[i2] = bVar;
            if (bVar != null) {
                e1Var = bVar.f18172a;
            }
            e1VarArr2[i2] = e1Var;
            i2++;
        }
        long jI = this.f18178a.i(pVarArr, zArr, e1VarArr2, zArr2, j2);
        boolean z = true;
        if (a()) {
            long j4 = this.f18181e;
            if (j2 != j4 || j4 == 0) {
                j3 = -9223372036854775807L;
            } else {
                int length = pVarArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        j3 = -9223372036854775807L;
                    } else {
                        com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i3];
                        if (pVar != null) {
                            com.google.android.exoplayer2.o0 o0VarR = pVar.r();
                            String str = o0VarR.f18089l;
                            String str2 = o0VarR.f18086i;
                            ArrayList arrayList = com.google.android.exoplayer2.util.m.f19722a;
                            if (str != null) {
                                switch (str) {
                                    case "audio/eac3-joc":
                                    case "audio/mpeg-L1":
                                    case "audio/mpeg-L2":
                                    case "audio/ac3":
                                    case "audio/raw":
                                    case "audio/eac3":
                                    case "audio/flac":
                                    case "audio/mpeg":
                                    case "audio/g711-alaw":
                                    case "audio/g711-mlaw":
                                        continue;
                                        break;
                                    case "audio/mp4a-latm":
                                        if (str2 != null && (f1VarF = com.google.android.exoplayer2.util.m.f(str2)) != null && (iA = f1VarF.a()) != 0 && iA != 16) {
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                            j3 = jI;
                        }
                        i3++;
                    }
                }
            }
        } else {
            j3 = -9223372036854775807L;
        }
        this.f18180d = j3;
        if (jI != j2) {
            if (jI >= this.f18181e) {
                long j5 = this.f18182f;
                if (j5 != Long.MIN_VALUE && jI > j5) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        com.google.android.exoplayer2.util.c.i(z);
        for (int i4 = 0; i4 < e1VarArr.length; i4++) {
            e1 e1Var2 = e1VarArr2[i4];
            b[] bVarArr2 = this.f18179c;
            if (e1Var2 == null) {
                bVarArr2[i4] = null;
            } else {
                b bVar2 = bVarArr2[i4];
                if (bVar2 == null || bVar2.f18172a != e1Var2) {
                    bVarArr2[i4] = new b(this, e1Var2);
                }
            }
            e1VarArr[i4] = bVarArr2[i4];
        }
        return jI;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        d0 d0Var = this.b;
        d0Var.getClass();
        d0Var.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.f18183g;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.f18178a.k();
    }

    @Override // com.google.android.exoplayer2.source.d0
    public final void l(e0 e0Var) {
        if (this.f18183g != null) {
            return;
        }
        d0 d0Var = this.b;
        d0Var.getClass();
        d0Var.l(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        this.f18178a.o(j2);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        return this.f18178a.p(j2);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        return this.f18178a.r();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        long jS = this.f18178a.s();
        if (jS != Long.MIN_VALUE) {
            long j2 = this.f18182f;
            if (j2 == Long.MIN_VALUE || jS < j2) {
                return jS;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.f18178a.w(j2);
    }
}
