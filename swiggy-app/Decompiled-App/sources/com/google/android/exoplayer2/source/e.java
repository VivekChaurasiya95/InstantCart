package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f18405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f18406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f18407m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final ArrayList q;
    public final b2 r;
    public d s;
    public ClippingMediaSource$IllegalClippingException t;
    public long u;
    public long v;

    public e(j0 j0Var, long j2, long j3, boolean z, boolean z2, boolean z3) {
        com.google.android.exoplayer2.util.c.e(j2 >= 0);
        j0Var.getClass();
        this.f18405k = j0Var;
        this.f18406l = j2;
        this.f18407m = j3;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = new ArrayList();
        this.r = new b2();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        return this.f18405k.a();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        ArrayList arrayList = this.q;
        com.google.android.exoplayer2.util.c.i(arrayList.remove(e0Var));
        this.f18405k.b(((c) e0Var).f18178a);
        if (!arrayList.isEmpty() || this.o) {
            return;
        }
        d dVar = this.s;
        dVar.getClass();
        z(dVar.b);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        c cVar = new c(this.f18405k.c(h0Var, nVar, j2), this.n, this.u, this.v);
        this.q.add(cVar);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.j0
    public final void d() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.t;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.d();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.f18417j = qVar;
        this.f18416i = com.google.android.exoplayer2.util.x.l(null);
        y(null, this.f18405k);
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final void r() {
        super.r();
        this.t = null;
        this.s = null;
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void x(Object obj, a aVar, c2 c2Var) {
        if (this.t != null) {
            return;
        }
        z(c2Var);
    }

    public final void z(c2 c2Var) {
        long j2;
        long j3;
        long j4;
        b2 b2Var = this.r;
        c2Var.n(0, b2Var);
        long j5 = b2Var.q;
        d dVar = this.s;
        long j6 = this.f18407m;
        ArrayList arrayList = this.q;
        if (dVar == null || arrayList.isEmpty() || this.o) {
            boolean z = this.p;
            j2 = this.f18406l;
            if (z) {
                long j7 = b2Var.f17104m;
                j2 += j7;
                j3 = j7 + j6;
            } else {
                j3 = j6;
            }
            this.u = j5 + j2;
            this.v = j6 != Long.MIN_VALUE ? j5 + j3 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = (c) arrayList.get(i2);
                long j8 = this.u;
                long j9 = this.v;
                cVar.f18181e = j8;
                cVar.f18182f = j9;
            }
            j4 = j3;
        } else {
            j2 = this.u - j5;
            j4 = j6 != Long.MIN_VALUE ? this.v - j5 : Long.MIN_VALUE;
        }
        try {
            d dVar2 = new d(c2Var, j2, j4);
            this.s = dVar2;
            p(dVar2);
        } catch (ClippingMediaSource$IllegalClippingException e2) {
            this.t = e2;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((c) arrayList.get(i3)).f18183g = this.t;
            }
        }
    }
}
