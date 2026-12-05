package in.swiggy.android.dodigitalmenu.dagger;

import android.content.SharedPreferences;
import in.swiggy.android.docart.cart.d;
import in.swiggy.android.repositories.cart.b;
import in.swiggy.android.repositories.cart.services.CartIOService;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.IMCartIOService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends CartService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f45895a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CartIOService cartIOService, IMCartIOService iMCartIOService, b bVar, SharedPreferences sharedPreferences, d dVar) {
        super(cartIOService, iMCartIOService, bVar, sharedPreferences);
        this.f45895a = dVar;
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItem(MenuItem menuItem) {
        menuItem.getClass();
        this.f45895a.decrementQuantityForMenuItem(menuItem);
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        menuItemInCart.getClass();
        this.f45895a.decrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItem(MenuItem menuItem) {
        menuItem.getClass();
        this.f45895a.incrementQuantityForMenuItem(menuItem);
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        menuItemInCart.getClass();
        this.f45895a.incrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.services.ICartService
    public final void save() {
        this.f45895a.h();
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService
    public final void saveDefaultCart() {
        this.f45895a.h();
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService
    public final void updateCartWithMenuItem(MenuItem menuItem, int i2) {
        menuItem.getClass();
        d dVar = this.f45895a;
        if (dVar.c()) {
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.x(i2);
            dVar.j(menuItemInCart);
            dVar.k();
            dVar.h();
        }
    }

    @Override // in.swiggy.android.repositories.cart.services.CartService, in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2) {
        menuItem.getClass();
        this.f45895a.updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
    }
}
