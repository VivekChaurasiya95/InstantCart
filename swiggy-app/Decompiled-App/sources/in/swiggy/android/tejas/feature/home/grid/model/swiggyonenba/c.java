package in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends GridWidgetItem {

    @NotNull
    private final List<a> info;

    @NotNull
    private final ItemStyle itemStyle;

    public c(ArrayList arrayList, ItemStyle itemStyle) {
        this.info = arrayList;
        this.itemStyle = itemStyle;
    }

    public final List getInfo() {
        return this.info;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }
}
