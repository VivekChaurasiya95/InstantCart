package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/b;", "", "<init>", "()V", "", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "orderSubscriptions", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "orderType", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"orderSubscription"}, value = "order_subscriptions")
    private final List<a> orderSubscriptions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(alternate = {"orderType"}, value = DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private final String orderType;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOrderSubscriptions() {
        return this.orderSubscriptions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }
}
