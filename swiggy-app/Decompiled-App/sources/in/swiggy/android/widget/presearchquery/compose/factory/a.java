package in.swiggy.android.widget.presearchquery.compose.factory;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.presearchquery.compose.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f76176a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f76177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f76178d;

    public a(n nVar, String str, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar) {
        this.f76176a = nVar;
        this.b = str;
        this.f76177c = analyticsData;
        this.f76178d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76176a.equals(aVar.f76176a) && this.b.equals(aVar.b) && Intrinsics.e(this.f76177c, aVar.f76177c) && Intrinsics.e(this.f76178d, aVar.f76178d);
    }

    public final int hashCode() {
        int iB = w.b(this.f76176a.hashCode() * 31, 31, this.b);
        AnalyticsData analyticsData = this.f76177c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        in.swiggy.android.analytics.attribution.b bVar = this.f76178d;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "BoundQuery(uiModel=" + this.f76176a + ", ctaLink=" + this.b + ", analyticsData=" + this.f76177c + ", attributionEventStep=" + this.f76178d + ")";
    }
}
