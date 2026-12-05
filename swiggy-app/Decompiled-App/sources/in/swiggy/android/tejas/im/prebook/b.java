package in.swiggy.android.tejas.im.prebook;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends GridWidgetItem {
    private final AnalyticsData analytics;
    private final a background;
    private final ItemStyle itemStyle;

    @NotNull
    private final List<IMProductWithAnalytics> items;

    public b(ArrayList arrayList, a aVar, ItemStyle itemStyle, AnalyticsData analyticsData) {
        this.items = arrayList;
        this.background = aVar;
        this.itemStyle = itemStyle;
        this.analytics = analyticsData;
    }

    public final a a() {
        return this.background;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.background, bVar.background) && Intrinsics.e(this.itemStyle, bVar.itemStyle) && Intrinsics.e(this.analytics, bVar.analytics);
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.items.size();
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        a aVar = this.background;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode3 = (iHashCode2 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return "GridPrebookedListItemSection(items=" + this.items + ", background=" + this.background + ", itemStyle=" + this.itemStyle + ", analytics=" + this.analytics + ")";
    }
}
