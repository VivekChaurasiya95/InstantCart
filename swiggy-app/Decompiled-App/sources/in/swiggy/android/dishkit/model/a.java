package in.swiggy.android.dishkit.model;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43885a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f43886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f43887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AddButtonConfiguration f43888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f43889f;

    public a(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0, AddButtonConfiguration addButtonConfiguration, boolean z) {
        restaurant.getClass();
        function0.getClass();
        this.f43885a = menuItem;
        this.b = restaurant;
        this.f43886c = analyticsData;
        this.f43887d = function0;
        this.f43888e = addButtonConfiguration;
        this.f43889f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f43885a, aVar.f43885a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f43886c, aVar.f43886c) && Intrinsics.e(this.f43887d, aVar.f43887d) && Intrinsics.e(this.f43888e, aVar.f43888e) && this.f43889f == aVar.f43889f;
    }

    public final int hashCode() {
        MenuItem menuItem = this.f43885a;
        int iB = o6.b(this.b, (menuItem == null ? 0 : menuItem.hashCode()) * 31, 31);
        AnalyticsData analyticsData = this.f43886c;
        int iE = androidx.activity.a.e(this.f43887d, (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31);
        AddButtonConfiguration addButtonConfiguration = this.f43888e;
        return Boolean.hashCode(this.f43889f) + ((iE + (addButtonConfiguration != null ? addButtonConfiguration.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LaunchMenuDetailBottomSheetData(menuItem=" + this.f43885a + ", restaurant=" + this.b + ", itemAnalyticsData=" + this.f43886c + ", onClose=" + this.f43887d + ", addButtonConfiguration=" + this.f43888e + ", enableDishAds=" + this.f43889f + ")";
    }
}
