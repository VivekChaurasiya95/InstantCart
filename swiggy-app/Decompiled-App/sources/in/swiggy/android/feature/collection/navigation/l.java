package in.swiggy.android.feature.collection.navigation;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f48106a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f48107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AddButtonConfiguration f48108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f48109e;

    public l(AddButtonConfiguration addButtonConfiguration, AnalyticsData analyticsData, MenuItem menuItem, Restaurant restaurant, Function0 function0) {
        restaurant.getClass();
        function0.getClass();
        this.f48106a = menuItem;
        this.b = restaurant;
        this.f48107c = analyticsData;
        this.f48108d = addButtonConfiguration;
        this.f48109e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f48106a, lVar.f48106a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f48107c, lVar.f48107c) && Intrinsics.e(this.f48108d, lVar.f48108d) && this.f48109e.equals(lVar.f48109e);
    }

    public final int hashCode() {
        MenuItem menuItem = this.f48106a;
        int iB = o6.b(this.b, (menuItem == null ? 0 : menuItem.hashCode()) * 31, 31);
        AnalyticsData analyticsData = this.f48107c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AddButtonConfiguration addButtonConfiguration = this.f48108d;
        return this.f48109e.hashCode() + defpackage.w.c((iHashCode + (addButtonConfiguration == null ? 0 : addButtonConfiguration.hashCode())) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchMenuDetailBottomSheet(menuItem=");
        sb.append(this.f48106a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", itemAnalyticsData=");
        sb.append(this.f48107c);
        sb.append(", addButtonConfiguration=");
        sb.append(this.f48108d);
        sb.append(", isAipUnserviceable=false, onClose=");
        return x0.o(sb, this.f48109e, ")");
    }
}
