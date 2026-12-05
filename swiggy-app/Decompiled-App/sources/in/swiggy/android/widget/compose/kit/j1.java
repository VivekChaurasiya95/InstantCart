package in.swiggy.android.widget.compose.kit;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f69910a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69912d;

    public j1(LinkedHashMap linkedHashMap, Map map, String str, boolean z) {
        map.getClass();
        this.f69910a = linkedHashMap;
        this.b = map;
        this.f69911c = str;
        this.f69912d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f69910a.equals(j1Var.f69910a) && Intrinsics.e(this.b, j1Var.b) && Intrinsics.e(this.f69911c, j1Var.f69911c) && this.f69912d == j1Var.f69912d;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.b, this.f69910a.hashCode() * 31, 31);
        String str = this.f69911c;
        return Boolean.hashCode(this.f69912d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryFacetsChanged(selectedFacets=");
        sb.append(this.f69910a);
        sb.append(", deselectedFacets=");
        sb.append(this.b);
        sb.append(", sortAttribute=");
        return com.swiggy.assure.v1.x0.n(sb, this.f69911c, ", isDiscoveryFacetSticky=", this.f69912d, ")");
    }
}
