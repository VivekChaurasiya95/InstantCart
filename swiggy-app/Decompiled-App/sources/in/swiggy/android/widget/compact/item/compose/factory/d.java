package in.swiggy.android.widget.compact.item.compose.factory;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f69667a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f69668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f69669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestContextMetadata f69670e;

    public d(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, HashMap map, RequestContextMetadata requestContextMetadata) {
        restaurant.getClass();
        this.f69667a = listingMenuItem;
        this.b = restaurant;
        this.f69668c = analyticsData;
        this.f69669d = map;
        this.f69670e = requestContextMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f69667a.equals(dVar.f69667a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f69668c, dVar.f69668c) && Intrinsics.e(this.f69669d, dVar.f69669d) && Intrinsics.e(this.f69670e, dVar.f69670e);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f69667a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f69668c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        HashMap map = this.f69669d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f69670e;
        return iHashCode2 + (requestContextMetadata != null ? requestContextMetadata.hashCode() : 0);
    }

    public final String toString() {
        return "CompactItemDishDetailsRequest(item=" + this.f69667a + ", restaurant=" + this.b + ", analyticsData=" + this.f69668c + ", searchResultData=" + this.f69669d + ", contextMetadata=" + this.f69670e + ")";
    }
}
