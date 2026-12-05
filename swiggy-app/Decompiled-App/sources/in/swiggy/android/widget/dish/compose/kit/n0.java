package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f70929a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f70930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f70931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f70932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f70933f;

    public n0(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, u uVar) {
        menuItem.getClass();
        restaurant.getClass();
        this.f70929a = menuItem;
        this.b = restaurant;
        this.f70930c = analyticsData;
        this.f70931d = function0;
        this.f70932e = aVar;
        this.f70933f = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f70929a, n0Var.f70929a) && Intrinsics.e(this.b, n0Var.b) && Intrinsics.e(this.f70930c, n0Var.f70930c) && Intrinsics.e(this.f70931d, n0Var.f70931d) && Intrinsics.e(this.f70932e, n0Var.f70932e) && Intrinsics.e(this.f70933f, n0Var.f70933f);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f70929a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f70930c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        Function0 function0 = this.f70931d;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f70932e;
        return this.f70933f.hashCode() + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OpenDishItemHostEvent(menuItem=" + this.f70929a + ", restaurant=" + this.b + ", analyticsData=" + this.f70930c + ", onQuantityIncreased=" + this.f70931d + ", dishFirstItem=" + this.f70932e + ", pdpCrossSellAnchor=" + this.f70933f + ")";
    }

    public /* synthetic */ n0(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, u uVar, int i2) {
        this(menuItem, restaurant, analyticsData, (Function0) null, (i2 & 16) != 0 ? null : aVar, uVar);
    }
}
