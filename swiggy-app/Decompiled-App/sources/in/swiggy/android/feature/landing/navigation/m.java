package in.swiggy.android.feature.landing.navigation;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f49281a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f49282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f49283d;

    public m(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0) {
        restaurant.getClass();
        function0.getClass();
        this.f49281a = menuItem;
        this.b = restaurant;
        this.f49282c = analyticsData;
        this.f49283d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f49281a, mVar.f49281a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f49282c, mVar.f49282c) && Intrinsics.e(this.f49283d, mVar.f49283d);
    }

    public final int hashCode() {
        MenuItem menuItem = this.f49281a;
        int iB = o6.b(this.b, (menuItem == null ? 0 : menuItem.hashCode()) * 31, 31);
        AnalyticsData analyticsData = this.f49282c;
        return this.f49283d.hashCode() + ((iB + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LaunchMenuDetailBottomSheet(menuItem=" + this.f49281a + ", restaurant=" + this.b + ", itemAnalyticsData=" + this.f49282c + ", onClose=" + this.f49283d + ")";
    }
}
