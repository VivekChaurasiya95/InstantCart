package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final FavouriteItemStyle itemStyle;
    private final GridLayout layout;
    private final boolean supportEvenItemsOnly;

    public b(GridLayout gridLayout, FavouriteItemStyle favouriteItemStyle, boolean z) {
        this.layout = gridLayout;
        this.itemStyle = favouriteItemStyle;
        this.supportEvenItemsOnly = z;
    }

    public final FavouriteItemStyle a() {
        return this.itemStyle;
    }

    public final GridLayout b() {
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
        return Intrinsics.e(this.layout, bVar.layout) && Intrinsics.e(this.itemStyle, bVar.itemStyle) && this.supportEvenItemsOnly == bVar.supportEvenItemsOnly;
    }

    public final int hashCode() {
        GridLayout gridLayout = this.layout;
        int iHashCode = (gridLayout == null ? 0 : gridLayout.hashCode()) * 31;
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        return Boolean.hashCode(this.supportEvenItemsOnly) + ((iHashCode + (favouriteItemStyle != null ? favouriteItemStyle.hashCode() : 0)) * 31);
    }

    public final String toString() {
        GridLayout gridLayout = this.layout;
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        boolean z = this.supportEvenItemsOnly;
        StringBuilder sb = new StringBuilder("HalfCardGridStyle(layout=");
        sb.append(gridLayout);
        sb.append(", itemStyle=");
        sb.append(favouriteItemStyle);
        sb.append(", supportEvenItemsOnly=");
        return w.q(sb, z, ")");
    }
}
