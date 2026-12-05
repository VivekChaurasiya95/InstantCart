package in.swiggy.android.repositories.cart.interfaces;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"in/swiggy/android/repositories/cart/interfaces/ICartValidator$CartValidationFailType", "", "Lin/swiggy/android/repositories/cart/interfaces/ICartValidator$CartValidationFailType;", "<init>", "(Ljava/lang/String;I)V", "CART_VOLUME_EXCEEDED", "CART_WEIGHT_EXCEEDED", "CART_LEVEL_QUANTITY_EXCEEDED", "ITEM_LEVEL_QUANTITY_EXCEEDED", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ICartValidator$CartValidationFailType {
    CART_VOLUME_EXCEEDED,
    CART_WEIGHT_EXCEEDED,
    CART_LEVEL_QUANTITY_EXCEEDED,
    ITEM_LEVEL_QUANTITY_EXCEEDED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
