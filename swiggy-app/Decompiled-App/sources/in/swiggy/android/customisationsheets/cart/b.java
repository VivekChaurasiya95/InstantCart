package in.swiggy.android.customisationsheets.cart;

import androidx.compose.runtime.composer.gapbuffer.changelist.m0;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.repositories.cart.interfaces.d;
import in.swiggy.android.repositories.cart.interfaces.e;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.processors.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ICartService, in.swiggy.android.repositories.cart.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f39210a;
    public final transient HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient c f39211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f39212d;

    public b() {
        a aVar = new a();
        this.f39210a = aVar;
        this.b = new HashMap();
        this.f39211c = new c();
        this.f39212d = new ObservableBoolean(false);
        a0 a0VarI = aVar.f39209d.j().i(io.reactivex.android.schedulers.b.a());
        in.swiggy.android.analytics.firebase.a aVar2 = new in.swiggy.android.analytics.firebase.a(this, 1);
        a0VarI.a(aVar2);
        new m0(16).a(aVar2);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decreaseQuantityForComboItem(MenuComboItem menuComboItem) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItem(MenuItem menuItem) {
        menuItem.getClass();
        this.f39210a.r0(menuItem);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        this.f39210a.decrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void flushMenuItemSubscriptions() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a getCart() {
        return this.f39210a;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final CartType getCartType() {
        return CartType.REGULAR;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final List getComboItemsInCartForComboItem(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        a aVar = this.f39210a;
        aVar.getClass();
        menuComboItem.getClass();
        ArrayList arrayList = new ArrayList();
        if (aVar.v0(menuComboItem)) {
            Object obj = aVar.b.get(menuComboItem.getId());
            obj.getClass();
            for (Object obj2 : ((HashMap) obj).values()) {
                obj2.getClass();
                arrayList.add((ComboItemInCart) obj2);
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final ObservableBoolean getCustomizationSheetDismissCallback() {
        return this.f39212d;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.b getDineoutCart() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final Boolean getIsFromReorder() {
        return Boolean.FALSE;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final String getSuperInfoText() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final String getSuperInterText() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void increaseQuantityForComboItem(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        this.f39210a.x0(null, menuComboItem, 1);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItem(MenuItem menuItem) {
        menuItem.getClass();
        a aVar = this.f39210a;
        aVar.getClass();
        if (aVar.J(menuItem)) {
            aVar.y0(menuItem, aVar.c0(menuItem) + 1);
        } else {
            aVar.y0(menuItem, 1);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        this.f39210a.incrementQuantityForMenuItemFromCart(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnDineoutCartChangedListener(d dVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void removeOnIMCartChangedListener(e eVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void reorderFromPreviousOrder(Order order) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void reorderFromReorderItem(in.swiggy.android.tejas.commons.oldapi.models.reorder.a aVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void save() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void saveDineoutCart() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void saveIMCart() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnDineoutCartChangedListener(d dVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setOnIMCartChangedListener(e eVar) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setSuperInfoText(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void setSuperInterText(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeCartSwitch() {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeComboItemChanged(String str) {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeDineoutItemChanged(String str) {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeFirstItemAdded() {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeInstamartItemChanged(String str) {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeMenuItemChanged(String str) {
        str.getClass();
        HashMap map = this.b;
        if (!map.containsKey(str)) {
            map.put(str, new c());
        }
        Object obj = map.get(str);
        obj.getClass();
        return (io.reactivex.d) obj;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeToCartItemChanged() {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final io.reactivex.d subscribeToCurrentItem() {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final c subscribeToFlushCart() {
        return new c();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a switchCart(CartType cartType) {
        return this.f39210a;
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final in.swiggy.android.repositories.cart.interfaces.cart.a switchToPreviousCart() {
        return this.f39210a;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        menuComboItem.getClass();
        this.f39210a.x0(comboItemInCart, menuComboItem, i2);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateComboItemInCart(ComboItemInCart comboItemInCart, int i2) {
        comboItemInCart.getClass();
        a aVar = this.f39210a;
        aVar.getClass();
        comboItemInCart.getClass();
        comboItemInCart.k(i2);
        LinkedHashMap linkedHashMap = aVar.b;
        if (i2 <= 0) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) linkedHashMap.get(comboItemInCart.getComboId());
            if (linkedHashMap2 != null) {
            }
            if ((linkedHashMap2 != null ? linkedHashMap2.size() : 0) <= 0) {
                linkedHashMap.remove(comboItemInCart.getComboId());
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) linkedHashMap.get(comboItemInCart.getComboId());
        if (linkedHashMap3 == null) {
            linkedHashMap3 = new LinkedHashMap();
        }
        if (!linkedHashMap3.containsKey(comboItemInCart.a())) {
            comboItemInCart.k(i2);
            linkedHashMap3.put(comboItemInCart.a(), comboItemInCart);
            linkedHashMap.put(comboItemInCart.getComboId(), linkedHashMap3);
        } else {
            ComboItemInCart comboItemInCart2 = (ComboItemInCart) linkedHashMap3.get(comboItemInCart.a());
            if (comboItemInCart2 != null) {
                comboItemInCart2.k(i2);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2) {
        menuItem.getClass();
        this.f39210a.z0(menuItem, i2, map, map2, str, d2, false);
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipe() {
        a aVar = this.f39210a;
        aVar.u0().clear();
        aVar.f39207a.clear();
        aVar.b.clear();
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipeDineoutCart() {
    }

    @Override // in.swiggy.android.repositories.cart.services.ICartService
    public final void wipeIMCart() {
    }
}
