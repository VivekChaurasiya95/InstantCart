package in.swiggy.android.searchresults;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.f f64068a;
    public final int b;

    public j0(in.swiggy.android.feature.search.facets.f fVar, int i2) {
        this.f64068a = fVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f64068a, j0Var.f64068a) && this.b == j0Var.b;
    }

    public final int hashCode() {
        in.swiggy.android.feature.search.facets.f fVar = this.f64068a;
        return Integer.hashCode(this.b) + ((fVar == null ? 0 : fVar.hashCode()) * 31);
    }

    public final String toString() {
        return "UpdateSmartDiscoveryFacetsVM(vm=" + this.f64068a + ", indexOfVmInRecyclerList=" + this.b + ")";
    }
}
