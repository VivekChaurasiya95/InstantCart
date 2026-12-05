package androidx.compose.runtime.snapshots;

import androidx.collection.q0;
import androidx.compose.foundation.text.v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends b {
    public final b o;
    public final boolean p;
    public final boolean q;
    public Function1 r;
    public Function1 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public j0(b bVar, Function1 function1, Function1 function2, boolean z, boolean z2) {
        Function1 function1I;
        Function1 function1E;
        v0 v0Var = m.f6748a;
        super(0L, j.f6736e, m.k(function1, (bVar == null || (function1E = bVar.e()) == null) ? m.f6756j.f6696e : function1E, z), m.l(function2, (bVar == null || (function1I = bVar.i()) == null) ? m.f6756j.f6697f : function1I));
        this.o = bVar;
        this.p = z;
        this.q = z2;
        this.r = this.f6696e;
        this.s = this.f6697f;
        this.t = androidx.compose.runtime.internal.g.c();
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final void B(q0 q0Var) {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final b C(Function1 function1, Function1 function2) {
        Function1 function1K = m.k(function1, this.r, true);
        Function1 function1L = m.l(function2, this.s);
        return !this.p ? new j0(D().C(null, function1L), function1K, function1L, false, true) : D().C(function1K, function1L);
    }

    public final b D() {
        b bVar = this.o;
        return bVar == null ? m.f6756j : bVar;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void c() {
        b bVar;
        this.f6717c = true;
        if (!this.q || (bVar = this.o) == null) {
            return;
        }
        bVar.c();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final j d() {
        return D().d();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final Function1 e() {
        return this.r;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final boolean f() {
        return D().f();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final long g() {
        return D().g();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final int h() {
        return D().h();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final Function1 i() {
        return this.s;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void k() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void l() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void m() {
        D().m();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void n(c0 c0Var) {
        D().n(c0Var);
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void r(j jVar) {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void s(long j2) {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void t(int i2) {
        D().t(i2);
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final f u(Function1 function1) {
        Function1 function1K = m.k(function1, this.r, true);
        return !this.p ? m.g(D().u(null), function1K, true) : D().u(function1K);
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final in.swiggy.android.network.interceptors.v w() {
        return D().w();
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final q0 x() {
        return D().x();
    }

    @Override // androidx.compose.runtime.snapshots.b
    /* JADX INFO: renamed from: y */
    public final Function1 e() {
        return this.r;
    }
}
