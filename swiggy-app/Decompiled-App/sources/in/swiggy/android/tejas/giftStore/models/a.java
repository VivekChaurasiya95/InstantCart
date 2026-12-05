package in.swiggy.android.tejas.giftStore.models;

import com.swiggy.presentation.food.v2.ThemeType;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {
    private final String collectionId;
    private final b itemGradient;
    private Integer itemVerticalPosition;

    @NotNull
    private final List<ProductCardWidgetDataModel> items;
    private final FavouriteItemStyle style;

    @NotNull
    private final ThemeType themeType;

    @NotNull
    private final ProductCardViewType viewType;

    public a(ArrayList arrayList, String str, FavouriteItemStyle favouriteItemStyle, ProductCardViewType productCardViewType, ThemeType themeType, b bVar) {
        productCardViewType.getClass();
        themeType.getClass();
        this.items = arrayList;
        this.collectionId = str;
        this.style = favouriteItemStyle;
        this.viewType = productCardViewType;
        this.themeType = themeType;
        this.itemGradient = bVar;
    }

    public final b a() {
        return this.itemGradient;
    }

    public final Integer b() {
        return this.itemVerticalPosition;
    }

    public final ThemeType c() {
        return this.themeType;
    }

    public final ProductCardViewType d() {
        return this.viewType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.collectionId, aVar.collectionId) && Intrinsics.e(this.style, aVar.style) && this.viewType == aVar.viewType && Intrinsics.e(this.themeType, aVar.themeType) && Intrinsics.e(this.itemGradient, aVar.itemGradient);
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.items.size();
    }

    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        String str = this.collectionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FavouriteItemStyle favouriteItemStyle = this.style;
        int iHashCode3 = (this.themeType.hashCode() + ((this.viewType.hashCode() + ((iHashCode2 + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31)) * 31)) * 31;
        b bVar = this.itemGradient;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        List<ProductCardWidgetDataModel> list = this.items;
        String str = this.collectionId;
        FavouriteItemStyle favouriteItemStyle = this.style;
        ProductCardViewType productCardViewType = this.viewType;
        ThemeType themeType = this.themeType;
        b bVar = this.itemGradient;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("GridProductCardWidgetSection(items=", ", collectionId=", str, list, ", style=");
        sbK.append(favouriteItemStyle);
        sbK.append(", viewType=");
        sbK.append(productCardViewType);
        sbK.append(", themeType=");
        sbK.append(themeType);
        sbK.append(", itemGradient=");
        sbK.append(bVar);
        sbK.append(")");
        return sbK.toString();
    }
}
