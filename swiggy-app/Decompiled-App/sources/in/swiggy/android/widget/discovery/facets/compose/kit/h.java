package in.swiggy.android.widget.discovery.facets.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFacetsRowType f70677a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70679d;

    public h(DiscoveryFacetsRowType discoveryFacetsRowType, int i2, int i3, String str) {
        discoveryFacetsRowType.getClass();
        this.f70677a = discoveryFacetsRowType;
        this.b = i2;
        this.f70678c = i3;
        this.f70679d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f70677a == hVar.f70677a && this.b == hVar.b && this.f70678c == hVar.f70678c && Intrinsics.e(this.f70679d, hVar.f70679d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f70678c, androidx.camera.camera2.internal.l.b(this.b, this.f70677a.hashCode() * 31, 31), 31);
        String str = this.f70679d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScroll(rowType=");
        sb.append(this.f70677a);
        sb.append(", scrollOffsetPx=");
        sb.append(this.b);
        sb.append(", firstVisibleItemIndex=");
        return com.google.android.gms.internal.ads.a.h(sb, this.f70678c, ", firstVisibleChipId=", this.f70679d, ")");
    }
}
