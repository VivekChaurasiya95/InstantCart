package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d1;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends a {
    public final int o;
    public final o0 p;
    public long q;
    public boolean r;

    public m(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, int i2, Object obj, long j2, long j3, long j4, int i3, o0 o0Var2) {
        super(jVar, mVar, o0Var, i2, obj, j2, j3, -9223372036854775807L, -9223372036854775807L, j4);
        this.o = i3;
        this.p = o0Var2;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
    }

    @Override // com.google.android.exoplayer2.source.chunk.k
    public final boolean b() {
        return this.r;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        com.google.android.exoplayer2.upstream.o0 o0Var = this.f18216i;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = this.f18192m;
        com.google.android.exoplayer2.util.c.j(aVar);
        int iA = 0;
        for (d1 d1Var : (d1[]) aVar.b) {
            if (d1Var.F != 0) {
                d1Var.F = 0L;
                d1Var.z = true;
            }
        }
        v vVarO = aVar.O(this.o);
        vVarO.b(this.p);
        try {
            long jU = o0Var.u(this.b.c(this.q));
            if (jU != -1) {
                jU += this.q;
            }
            com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(this.f18216i, this.q, jU);
            while (true) {
                long j2 = this.q;
                if (iA == -1) {
                    vVarO.e(this.f18214g, 1, (int) j2, 0, null);
                    in.swiggy.android.dovoucher.di.a.g(o0Var);
                    this.r = true;
                    return;
                }
                this.q = j2 + ((long) iA);
                iA = vVarO.a(gVar, Integer.MAX_VALUE, true);
            }
        } catch (Throwable th) {
            in.swiggy.android.dovoucher.di.a.g(o0Var);
            throw th;
        }
    }
}
