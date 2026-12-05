package in.swiggy.android.widget.discovery.facets.compose;

import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFacetsRowType f70726a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f70728d;

    public t(DiscoveryFacetsRowType discoveryFacetsRowType, String str, int i2, p0 p0Var) {
        discoveryFacetsRowType.getClass();
        this.f70726a = discoveryFacetsRowType;
        this.b = str;
        this.f70727c = i2;
        this.f70728d = p0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f70726a == tVar.f70726a && Intrinsics.e(this.b, tVar.b) && this.f70727c == tVar.f70727c && Intrinsics.e(this.f70728d, tVar.f70728d);
    }

    public final int hashCode() {
        int iHashCode = this.f70726a.hashCode() * 31;
        String str = this.b;
        int iB = androidx.camera.camera2.internal.l.b(this.f70727c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        p0 p0Var = this.f70728d;
        return iB + (p0Var != null ? p0Var.hashCode() : 0);
    }

    public final String toString() {
        return "PendingDiscoveryFacetScrollTarget(rowType=" + this.f70726a + ", chipId=" + this.b + ", previousIndex=" + this.f70727c + ", sourceScrollStateOwner=" + this.f70728d + ")";
    }
}
