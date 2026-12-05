package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.enums.OrderState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/o;", "", "<init>", "()V", "", "orderState", "Ljava/lang/String;", "getOrderState", "()Ljava/lang/String;", "setOrderState", "(Ljava/lang/String;)V", "", "orderStateId", "Ljava/lang/Long;", "getOrderStateId", "()Ljava/lang/Long;", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/TrackMessage;", "messages", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/i;", "eta", "Lin/swiggy/android/tejas/oldapi/models/tracknew/i;", "getEta", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/i;", "Lin/swiggy/android/tejas/oldapi/models/enums/OrderState;", "hiddenState", "Lin/swiggy/android/tejas/oldapi/models/enums/OrderState;", "getHiddenState", "()Lin/swiggy/android/tejas/oldapi/models/enums/OrderState;", "icon", "getIcon", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class o {

    @NotNull
    public static final String ANOMALY_MESSAGE = "anomaly_message";

    @NotNull
    public static final String DELAY_MESSAGE_KEY = "delay_message";

    @NotNull
    public static final String ORDER_STATE_MESSAGE_KEY = "order_status";

    @NotNull
    public static final String STAFF_SAFETY_MESSAGE = "de_temp_message";

    @NotNull
    public static final String TY_HEADER = "thank_you_heading";

    @NotNull
    public static final String TY_SHARE_TXT = "thank_you_shareable_text";

    @NotNull
    public static final String TY_TXT = "thank_you_text";

    @NotNull
    public static final String WARNING_MESSAGE = "warning_message";

    @SerializedName("eta")
    private final i eta;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("order_state")
    private String orderState;

    @SerializedName("order_state_id")
    private final Long orderStateId;

    @SerializedName("messages")
    @NotNull
    private final List<TrackMessage> messages = new ArrayList();

    @SerializedName("hidden_state")
    @NotNull
    private final OrderState hiddenState = OrderState.PROCESSING;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
