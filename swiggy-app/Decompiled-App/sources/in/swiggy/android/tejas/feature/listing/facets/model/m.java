package in.swiggy.android.tejas.feature.listing.facets.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private final GridImageItem asset;
    private final ItemStyle style;
    private final int threshold;

    public m(GridImageItem gridImageItem, int i2, ItemStyle itemStyle) {
        this.asset = gridImageItem;
        this.threshold = i2;
        this.style = itemStyle;
    }

    public final GridImageItem a() {
        return this.asset;
    }

    public final ItemStyle b() {
        return this.style;
    }

    public final int c() {
        return this.threshold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.asset, mVar.asset) && this.threshold == mVar.threshold && Intrinsics.e(this.style, mVar.style);
    }

    public final int hashCode() {
        GridImageItem gridImageItem = this.asset;
        int iB = androidx.camera.camera2.internal.l.b(this.threshold, (gridImageItem == null ? 0 : gridImageItem.hashCode()) * 31, 31);
        ItemStyle itemStyle = this.style;
        return iB + (itemStyle != null ? itemStyle.hashCode() : 0);
    }

    public final String toString() {
        return "SmartFilterPMMConfigs(asset=" + this.asset + ", threshold=" + this.threshold + ", style=" + this.style + ")";
    }
}
