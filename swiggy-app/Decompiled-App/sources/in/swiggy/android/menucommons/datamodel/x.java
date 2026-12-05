package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56113a;
    public final MenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Restaurant f56114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f56115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f56116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56117f;

    public x(String str, MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0, boolean z) {
        restaurant.getClass();
        this.f56113a = str;
        this.b = menuItem;
        this.f56114c = restaurant;
        this.f56115d = analyticsData;
        this.f56116e = function0;
        this.f56117f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f56113a.equals(xVar.f56113a) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f56114c, xVar.f56114c) && Intrinsics.e(this.f56115d, xVar.f56115d) && this.f56116e.equals(xVar.f56116e) && this.f56117f == xVar.f56117f;
    }

    public final int hashCode() {
        int iHashCode = this.f56113a.hashCode() * 31;
        MenuItem menuItem = this.b;
        int iB = o6.b(this.f56114c, (iHashCode + (menuItem == null ? 0 : menuItem.hashCode())) * 31, 31);
        AnalyticsData analyticsData = this.f56115d;
        return Boolean.hashCode(this.f56117f) + androidx.activity.a.e(this.f56116e, (iB + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "LaunchMenuDetailBottomSheet(tag=" + this.f56113a + ", menuItem=" + this.b + ", restaurant=" + this.f56114c + ", itemAnalyticsData=" + this.f56115d + ", onItemChange=" + this.f56116e + ", enableDishAds=" + this.f56117f + ")";
    }
}
