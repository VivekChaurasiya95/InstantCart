package in.swiggy.android.tejas.feature.listing.marker.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final List<MarkerInfo> items;
    private final ItemStyle style;

    public a(ArrayList arrayList, ItemStyle itemStyle) {
        this.items = arrayList;
        this.style = itemStyle;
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
}
