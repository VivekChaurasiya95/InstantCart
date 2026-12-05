package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.v1;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements e0, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f18955a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0 f18957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f18958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f18959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18960g = -9223372036854775807L;

    public y(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        this.f18955a = h0Var;
        this.f18956c = nVar;
        this.b = j2;
    }

    public final void a(h0 h0Var) {
        long j2 = this.f18960g;
        if (j2 == -9223372036854775807L) {
            j2 = this.b;
        }
        j0 j0Var = this.f18957d;
        j0Var.getClass();
        e0 e0VarC = j0Var.c(h0Var, this.f18956c, j2);
        this.f18958e = e0VarC;
        if (this.f18959f != null) {
            e0VarC.h(this, j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.b(j2, v1Var);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.c();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.d(j2);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        e0 e0Var = this.f18958e;
        return e0Var != null && e0Var.e();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.g();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.f18959f = d0Var;
        e0 e0Var = this.f18958e;
        if (e0Var != null) {
            long j3 = this.f18960g;
            if (j3 == -9223372036854775807L) {
                j3 = this.b;
            }
            e0Var.h(this, j3);
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(com.google.android.exoplayer2.trackselection.p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        long j3 = this.f18960g;
        if (j3 != -9223372036854775807L && j2 == this.b) {
            this.f18960g = -9223372036854775807L;
            j2 = j3;
        }
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.i(pVarArr, zArr, e1VarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        d0 d0Var = this.f18959f;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        d0Var.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() {
        e0 e0Var = this.f18958e;
        if (e0Var != null) {
            e0Var.k();
            return;
        }
        j0 j0Var = this.f18957d;
        if (j0Var != null) {
            j0Var.d();
        }
    }

    @Override // com.google.android.exoplayer2.source.d0
    public final void l(e0 e0Var) {
        d0 d0Var = this.f18959f;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        d0Var.l(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        e0Var.o(j2);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        e0 e0Var = this.f18958e;
        return e0Var != null && e0Var.p(j2);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.r();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return e0Var.s();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        e0 e0Var = this.f18958e;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        e0Var.w(j2);
    }
}
