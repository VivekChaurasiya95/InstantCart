package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57298a;
    public final PopupInfo b;

    public i1(String str, PopupInfo popupInfo) {
        str.getClass();
        popupInfo.getClass();
        this.f57298a = str;
        this.b = popupInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return Intrinsics.e(this.f57298a, i1Var.f57298a) && Intrinsics.e(this.b, i1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + defpackage.w.b(103782017, 31, this.f57298a);
    }

    public final String toString() {
        return "LaunchOfferExpiryHalfCard(screenName=menu, restaurantId=" + this.f57298a + ", popupInfo=" + this.b + ")";
    }
}
