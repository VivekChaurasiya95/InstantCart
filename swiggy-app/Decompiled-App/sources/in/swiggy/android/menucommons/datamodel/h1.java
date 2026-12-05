package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RestaurantEntity f56064a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f56065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f56066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f56067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f56068f;

    public final Restaurant a() {
        RestaurantEntity restaurantEntity = this.f56064a;
        if (restaurantEntity != null) {
            return restaurantEntity.getData();
        }
        return null;
    }

    public final void b(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        RestaurantEntity restaurantEntity = this.f56064a;
        if ((restaurantEntity != null ? restaurantEntity.getData() : null) == null) {
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            Iterator it = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h().iterator();
            while (it.hasNext()) {
                d((ListingCardEntity) it.next());
            }
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            Iterator it2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b().h().iterator();
            while (it2.hasNext()) {
                d((ListingCardEntity) it2.next());
            }
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
            Iterator it3 = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity).a().a().iterator();
            while (it3.hasNext()) {
                MenuItemV2Entity menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it3.next()).c();
                if (menuItemV2EntityC != null) {
                    d(menuItemV2EntityC);
                }
            }
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
            Iterator it4 = ((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity).d().iterator();
            while (it4.hasNext()) {
                d((ListingCardEntity) it4.next());
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            Iterator it5 = ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a().iterator();
            while (it5.hasNext()) {
                d((MenuItemV2Entity) it5.next());
            }
        } else if (listingCardEntity instanceof GridEntity) {
            c((GridEntity) listingCardEntity);
        } else {
            d(listingCardEntity);
        }
    }

    public final void c(GridEntity gridEntity) {
        Restaurant data;
        if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
            GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
            widgetItem.getClass();
            for (in.swiggy.android.tejas.commons.feature.dishfirst.a aVar : ((GridDishFirstSection) widgetItem).getItems()) {
                RestaurantEntity restaurantEntity = this.f56064a;
                if (restaurantEntity != null && (data = restaurantEntity.getData()) != null) {
                    aVar.getMenuItem().setRestaurant(data);
                }
            }
        }
    }

    public final void d(ListingCardEntity listingCardEntity) {
        Restaurant data;
        Restaurant data2;
        if (listingCardEntity instanceof MenuItemV2Entity) {
            RestaurantEntity restaurantEntity = this.f56064a;
            if (restaurantEntity == null || (data2 = restaurantEntity.getData()) == null) {
                return;
            }
            ((MenuItemV2Entity) listingCardEntity).getData().setRestaurant(data2);
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            Iterator it = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f().iterator();
            while (it.hasNext()) {
                d((ListingCardEntity) it.next());
            }
        } else {
            if (!(listingCardEntity instanceof MenuComboEntity)) {
                if (listingCardEntity instanceof GridEntity) {
                    c((GridEntity) listingCardEntity);
                    return;
                }
                return;
            }
            RestaurantEntity restaurantEntity2 = this.f56064a;
            if (restaurantEntity2 == null || (data = restaurantEntity2.getData()) == null) {
                return;
            }
            Iterator<T> it2 = ((MenuComboEntity) listingCardEntity).getData().getItems().iterator();
            while (it2.hasNext()) {
                ((ListingMenuItem) it2.next()).setRestaurant(data);
            }
        }
    }
}
