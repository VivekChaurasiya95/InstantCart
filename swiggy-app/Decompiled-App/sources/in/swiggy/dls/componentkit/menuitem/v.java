package in.swiggy.dls.componentkit.menuitem;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f81167a;
    public final boolean b;

    public v(ArrayList arrayList, boolean z) {
        this.f81167a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f81167a.equals(vVar.f81167a) && this.b == vVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f81167a.hashCode() * 31);
    }

    public final String toString() {
        return "PriceComparisonCommsUi(items=" + this.f81167a + ", isAnimationEnabled=" + this.b + ")";
    }
}
