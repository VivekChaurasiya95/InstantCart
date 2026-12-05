package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class dd implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f34829a;
    public final AnalyticsData b;

    public dd(MenuComboItem menuComboItem, AnalyticsData analyticsData) {
        menuComboItem.getClass();
        this.f34829a = menuComboItem;
        this.b = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd)) {
            return false;
        }
        dd ddVar = (dd) obj;
        return Intrinsics.e(this.f34829a, ddVar.f34829a) && this.b.equals(ddVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34829a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenMenuComboItem(comboItem=" + this.f34829a + ", analyticsData=" + this.b + ")";
    }
}
