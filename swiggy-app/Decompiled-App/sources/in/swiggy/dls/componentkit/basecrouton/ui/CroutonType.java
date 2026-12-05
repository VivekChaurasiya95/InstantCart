package in.swiggy.dls.componentkit.basecrouton.ui;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/dls/componentkit/basecrouton/ui/CroutonType;", "", "<init>", "(Ljava/lang/String;I)V", "FOOD_CART", "FOOD_RATING", "REFUND", "PAYMENT", "GROUP_ORDER", "BAD_FOOD_ORDER", "DO_PAYMENT_SUCCESS", "MRO_MULTI_CART_CROUTON", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CroutonType {
    FOOD_CART,
    FOOD_RATING,
    REFUND,
    PAYMENT,
    GROUP_ORDER,
    BAD_FOOD_ORDER,
    DO_PAYMENT_SUCCESS,
    MRO_MULTI_CART_CROUTON;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
