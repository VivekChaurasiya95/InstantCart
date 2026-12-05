package in.swiggy.android.tejas.feature.listing.splitcard.model;

import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final e data;

    @NotNull
    private final List<DynamicInfoV2> dynamicInfoV2;
    private final GridHeaderData header;
    private final AnalyticsData mAnalyticsData;

    @NotNull
    private final TabType tabType;
    private final ViewType viewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, AnalyticsData analyticsData, ViewType viewType, GridHeaderData gridHeaderData, TabType tabType, ArrayList arrayList) {
        super(analyticsData, null, false, null, 14, null);
        tabType.getClass();
        this.data = eVar;
        this.mAnalyticsData = analyticsData;
        this.viewType = viewType;
        this.header = gridHeaderData;
        this.tabType = tabType;
        this.dynamicInfoV2 = arrayList;
    }

    public final e a() {
        return this.data;
    }

    public final List b() {
        return this.dynamicInfoV2;
    }

    public final GridHeaderData c() {
        return this.header;
    }

    public final AnalyticsData d() {
        return this.mAnalyticsData;
    }

    public final TabType e() {
        return this.tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.data, bVar.data) && Intrinsics.e(this.mAnalyticsData, bVar.mAnalyticsData) && this.viewType == bVar.viewType && Intrinsics.e(this.header, bVar.header) && this.tabType == bVar.tabType && Intrinsics.e(this.dynamicInfoV2, bVar.dynamicInfoV2);
    }

    public final ViewType f() {
        return this.viewType;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        AnalyticsData analyticsData = this.mAnalyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        ViewType viewType = this.viewType;
        int iHashCode3 = (iHashCode2 + (viewType == null ? 0 : viewType.hashCode())) * 31;
        GridHeaderData gridHeaderData = this.header;
        int iHashCode4 = gridHeaderData != null ? gridHeaderData.hashCode() : 0;
        return this.dynamicInfoV2.hashCode() + ((this.tabType.hashCode() + ((iHashCode3 + iHashCode4) * 31)) * 31);
    }

    public final String toString() {
        return "SplitCardEntity(data=" + this.data + ", mAnalyticsData=" + this.mAnalyticsData + ", viewType=" + this.viewType + ", header=" + this.header + ", tabType=" + this.tabType + ", dynamicInfoV2=" + this.dynamicInfoV2 + ")";
    }
}
