package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.c2;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b0 f18940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18941l = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f18942m = new HashMap();
    public final HashMap n = new HashMap();

    public x(z0 z0Var) {
        this.f18940k = new b0(z0Var, false);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        return this.f18940k.f18174k.a();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        this.f18940k.b(e0Var);
        h0 h0Var = (h0) this.n.remove(e0Var);
        if (h0Var != null) {
            this.f18942m.remove(h0Var);
        }
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        int i2 = this.f18941l;
        b0 b0Var = this.f18940k;
        if (i2 == Integer.MAX_VALUE) {
            return b0Var.c(h0Var, nVar, j2);
        }
        h0 h0VarB = h0Var.b(((Pair) h0Var.f18409a).second);
        this.f18942m.put(h0VarB, h0Var);
        y yVarC = b0Var.c(h0VarB, nVar, j2);
        this.n.put(yVarC, h0VarB);
        return yVarC;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final boolean e() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final c2 f() {
        int i2 = this.f18941l;
        b0 b0Var = this.f18940k;
        return i2 != Integer.MAX_VALUE ? new w(b0Var.o, i2) : new v(b0Var.o, 0);
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.f18417j = qVar;
        this.f18416i = com.google.android.exoplayer2.util.x.l(null);
        y(null, this.f18940k);
    }

    @Override // com.google.android.exoplayer2.source.h
    public final h0 v(Object obj, h0 h0Var) {
        return this.f18941l != Integer.MAX_VALUE ? (h0) this.f18942m.get(h0Var) : h0Var;
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void x(Object obj, a aVar, c2 c2Var) {
        int i2 = this.f18941l;
        p(i2 != Integer.MAX_VALUE ? new w(c2Var, i2) : new v(c2Var, 0));
    }
}
