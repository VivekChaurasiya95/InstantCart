package in.swiggy.android.feature.collection.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f48100a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f48102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f48103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f48104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f48105g;

    public k(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, AnalyticsData analyticsData, kotlin.jvm.functions.c cVar, BusinessLine businessLine, String str2) {
        eVar.getClass();
        map.getClass();
        this.f48100a = eVar;
        this.b = map;
        this.f48101c = str;
        this.f48102d = analyticsData;
        this.f48103e = cVar;
        this.f48104f = businessLine;
        this.f48105g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f48100a, kVar.f48100a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f48101c, kVar.f48101c) && this.f48102d.equals(kVar.f48102d) && this.f48103e.equals(kVar.f48103e) && this.f48104f == kVar.f48104f && Intrinsics.e(this.f48105g, kVar.f48105g);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f48100a.hashCode() * 31)) * 31;
        String str = this.f48101c;
        int iHashCode2 = (this.f48103e.hashCode() + ((this.f48102d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        BusinessLine businessLine = this.f48104f;
        int iHashCode3 = (iHashCode2 + (businessLine == null ? 0 : businessLine.hashCode())) * 31;
        String str2 = this.f48105g;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchFilterHalfCard(facetGroup=");
        sb.append(this.f48100a);
        sb.append(", selectedFacets=");
        sb.append(this.b);
        sb.append(", sortKey=");
        sb.append(this.f48101c);
        sb.append(", analyticsData=");
        sb.append(this.f48102d);
        sb.append(", onApplyClicked=");
        sb.append(this.f48103e);
        sb.append(", businessLine=");
        sb.append(this.f48104f);
        sb.append(", screenName=");
        return androidx.camera.camera2.internal.l.v(sb, this.f48105g, ")");
    }
}
