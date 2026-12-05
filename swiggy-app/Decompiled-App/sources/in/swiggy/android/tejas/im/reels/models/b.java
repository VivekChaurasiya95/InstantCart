package in.swiggy.android.tejas.im.reels.models;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends GridWidgetItem {

    @NotNull
    private final List<in.swiggy.android.tejas.im.analytics.a> items;
    private final ItemStyle style;

    public b(ArrayList arrayList, ItemStyle itemStyle) {
        this.items = arrayList;
        this.style = itemStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.style, bVar.style);
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.items.size();
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        ItemStyle itemStyle = this.style;
        return iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    public final String toString() {
        return "GridImReelsCollectionSection(items=" + this.items + ", style=" + this.style + ")";
    }
}
