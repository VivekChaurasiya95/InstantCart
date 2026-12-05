package in.swiggy.android.widget.discovery.facets.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFacetsRowType f70672a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70673c;

    public f(DiscoveryFacetsRowType discoveryFacetsRowType, String str, boolean z) {
        discoveryFacetsRowType.getClass();
        str.getClass();
        this.f70672a = discoveryFacetsRowType;
        this.b = str;
        this.f70673c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f70672a == fVar.f70672a && Intrinsics.e(this.b, fVar.b) && this.f70673c == fVar.f70673c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70673c) + w.b(this.f70672a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChipTap(rowType=");
        sb.append(this.f70672a);
        sb.append(", chipId=");
        sb.append(this.b);
        sb.append(", isSticky=");
        return w.q(sb, this.f70673c, ")");
    }
}
