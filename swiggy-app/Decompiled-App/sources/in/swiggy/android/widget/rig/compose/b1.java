package in.swiggy.android.widget.rig.compose;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f77434a;
    public final boolean b;

    public b1(ArrayList arrayList, boolean z) {
        this.f77434a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f77434a.equals(b1Var.f77434a) && this.b == b1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f77434a.hashCode() * 31);
    }

    public final String toString() {
        return "RigToingRailSnapshot(completelyVisible=" + this.f77434a + ", isScrolling=" + this.b + ")";
    }
}
