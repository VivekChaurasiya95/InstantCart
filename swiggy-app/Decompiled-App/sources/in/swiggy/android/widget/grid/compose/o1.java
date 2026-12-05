package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f71699a;
    public final Float b;

    public o1(Float f2, Float f3) {
        this.f71699a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return Intrinsics.e(this.f71699a, o1Var.f71699a) && Intrinsics.e(this.b, o1Var.b);
    }

    public final int hashCode() {
        Float f2 = this.f71699a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        return "ResolvedGridSize(widthDp=" + this.f71699a + ", heightDp=" + this.b + ")";
    }
}
