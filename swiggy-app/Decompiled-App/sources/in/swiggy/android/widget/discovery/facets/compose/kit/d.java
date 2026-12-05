package in.swiggy.android.widget.discovery.facets.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70659a;
    public final String b;

    public d(String str, String str2) {
        str.getClass();
        this.f70659a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f70659a, dVar.f70659a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f70659a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DiscoveryFacetRequestUiModel(value=", this.f70659a, ", label=", this.b, ")");
    }
}
