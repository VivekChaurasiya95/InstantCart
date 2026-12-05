package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d1;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends a {
    public final int o;
    public final long p;
    public final d q;
    public long r;
    public volatile boolean s;
    public boolean t;

    public i(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, int i2, Object obj, long j2, long j3, long j4, long j5, long j6, int i3, long j7, d dVar) {
        super(jVar, mVar, o0Var, i2, obj, j2, j3, j4, j5, j6);
        this.o = i3;
        this.p = j7;
        this.q = dVar;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.s = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.k
    public final long a() {
        return this.f18237j + ((long) this.o);
    }

    @Override // com.google.android.exoplayer2.source.chunk.k
    public final boolean b() {
        return this.t;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        if (this.r == 0) {
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = this.f18192m;
            com.google.android.exoplayer2.util.c.j(aVar);
            long j2 = this.p;
            for (d1 d1Var : (d1[]) aVar.b) {
                if (d1Var.F != j2) {
                    d1Var.F = j2;
                    d1Var.z = true;
                }
            }
            d dVar = this.q;
            long j3 = this.f18190k;
            long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.p;
            long j5 = this.f18191l;
            dVar.a(aVar, j4, j5 != -9223372036854775807L ? j5 - this.p : -9223372036854775807L);
        }
        try {
            com.google.android.exoplayer2.upstream.m mVarC = this.b.c(this.r);
            com.google.android.exoplayer2.upstream.o0 o0Var = this.f18216i;
            com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(o0Var, mVarC.f19616f, o0Var.u(mVarC));
            while (!this.s) {
                try {
                    int iF = this.q.f18201a.f(gVar, d.f18200j);
                    com.google.android.exoplayer2.util.c.i(iF != 1);
                    if (!(iF == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.r = gVar.f17291d - this.b.f19616f;
                    throw th;
                }
            }
            this.r = gVar.f17291d - this.b.f19616f;
            in.swiggy.android.dovoucher.di.a.g(this.f18216i);
            this.t = !this.s;
        } catch (Throwable th2) {
            in.swiggy.android.dovoucher.di.a.g(this.f18216i);
            throw th2;
        }
    }
}
