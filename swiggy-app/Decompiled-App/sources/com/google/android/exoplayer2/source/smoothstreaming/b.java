package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import com.android.volley.toolbox.d;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.dash.h;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.source.f1;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.trackselection.p;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.n;
import com.google.android.exoplayer2.upstream.q;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e0, f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f18849a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f18850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f18851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f18852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f18853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f18854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f18855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m1 f18856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f18858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.c f18859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.exoplayer2.source.chunk.g[] f18860m;
    public i.c n;

    public b(com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar, h hVar, q qVar, com.moengage.core.internal.utils.a aVar, g gVar, j jVar, w wVar, d dVar, i0 i0Var, n nVar) {
        this.f18859l = cVar;
        this.f18849a = hVar;
        this.b = qVar;
        this.f18850c = i0Var;
        this.f18851d = gVar;
        this.f18852e = jVar;
        this.f18853f = wVar;
        this.f18854g = dVar;
        this.f18855h = nVar;
        this.f18857j = aVar;
        l1[] l1VarArr = new l1[cVar.f18885f.length];
        int i2 = 0;
        while (true) {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.b[] bVarArr = cVar.f18885f;
            if (i2 >= bVarArr.length) {
                this.f18856i = new m1(l1VarArr);
                com.google.android.exoplayer2.source.chunk.g[] gVarArr = new com.google.android.exoplayer2.source.chunk.g[0];
                this.f18860m = gVarArr;
                aVar.getClass();
                this.n = new i.c(gVarArr, 27);
                return;
            }
            o0[] o0VarArr = bVarArr[i2].f18877j;
            o0[] o0VarArr2 = new o0[o0VarArr.length];
            for (int i3 = 0; i3 < o0VarArr.length; i3++) {
                o0 o0Var = o0VarArr[i3];
                int iA = gVar.a(o0Var);
                n0 n0VarA = o0Var.a();
                n0VarA.D = iA;
                o0VarArr2[i3] = new o0(n0VarA);
            }
            l1VarArr[i2] = new l1(Integer.toString(i2), o0VarArr2);
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long b(long j2, v1 v1Var) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.f18860m) {
            if (gVar.f18221a == 2) {
                return gVar.f18224e.b(j2, v1Var);
            }
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        return this.n.c();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long d(long j2) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.f18860m) {
            gVar.B(j2);
        }
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.n.e();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long g() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void h(d0 d0Var, long j2) {
        this.f18858k = d0Var;
        d0Var.l(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final long i(p[] pVarArr, boolean[] zArr, e1[] e1VarArr, boolean[] zArr2, long j2) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < pVarArr.length; i2++) {
            e1 e1Var = e1VarArr[i2];
            if (e1Var != null) {
                com.google.android.exoplayer2.source.chunk.g gVar = (com.google.android.exoplayer2.source.chunk.g) e1Var;
                p pVar2 = pVarArr[i2];
                if (pVar2 == null || !zArr[i2]) {
                    gVar.A(null);
                    e1VarArr[i2] = null;
                } else {
                    ((a) gVar.f18224e).f18845e = pVar2;
                    arrayList.add(gVar);
                }
            }
            if (e1VarArr[i2] == null && (pVar = pVarArr[i2]) != null) {
                int iB = this.f18856i.b(pVar.k());
                com.google.android.exoplayer2.source.smoothstreaming.manifest.c cVar = this.f18859l;
                com.google.android.exoplayer2.upstream.j jVarCreateDataSource = this.f18849a.f18294a.createDataSource();
                q qVar = this.b;
                if (qVar != null) {
                    jVarCreateDataSource.C(qVar);
                }
                com.google.android.exoplayer2.source.chunk.g gVar2 = new com.google.android.exoplayer2.source.chunk.g(this.f18859l.f18885f[iB].f18869a, null, null, new a(this.f18850c, cVar, iB, pVar, jVarCreateDataSource), this, this.f18855h, j2, this.f18851d, this.f18852e, this.f18853f, this.f18854g);
                arrayList.add(gVar2);
                e1VarArr[i2] = gVar2;
                zArr2[i2] = true;
            }
        }
        com.google.android.exoplayer2.source.chunk.g[] gVarArr = new com.google.android.exoplayer2.source.chunk.g[arrayList.size()];
        this.f18860m = gVarArr;
        arrayList.toArray(gVarArr);
        com.google.android.exoplayer2.source.chunk.g[] gVarArr2 = this.f18860m;
        this.f18857j.getClass();
        this.n = new i.c(gVarArr2, 27);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(g1 g1Var) {
        this.f18858k.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void k() {
        this.f18850c.a();
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final void o(long j2) {
        for (com.google.android.exoplayer2.source.chunk.g gVar : this.f18860m) {
            gVar.o(j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        return this.n.p(j2);
    }

    @Override // com.google.android.exoplayer2.source.e0
    public final m1 r() {
        return this.f18856i;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        return this.n.s();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        this.n.w(j2);
    }
}
