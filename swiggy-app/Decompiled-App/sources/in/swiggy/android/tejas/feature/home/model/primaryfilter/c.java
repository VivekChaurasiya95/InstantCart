package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final AnalyticsData analyticsData;

    @NotNull
    private final b gridStyleInfo;
    private final in.swiggy.android.tejas.commons.reminderWidgetV2.models.c header;
    private final d primaryFilterEntity;

    @NotNull
    private final ViewType viewType;

    public c(in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVar, b bVar, d dVar, AnalyticsData analyticsData, ViewType viewType) {
        viewType.getClass();
        this.header = cVar;
        this.gridStyleInfo = bVar;
        this.primaryFilterEntity = dVar;
        this.analyticsData = analyticsData;
        this.viewType = viewType;
    }

    public static c a(c cVar, d dVar, AnalyticsData analyticsData, ViewType viewType) {
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVar2 = cVar.header;
        b bVar = cVar.gridStyleInfo;
        bVar.getClass();
        viewType.getClass();
        return new c(cVar2, bVar, dVar, analyticsData, viewType);
    }

    public final AnalyticsData b() {
        return this.analyticsData;
    }

    public final b c() {
        return this.gridStyleInfo;
    }

    public final in.swiggy.android.tejas.commons.reminderWidgetV2.models.c d() {
        return this.header;
    }

    public final d e() {
        return this.primaryFilterEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.header, cVar.header) && Intrinsics.e(this.gridStyleInfo, cVar.gridStyleInfo) && Intrinsics.e(this.primaryFilterEntity, cVar.primaryFilterEntity) && Intrinsics.e(this.analyticsData, cVar.analyticsData) && this.viewType == cVar.viewType;
    }

    public final ViewType f() {
        return this.viewType;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVar = this.header;
        int iHashCode = (this.gridStyleInfo.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31)) * 31;
        d dVar = this.primaryFilterEntity;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.viewType.hashCode() + ((iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PCHalfCardConfigs(header=" + this.header + ", gridStyleInfo=" + this.gridStyleInfo + ", primaryFilterEntity=" + this.primaryFilterEntity + ", analyticsData=" + this.analyticsData + ", viewType=" + this.viewType + ")";
    }
}
