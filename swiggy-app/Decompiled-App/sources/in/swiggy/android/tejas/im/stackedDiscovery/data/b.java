package in.swiggy.android.tejas.im.stackedDiscovery.data;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsData;
    private final a backgroundAsset;
    private final GridHeaderData header;
    private final boolean isMinimizedInitially;
    private final List<StackedDiscoveryItemEntity> items;
    private final GridLayout layout;

    @NotNull
    private final StackedDiscoveryTabType tabType;
    private final String themeId;
    private final String title;

    public b(String str, boolean z, a aVar, ArrayList arrayList, String str2, AnalyticsData analyticsData, StackedDiscoveryTabType stackedDiscoveryTabType, GridHeaderData gridHeaderData, GridLayout gridLayout) {
        stackedDiscoveryTabType.getClass();
        this.title = str;
        this.isMinimizedInitially = z;
        this.backgroundAsset = aVar;
        this.items = arrayList;
        this.themeId = str2;
        this.analyticsData = analyticsData;
        this.tabType = stackedDiscoveryTabType;
        this.header = gridHeaderData;
        this.layout = gridLayout;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final a b() {
        return this.backgroundAsset;
    }

    public final GridHeaderData c() {
        return this.header;
    }

    public final List d() {
        return this.items;
    }

    public final GridLayout e() {
        return this.layout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && this.isMinimizedInitially == bVar.isMinimizedInitially && Intrinsics.e(this.backgroundAsset, bVar.backgroundAsset) && Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.themeId, bVar.themeId) && Intrinsics.e(this.analyticsData, bVar.analyticsData) && this.tabType == bVar.tabType && Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.layout, bVar.layout);
    }

    public final StackedDiscoveryTabType f() {
        return this.tabType;
    }

    public final String g() {
        return this.themeId;
    }

    public final String h() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iC = w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.isMinimizedInitially);
        a aVar = this.backgroundAsset;
        int iHashCode = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<StackedDiscoveryItemEntity> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.themeId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode4 = (this.tabType.hashCode() + ((iHashCode3 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31)) * 31;
        GridHeaderData gridHeaderData = this.header;
        int iHashCode5 = (iHashCode4 + (gridHeaderData == null ? 0 : gridHeaderData.hashCode())) * 31;
        GridLayout gridLayout = this.layout;
        return iHashCode5 + (gridLayout != null ? gridLayout.hashCode() : 0);
    }

    public final boolean i() {
        return this.isMinimizedInitially;
    }

    public final String toString() {
        String str = this.title;
        boolean z = this.isMinimizedInitially;
        a aVar = this.backgroundAsset;
        List<StackedDiscoveryItemEntity> list = this.items;
        String str2 = this.themeId;
        AnalyticsData analyticsData = this.analyticsData;
        StackedDiscoveryTabType stackedDiscoveryTabType = this.tabType;
        GridHeaderData gridHeaderData = this.header;
        GridLayout gridLayout = this.layout;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("StackedDiscoveryWidgetData(title=", str, ", isMinimizedInitially=", z, ", backgroundAsset=");
        sbR.append(aVar);
        sbR.append(", items=");
        sbR.append(list);
        sbR.append(", themeId=");
        sbR.append(str2);
        sbR.append(", analyticsData=");
        sbR.append(analyticsData);
        sbR.append(", tabType=");
        sbR.append(stackedDiscoveryTabType);
        sbR.append(", header=");
        sbR.append(gridHeaderData);
        sbR.append(", layout=");
        sbR.append(gridLayout);
        sbR.append(")");
        return sbR.toString();
    }
}
