package in.swiggy.android.foodcartcommons.services;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.commonsFeature.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.interfaces.a f51336a;
    public final ICartService b;

    public e(in.swiggy.android.cartkit.interfaces.a aVar, ICartService iCartService) {
        aVar.getClass();
        iCartService.getClass();
        this.f51336a = aVar;
        this.b = iCartService;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService B(Restaurant restaurant) {
        return this.b;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        this.f51336a.e(menuItem, restaurant, str);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        this.f51336a.j(menuItem, restaurant, str);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final List k(MenuComboItem menuComboItem) {
        List comboItemsInCartForComboItem;
        menuComboItem.getClass();
        ICartService iCartService = this.b;
        in.swiggy.android.repositories.cart.interfaces.b bVar = iCartService instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartService : null;
        if (bVar != null && (comboItemsInCartForComboItem = bVar.getComboItemsInCartForComboItem(menuComboItem)) != null) {
            return comboItemsInCartForComboItem;
        }
        List listK = this.f51336a.k(menuComboItem);
        listK.getClass();
        return listK;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void l(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant, double d2) {
        menuItem.getClass();
        ICartService iCartService = this.b;
        in.swiggy.android.repositories.cart.interfaces.b bVar = iCartService instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartService : null;
        if (bVar == null) {
            this.f51336a.l(menuItem, i2, map, map2, str, restaurant, d2);
            return;
        }
        if (i2 > 0 && iCartService.getCart().a() <= 0 && restaurant != null) {
            iCartService.getCart().h(m0.d(restaurant));
        }
        bVar.updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
        this.f51336a.s();
        iCartService.save();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void o(MenuItemInCart menuItemInCart, String str, e0 e0Var, String str2, Restaurant restaurant) {
        this.f51336a.o(menuItemInCart, str, e0Var, str2, restaurant);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void q(MenuItem menuItem, Restaurant restaurant, e0 e0Var, boolean z, String str) {
        this.f51336a.q(menuItem, restaurant, e0Var, z, str);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService r() {
        return this.b;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void s() {
        this.f51336a.s();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void t(ComboItemInCart comboItemInCart, int i2) {
        ICartService iCartService = this.b;
        in.swiggy.android.repositories.cart.interfaces.b bVar = iCartService instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartService : null;
        if (bVar == null) {
            this.f51336a.t(comboItemInCart, i2);
        } else {
            bVar.updateComboItemInCart(comboItemInCart, i2);
            iCartService.save();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        menuComboItem.getClass();
        ICartService iCartService = this.b;
        in.swiggy.android.repositories.cart.interfaces.b bVar = iCartService instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartService : null;
        if (bVar == null) {
            this.f51336a.updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
        } else {
            bVar.updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
            iCartService.save();
        }
    }
}
