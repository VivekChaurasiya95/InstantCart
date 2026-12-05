package in.swiggy.android.widget.discovery.facets.compose.kit;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFacetsRowType f70674a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f70675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70676d;

    public g(DiscoveryFacetsRowType discoveryFacetsRowType, String str, List list, boolean z) {
        discoveryFacetsRowType.getClass();
        str.getClass();
        list.getClass();
        this.f70674a = discoveryFacetsRowType;
        this.b = str;
        this.f70675c = list;
        this.f70676d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f70674a == gVar.f70674a && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f70675c, gVar.f70675c) && this.f70676d == gVar.f70676d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70676d) + androidx.camera.camera2.internal.l.d(w.b(this.f70674a.hashCode() * 31, 31, this.b), 31, this.f70675c);
    }

    public final String toString() {
        return "DropdownSelection(rowType=" + this.f70674a + ", chipId=" + this.b + ", selectedOptionIds=" + this.f70675c + ", isSticky=" + this.f70676d + ")";
    }
}
