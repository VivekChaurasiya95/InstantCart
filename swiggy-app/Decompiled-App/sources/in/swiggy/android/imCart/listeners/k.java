package in.swiggy.android.imCart.listeners;

import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends a {
    int A3(String str, ItemType itemType);

    List B0(String str);

    int W1(String str, String str2, ItemType itemType);

    Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda);

    e0 getCart();

    default void j3(String str) {
    }

    Object s3(Set set, kotlin.coroutines.d dVar);
}
