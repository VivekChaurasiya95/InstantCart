package androidx.compose.foundation.lazy;

import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.compose.foundation.lazy.layout.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f3774a;

    public g(d0 d0Var) {
        this.f3774a = d0Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final boolean a() {
        return !this.f3774a.i().f4270k.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int b() {
        return this.f3774a.i().n;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int c() {
        int i2;
        d0 d0Var = this.f3774a;
        if (d0Var.i().f4270k.isEmpty()) {
            return 0;
        }
        int iE = androidx.compose.foundation.gestures.snapping.h.e(d0Var.i());
        int iO0 = in.swiggy.android.orderdetails.utils.b.o0(d0Var.i());
        if (iO0 != 0 && (i2 = iE / iO0) >= 1) {
            return i2;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int d() {
        return Math.max(0, this.f3774a.f3759e.a());
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int e() {
        return Math.min(b() - 1, ((v) CollectionsKt.c0(this.f3774a.i().f4270k)).f4273a);
    }
}
