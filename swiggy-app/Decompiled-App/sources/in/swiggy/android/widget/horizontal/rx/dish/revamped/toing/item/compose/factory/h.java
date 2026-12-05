package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73407a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListingMenuItem f73408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Restaurant f73409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f73410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f73411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f73412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f73416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f73417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RequestContextMetadata f73418m;
    public final String n;
    public final String o;
    public final g p;

    public h(String str, int i2, ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, AnalyticsData analyticsData2, in.swiggy.android.analytics.attribution.b bVar, String str2, String str3, String str4, String str5, Map map, RequestContextMetadata requestContextMetadata, String str6, String str7, g gVar) {
        restaurant.getClass();
        this.f73407a = str;
        this.b = i2;
        this.f73408c = listingMenuItem;
        this.f73409d = restaurant;
        this.f73410e = analyticsData;
        this.f73411f = analyticsData2;
        this.f73412g = bVar;
        this.f73413h = str2;
        this.f73414i = str3;
        this.f73415j = str4;
        this.f73416k = str5;
        this.f73417l = map;
        this.f73418m = requestContextMetadata;
        this.n = str6;
        this.o = str7;
        this.p = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f73407a.equals(hVar.f73407a) && this.b == hVar.b && this.f73408c.equals(hVar.f73408c) && Intrinsics.e(this.f73409d, hVar.f73409d) && Intrinsics.e(this.f73410e, hVar.f73410e) && Intrinsics.e(this.f73411f, hVar.f73411f) && Intrinsics.e(this.f73412g, hVar.f73412g) && this.f73413h.equals(hVar.f73413h) && this.f73414i.equals(hVar.f73414i) && Intrinsics.e(this.f73415j, hVar.f73415j) && Intrinsics.e(this.f73416k, hVar.f73416k) && Intrinsics.e(this.f73417l, hVar.f73417l) && Intrinsics.e(this.f73418m, hVar.f73418m) && Intrinsics.e(this.n, hVar.n) && Intrinsics.e(this.o, hVar.o) && this.p.equals(hVar.p);
    }

    public final int hashCode() {
        int iB = o6.b(this.f73409d, (this.f73408c.hashCode() + l.b(this.b, this.f73407a.hashCode() * 31, 31)) * 31, 31);
        AnalyticsData analyticsData = this.f73410e;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f73411f;
        int iHashCode2 = (iHashCode + (analyticsData2 == null ? 0 : analyticsData2.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f73412g;
        int iB2 = w.b(w.b((iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.f73413h), 31, this.f73414i);
        String str = this.f73415j;
        int iHashCode3 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73416k;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.f73417l;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f73418m;
        int iHashCode6 = (iHashCode5 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        String str3 = this.n;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.o;
        return this.p.hashCode() + ((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "HorizontalRxDishRevampedToingItemSlotRequest(occurrenceId=", this.f73407a, ", horizontalPosition=", ", item=");
        sbR.append(this.f73408c);
        sbR.append(", restaurant=");
        sbR.append(this.f73409d);
        sbR.append(", childAnalytics=");
        sbR.append(this.f73410e);
        sbR.append(", outerAnalytics=");
        sbR.append(this.f73411f);
        sbR.append(", attributionEventStep=");
        sbR.append(this.f73412g);
        sbR.append(", category=");
        sbR.append(this.f73413h);
        sbR.append(", anchorId=");
        androidx.compose.ui.unit.a.z(sbR, this.f73414i, ", requestId=", this.f73415j, ", widgetId=");
        sbR.append(this.f73416k);
        sbR.append(", searchResultData=");
        sbR.append(this.f73417l);
        sbR.append(", contextMetadata=");
        sbR.append(this.f73418m);
        sbR.append(", widgetName=");
        sbR.append(this.n);
        sbR.append(", sectionTitle=");
        sbR.append(this.o);
        sbR.append(", hostActions=");
        sbR.append(this.p);
        sbR.append(")");
        return sbR.toString();
    }
}
