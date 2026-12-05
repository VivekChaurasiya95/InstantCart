package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f77496a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f77497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f77498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestContextMetadata f77499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f77500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f77502h;

    public g(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        this.f77496a = listingMenuItem;
        this.b = restaurant;
        this.f77497c = analyticsData;
        this.f77498d = map;
        this.f77499e = requestContextMetadata;
        this.f77500f = analyticsData2;
        this.f77501g = z;
        this.f77502h = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f77496a, gVar.f77496a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f77497c, gVar.f77497c) && Intrinsics.e(this.f77498d, gVar.f77498d) && Intrinsics.e(this.f77499e, gVar.f77499e) && Intrinsics.e(this.f77500f, gVar.f77500f) && this.f77501g == gVar.f77501g && Intrinsics.e(this.f77502h, gVar.f77502h);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f77496a.hashCode() * 31, 31);
        AnalyticsData analyticsData = this.f77497c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        HashMap map = this.f77498d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f77499e;
        int iHashCode3 = (iHashCode2 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f77500f;
        int iC = defpackage.w.c((iHashCode3 + (analyticsData2 == null ? 0 : analyticsData2.hashCode())) * 31, 31, this.f77501g);
        Function0 function0 = this.f77502h;
        return iC + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "RigBaseDishDetailsRequest(item=" + this.f77496a + ", restaurant=" + this.b + ", analyticsData=" + this.f77497c + ", searchResultData=" + this.f77498d + ", contextMetadata=" + this.f77499e + ", rxAnalyticsData=" + this.f77500f + ", enableDishAds=" + this.f77501g + ", onClose=" + this.f77502h + ")";
    }
}
