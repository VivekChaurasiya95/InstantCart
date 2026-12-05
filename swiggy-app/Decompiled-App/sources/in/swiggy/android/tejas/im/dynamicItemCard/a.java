package in.swiggy.android.tejas.im.dynamicItemCard;

import androidx.appcompat.widget.a1;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {
    private final AnalyticsData analyticsData;
    private final ItemStyle itemStyle;

    @NotNull
    private final List<e> items;

    public a(ItemStyle itemStyle, AnalyticsData analyticsData, List list) {
        list.getClass();
        this.itemStyle = itemStyle;
        this.analyticsData = analyticsData;
        this.items = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.itemStyle, aVar.itemStyle) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && Intrinsics.e(this.items, aVar.items);
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        int size;
        int i2 = 0;
        for (e eVar : this.items) {
            if (eVar instanceof b) {
                size = ((b) eVar).a().getItems().size();
            } else if (eVar instanceof d) {
                size = ((d) eVar).a().getInfo().size();
            } else {
                if (!Intrinsics.e(eVar, c.INSTANCE)) {
                    p.j();
                    return 0;
                }
                size = 0;
            }
            i2 += size;
        }
        return i2;
    }

    public final int hashCode() {
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode = (itemStyle == null ? 0 : itemStyle.hashCode()) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return this.items.hashCode() + ((iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        ItemStyle itemStyle = this.itemStyle;
        AnalyticsData analyticsData = this.analyticsData;
        List<e> list = this.items;
        StringBuilder sb = new StringBuilder("GridDynamicItemCardCollectionSection(itemStyle=");
        sb.append(itemStyle);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", items=");
        return a1.m(sb, list, ")");
    }

    public a() {
        this(null, null, EmptyList.f87280a);
    }
}
