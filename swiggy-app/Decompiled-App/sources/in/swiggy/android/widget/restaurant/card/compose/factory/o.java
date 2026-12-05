package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f76896a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f76897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f76898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.x f76899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f76900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f76901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f76903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76904j;

    public o(Map map, Map map2, in.swiggy.android.analytics.attribution.b bVar, in.swiggy.android.commonapp.search.compose.result.o oVar, in.swiggy.android.listingkit.interfaces.x xVar, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.commonapp.search.compose.result.x xVar2, boolean z, AnalyticsData analyticsData, boolean z2, int i2) {
        map = (i2 & 1) != 0 ? null : map;
        map2 = (i2 & 2) != 0 ? null : map2;
        oVar = (i2 & 8) != 0 ? null : oVar;
        xVar = (i2 & 16) != 0 ? null : xVar;
        Function0 hVar = (i2 & 32) != 0 ? new defpackage.h(23) : mVar;
        Function0 hVar2 = (i2 & 64) != 0 ? new defpackage.h(23) : xVar2;
        z = (i2 & 128) != 0 ? false : z;
        analyticsData = (i2 & 256) != 0 ? null : analyticsData;
        z2 = (i2 & 1024) != 0 ? false : z2;
        this.f76896a = map;
        this.b = map2;
        this.f76897c = bVar;
        this.f76898d = oVar;
        this.f76899e = xVar;
        this.f76900f = hVar;
        this.f76901g = hVar2;
        this.f76902h = z;
        this.f76903i = analyticsData;
        this.f76904j = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f76896a, oVar.f76896a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f76897c, oVar.f76897c) && Intrinsics.e(this.f76898d, oVar.f76898d) && Intrinsics.e(this.f76899e, oVar.f76899e) && this.f76900f.equals(oVar.f76900f) && this.f76901g.equals(oVar.f76901g) && this.f76902h == oVar.f76902h && Intrinsics.e(this.f76903i, oVar.f76903i) && this.f76904j == oVar.f76904j;
    }

    public final int hashCode() {
        Map map = this.f76896a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f76897c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.listingkit.handlers.a aVar = this.f76898d;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.listingkit.interfaces.x xVar = this.f76899e;
        int iC = defpackage.w.c(androidx.activity.a.e(this.f76901g, androidx.activity.a.e(this.f76900f, (iHashCode4 + (xVar == null ? 0 : xVar.hashCode())) * 31, 31), 31), 31, this.f76902h);
        AnalyticsData analyticsData = this.f76903i;
        return Boolean.hashCode(this.f76904j) + ((iC + (analyticsData != null ? analyticsData.hashCode() : 0)) * 961);
    }

    public final String toString() {
        return "RestaurantCardRuntimeConfig(searchResultData=" + this.f76896a + ", searchMetaMap=" + this.b + ", attributionData=" + this.f76897c + ", entityActionHandler=" + this.f76898d + ", hostActions=" + this.f76899e + ", isActive=" + this.f76900f + ", isDisplayed=" + this.f76901g + ", isISPEnabled=" + this.f76902h + ", analyticsData=" + this.f76903i + ", onMenuClicked=null, isFirstItemInSearchGroup=" + this.f76904j + ")";
    }
}
