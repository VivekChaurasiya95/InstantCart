package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f56088a;
    public final AnalyticsData b;

    public q(MenuComboItem menuComboItem, AnalyticsData analyticsData) {
        this.f56088a = menuComboItem;
        this.b = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f56088a.equals(qVar.f56088a) && Intrinsics.e(this.b, qVar.b);
    }

    public final int hashCode() {
        int iHashCode = (this.f56088a.hashCode() + 1215356747) * 31;
        AnalyticsData analyticsData = this.b;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        return "LaunchComboPdp(tag=MenuFragmentViewModel, item=" + this.f56088a + ", itemAnalyticsData=" + this.b + ")";
    }
}
