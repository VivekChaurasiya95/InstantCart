package com.google.android.exoplayer2.source.chunk;

import androidx.appcompat.app.t0;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.a1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.source.f1;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.g0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.n;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements e1, g1, d0, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18221a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0[] f18222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f18223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f18224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1 f18225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.android.volley.toolbox.d f18226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f18227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0 f18228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t0 f18229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f18230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f18231l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d1 f18232m;
    public final d1[] n;
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a o;
    public e p;
    public o0 q;
    public com.google.android.exoplayer2.source.dash.b r;
    public long s;
    public long t;
    public int u;
    public a v;
    public boolean w;

    public g(int i2, int[] iArr, o0[] o0VarArr, h hVar, f1 f1Var, n nVar, long j2, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar, w wVar, com.android.volley.toolbox.d dVar) {
        this.f18221a = i2;
        int i3 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.b = iArr;
        this.f18222c = o0VarArr == null ? new o0[0] : o0VarArr;
        this.f18224e = hVar;
        this.f18225f = f1Var;
        this.f18226g = dVar;
        this.f18227h = wVar;
        this.f18228i = new h0("ChunkSampleStream");
        this.f18229j = new t0();
        ArrayList arrayList = new ArrayList();
        this.f18230k = arrayList;
        this.f18231l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.n = new d1[length];
        this.f18223d = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        d1[] d1VarArr = new d1[i4];
        gVar.getClass();
        d1 d1Var = new d1(nVar, gVar, jVar);
        this.f18232m = d1Var;
        iArr2[0] = i2;
        d1VarArr[0] = d1Var;
        while (i3 < length) {
            d1 d1Var2 = new d1(nVar, null, null);
            this.n[i3] = d1Var2;
            int i5 = i3 + 1;
            d1VarArr[i5] = d1Var2;
            iArr2[i5] = this.b[i3];
            i3 = i5;
        }
        this.o = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(iArr2, d1VarArr);
        this.s = j2;
        this.t = j2;
    }

    public final void A(com.google.android.exoplayer2.source.dash.b bVar) {
        this.r = bVar;
        d1 d1Var = this.f18232m;
        d1Var.h();
        i.c cVar = d1Var.f18248h;
        if (cVar != null) {
            cVar.I(d1Var.f18245e);
            d1Var.f18248h = null;
            d1Var.f18247g = null;
        }
        for (d1 d1Var2 : this.n) {
            d1Var2.h();
            i.c cVar2 = d1Var2.f18248h;
            if (cVar2 != null) {
                cVar2.I(d1Var2.f18245e);
                d1Var2.f18248h = null;
                d1Var2.f18247g = null;
            }
        }
        this.f18228i.e(this);
    }

    public final void B(long j2) {
        a aVar;
        boolean zA;
        this.t = j2;
        if (x()) {
            this.s = j2;
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < this.f18230k.size()) {
                aVar = (a) this.f18230k.get(i3);
                long j3 = aVar.f18214g;
                if (j3 == j2 && aVar.f18190k == -9223372036854775807L) {
                    break;
                } else if (j3 <= j2) {
                    i3++;
                }
            }
            aVar = null;
            break;
        }
        d1 d1Var = this.f18232m;
        if (aVar != null) {
            int iC = aVar.c(0);
            synchronized (d1Var) {
                synchronized (d1Var) {
                    d1Var.s = 0;
                    a1 a1Var = d1Var.f18242a;
                    a1Var.f18155e = a1Var.f18154d;
                }
            }
            int i4 = d1Var.q;
            if (iC < i4 || iC > d1Var.p + i4) {
                zA = false;
            } else {
                d1Var.t = Long.MIN_VALUE;
                d1Var.s = iC - i4;
                zA = true;
            }
        } else {
            zA = d1Var.A(j2, j2 < c());
        }
        if (zA) {
            this.u = z(this.f18232m.o(), 0);
            d1[] d1VarArr = this.n;
            int length = d1VarArr.length;
            while (i2 < length) {
                d1VarArr[i2].A(j2, true);
                i2++;
            }
            return;
        }
        this.s = j2;
        this.w = false;
        this.f18230k.clear();
        this.u = 0;
        if (this.f18228i.d()) {
            this.f18232m.h();
            d1[] d1VarArr2 = this.n;
            int length2 = d1VarArr2.length;
            while (i2 < length2) {
                d1VarArr2[i2].h();
                i2++;
            }
            this.f18228i.b();
            return;
        }
        this.f18228i.f19587c = null;
        this.f18232m.z(false);
        for (d1 d1Var2 : this.n) {
            d1Var2.z(false);
        }
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() throws DrmSession$DrmSessionException {
        h0 h0Var = this.f18228i;
        h0Var.a();
        this.f18232m.u();
        if (h0Var.d()) {
            return;
        }
        this.f18224e.a();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        if (x()) {
            return this.s;
        }
        if (this.w) {
            return Long.MIN_VALUE;
        }
        return u().f18215h;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.f18228i.d();
    }

    @Override // com.google.android.exoplayer2.upstream.g0
    public final void f() {
        this.f18232m.y();
        for (d1 d1Var : this.n) {
            d1Var.y();
        }
        this.f18224e.release();
        com.google.android.exoplayer2.source.dash.b bVar = this.r;
        if (bVar != null) {
            synchronized (bVar) {
                com.google.android.exoplayer2.source.dash.n nVar = (com.google.android.exoplayer2.source.dash.n) bVar.n.remove(this);
                if (nVar != null) {
                    nVar.f18393a.y();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        return !x() && this.f18232m.s(this.w);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(f0 f0Var, long j2, long j3, boolean z) {
        e eVar = (e) f0Var;
        this.p = null;
        this.v = null;
        long j4 = eVar.f18209a;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18227h.getClass();
        this.f18226g.h(uVar, eVar.f18210c, this.f18221a, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
        if (z) {
            return;
        }
        if (x()) {
            this.f18232m.z(false);
            for (d1 d1Var : this.n) {
                d1Var.z(false);
            }
        } else if (eVar instanceof a) {
            ArrayList arrayList = this.f18230k;
            n(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.s = this.t;
            }
        }
        this.f18225f.j(this);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        if (x()) {
            return 0;
        }
        boolean z = this.w;
        d1 d1Var = this.f18232m;
        int iQ = d1Var.q(j2, z);
        a aVar = this.v;
        if (aVar != null) {
            iQ = Math.min(iQ, aVar.c(0) - d1Var.o());
        }
        d1Var.B(iQ);
        y();
        return iQ;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(f0 f0Var, long j2, long j3) {
        e eVar = (e) f0Var;
        this.p = null;
        this.f18224e.d(eVar);
        long j4 = eVar.f18209a;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18227h.getClass();
        this.f18226g.k(uVar, eVar.f18210c, this.f18221a, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
        this.f18225f.j(this);
    }

    public final a n(int i2) {
        ArrayList arrayList = this.f18230k;
        a aVar = (a) arrayList.get(i2);
        x.I(arrayList, i2, arrayList.size());
        this.u = Math.max(this.u, arrayList.size());
        int i3 = 0;
        this.f18232m.j(aVar.c(0));
        while (true) {
            d1[] d1VarArr = this.n;
            if (i3 >= d1VarArr.length) {
                return aVar;
            }
            d1 d1Var = d1VarArr[i3];
            i3++;
            d1Var.j(aVar.c(i3));
        }
    }

    public final void o(long j2) {
        long j3;
        if (x()) {
            return;
        }
        d1 d1Var = this.f18232m;
        int i2 = d1Var.q;
        d1Var.g(j2, true);
        d1 d1Var2 = this.f18232m;
        int i3 = d1Var2.q;
        if (i3 > i2) {
            synchronized (d1Var2) {
                j3 = d1Var2.p == 0 ? Long.MIN_VALUE : d1Var2.n[d1Var2.r];
            }
            int i4 = 0;
            while (true) {
                d1[] d1VarArr = this.n;
                if (i4 >= d1VarArr.length) {
                    break;
                }
                d1VarArr[i4].g(j3, this.f18223d[i4]);
                i4++;
            }
        }
        int iMin = Math.min(z(i3, 0), this.u);
        if (iMin > 0) {
            x.I(this.f18230k, 0, iMin);
            this.u -= iMin;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        long j3;
        List list;
        if (!this.w) {
            h0 h0Var = this.f18228i;
            if (!h0Var.d() && !h0Var.c()) {
                boolean zX = x();
                if (zX) {
                    list = Collections.EMPTY_LIST;
                    j3 = this.s;
                } else {
                    j3 = u().f18215h;
                    list = this.f18231l;
                }
                this.f18224e.g(j2, j3, list, this.f18229j);
                t0 t0Var = this.f18229j;
                boolean z = t0Var.f317a;
                e eVar = (e) t0Var.b;
                t0Var.b = null;
                t0Var.f317a = false;
                if (z) {
                    this.s = -9223372036854775807L;
                    this.w = true;
                    return true;
                }
                if (eVar != null) {
                    this.p = eVar;
                    boolean z2 = eVar instanceof a;
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = this.o;
                    if (z2) {
                        a aVar2 = (a) eVar;
                        if (zX) {
                            long j4 = aVar2.f18214g;
                            long j5 = this.s;
                            if (j4 != j5) {
                                this.f18232m.t = j5;
                                for (d1 d1Var : this.n) {
                                    d1Var.t = this.s;
                                }
                            }
                            this.s = -9223372036854775807L;
                        }
                        aVar2.f18192m = aVar;
                        d1[] d1VarArr = (d1[]) aVar.b;
                        int[] iArr = new int[d1VarArr.length];
                        for (int i2 = 0; i2 < d1VarArr.length; i2++) {
                            d1 d1Var2 = d1VarArr[i2];
                            iArr[i2] = d1Var2.q + d1Var2.p;
                        }
                        aVar2.n = iArr;
                        this.f18230k.add(aVar2);
                    } else if (eVar instanceof j) {
                        ((j) eVar).f18234k = aVar;
                    }
                    h0Var.f(eVar, this, this.f18227h.c(eVar.f18210c));
                    this.f18226g.p(new u(eVar.b), eVar.f18210c, this.f18221a, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        if (x()) {
            return -3;
        }
        a aVar = this.v;
        d1 d1Var = this.f18232m;
        if (aVar != null && aVar.c(0) <= d1Var.o()) {
            return -3;
        }
        y();
        return d1Var.x(jVar, eVar, i2, this.w);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        if (this.w) {
            return Long.MIN_VALUE;
        }
        if (x()) {
            return this.s;
        }
        long jMax = this.t;
        a aVarU = u();
        if (!aVarU.b()) {
            ArrayList arrayList = this.f18230k;
            aVarU = arrayList.size() > 1 ? (a) androidx.camera.camera2.internal.l.g(2, arrayList) : null;
        }
        if (aVarU != null) {
            jMax = Math.max(jMax, aVarU.f18215h);
        }
        return Math.max(jMax, this.f18232m.m());
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        com.caverock.androidsvg.n nVar;
        e eVar = (e) f0Var;
        long j4 = eVar.f18216i.b;
        boolean z = eVar instanceof a;
        ArrayList arrayList = this.f18230k;
        int size = arrayList.size() - 1;
        boolean z2 = (j4 != 0 && z && v(size)) ? false : true;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        x.O(eVar.f18214g);
        x.O(eVar.f18215h);
        k0 k0Var = new k0(iOException, i2, 7);
        h hVar = this.f18224e;
        w wVar = this.f18227h;
        if (!hVar.e(eVar, z2, k0Var, wVar)) {
            nVar = null;
        } else if (z2) {
            if (z) {
                com.google.android.exoplayer2.util.c.i(n(size) == eVar);
                if (arrayList.isEmpty()) {
                    this.s = this.t;
                }
            }
            nVar = h0.f19584e;
        } else {
            LogInstrumentation.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            nVar = null;
        }
        if (nVar == null) {
            wVar.getClass();
            long jD = w.d(k0Var);
            nVar = jD != -9223372036854775807L ? new com.caverock.androidsvg.n(jD, 0, false) : h0.f19585f;
        }
        boolean zA = nVar.a();
        this.f18226g.m(uVar, eVar.f18210c, this.f18221a, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h, iOException, !zA);
        if (!zA) {
            this.p = null;
            wVar.getClass();
            this.f18225f.j(this);
        }
        return nVar;
    }

    public final a u() {
        return (a) androidx.camera.camera2.internal.l.g(1, this.f18230k);
    }

    public final boolean v(int i2) {
        int iO;
        a aVar = (a) this.f18230k.get(i2);
        if (this.f18232m.o() > aVar.c(0)) {
            return true;
        }
        int i3 = 0;
        do {
            d1[] d1VarArr = this.n;
            if (i3 >= d1VarArr.length) {
                return false;
            }
            iO = d1VarArr[i3].o();
            i3++;
        } while (iO <= aVar.c(i3));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        h0 h0Var = this.f18228i;
        if (h0Var.c() || x()) {
            return;
        }
        boolean zD = h0Var.d();
        List list = this.f18231l;
        h hVar = this.f18224e;
        ArrayList arrayList = this.f18230k;
        if (zD) {
            e eVar = this.p;
            eVar.getClass();
            boolean z = eVar instanceof a;
            if (!(z && v(arrayList.size() - 1)) && hVar.c(j2, eVar, list)) {
                h0Var.b();
                if (z) {
                    this.v = (a) eVar;
                    return;
                }
                return;
            }
            return;
        }
        int iF = hVar.f(j2, list);
        if (iF < arrayList.size()) {
            com.google.android.exoplayer2.util.c.i(!h0Var.d());
            int size = arrayList.size();
            while (true) {
                if (iF >= size) {
                    iF = -1;
                    break;
                } else if (!v(iF)) {
                    break;
                } else {
                    iF++;
                }
            }
            if (iF == -1) {
                return;
            }
            long j3 = u().f18215h;
            a aVarN = n(iF);
            if (arrayList.isEmpty()) {
                this.s = this.t;
            }
            this.w = false;
            long j4 = aVarN.f18214g;
            com.android.volley.toolbox.d dVar = this.f18226g;
            dVar.z(new c0(1, this.f18221a, null, 3, null, dVar.a(j4), dVar.a(j3)));
        }
    }

    public final boolean x() {
        return this.s != -9223372036854775807L;
    }

    public final void y() {
        int iZ = z(this.f18232m.o(), this.u - 1);
        while (true) {
            int i2 = this.u;
            if (i2 > iZ) {
                return;
            }
            this.u = i2 + 1;
            a aVar = (a) this.f18230k.get(i2);
            o0 o0Var = aVar.f18211d;
            if (!o0Var.equals(this.q)) {
                this.f18226g.b(this.f18221a, o0Var, aVar.f18212e, aVar.f18213f, aVar.f18214g);
            }
            this.q = o0Var;
        }
    }

    public final int z(int i2, int i3) {
        ArrayList arrayList;
        do {
            i3++;
            arrayList = this.f18230k;
            if (i3 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((a) arrayList.get(i3)).c(0) <= i2);
        return i3 - 1;
    }
}
