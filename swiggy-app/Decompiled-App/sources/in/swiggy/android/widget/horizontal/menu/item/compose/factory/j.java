package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f73160a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CTA f73161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f73162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f73163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f73164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f73166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RequestContextMetadata f73167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f73169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f73170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f73171m;
    public final boolean n;
    public final boolean o;
    public final in.swiggy.android.listingkit.handlers.a p;

    public j(ListingMenuItem listingMenuItem, Restaurant restaurant, CTA cta, AnalyticsData analyticsData, AnalyticsData analyticsData2, in.swiggy.android.analytics.attribution.b bVar, int i2, Map map, RequestContextMetadata requestContextMetadata, String str, String str2, String str3, boolean z, boolean z2, boolean z3, in.swiggy.android.listingkit.handlers.a aVar) {
        restaurant.getClass();
        this.f73160a = listingMenuItem;
        this.b = restaurant;
        this.f73161c = cta;
        this.f73162d = analyticsData;
        this.f73163e = analyticsData2;
        this.f73164f = bVar;
        this.f73165g = i2;
        this.f73166h = map;
        this.f73167i = requestContextMetadata;
        this.f73168j = str;
        this.f73169k = str2;
        this.f73170l = str3;
        this.f73171m = z;
        this.n = z2;
        this.o = z3;
        this.p = aVar;
    }

    public static j a(j jVar, AnalyticsData analyticsData, AnalyticsData analyticsData2, Map map, boolean z, int i2) {
        ListingMenuItem listingMenuItem = jVar.f73160a;
        Restaurant restaurant = jVar.b;
        CTA cta = jVar.f73161c;
        AnalyticsData analyticsData3 = (i2 & 8) != 0 ? jVar.f73162d : analyticsData;
        AnalyticsData analyticsData4 = (i2 & 16) != 0 ? jVar.f73163e : analyticsData2;
        in.swiggy.android.analytics.attribution.b bVar = jVar.f73164f;
        AnalyticsData analyticsData5 = analyticsData3;
        AnalyticsData analyticsData6 = analyticsData4;
        int i3 = jVar.f73165g;
        Map map2 = (i2 & 128) != 0 ? jVar.f73166h : map;
        RequestContextMetadata requestContextMetadata = jVar.f73167i;
        Map map3 = map2;
        String str = jVar.f73168j;
        String str2 = jVar.f73169k;
        String str3 = jVar.f73170l;
        boolean z2 = jVar.f73171m;
        boolean z3 = jVar.n;
        boolean z4 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? jVar.o : z;
        in.swiggy.android.listingkit.handlers.a aVar = jVar.p;
        restaurant.getClass();
        return new j(listingMenuItem, restaurant, cta, analyticsData5, analyticsData6, bVar, i3, map3, requestContextMetadata, str, str2, str3, z2, z3, z4, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f73160a.equals(jVar.f73160a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f73161c, jVar.f73161c) && Intrinsics.e(this.f73162d, jVar.f73162d) && Intrinsics.e(this.f73163e, jVar.f73163e) && Intrinsics.e(this.f73164f, jVar.f73164f) && this.f73165g == jVar.f73165g && Intrinsics.e(this.f73166h, jVar.f73166h) && Intrinsics.e(this.f73167i, jVar.f73167i) && this.f73168j.equals(jVar.f73168j) && this.f73169k.equals(jVar.f73169k) && Intrinsics.e(this.f73170l, jVar.f73170l) && this.f73171m == jVar.f73171m && this.n == jVar.n && this.o == jVar.o && Intrinsics.e(this.p, jVar.p);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f73160a.hashCode() * 31, 31);
        CTA cta = this.f73161c;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f73162d;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f73163e;
        int iHashCode3 = (iHashCode2 + (analyticsData2 == null ? 0 : analyticsData2.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f73164f;
        int iB2 = l.b(this.f73165g, (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31);
        Map map = this.f73166h;
        int iHashCode4 = (iB2 + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f73167i;
        int iB3 = w.b(w.b((iHashCode4 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31, 31, this.f73168j), 31, this.f73169k);
        String str = this.f73170l;
        int iC = w.c(w.c(w.c(w.c((iB3 + (str == null ? 0 : str.hashCode())) * 31, 31, true), 31, this.f73171m), 31, this.n), 31, this.o);
        in.swiggy.android.listingkit.handlers.a aVar = this.p;
        return iC + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemSlotRequest(item=");
        sb.append(this.f73160a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", restaurantCta=");
        sb.append(this.f73161c);
        sb.append(", childAnalytics=");
        sb.append(this.f73162d);
        sb.append(", outerAnalytics=");
        sb.append(this.f73163e);
        sb.append(", attributionEventStep=");
        sb.append(this.f73164f);
        sb.append(", horizontalPosition=");
        sb.append(this.f73165g);
        sb.append(", searchResultData=");
        sb.append(this.f73166h);
        sb.append(", contextMetadata=");
        sb.append(this.f73167i);
        sb.append(", category=");
        sb.append(this.f73168j);
        sb.append(", anchorId=");
        androidx.compose.ui.unit.a.z(sb, this.f73169k, ", widgetName=", this.f73170l, ", cacheImage=true, isIspEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.f73171m, ", enableDishAds=", this.n, ", isCpcAdEvent=");
        sb.append(this.o);
        sb.append(", entityActionHandler=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
