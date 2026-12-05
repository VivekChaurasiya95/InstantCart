package in.swiggy.android.composer.feature.referral.data;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f38318a;
    public final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f38319c = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(20));

    public z0(e1 e1Var, e1 e1Var2) {
        this.f38318a = e1Var;
        this.b = e1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.e(this.f38318a, z0Var.f38318a) && Intrinsics.e(this.b, z0Var.b);
    }

    public final int hashCode() {
        e1 e1Var = this.f38318a;
        int iHashCode = (e1Var == null ? 0 : e1Var.hashCode()) * 31;
        e1 e1Var2 = this.b;
        return iHashCode + (e1Var2 != null ? e1Var2.hashCode() : 0);
    }

    public final String toString() {
        return "SearchTabModel(contactTab=" + this.f38318a + ", remainderTab=" + this.b + ")";
    }
}
