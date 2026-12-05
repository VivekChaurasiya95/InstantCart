package in.swiggy.android.widget.compose.kit;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UiEvent$DiscoveryFacetPopupType f69938a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f69939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69940d;

    public o1(UiEvent$DiscoveryFacetPopupType uiEvent$DiscoveryFacetPopupType, String str, Map map, boolean z) {
        uiEvent$DiscoveryFacetPopupType.getClass();
        this.f69938a = uiEvent$DiscoveryFacetPopupType;
        this.b = str;
        this.f69939c = map;
        this.f69940d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return this.f69938a == o1Var.f69938a && Intrinsics.e(this.b, o1Var.b) && Intrinsics.e(this.f69939c, o1Var.f69939c) && this.f69940d == o1Var.f69940d;
    }

    public final int hashCode() {
        int iHashCode = this.f69938a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f69939c;
        return Boolean.hashCode(this.f69940d) + ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OpenDiscoveryFacetPopup(popupType=" + this.f69938a + ", groupId=" + this.b + ", analyticsExtraData=" + this.f69939c + ", isDiscoveryFacetSticky=" + this.f69940d + ")";
    }
}
