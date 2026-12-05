package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.oldapi.models.enums.OrderType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087D¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/l;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/enums/OrderType;", "orderType", "Lin/swiggy/android/tejas/oldapi/models/enums/OrderType;", "getOrderType", "()Lin/swiggy/android/tejas/oldapi/models/enums/OrderType;", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "", "orderTotal", "D", "getOrderTotal", "()D", "", "orderItemsCount", "I", "getOrderItemsCount", "()I", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/d;", "orderStateSequence", "Ljava/util/List;", "getOrderStateSequence", "()Ljava/util/List;", "", "isSwiggyAssured", "Z", "()Z", "", "orderTime", "Ljava/lang/Long;", "getOrderTime", "()Ljava/lang/Long;", "activeOrderStateSequence", "Lin/swiggy/android/tejas/oldapi/models/tracknew/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class l {
    private d activeOrderStateSequence;

    @SerializedName("is_swiggy_assured")
    private final boolean isSwiggyAssured;

    @SerializedName("order_id")
    private final String orderId;

    @SerializedName("order_items_count")
    private final int orderItemsCount;

    @SerializedName("order_time")
    private final Long orderTime;

    @SerializedName("order_total")
    private final double orderTotal;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    @NotNull
    private final OrderType orderType = OrderType.REGULAR;

    @SerializedName("order_state_sequence")
    @NotNull
    private final List<d> orderStateSequence = new ArrayList();

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
