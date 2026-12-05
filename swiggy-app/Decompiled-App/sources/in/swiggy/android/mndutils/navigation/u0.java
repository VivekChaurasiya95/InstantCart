package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f57389a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f57391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f57392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f57393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThemeType f57395h;

    public u0(BusinessLine businessLine, ThemeType themeType, AnalyticsData analyticsData, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, String str, String str2, HashMap map, kotlin.jvm.functions.c cVar) {
        eVar.getClass();
        map.getClass();
        themeType.getClass();
        this.f57389a = eVar;
        this.b = map;
        this.f57390c = str;
        this.f57391d = analyticsData;
        this.f57392e = cVar;
        this.f57393f = businessLine;
        this.f57394g = str2;
        this.f57395h = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f57389a, u0Var.f57389a) && Intrinsics.e(this.b, u0Var.b) && Intrinsics.e(this.f57390c, u0Var.f57390c) && this.f57391d.equals(u0Var.f57391d) && this.f57392e.equals(u0Var.f57392e) && this.f57393f == u0Var.f57393f && Intrinsics.e(this.f57394g, u0Var.f57394g) && this.f57395h == u0Var.f57395h;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f57389a.hashCode() * 31)) * 31;
        String str = this.f57390c;
        int iHashCode2 = (this.f57392e.hashCode() + ((this.f57391d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        BusinessLine businessLine = this.f57393f;
        int iHashCode3 = (iHashCode2 + (businessLine == null ? 0 : businessLine.hashCode())) * 31;
        String str2 = this.f57394g;
        return this.f57395h.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LaunchFilterHalfCard(facetGroup=" + this.f57389a + ", selectedFacets=" + this.b + ", sortKey=" + this.f57390c + ", analyticsData=" + this.f57391d + ", onApplyClicked=" + this.f57392e + ", businessLine=" + this.f57393f + ", screenName=" + this.f57394g + ", themeType=" + this.f57395h + ")";
    }
}
