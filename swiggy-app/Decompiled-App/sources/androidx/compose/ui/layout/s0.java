package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.c0 f7695a;
    public final /* synthetic */ t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7696c;

    public s0(t0 t0Var, Object obj) {
        this.b = t0Var;
        this.f7696c = obj;
        int[] iArr = androidx.collection.r.f2192a;
        this.f7695a = new androidx.collection.c0();
    }

    @Override // androidx.compose.ui.layout.z1
    public final int a() {
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) this.b.f7707j.g(this.f7696c);
        if (f0Var != null) {
            return ((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.z1
    public final long b(int i2) {
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) this.b.f7707j.g(this.f7696c);
        if (f0Var == null || !f0Var.H()) {
            return 0L;
        }
        int i3 = ((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c;
        if (i2 < 0 || i2 >= i3) {
            androidx.compose.ui.internal.a.e("Index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
        if (!this.f7695a.c(i2)) {
            return 0L;
        }
        int i4 = ((androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) f0Var.n()).get(i2)).H.p.f7711a;
        return (((long) ((androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) f0Var.n()).get(i2)).H.p.b) & 4294967295L) | (((long) i4) << 32);
    }

    @Override // androidx.compose.ui.layout.z1
    public final void c(androidx.compose.foundation.lazy.layout.s sVar) {
        androidx.compose.ui.node.c1 c1Var;
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) this.b.f7707j.g(this.f7696c);
        androidx.compose.ui.p pVar = (f0Var == null || (c1Var = f0Var.G) == null) ? null : (androidx.compose.ui.p) c1Var.f7783g;
        if (pVar == null || !pVar.n) {
            return;
        }
        androidx.compose.ui.node.k.n(pVar, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", sVar);
    }

    @Override // androidx.compose.ui.layout.z1
    public final void d(int i2, long j2) {
        t0 t0Var = this.b;
        androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) t0Var.f7707j.g(this.f7696c);
        if (f0Var == null || !f0Var.H()) {
            return;
        }
        int i3 = ((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c;
        if (i2 < 0 || i2 >= i3) {
            androidx.compose.ui.internal.a.e("Index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
        if (f0Var.I()) {
            androidx.compose.ui.internal.a.a("Pre-measure called on node that is not placed");
        }
        androidx.compose.ui.node.f0 f0Var2 = t0Var.f7699a;
        f0Var2.r = true;
        ((androidx.compose.ui.platform.u) androidx.compose.ui.node.i0.a(f0Var)).v((androidx.compose.ui.node.f0) ((androidx.compose.runtime.collection.b) f0Var.n()).get(i2), j2);
        f0Var2.r = false;
        this.f7695a.a(i2);
    }

    @Override // androidx.compose.ui.layout.z1
    public final void dispose() {
        t0.c(this.b, this.f7696c);
    }
}
