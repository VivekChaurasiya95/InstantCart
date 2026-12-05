package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f73278a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f73279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f73280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestContextMetadata f73281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f73282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f73283g;

    public h(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, HashMap map, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData2, boolean z) {
        restaurant.getClass();
        this.f73278a = listingMenuItem;
        this.b = restaurant;
        this.f73279c = analyticsData;
        this.f73280d = map;
        this.f73281e = requestContextMetadata;
        this.f73282f = analyticsData2;
        this.f73283g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f73278a.equals(hVar.f73278a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f73279c, hVar.f73279c) && Intrinsics.e(this.f73280d, hVar.f73280d) && Intrinsics.e(this.f73281e, hVar.f73281e) && Intrinsics.e(this.f73282f, hVar.f73282f) && this.f73283g == hVar.f73283g;
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f73278a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f73279c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        HashMap map = this.f73280d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f73281e;
        int iHashCode3 = (iHashCode2 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f73282f;
        return Boolean.hashCode(this.f73283g) + ((iHashCode3 + (analyticsData2 != null ? analyticsData2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemV2DishDetailsRequest(item=");
        sb.append(this.f73278a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        sb.append(this.f73279c);
        sb.append(", searchResultData=");
        sb.append(this.f73280d);
        sb.append(", contextMetadata=");
        sb.append(this.f73281e);
        sb.append(", rxAnalyticsData=");
        sb.append(this.f73282f);
        sb.append(", enableDishAds=");
        return w.q(sb, this.f73283g, ")");
    }
}
