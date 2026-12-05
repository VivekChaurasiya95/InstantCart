package in.swiggy.android.widget.compact.item.v2.compose.factory;

import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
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
    public final String f69769a;
    public final ListingMenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Restaurant f69770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f69771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f69772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f69777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RequestContextMetadata f69778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f69780m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final AppType q;
    public final f r;

    public h(String str, ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, int i2, String str2, String str3, String str4, Map map, RequestContextMetadata requestContextMetadata, String str5, String str6, boolean z, boolean z2, boolean z3, AppType appType, f fVar) {
        restaurant.getClass();
        appType.getClass();
        this.f69769a = str;
        this.b = listingMenuItem;
        this.f69770c = restaurant;
        this.f69771d = analyticsData;
        this.f69772e = bVar;
        this.f69773f = i2;
        this.f69774g = str2;
        this.f69775h = str3;
        this.f69776i = str4;
        this.f69777j = map;
        this.f69778k = requestContextMetadata;
        this.f69779l = str5;
        this.f69780m = str6;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = appType;
        this.r = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69769a.equals(hVar.f69769a) && this.b.equals(hVar.b) && Intrinsics.e(this.f69770c, hVar.f69770c) && Intrinsics.e(this.f69771d, hVar.f69771d) && Intrinsics.e(this.f69772e, hVar.f69772e) && this.f69773f == hVar.f69773f && this.f69774g.equals(hVar.f69774g) && this.f69775h.equals(hVar.f69775h) && Intrinsics.e(this.f69776i, hVar.f69776i) && Intrinsics.e(this.f69777j, hVar.f69777j) && Intrinsics.e(this.f69778k, hVar.f69778k) && Intrinsics.e(this.f69779l, hVar.f69779l) && Intrinsics.e(this.f69780m, hVar.f69780m) && this.n == hVar.n && this.o == hVar.o && this.p == hVar.p && this.q == hVar.q && this.r.equals(hVar.r);
    }

    public final int hashCode() {
        int iB = o6.b(this.f69770c, (this.b.hashCode() + (this.f69769a.hashCode() * 31)) * 31, 31);
        AnalyticsData analyticsData = this.f69771d;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f69772e;
        int iB2 = w.b(w.b(androidx.camera.camera2.internal.l.b(this.f69773f, (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31, 31), 31, this.f69774g), 31, this.f69775h);
        String str = this.f69776i;
        int iHashCode2 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f69777j;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f69778k;
        int iHashCode4 = (iHashCode3 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        String str2 = this.f69779l;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f69780m;
        return this.r.hashCode() + ((this.q.hashCode() + w.c(w.c(w.c((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.n), 31, this.o), 31, this.p)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemV2SlotRequest(occurrenceId=");
        sb.append(this.f69769a);
        sb.append(", item=");
        sb.append(this.b);
        sb.append(", restaurant=");
        sb.append(this.f69770c);
        sb.append(", childAnalytics=");
        sb.append(this.f69771d);
        sb.append(", attributionEventStep=");
        sb.append(this.f69772e);
        sb.append(", horizontalPosition=");
        sb.append(this.f69773f);
        sb.append(", category=");
        androidx.compose.ui.unit.a.z(sb, this.f69774g, ", anchorId=", this.f69775h, ", requestId=");
        sb.append(this.f69776i);
        sb.append(", searchResultData=");
        sb.append(this.f69777j);
        sb.append(", contextMetadata=");
        sb.append(this.f69778k);
        sb.append(", widgetName=");
        sb.append(this.f69779l);
        sb.append(", rigTitle=");
        androidx.compose.ui.unit.a.A(sb, this.f69780m, ", showAddItemButtonDropShadowVariant=", this.n, ", isIspEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.o, ", isBlackUser=", this.p, ", appType=");
        sb.append(this.q);
        sb.append(", hostActions=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
