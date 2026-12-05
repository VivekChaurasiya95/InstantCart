package androidx.compose.foundation.pager;

import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements androidx.compose.foundation.lazy.layout.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f4399a;
    public final int b;

    public m(f0 f0Var, int i2) {
        this.f4399a = f0Var;
        this.b = i2;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final boolean a() {
        return !this.f4399a.m().f4439a.isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int b() {
        return this.f4399a.n();
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int c() {
        int i2;
        f0 f0Var = this.f4399a;
        if (f0Var.m().f4439a.size() == 0) {
            return 0;
        }
        int iU = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.u(f0Var.m());
        int i3 = f0Var.m().b + f0Var.m().f4440c;
        if (i3 != 0 && (i2 = iU / i3) >= 1) {
            return i2;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int d() {
        return Math.max(0, this.f4399a.f4371e - this.b);
    }

    @Override // androidx.compose.foundation.lazy.layout.x
    public final int e() {
        f0 f0Var = this.f4399a;
        return Math.min(f0Var.n() - 1, ((i) CollectionsKt.c0(f0Var.m().f4439a)).f4384a + this.b);
    }
}
