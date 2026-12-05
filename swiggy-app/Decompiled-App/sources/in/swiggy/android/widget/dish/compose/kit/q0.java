package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f70939a;
    public final AnalyticsData b;

    public q0(MenuComboItem menuComboItem, AnalyticsData analyticsData) {
        menuComboItem.getClass();
        this.f70939a = menuComboItem;
        this.b = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.f70939a, q0Var.f70939a) && this.b.equals(q0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f70939a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenMenuComboItemHostEvent(comboItem=" + this.f70939a + ", analyticsData=" + this.b + ")";
    }
}
