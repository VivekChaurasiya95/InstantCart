package in.swiggy.android.widget.compact.item.compose.factory;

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
    public final String f69673a;
    public final ListingMenuItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Restaurant f69674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f69675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f69676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f69681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RequestContextMetadata f69682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f69684m;
    public final boolean n;
    public final boolean o;
    public final e p;

    public h(String str, ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, int i2, String str2, String str3, String str4, Map map, RequestContextMetadata requestContextMetadata, String str5, String str6, boolean z, boolean z2, e eVar) {
        restaurant.getClass();
        this.f69673a = str;
        this.b = listingMenuItem;
        this.f69674c = restaurant;
        this.f69675d = analyticsData;
        this.f69676e = bVar;
        this.f69677f = i2;
        this.f69678g = str2;
        this.f69679h = str3;
        this.f69680i = str4;
        this.f69681j = map;
        this.f69682k = requestContextMetadata;
        this.f69683l = str5;
        this.f69684m = str6;
        this.n = z;
        this.o = z2;
        this.p = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69673a.equals(hVar.f69673a) && this.b.equals(hVar.b) && Intrinsics.e(this.f69674c, hVar.f69674c) && Intrinsics.e(this.f69675d, hVar.f69675d) && Intrinsics.e(this.f69676e, hVar.f69676e) && this.f69677f == hVar.f69677f && this.f69678g.equals(hVar.f69678g) && this.f69679h.equals(hVar.f69679h) && Intrinsics.e(this.f69680i, hVar.f69680i) && Intrinsics.e(this.f69681j, hVar.f69681j) && Intrinsics.e(this.f69682k, hVar.f69682k) && Intrinsics.e(this.f69683l, hVar.f69683l) && Intrinsics.e(this.f69684m, hVar.f69684m) && this.n == hVar.n && this.o == hVar.o && this.p.equals(hVar.p);
    }

    public final int hashCode() {
        int iB = o6.b(this.f69674c, (this.b.hashCode() + (this.f69673a.hashCode() * 31)) * 31, 31);
        AnalyticsData analyticsData = this.f69675d;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f69676e;
        int iB2 = w.b(w.b(androidx.camera.camera2.internal.l.b(this.f69677f, (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31, 31), 31, this.f69678g), 31, this.f69679h);
        String str = this.f69680i;
        int iHashCode2 = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f69681j;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        RequestContextMetadata requestContextMetadata = this.f69682k;
        int iHashCode4 = (iHashCode3 + (requestContextMetadata == null ? 0 : requestContextMetadata.hashCode())) * 31;
        String str2 = this.f69683l;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f69684m;
        return this.p.hashCode() + w.c(w.c((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.n), 31, this.o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompactItemSlotRequest(occurrenceId=");
        sb.append(this.f69673a);
        sb.append(", item=");
        sb.append(this.b);
        sb.append(", restaurant=");
        sb.append(this.f69674c);
        sb.append(", childAnalytics=");
        sb.append(this.f69675d);
        sb.append(", attributionEventStep=");
        sb.append(this.f69676e);
        sb.append(", horizontalPosition=");
        sb.append(this.f69677f);
        sb.append(", category=");
        androidx.compose.ui.unit.a.z(sb, this.f69678g, ", anchorId=", this.f69679h, ", requestId=");
        sb.append(this.f69680i);
        sb.append(", searchResultData=");
        sb.append(this.f69681j);
        sb.append(", contextMetadata=");
        sb.append(this.f69682k);
        sb.append(", widgetName=");
        sb.append(this.f69683l);
        sb.append(", rigTitle=");
        androidx.compose.ui.unit.a.A(sb, this.f69684m, ", showAddItemButtonDropShadowVariant=", this.n, ", isIspEnabled=");
        sb.append(this.o);
        sb.append(", hostActions=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
