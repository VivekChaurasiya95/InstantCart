package in.swiggy.android.tejas.im.multicategory.models;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.im.analytics.MultiCategoryItemViewType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends GridWidgetItem {

    @NotNull
    private final List<in.swiggy.android.tejas.im.analytics.b> items;
    private final ItemStyle style;

    @NotNull
    private final MultiCategoryItemViewType widgetType;

    public b(MultiCategoryItemViewType multiCategoryItemViewType, ArrayList arrayList, ItemStyle itemStyle) {
        multiCategoryItemViewType.getClass();
        this.widgetType = multiCategoryItemViewType;
        this.items = arrayList;
        this.style = itemStyle;
    }

    public final MultiCategoryItemViewType a() {
        return this.widgetType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.widgetType == bVar.widgetType && Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.style, bVar.style);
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
        int iD = l.d(this.widgetType.hashCode() * 31, 31, this.items);
        ItemStyle itemStyle = this.style;
        return iD + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    public final String toString() {
        return "GridInstamartMultiCategorySection(widgetType=" + this.widgetType + ", items=" + this.items + ", style=" + this.style + ")";
    }
}
