package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import androidx.camera.camera2.internal.l;
import com.swiggy.presentation.food.v2.CategoryType;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final boolean allItemInStock;
    private final CategoryStyle categoryStyle;
    private final CategoryType categoryType;
    private final a digitalMenuItem;
    private FooterEntity footer;
    private final in.swiggy.android.tejas.feature.menu.header.model.d header;

    @NotNull
    private List<? extends ListingCardEntity<?>> itemList;
    private RestaurantEntity restaurant;
    private final boolean showOutsidePanel;
    private Integer visibleItemCount;

    @NotNull
    private final WidgetType widgetType;

    public /* synthetic */ c(in.swiggy.android.tejas.feature.menu.header.model.d dVar, ArrayList arrayList, FooterEntity footerEntity, Integer num, boolean z, boolean z2, CategoryStyle categoryStyle, a aVar, CategoryType categoryType, WidgetType widgetType, int i2) {
        this(dVar, arrayList, (i2 & 4) != 0 ? null : footerEntity, (i2 & 8) != 0 ? 0 : num, (RestaurantEntity) null, (i2 & 32) != 0 ? true : z, z2, categoryStyle, aVar, (i2 & 512) != 0 ? null : categoryType, widgetType);
    }

    public static c a(c cVar, in.swiggy.android.tejas.feature.menu.header.model.d dVar, List list, Integer num, a aVar, int i2) {
        if ((i2 & 1) != 0) {
            dVar = cVar.header;
        }
        in.swiggy.android.tejas.feature.menu.header.model.d dVar2 = dVar;
        FooterEntity footerEntity = (i2 & 4) != 0 ? cVar.footer : null;
        Integer num2 = (i2 & 8) != 0 ? cVar.visibleItemCount : num;
        RestaurantEntity restaurantEntity = cVar.restaurant;
        boolean z = cVar.allItemInStock;
        boolean z2 = cVar.showOutsidePanel;
        CategoryStyle categoryStyle = cVar.categoryStyle;
        a aVar2 = (i2 & 256) != 0 ? cVar.digitalMenuItem : aVar;
        CategoryType categoryType = (i2 & 512) != 0 ? cVar.categoryType : null;
        WidgetType widgetType = cVar.widgetType;
        cVar.getClass();
        list.getClass();
        widgetType.getClass();
        return new c(dVar2, list, footerEntity, num2, restaurantEntity, z, z2, categoryStyle, aVar2, categoryType, widgetType);
    }

    public final boolean b() {
        return this.allItemInStock;
    }

    public final CategoryStyle c() {
        return this.categoryStyle;
    }

    public final CategoryType d() {
        return this.categoryType;
    }

    public final a e() {
        return this.digitalMenuItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.header, cVar.header) && Intrinsics.e(this.itemList, cVar.itemList) && Intrinsics.e(this.footer, cVar.footer) && Intrinsics.e(this.visibleItemCount, cVar.visibleItemCount) && Intrinsics.e(this.restaurant, cVar.restaurant) && this.allItemInStock == cVar.allItemInStock && this.showOutsidePanel == cVar.showOutsidePanel && Intrinsics.e(this.categoryStyle, cVar.categoryStyle) && Intrinsics.e(this.digitalMenuItem, cVar.digitalMenuItem) && Intrinsics.e(this.categoryType, cVar.categoryType) && this.widgetType == cVar.widgetType;
    }

    public final FooterEntity f() {
        return this.footer;
    }

    public final in.swiggy.android.tejas.feature.menu.header.model.d g() {
        return this.header;
    }

    public final List h() {
        return this.itemList;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.menu.header.model.d dVar = this.header;
        int iD = l.d((dVar == null ? 0 : dVar.hashCode()) * 31, 31, this.itemList);
        FooterEntity footerEntity = this.footer;
        int iHashCode = (iD + (footerEntity == null ? 0 : footerEntity.hashCode())) * 31;
        Integer num = this.visibleItemCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        RestaurantEntity restaurantEntity = this.restaurant;
        int iC = w.c(w.c((iHashCode2 + (restaurantEntity == null ? 0 : restaurantEntity.hashCode())) * 31, 31, this.allItemInStock), 31, this.showOutsidePanel);
        CategoryStyle categoryStyle = this.categoryStyle;
        int iHashCode3 = (iC + (categoryStyle == null ? 0 : categoryStyle.hashCode())) * 31;
        a aVar = this.digitalMenuItem;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        CategoryType categoryType = this.categoryType;
        return this.widgetType.hashCode() + ((iHashCode4 + (categoryType != null ? categoryType.hashCode() : 0)) * 31);
    }

    public final RestaurantEntity i() {
        return this.restaurant;
    }

    public final boolean j() {
        return this.showOutsidePanel;
    }

    public final Integer k() {
        return this.visibleItemCount;
    }

    public final void l(RestaurantEntity restaurantEntity) {
        this.restaurant = restaurantEntity;
    }

    public final String toString() {
        return "MenuCategoryItem(header=" + this.header + ", itemList=" + this.itemList + ", footer=" + this.footer + ", visibleItemCount=" + this.visibleItemCount + ", restaurant=" + this.restaurant + ", allItemInStock=" + this.allItemInStock + ", showOutsidePanel=" + this.showOutsidePanel + ", categoryStyle=" + this.categoryStyle + ", digitalMenuItem=" + this.digitalMenuItem + ", categoryType=" + this.categoryType + ", widgetType=" + this.widgetType + ")";
    }

    public c(in.swiggy.android.tejas.feature.menu.header.model.d dVar, List list, FooterEntity footerEntity, Integer num, RestaurantEntity restaurantEntity, boolean z, boolean z2, CategoryStyle categoryStyle, a aVar, CategoryType categoryType, WidgetType widgetType) {
        widgetType.getClass();
        this.header = dVar;
        this.itemList = list;
        this.footer = footerEntity;
        this.visibleItemCount = num;
        this.restaurant = restaurantEntity;
        this.allItemInStock = z;
        this.showOutsidePanel = z2;
        this.categoryStyle = categoryStyle;
        this.digitalMenuItem = aVar;
        this.categoryType = categoryType;
        this.widgetType = widgetType;
    }
}
