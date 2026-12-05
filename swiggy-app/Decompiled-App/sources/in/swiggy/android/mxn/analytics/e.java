package in.swiggy.android.mxn.analytics;

import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f58287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, String str3, boolean z, String str4) {
        super(str);
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f58284c = str2;
        this.f58285d = str3;
        this.f58286e = str4;
        this.f58287f = z;
    }

    @Override // in.swiggy.android.mxn.analytics.c, in.swiggy.android.listingkit.interfaces.e
    /* JADX INFO: renamed from: c */
    public final AnalyticsData a(int i2, ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        return ((listingCardEntity instanceof GridEntity) && (((GridEntity) listingCardEntity).getData().getWidgetItem() instanceof GridGenericDinersoneRestaurantSection)) ? new AnalyticsData("DO-srp", "do-restro-item-view", m.t().c(p0.g(new Pair("queryUniqueId", this.f58286e), new Pair("query", this.f58284c), new Pair("tid", this.f58285d), new Pair("fromGlobalSearch", String.valueOf(this.f58287f)))), "restro-list", "restro-tile", null, null, null, 224, null) : super.a(i2, listingCardEntity);
    }
}
