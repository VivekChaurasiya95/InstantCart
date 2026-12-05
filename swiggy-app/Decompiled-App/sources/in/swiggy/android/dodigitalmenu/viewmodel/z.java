package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f46512a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f46514d;

    public z(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, AnalyticsData analyticsData) {
        eVar.getClass();
        this.f46512a = eVar;
        this.b = map;
        this.f46513c = str;
        this.f46514d = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f46512a, zVar.f46512a) && this.b.equals(zVar.b) && Intrinsics.e(this.f46513c, zVar.f46513c) && this.f46514d.equals(zVar.f46514d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f46512a.hashCode() * 31)) * 31;
        String str = this.f46513c;
        return this.f46514d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ShowFilterHalfCardEvent(facetGroup=" + this.f46512a + ", selectedFacets=" + this.b + ", sortKey=" + this.f46513c + ", analyticsData=" + this.f46514d + ")";
    }
}
