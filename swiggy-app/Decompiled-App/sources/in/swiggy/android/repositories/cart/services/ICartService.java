package in.swiggy.android.repositories.cart.services;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.order.Order;

/* JADX INFO: loaded from: classes.dex */
public interface ICartService {
    void flushMenuItemSubscriptions();

    in.swiggy.android.repositories.cart.interfaces.cart.a getCart();

    CartType getCartType();

    ObservableBoolean getCustomizationSheetDismissCallback();

    in.swiggy.android.repositories.cart.interfaces.cart.b getDineoutCart();

    in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart();

    Boolean getIsFromReorder();

    String getSuperInfoText();

    String getSuperInterText();

    void removeOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar);

    /* synthetic */ void removeOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar);

    void removeOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar);

    void reorderFromPreviousOrder(Order order);

    void reorderFromReorderItem(in.swiggy.android.tejas.commons.oldapi.models.reorder.a aVar);

    void save();

    void saveDineoutCart();

    void saveIMCart();

    void setOnCartChangedListener(in.swiggy.android.repositories.cart.interfaces.a aVar);

    /* synthetic */ void setOnDineoutCartChangedListener(in.swiggy.android.repositories.cart.interfaces.d dVar);

    void setOnIMCartChangedListener(in.swiggy.android.repositories.cart.interfaces.e eVar);

    void setSuperInfoText(String str);

    void setSuperInterText(String str);

    io.reactivex.d<CartType> subscribeCartSwitch();

    io.reactivex.d subscribeComboItemChanged(String str);

    /* synthetic */ io.reactivex.d subscribeDineoutItemChanged(String str);

    /* synthetic */ io.reactivex.d subscribeFirstItemAdded();

    /* synthetic */ io.reactivex.d subscribeInstamartItemChanged(String str);

    /* synthetic */ io.reactivex.d subscribeMenuItemChanged(String str);

    /* synthetic */ io.reactivex.d subscribeToCartItemChanged();

    /* synthetic */ io.reactivex.d subscribeToCurrentItem();

    io.reactivex.processors.c subscribeToFlushCart();

    in.swiggy.android.repositories.cart.interfaces.cart.a switchCart(CartType cartType);

    in.swiggy.android.repositories.cart.interfaces.cart.a switchToPreviousCart();

    void wipe();

    void wipeDineoutCart();

    void wipeIMCart();
}
