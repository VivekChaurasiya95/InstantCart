package in.swiggy.android.tejas.feature.restaurant.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/feature/restaurant/model/ActionType;", "", "<init>", "(Ljava/lang/String;I)V", "ACTION_TYPE_INVALID", "ACTION_TYPE_LOGIN", "ACTION_TYPE_PROCEED", "ACTION_TYPE_VOUCHER_CHECKOUT", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ActionType {
    ACTION_TYPE_INVALID,
    ACTION_TYPE_LOGIN,
    ACTION_TYPE_PROCEED,
    ACTION_TYPE_VOUCHER_CHECKOUT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
