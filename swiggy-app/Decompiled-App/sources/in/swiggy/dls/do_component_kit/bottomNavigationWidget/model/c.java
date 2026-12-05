package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OverlayType f82387a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82389d;

    public /* synthetic */ c(OverlayType overlayType, String str, String str2, int i2, int i3) {
        this(overlayType, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f82387a == cVar.f82387a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f82388c, cVar.f82388c) && this.f82389d == cVar.f82389d;
    }

    public final int hashCode() {
        OverlayType overlayType = this.f82387a;
        int iHashCode = (overlayType == null ? 0 : overlayType.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f82388c;
        return Integer.hashCode(this.f82389d) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BottomBarOverlay(overlayType=" + this.f82387a + ", backgroundColor=" + this.b + ", textColor=" + this.f82388c + ", cartItemCount=" + this.f82389d + ")";
    }

    public c(OverlayType overlayType, String str, String str2, int i2) {
        this.f82387a = overlayType;
        this.b = str;
        this.f82388c = str2;
        this.f82389d = i2;
    }
}
