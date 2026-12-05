package in.swiggy.android.repositories.cart.interfaces;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void decreaseQuantityForComboItem(MenuComboItem menuComboItem);

    void decrementQuantityForMenuItem(MenuItem menuItem);

    void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart);

    List getComboItemsInCartForComboItem(MenuComboItem menuComboItem);

    void increaseQuantityForComboItem(MenuComboItem menuComboItem);

    void incrementQuantityForMenuItem(MenuItem menuItem);

    void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart);

    void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2);

    void updateComboItemInCart(ComboItemInCart comboItemInCart, int i2);

    void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2);
}
