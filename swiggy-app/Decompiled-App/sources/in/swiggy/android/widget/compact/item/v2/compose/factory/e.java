package in.swiggy.android.widget.compact.item.v2.compose.factory;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f69763a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f69764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f69765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestContextMetadata f69766e;

    public e(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, HashMap map, RequestContextMetadata requestContextMetadata) {
        restaurant.getClass();
        this.f69763a = listingMenuItem;
        this.b = restaurant;
        this.f69764c = analyticsData;
        this.f69765d = map;
        this.f69766e = requestContextMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f69763a.equals(eVar.f69763a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f69764c, eVar.f69764c) && Intrinsics.e(this.f69765d, eVar.f69765d) && Intrinsics.e(this.f69766e, eVar.f69766e);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f69763a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f69764c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        HashMap map = this.f69765d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f69766e;
        return iHashCode2 + (requestContextMetadata != null ? requestContextMetadata.hashCode() : 0);
    }

    public final String toString() {
        return "CompactItemV2DishDetailsRequest(item=" + this.f69763a + ", restaurant=" + this.b + ", analyticsData=" + this.f69764c + ", searchResultData=" + this.f69765d + ", contextMetadata=" + this.f69766e + ")";
    }
}
