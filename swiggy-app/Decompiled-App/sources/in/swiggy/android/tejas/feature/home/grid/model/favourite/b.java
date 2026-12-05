package in.swiggy.android.tejas.feature.home.grid.model.favourite;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends GridWidgetItem {

    @NotNull
    private final String collectionId;
    private String collectionPageId;
    private String collectionTags;
    private final ExploreEntity exploreEntity;
    private final FavouriteItemStyle favouriteItemStyle;

    @NotNull
    private final List<RestaurantEntity> info;
    private transient a restaurantPosition;

    @NotNull
    private final String theme;

    @NotNull
    private final WidgetType widgetType;

    public b(ArrayList arrayList, String str, String str2, WidgetType widgetType, FavouriteItemStyle favouriteItemStyle, ExploreEntity exploreEntity) {
        str.getClass();
        str2.getClass();
        widgetType.getClass();
        this.info = arrayList;
        this.theme = str;
        this.collectionId = str2;
        this.widgetType = widgetType;
        this.favouriteItemStyle = favouriteItemStyle;
        this.exploreEntity = exploreEntity;
        this.collectionTags = null;
        this.collectionPageId = null;
    }

    public final String a() {
        return this.collectionPageId;
    }

    public final String b() {
        return this.collectionTags;
    }

    public final ExploreEntity c() {
        return this.exploreEntity;
    }

    public final a d() {
        return this.restaurantPosition;
    }

    public final void e(String str) {
        this.collectionPageId = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.info, bVar.info) && Intrinsics.e(this.theme, bVar.theme) && Intrinsics.e(this.collectionId, bVar.collectionId) && this.widgetType == bVar.widgetType && Intrinsics.e(this.favouriteItemStyle, bVar.favouriteItemStyle) && Intrinsics.e(this.exploreEntity, bVar.exploreEntity) && Intrinsics.e(this.collectionTags, bVar.collectionTags) && Intrinsics.e(this.collectionPageId, bVar.collectionPageId);
    }

    public final void f(String str) {
        this.collectionTags = str;
    }

    public final void g(a aVar) {
        this.restaurantPosition = aVar;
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

    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public final int hashCode() {
        int iHashCode = (this.widgetType.hashCode() + w.b(w.b(this.info.hashCode() * 31, 31, this.theme), 31, this.collectionId)) * 31;
        FavouriteItemStyle favouriteItemStyle = this.favouriteItemStyle;
        int iHashCode2 = (iHashCode + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31;
        ExploreEntity exploreEntity = this.exploreEntity;
        int iHashCode3 = (iHashCode2 + (exploreEntity == null ? 0 : exploreEntity.hashCode())) * 31;
        String str = this.collectionTags;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collectionPageId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        List<RestaurantEntity> list = this.info;
        String str = this.theme;
        String str2 = this.collectionId;
        WidgetType widgetType = this.widgetType;
        FavouriteItemStyle favouriteItemStyle = this.favouriteItemStyle;
        ExploreEntity exploreEntity = this.exploreEntity;
        String str3 = this.collectionTags;
        String str4 = this.collectionPageId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("GridFavouriteSection(info=", ", theme=", str, list, ", collectionId=");
        sbK.append(str2);
        sbK.append(", widgetType=");
        sbK.append(widgetType);
        sbK.append(", favouriteItemStyle=");
        sbK.append(favouriteItemStyle);
        sbK.append(", exploreEntity=");
        sbK.append(exploreEntity);
        sbK.append(", collectionTags=");
        return l.w(sbK, str3, ", collectionPageId=", str4, ")");
    }
}
