package in.swiggy.android.tejas.feature.home.grid.model.restaurants;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final String collectionId;
    private final ExploreEntity exploreEntity;
    private final FavouriteItemStyle favouriteItemStyle;

    @NotNull
    private final List<RestaurantEntity> info;

    @NotNull
    private final String theme;

    public a(ArrayList arrayList, String str, String str2, FavouriteItemStyle favouriteItemStyle, ExploreEntity exploreEntity) {
        str.getClass();
        str2.getClass();
        this.info = arrayList;
        this.theme = str;
        this.collectionId = str2;
        this.favouriteItemStyle = favouriteItemStyle;
        this.exploreEntity = exploreEntity;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final FavouriteItemStyle getFavouriteItemStyle() {
        return this.favouriteItemStyle;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }

    public final String getTheme() {
        return this.theme;
    }
}
