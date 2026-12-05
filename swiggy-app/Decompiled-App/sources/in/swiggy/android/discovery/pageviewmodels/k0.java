package in.swiggy.android.discovery.pageviewmodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.recyclerview.adapter.a f42252a;
    public final in.swiggy.android.mvvm.base.a b;

    public k0(in.swiggy.android.mvvm.recyclerview.adapter.a aVar, in.swiggy.android.mvvm.base.a aVar2) {
        this.f42252a = aVar;
        this.b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f42252a, k0Var.f42252a) && this.b.equals(k0Var.b);
    }

    public final int hashCode() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = this.f42252a;
        return this.b.hashCode() + ((aVar == null ? 0 : aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "WidgetLayoutDetails(bindingLayoutData=" + this.f42252a + ", viewModel=" + this.b + ")";
    }
}
