package in.swiggy.android.commonsFeature.interfaces;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.customisationsheets.sheets.ui.f;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void A(MenuItem menuItem, Restaurant restaurant, String str, e0 e0Var);

    default ICartService B(Restaurant restaurant) {
        return r();
    }

    void b(List list);

    void d(MenuComboItem menuComboItem, Restaurant restaurant, String str);

    void e(MenuItem menuItem, Restaurant restaurant, String str);

    default void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        j(menuItem, restaurant, MenuItem.NON_VEG);
    }

    void g(MenuComboItem menuComboItem, Restaurant restaurant, String str);

    default void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        e(menuItem, restaurant, MenuItem.NON_VEG);
    }

    void j(MenuItem menuItem, Restaurant restaurant, String str);

    List k(MenuComboItem menuComboItem);

    void l(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant, double d2);

    void m(String str);

    void n(MenuItemInCart menuItemInCart, e0 e0Var, String str, Restaurant restaurant);

    void o(MenuItemInCart menuItemInCart, String str, e0 e0Var, String str2, Restaurant restaurant);

    void p(String str);

    void q(MenuItem menuItem, Restaurant restaurant, e0 e0Var, boolean z, String str);

    ICartService r();

    void s();

    void t(ComboItemInCart comboItemInCart, int i2);

    void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2);

    void v(Boolean bool, MenuItem menuItem, Restaurant restaurant);

    void x(MenuItem menuItem, Restaurant restaurant, String str, String str2, f fVar);

    void z(MenuItemInCart menuItemInCart, Restaurant restaurant, e0 e0Var);
}
