package com.google.android.exoplayer2.source;

import android.util.Pair;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f18174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f18175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b2 f18176m;
    public final a2 n;
    public z o;
    public y p;
    public boolean q;
    public boolean r;
    public boolean s;

    public b0(j0 j0Var, boolean z) {
        this.f18174k = j0Var;
        this.f18175l = z && j0Var.e();
        this.f18176m = new b2();
        this.n = new a2();
        c2 c2VarF = j0Var.f();
        if (c2VarF == null) {
            this.o = new z(new a0(j0Var.a()), b2.r, z.f18965e);
        } else {
            this.o = new z(c2VarF, null, null);
            this.s = true;
        }
    }

    public final void A(long j2) {
        y yVar = this.p;
        int iB = this.o.b(yVar.f18955a.f18409a);
        if (iB == -1) {
            return;
        }
        z zVar = this.o;
        a2 a2Var = this.n;
        zVar.f(iB, a2Var, false);
        long j3 = a2Var.f16860d;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        yVar.f18960g = j2;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        return this.f18174k.a();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        y yVar = (y) e0Var;
        if (yVar.f18958e != null) {
            j0 j0Var = yVar.f18957d;
            j0Var.getClass();
            j0Var.b(yVar.f18958e);
        }
        if (e0Var == this.p) {
            this.p = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.j0
    public final void d() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.f18417j = qVar;
        this.f18416i = com.google.android.exoplayer2.util.x.l(null);
        if (this.f18175l) {
            return;
        }
        this.q = true;
        y(null, this.f18174k);
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final void r() {
        this.r = false;
        this.q = false;
        super.r();
    }

    @Override // com.google.android.exoplayer2.source.h
    public final h0 v(Object obj, h0 h0Var) {
        Object obj2 = h0Var.f18409a;
        Object obj3 = this.o.f18967d;
        if (obj3 != null && obj3.equals(obj2)) {
            obj2 = z.f18965e;
        }
        return h0Var.b(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.h
    public final void x(Object obj, a aVar, c2 c2Var) {
        long j2;
        z zVar;
        h0 h0VarB;
        z zVar2;
        if (this.r) {
            z zVar3 = this.o;
            this.o = new z(c2Var, zVar3.f18966c, zVar3.f18967d);
            y yVar = this.p;
            if (yVar != null) {
                A(yVar.f18960g);
            }
        } else {
            boolean zP = c2Var.p();
            Object obj2 = z.f18965e;
            if (!zP) {
                b2 b2Var = this.f18176m;
                c2Var.n(0, b2Var);
                long j3 = b2Var.f17104m;
                Object obj3 = b2Var.f17093a;
                y yVar2 = this.p;
                if (yVar2 != null) {
                    long j4 = yVar2.b;
                    z zVar4 = this.o;
                    Object obj4 = yVar2.f18955a.f18409a;
                    a2 a2Var = this.n;
                    zVar4.g(obj4, a2Var);
                    j2 = a2Var.f16861e + j4;
                    this.o.m(0, b2Var, 0L);
                    if (j2 == b2Var.f17104m) {
                        j2 = j3;
                    }
                } else {
                    j2 = j3;
                }
                Pair pairI = c2Var.i(this.f18176m, this.n, 0, j2);
                Object obj5 = pairI.first;
                long jLongValue = ((Long) pairI.second).longValue();
                if (this.s) {
                    z zVar5 = this.o;
                    zVar = new z(c2Var, zVar5.f18966c, zVar5.f18967d);
                } else {
                    zVar = new z(c2Var, obj3, obj5);
                }
                this.o = zVar;
                y yVar3 = this.p;
                if (yVar3 != null) {
                    A(jLongValue);
                    h0 h0Var = yVar3.f18955a;
                    Object obj6 = h0Var.f18409a;
                    if (this.o.f18967d != null && obj6.equals(obj2)) {
                        obj6 = this.o.f18967d;
                    }
                    h0VarB = h0Var.b(obj6);
                }
                this.s = true;
                this.r = true;
                p(this.o);
                if (h0VarB != null) {
                    y yVar4 = this.p;
                    yVar4.getClass();
                    yVar4.a(h0VarB);
                }
            }
            if (this.s) {
                z zVar6 = this.o;
                zVar2 = new z(c2Var, zVar6.f18966c, zVar6.f18967d);
            } else {
                zVar2 = new z(c2Var, b2.r, obj2);
            }
            this.o = zVar2;
        }
        h0VarB = null;
        this.s = true;
        this.r = true;
        p(this.o);
        if (h0VarB != null) {
            y yVar5 = this.p;
            yVar5.getClass();
            yVar5.a(h0VarB);
        }
    }

    @Override // com.google.android.exoplayer2.source.j0
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final y c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        y yVar = new y(h0Var, nVar, j2);
        com.google.android.exoplayer2.util.c.i(yVar.f18957d == null);
        j0 j0Var = this.f18174k;
        yVar.f18957d = j0Var;
        if (!this.r) {
            this.p = yVar;
            if (!this.q) {
                this.q = true;
                y(null, j0Var);
            }
            return yVar;
        }
        Object obj = h0Var.f18409a;
        if (this.o.f18967d != null && obj.equals(z.f18965e)) {
            obj = this.o.f18967d;
        }
        yVar.a(h0Var.b(obj));
        return yVar;
    }
}
