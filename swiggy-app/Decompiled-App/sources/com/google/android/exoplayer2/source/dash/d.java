package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.x0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends c2 {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.dash.manifest.c f18284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x0 f18285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u0 f18286k;

    public d(long j2, long j3, long j4, int i2, long j5, long j6, long j7, com.google.android.exoplayer2.source.dash.manifest.c cVar, x0 x0Var, u0 u0Var) {
        com.google.android.exoplayer2.util.c.i(cVar.f18333d == (u0Var != null));
        this.b = j2;
        this.f18278c = j3;
        this.f18279d = j4;
        this.f18280e = i2;
        this.f18281f = j5;
        this.f18282g = j6;
        this.f18283h = j7;
        this.f18284i = cVar;
        this.f18285j = x0Var;
        this.f18286k = u0Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f18280e) >= 0 && iIntValue < h()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        com.google.android.exoplayer2.util.c.h(i2, h());
        com.google.android.exoplayer2.source.dash.manifest.c cVar = this.f18284i;
        String str = z ? cVar.b(i2).f18359a : null;
        Integer numValueOf = z ? Integer.valueOf(this.f18280e + i2) : null;
        long jD = cVar.d(i2);
        long jD2 = x.D(cVar.b(i2).b - cVar.b(0).b) - this.f18281f;
        a2Var.getClass();
        a2Var.h(str, numValueOf, 0, jD, jD2, com.google.android.exoplayer2.source.ads.b.f18165f, false);
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return this.f18284i.f18342m.size();
    }

    @Override // com.google.android.exoplayer2.c2
    public final Object l(int i2) {
        com.google.android.exoplayer2.util.c.h(i2, h());
        return Integer.valueOf(this.f18280e + i2);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    @Override // com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        boolean z;
        long j3;
        boolean z2;
        long j4;
        g gVarC;
        com.google.android.exoplayer2.util.c.h(i2, 1);
        com.google.android.exoplayer2.source.dash.manifest.c cVar = this.f18284i;
        boolean z3 = cVar.f18333d;
        long jB = this.f18283h;
        if (z3 && cVar.f18334e != -9223372036854775807L && cVar.b == -9223372036854775807L) {
            long j5 = 0;
            if (j2 > 0) {
                jB += j2;
                if (jB > this.f18282g) {
                    z = true;
                    jB = -9223372036854775807L;
                    j3 = -9223372036854775807L;
                }
                Object obj = b2.r;
                if (cVar.f18333d || cVar.f18334e == j3 || cVar.b != j3) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                b2Var.b(obj, this.f18285j, cVar, this.b, this.f18278c, this.f18279d, true, z2, this.f18286k, jB, this.f18282g, 0, h() - 1, this.f18281f);
                return b2Var;
            }
            long j6 = this.f18281f + jB;
            long jD = cVar.d(0);
            int i3 = 0;
            while (i3 < cVar.f18342m.size() - 1 && j6 >= jD) {
                j6 -= jD;
                i3++;
                jD = cVar.d(i3);
            }
            com.google.android.exoplayer2.source.dash.manifest.h hVarB = cVar.b(i3);
            List list = hVarB.f18360c;
            z = true;
            int size = list.size();
            j3 = -9223372036854775807L;
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    j4 = j5;
                    i4 = -1;
                    break;
                }
                j4 = j5;
                if (((com.google.android.exoplayer2.source.dash.manifest.a) list.get(i4)).b == 2) {
                    break;
                }
                i4++;
                j5 = j4;
            }
            if (i4 != -1 && (gVarC = ((com.google.android.exoplayer2.source.dash.manifest.m) ((com.google.android.exoplayer2.source.dash.manifest.a) hVarB.f18360c.get(i4)).f18324c.get(0)).c()) != null && gVarC.o(jD) != j4) {
                jB = (gVarC.b(gVarC.j(j6, jD)) + jB) - j6;
            }
        } else {
            z = true;
            j3 = -9223372036854775807L;
        }
        Object obj2 = b2.r;
        if (cVar.f18333d) {
            z2 = false;
        } else {
            z2 = false;
        }
        b2Var.b(obj2, this.f18285j, cVar, this.b, this.f18278c, this.f18279d, true, z2, this.f18286k, jB, this.f18282g, 0, h() - 1, this.f18281f);
        return b2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return 1;
    }
}
