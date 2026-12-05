package in.swiggy.android.tejas.feature.instamart.pathways.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends GridWidgetItem {

    @NotNull
    private final List<a> info;
    private final ItemStyle itemStyle = null;

    public c(ArrayList arrayList) {
        this.info = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.info, cVar.info) && Intrinsics.e(this.itemStyle, cVar.itemStyle);
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }

    public final int hashCode() {
        int iHashCode = this.info.hashCode() * 31;
        ItemStyle itemStyle = this.itemStyle;
        return iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    public final String toString() {
        return "PathwayWidgetData(info=" + this.info + ", itemStyle=" + this.itemStyle + ")";
    }
}
