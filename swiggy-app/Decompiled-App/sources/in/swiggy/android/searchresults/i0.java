package in.swiggy.android.searchresults;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.f f64032a;
    public final int b;

    public i0(in.swiggy.android.feature.search.facets.f fVar, int i2) {
        this.f64032a = fVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.f64032a, i0Var.f64032a) && this.b == i0Var.b;
    }

    public final int hashCode() {
        in.swiggy.android.feature.search.facets.f fVar = this.f64032a;
        return Integer.hashCode(this.b) + ((fVar == null ? 0 : fVar.hashCode()) * 31);
    }

    public final String toString() {
        return "UpdateDiscoveryFacetsVM(vm=" + this.f64032a + ", indexOfVmInRecyclerList=" + this.b + ")";
    }
}
