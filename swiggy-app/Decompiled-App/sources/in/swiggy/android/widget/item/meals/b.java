package in.swiggy.android.widget.item.meals;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.dish.compose.factory.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MealEntity f74503a;
    public final in.swiggy.android.cartkit.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f74504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f74506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f74507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f74508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Restaurant f74509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f74510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f74511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MenuComboItem f74512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ICartService f74513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f74514m;
    public final ArrayList n;
    public final boolean o;
    public boolean p;
    public final Function0 q;
    public final Function0 r;

    /* JADX WARN: Code duplicated, block: B:57:0x0165  */
    public b(MealEntity mealEntity, in.swiggy.android.cartkit.interfaces.a aVar, io.reactivex.internal.disposables.a aVar2, boolean z, j jVar, boolean z2) {
        MenuComboItem menuComboItem;
        Restaurant restaurant;
        List<ListingMenuItem> items;
        String str;
        mealEntity.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f74503a = mealEntity;
        this.b = aVar;
        this.f74504c = aVar2;
        this.f74505d = z;
        this.f74506e = jVar;
        this.f74507f = z2;
        this.f74508g = z ? "add_button_default_large" : "add_button_default_small";
        Restaurant data = mealEntity.getRestaurant().getData();
        this.f74509h = data;
        this.f74510i = in.swiggy.android.widget.instamart.item.kit.marker.c.A(data.mId, mealEntity.getId());
        List<MenuItemV2Entity> dishes = mealEntity.getDishes();
        ArrayList arrayList = new ArrayList(b0.q(dishes, 10));
        Iterator<T> it = dishes.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemV2Entity) it.next()).getData().getMenuItem());
        }
        this.f74511j = arrayList;
        MealEntity mealEntity2 = this.f74503a;
        Object obj = null;
        boolean z3 = true;
        mealEntity2 = mealEntity2.getDishes().size() <= 1 ? null : mealEntity2;
        if (mealEntity2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = ((MenuItem) it2.next()).mName;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList2, ", ", null, null, null, 62);
            String id = mealEntity2.getId();
            ArrayList arrayList3 = this.f74511j;
            if (arrayList3 != null && arrayList3.isEmpty()) {
                str = MenuItem.VEG;
                break;
            }
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (!((MenuItem) it3.next()).mIsVeg) {
                        str = MenuItem.NON_VEG;
                        break;
                    }
                } else {
                    str = MenuItem.VEG;
                    break;
                }
            }
            String str3 = str;
            List<MenuItemV2Entity> dishes2 = mealEntity2.getDishes();
            ArrayList arrayList4 = new ArrayList(b0.q(dishes2, 10));
            Iterator<T> it4 = dishes2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((MenuItemV2Entity) it4.next()).getData());
            }
            menuComboItem = new MenuComboItem(strB0, id, str3, arrayList4, mealEntity2.getPrice(), mealEntity2.getFinalPrice(), null, null, null, 384, null);
            menuComboItem.setNewVegClassifier();
        } else {
            menuComboItem = null;
        }
        this.f74512k = menuComboItem;
        if (menuComboItem != null && (items = menuComboItem.getItems()) != null) {
            for (Object obj2 : items) {
                String str4 = ((ListingMenuItem) obj2).getRestaurant().mId;
                if (str4 != null && (!StringsKt.T(str4))) {
                    obj = obj2;
                    break;
                }
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) obj;
            restaurant = (listingMenuItem == null || (restaurant = listingMenuItem.getRestaurant()) == null) ? this.f74509h : restaurant;
        }
        this.f74513l = this.b.B(restaurant);
        this.f74514m = new ArrayList();
        this.n = new ArrayList();
        List<MenuItemV2Entity> dishes3 = this.f74503a.getDishes();
        if ((dishes3 instanceof Collection) && dishes3.isEmpty()) {
            z3 = false;
        } else {
            Iterator<T> it5 = dishes3.iterator();
            while (it5.hasNext()) {
                if (!((MenuItemV2Entity) it5.next()).getData().getMenuItem().mIsInStock) {
                }
            }
            z3 = false;
        }
        this.o = z3;
        this.q = new MealAddButtonSlotFactory$onIncrementClick$1(0, this, b.class, "incrementMeal", "incrementMeal$widget_item_meals()V", 0);
        this.r = new MealAddButtonSlotFactory$onDecrementClick$1(0, this, b.class, "decrementMeal", "decrementMeal$widget_item_meals()V", 0);
    }

    public final void a() {
        ICartService iCartService;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        if (this.o) {
            return;
        }
        ArrayList arrayList = this.f74511j;
        MenuComboItem menuComboItem = this.f74512k;
        if (menuComboItem == null && CollectionsKt.p0(arrayList) == null) {
            return;
        }
        this.f74506e.invoke(b() == 0 ? "click-meal-item-add" : "click-meal-item-increment");
        Restaurant restaurant = this.f74509h;
        in.swiggy.android.cartkit.interfaces.a aVar = this.b;
        if (menuComboItem != null) {
            aVar.d(menuComboItem, restaurant, MenuItem.NON_VEG);
        } else {
            MenuItem menuItem = (MenuItem) CollectionsKt.p0(arrayList);
            if (menuItem != null) {
                aVar.j(menuItem, restaurant, menuItem.r());
            }
        }
        if (this.f74507f && (cart = (iCartService = this.f74513l).getCart()) != null) {
            cart.c(this.f74510i);
            iCartService.save();
        }
    }

    public final int b() {
        ICartService iCartService = this.f74513l;
        MenuComboItem menuComboItem = this.f74512k;
        if (menuComboItem != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            cart.getClass();
            return cart.k(menuComboItem);
        }
        MenuItem menuItem = (MenuItem) CollectionsKt.p0(this.f74511j);
        if (menuItem == null) {
            return 0;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
        cart2.getClass();
        return cart2.c0(menuItem);
    }
}
