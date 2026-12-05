package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/s0;", "", "<init>", "()V", "", "showSubscriptionNudge", "Ljava/lang/Boolean;", "getShowSubscriptionNudge", "()Ljava/lang/Boolean;", "", "subscriptionNudgeMessage", "Ljava/lang/String;", "getSubscriptionNudgeMessage", "()Ljava/lang/String;", "subscriptionNudgeTitle", "getSubscriptionNudgeTitle", "subscriptionNudgeSubTitle", "getSubscriptionNudgeSubTitle", "subscriptionNudgeCTA", "getSubscriptionNudgeCTA", "Lin/swiggy/android/tejas/oldapi/models/cart/t0;", "superPlanWidget", "Lin/swiggy/android/tejas/oldapi/models/cart/t0;", "getSuperPlanWidget", "()Lin/swiggy/android/tejas/oldapi/models/cart/t0;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class s0 {

    @SerializedName("show_subscription_nudge")
    private final Boolean showSubscriptionNudge;

    @SerializedName("subscription_nudge_cta")
    private final String subscriptionNudgeCTA;

    @SerializedName("subscription_nudge_message")
    private final String subscriptionNudgeMessage;

    @SerializedName("subscription_nudge_subtitle")
    private final String subscriptionNudgeSubTitle;

    @SerializedName("subscription_nudge_title")
    private final String subscriptionNudgeTitle;

    @SerializedName("subscription_card")
    private final t0 superPlanWidget;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
