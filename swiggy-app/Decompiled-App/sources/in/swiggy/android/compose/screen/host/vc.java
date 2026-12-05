package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class vc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f35806a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f35807c;

    public vc(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData) {
        menuItem.getClass();
        restaurant.getClass();
        this.f35806a = menuItem;
        this.b = restaurant;
        this.f35807c = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc)) {
            return false;
        }
        vc vcVar = (vc) obj;
        return Intrinsics.e(this.f35806a, vcVar.f35806a) && Intrinsics.e(this.b, vcVar.b) && Intrinsics.e(this.f35807c, vcVar.f35807c);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f35806a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f35807c;
        return iB + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenDishItem(menuItem=");
        sb.append(this.f35806a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        return com.swiggy.assure.v1.x0.m(sb, this.f35807c, ")");
    }
}
