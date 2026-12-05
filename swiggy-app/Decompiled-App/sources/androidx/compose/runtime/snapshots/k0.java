package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f6742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f6745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6746i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(f fVar, Function1 function1, boolean z, boolean z2) {
        Function1 function1E;
        super(0L, j.f6736e);
        v0 v0Var = m.f6748a;
        this.f6742e = fVar;
        this.f6743f = z;
        this.f6744g = z2;
        this.f6745h = m.k(function1, (fVar == null || (function1E = fVar.e()) == null) ? m.f6756j.f6696e : function1E, z);
        this.f6746i = androidx.compose.runtime.internal.g.c();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void c() {
        f fVar;
        this.f6717c = true;
        if (!this.f6744g || (fVar = this.f6742e) == null) {
            return;
        }
        fVar.c();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final j d() {
        return v().d();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final Function1 e() {
        return this.f6745h;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final boolean f() {
        return v().f();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final long g() {
        return v().g();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final Function1 i() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void k() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void l() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void m() {
        v().m();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void n(c0 c0Var) {
        v().n(c0Var);
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final f u(Function1 function1) {
        Function1 function1K = m.k(function1, this.f6745h, true);
        return !this.f6743f ? m.g(v().u(null), function1K, true) : v().u(function1K);
    }

    public final f v() {
        f fVar = this.f6742e;
        return fVar == null ? m.f6756j : fVar;
    }
}
