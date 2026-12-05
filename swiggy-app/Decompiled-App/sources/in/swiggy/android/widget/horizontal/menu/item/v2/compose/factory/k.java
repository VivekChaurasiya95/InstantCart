package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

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
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f73292a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CTA f73293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f73294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f73295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f73296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f73298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RequestContextMetadata f73299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f73301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f73302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f73303m;
    public final boolean n;
    public final boolean o;
    public final in.swiggy.android.listingkit.handlers.a p;

    public k(ListingMenuItem listingMenuItem, Restaurant restaurant, CTA cta, AnalyticsData analyticsData, AnalyticsData analyticsData2, in.swiggy.android.analytics.attribution.b bVar, int i2, Map map, RequestContextMetadata requestContextMetadata, String str, String str2, String str3, boolean z, boolean z2, boolean z3, in.swiggy.android.listingkit.handlers.a aVar) {
        restaurant.getClass();
        this.f73292a = listingMenuItem;
        this.b = restaurant;
        this.f73293c = cta;
        this.f73294d = analyticsData;
        this.f73295e = analyticsData2;
        this.f73296f = bVar;
        this.f73297g = i2;
        this.f73298h = map;
        this.f73299i = requestContextMetadata;
        this.f73300j = str;
        this.f73301k = str2;
        this.f73302l = str3;
        this.f73303m = z;
        this.n = z2;
        this.o = z3;
        this.p = aVar;
    }

    public static k a(k kVar, AnalyticsData analyticsData, AnalyticsData analyticsData2, Map map, boolean z, int i2) {
        ListingMenuItem listingMenuItem = kVar.f73292a;
        Restaurant restaurant = kVar.b;
        CTA cta = kVar.f73293c;
        AnalyticsData analyticsData3 = (i2 & 8) != 0 ? kVar.f73294d : analyticsData;
        AnalyticsData analyticsData4 = (i2 & 16) != 0 ? kVar.f73295e : analyticsData2;
        in.swiggy.android.analytics.attribution.b bVar = kVar.f73296f;
        AnalyticsData analyticsData5 = analyticsData3;
        AnalyticsData analyticsData6 = analyticsData4;
        int i3 = kVar.f73297g;
        Map map2 = (i2 & 128) != 0 ? kVar.f73298h : map;
        RequestContextMetadata requestContextMetadata = kVar.f73299i;
        Map map3 = map2;
        String str = kVar.f73300j;
        String str2 = kVar.f73301k;
        String str3 = kVar.f73302l;
        boolean z2 = kVar.f73303m;
        boolean z3 = kVar.n;
        boolean z4 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? kVar.o : z;
        in.swiggy.android.listingkit.handlers.a aVar = kVar.p;
        restaurant.getClass();
        return new k(listingMenuItem, restaurant, cta, analyticsData5, analyticsData6, bVar, i3, map3, requestContextMetadata, str, str2, str3, z2, z3, z4, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f73292a.equals(kVar.f73292a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f73293c, kVar.f73293c) && Intrinsics.e(this.f73294d, kVar.f73294d) && Intrinsics.e(this.f73295e, kVar.f73295e) && Intrinsics.e(this.f73296f, kVar.f73296f) && this.f73297g == kVar.f73297g && Intrinsics.e(this.f73298h, kVar.f73298h) && Intrinsics.e(this.f73299i, kVar.f73299i) && this.f73300j.equals(kVar.f73300j) && this.f73301k.equals(kVar.f73301k) && Intrinsics.e(this.f73302l, kVar.f73302l) && this.f73303m == kVar.f73303m && this.n == kVar.n && this.o == kVar.o && Intrinsics.e(this.p, kVar.p);
    }

    public final int hashCode() {
        int iB = o6.b(this.b, this.f73292a.hashCode() * 31, 31);
        CTA cta = this.f73293c;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f73294d;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        AnalyticsData analyticsData2 = this.f73295e;
        int iHashCode3 = (iHashCode2 + (analyticsData2 == null ? 0 : analyticsData2.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f73296f;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f73297g, (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31);
        Map map = this.f73298h;
        int iHashCode4 = (iB2 + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f73299i;
        int iB3 = w.b(w.b((iHashCode4 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31, 31, this.f73300j), 31, this.f73301k);
        String str = this.f73302l;
        int iC = w.c(w.c(w.c(w.c((iB3 + (str == null ? 0 : str.hashCode())) * 31, 31, true), 31, this.f73303m), 31, this.n), 31, this.o);
        in.swiggy.android.listingkit.handlers.a aVar = this.p;
        return iC + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalMenuItemV2SlotRequest(item=");
        sb.append(this.f73292a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", restaurantCta=");
        sb.append(this.f73293c);
        sb.append(", childAnalytics=");
        sb.append(this.f73294d);
        sb.append(", outerAnalytics=");
        sb.append(this.f73295e);
        sb.append(", attributionEventStep=");
        sb.append(this.f73296f);
        sb.append(", horizontalPosition=");
        sb.append(this.f73297g);
        sb.append(", searchResultData=");
        sb.append(this.f73298h);
        sb.append(", contextMetadata=");
        sb.append(this.f73299i);
        sb.append(", category=");
        sb.append(this.f73300j);
        sb.append(", anchorId=");
        androidx.compose.ui.unit.a.z(sb, this.f73301k, ", widgetName=", this.f73302l, ", cacheImage=true, isIspEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.f73303m, ", enableDishAds=", this.n, ", isCpcAdEvent=");
        sb.append(this.o);
        sb.append(", entityActionHandler=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
