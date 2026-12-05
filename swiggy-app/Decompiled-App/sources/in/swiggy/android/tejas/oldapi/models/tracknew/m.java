package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R*\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001c\u00101\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R(\u00106\u001a\b\u0012\u0004\u0012\u0002050$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010'\u001a\u0004\b7\u0010)\"\u0004\b8\u0010+R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/m;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/l;", PaymentConstants.ORDER_DETAILS_CAMEL, "Lin/swiggy/android/tejas/oldapi/models/tracknew/l;", "getOrderDetails", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/l;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/h;", Destination.TYPE_CUSTOMER, "Lin/swiggy/android/tejas/oldapi/models/tracknew/h;", "getCustomer", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/h;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/e;", "outletDetails", "Lin/swiggy/android/tejas/oldapi/models/tracknew/e;", "getOutletDetails", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/e;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/c;", "deliveryDetails", "Lin/swiggy/android/tejas/oldapi/models/tracknew/c;", "getDeliveryDetails", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/c;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/o;", "orderStatus", "Lin/swiggy/android/tejas/oldapi/models/tracknew/o;", "getOrderStatus", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/o;", "setOrderStatus", "(Lin/swiggy/android/tejas/oldapi/models/tracknew/o;)V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/g;", CLConstants.INPUT_CONFIGURATION, "Lin/swiggy/android/tejas/oldapi/models/tracknew/g;", "getConfiguration", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/g;", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/NextBasedAction;", "nextBasedActions", "Ljava/util/List;", "getNextBasedActions", "()Ljava/util/List;", "setNextBasedActions", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/Counters;", "counters", "getCounters", "setCounters", "Lin/swiggy/android/tejas/oldapi/models/tracknew/q;", "ratingData", "Lin/swiggy/android/tejas/oldapi/models/tracknew/q;", "getRatingData", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/q;", "", "orderedStateIds", "getOrderedStateIds", "setOrderedStateIds", "Lin/swiggy/android/tejas/oldapi/models/tracknew/d;", "highlightedState", "Lin/swiggy/android/tejas/oldapi/models/tracknew/d;", "getHighlightedState", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/d;", "setHighlightedState", "(Lin/swiggy/android/tejas/oldapi/models/tracknew/d;)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class m {

    @NotNull
    public static final String OUTLET_MESSAGE_HELP = "self_delivery_confirmation";

    @SerializedName(CLConstants.INPUT_CONFIGURATION)
    private final g configuration;

    @SerializedName("counters")
    private List<Counters> counters;

    @SerializedName(Destination.TYPE_CUSTOMER)
    private final h customer;

    @SerializedName("delivery_details")
    private final c deliveryDetails;
    private transient d highlightedState;

    @SerializedName("next_based_actions")
    private List<NextBasedAction> nextBasedActions;

    @SerializedName("order_details")
    private final l orderDetails;

    @SerializedName(o.ORDER_STATE_MESSAGE_KEY)
    private o orderStatus;

    @NotNull
    private transient List<Long> orderedStateIds = new ArrayList();

    @SerializedName("outlet_details")
    private final e outletDetails;

    @SerializedName("rating_data")
    private final q ratingData;
    private static final String TAG = m.class.getSimpleName();

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
