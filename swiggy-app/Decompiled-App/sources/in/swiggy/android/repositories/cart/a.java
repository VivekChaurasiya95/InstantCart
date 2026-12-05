package in.swiggy.android.repositories.cart;

import in.swiggy.android.tejas.oldapi.models.cart.CartType;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    in.swiggy.android.repositories.cart.interfaces.cart.a getCart(CartType cartType);

    void save(CartType cartType);

    void wipe(CartType cartType);
}
