package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UiEvent$DiscoveryFacetPopupType f35098a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f35099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35100d;

    public j3(UiEvent$DiscoveryFacetPopupType uiEvent$DiscoveryFacetPopupType, String str, s sVar, boolean z) {
        uiEvent$DiscoveryFacetPopupType.getClass();
        this.f35098a = uiEvent$DiscoveryFacetPopupType;
        this.b = str;
        this.f35099c = sVar;
        this.f35100d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return this.f35098a == j3Var.f35098a && Intrinsics.e(this.b, j3Var.b) && this.f35099c.equals(j3Var.f35099c) && this.f35100d == j3Var.f35100d;
    }

    public final int hashCode() {
        int iHashCode = this.f35098a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f35100d) + ((this.f35099c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "DiscoveryFacetPopupLaunch(popupType=" + this.f35098a + ", groupId=" + this.b + ", request=" + this.f35099c + ", isSticky=" + this.f35100d + ")";
    }
}
