package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f73146a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f73147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f73148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestContextMetadata f73149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f73150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f73151g;

    public g(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, HashMap map, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData2, boolean z) {
        restaurant.getClass();
        this.f73146a = listingMenuItem;
        this.b = restaurant;
        this.f73147c = analyticsData;
        this.f73148d = map;
        this.f73149e = requestContextMetadata;
        this.f73150f = analyticsData2;
        this.f73151g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73146a.equals(gVar.f73146a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f73147c, gVar.f73147c) && Intrinsics.e(this.f73148d, gVar.f73148d) && Intrinsics.e(this.f73149e, gVar.f73149e) && Intrinsics.e(this.f73150f, gVar.f73150f) && this.f73151g == gVar.f73151g;
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f73146a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f73147c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        HashMap map = this.f73148d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f73149e;
        int iHashCode3 = (iHashCode2 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f73150f;
        return Boolean.hashCode(this.f73151g) + ((iHashCode3 + (analyticsData2 != null ? analyticsData2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemDishDetailsRequest(item=");
        sb.append(this.f73146a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        sb.append(this.f73147c);
        sb.append(", searchResultData=");
        sb.append(this.f73148d);
        sb.append(", contextMetadata=");
        sb.append(this.f73149e);
        sb.append(", rxAnalyticsData=");
        sb.append(this.f73150f);
        sb.append(", enableDishAds=");
        return w.q(sb, this.f73151g, ")");
    }
}
