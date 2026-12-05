package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/q;", "", "<init>", "()V", "", "cardMessage", "Ljava/lang/String;", "getCardMessage", "()Ljava/lang/String;", "deliveryTime", "getDeliveryTime", "orderStatus", "getOrderStatus", "rateDeliveryText", "getRateDeliveryText", "Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "nbaMetaData", "Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "getNbaMetaData", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/NbaMetaData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class q {

    @SerializedName("card_message")
    private final String cardMessage;

    @SerializedName("delivery_time")
    private final String deliveryTime;

    @SerializedName("metadata")
    private final NbaMetaData nbaMetaData;

    @SerializedName(o.ORDER_STATE_MESSAGE_KEY)
    private final String orderStatus;

    @SerializedName("rate_delivery")
    private final String rateDeliveryText;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
