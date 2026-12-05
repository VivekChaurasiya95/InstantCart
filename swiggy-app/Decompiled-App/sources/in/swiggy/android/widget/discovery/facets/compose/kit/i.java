package in.swiggy.android.widget.discovery.facets.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70680a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70681c;

    public i(int i2, int i3, String str) {
        this.f70680a = i2;
        this.b = i3;
        this.f70681c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f70680a == iVar.f70680a && this.b == iVar.b && Intrinsics.e(this.f70681c, iVar.f70681c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f70680a) * 31, 31);
        String str = this.f70681c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(w.u("DiscoveryFacetsHorizontalScrollState(scrollOffsetPx=", ", firstVisibleItemIndex=", this.f70680a, this.b, ", firstVisibleChipId="), this.f70681c, ")");
    }

    public /* synthetic */ i() {
        this(0, 0, null);
    }
}
