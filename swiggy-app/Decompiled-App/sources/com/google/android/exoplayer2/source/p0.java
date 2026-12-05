package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements e0, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f18648a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0 f18649c;

    public p0(e0 e0Var, long j2) {
        this.f18648a = e0Var;
        this.b = j2;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        long j3 = this.b;
        return this.f18648a.b(j2 - j3, v1Var) + j3;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        long jC = this.f18648a.c();
        if (jC == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jC + this.b;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        long j3 = this.b;
        return this.f18648a.d(j2 - j3) + j3;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.f18648a.e();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        long jG = this.f18648a.g();
        if (jG == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jG + this.b;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.f18649c = d0Var;
        this.f18648a.h(this, j2 - this.b);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        e1[] e1VarArr2 = new e1[e1VarArr.length];
        int i2 = 0;
        while (true) {
            e1 e1Var = null;
            if (i2 >= e1VarArr.length) {
                break;
            }
            q0 q0Var = (q0) e1VarArr[i2];
            if (q0Var != null) {
                e1Var = q0Var.f18656a;
            }
            e1VarArr2[i2] = e1Var;
            i2++;
        }
        e0 e0Var = this.f18648a;
        long j3 = this.b;
        long jI = e0Var.i(pVarArr, zArr, e1VarArr2, zArr2, j2 - j3);
        for (int i3 = 0; i3 < e1VarArr.length; i3++) {
            e1 e1Var2 = e1VarArr2[i3];
            if (e1Var2 == null) {
                e1VarArr[i3] = null;
            } else {
                e1 e1Var3 = e1VarArr[i3];
                if (e1Var3 == null || ((q0) e1Var3).f18656a != e1Var2) {
                    e1VarArr[i3] = new q0(e1Var2, j3);
                }
            }
        }
        return jI + j3;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        d0 d0Var = this.f18649c;
        d0Var.getClass();
        d0Var.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() {
        this.f18648a.k();
    }

    @Override // com.google.android.exoplayer2.source.d0
    public final void l(e0 e0Var) {
        d0 d0Var = this.f18649c;
        d0Var.getClass();
        d0Var.l(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        this.f18648a.o(j2 - this.b);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        return this.f18648a.p(j2 - this.b);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        return this.f18648a.r();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        long jS = this.f18648a.s();
        if (jS == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jS + this.b;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.f18648a.w(j2 - this.b);
    }
}
