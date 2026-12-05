package in.swiggy.android.tejas.instamart.inlineFilters.data;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.feature.listing.facets.model.e;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final List<e> facetGroups;
    private final GridHeaderData header;
    private final GridLayout layout;
    private final List<n> sortItems;

    public a(GridHeaderData gridHeaderData, GridLayout gridLayout, ArrayList arrayList, ArrayList arrayList2, AnalyticsData analyticsData) {
        this.header = gridHeaderData;
        this.layout = gridLayout;
        this.facetGroups = arrayList;
        this.sortItems = arrayList2;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final List b() {
        return this.facetGroups;
    }

    public final GridHeaderData c() {
        return this.header;
    }

    public final GridLayout d() {
        return this.layout;
    }

    public final List e() {
        return this.sortItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.layout, aVar.layout) && Intrinsics.e(this.facetGroups, aVar.facetGroups) && Intrinsics.e(this.sortItems, aVar.sortItems) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    public final int hashCode() {
        GridHeaderData gridHeaderData = this.header;
        int iHashCode = (gridHeaderData == null ? 0 : gridHeaderData.hashCode()) * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode2 = (iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        List<e> list = this.facetGroups;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<n> list2 = this.sortItems;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        GridHeaderData gridHeaderData = this.header;
        GridLayout gridLayout = this.layout;
        List<e> list = this.facetGroups;
        List<n> list2 = this.sortItems;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("InlineFilterData(header=");
        sb.append(gridHeaderData);
        sb.append(", layout=");
        sb.append(gridLayout);
        sb.append(", facetGroups=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", sortItems=", list2, ", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }
}
