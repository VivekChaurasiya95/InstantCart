package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69908a;
    public final String b;

    public i1(String str, String str2) {
        str.getClass();
        this.f69908a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return Intrinsics.e(this.f69908a, i1Var.f69908a) && Intrinsics.e(this.b, i1Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f69908a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DiscoveryFacetSelection(value=", this.f69908a, ", label=", this.b, ")");
    }
}
