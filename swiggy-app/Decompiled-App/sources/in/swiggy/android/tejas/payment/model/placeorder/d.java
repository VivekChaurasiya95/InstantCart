package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/d;", "", "Lin/swiggy/android/tejas/payment/model/placeorder/c;", "paymentFallBack", "Lin/swiggy/android/tejas/payment/model/placeorder/c;", "f", "()Lin/swiggy/android/tejas/payment/model/placeorder/c;", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "order", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/a;", "dashOrders", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "orderFallback", "Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "e", "()Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "Lin/swiggy/android/tejas/payment/model/placeorder/b;", "invalidCouponResponseData", "Lin/swiggy/android/tejas/payment/model/placeorder/b;", "b", "()Lin/swiggy/android/tejas/payment/model/placeorder/b;", "Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "inventoryInsufficientResponseData", "Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "c", "()Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "", "retryDelayTime", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "setRetryDelayTime", "(Ljava/lang/Long;)V", "", "retryCount", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "setRetryCount", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("orders")
    private final List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> dashOrders;

    @SerializedName(alternate = {"invalidCouponResponse"}, value = "invalid_coupon_response")
    @NotNull
    private final b invalidCouponResponseData;

    @SerializedName(alternate = {"inventoryMessages"}, value = "inventory_messages")
    @NotNull
    private final InventoryInsufficientResponseData inventoryInsufficientResponseData;

    @SerializedName(alternate = {"orderData"}, value = "order_data")
    private final Order order;

    @SerializedName(alternate = {"orderInterruptionData"}, value = "order_interruption_data")
    private final OrderFallback orderFallback;

    @SerializedName(alternate = {"paymentFallbacks"}, value = "payment_fallbacks")
    private final c paymentFallBack;

    @SerializedName(alternate = {"retryCount"}, value = "retry_count")
    private Integer retryCount;

    @SerializedName(alternate = {"retryDelayTimeInMs"}, value = "retry_delay_time_in_ms")
    private Long retryDelayTime;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDashOrders() {
        return this.dashOrders;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getInvalidCouponResponseData() {
        return this.invalidCouponResponseData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final InventoryInsufficientResponseData getInventoryInsufficientResponseData() {
        return this.inventoryInsufficientResponseData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final OrderFallback getOrderFallback() {
        return this.orderFallback;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.paymentFallBack, dVar.paymentFallBack) && Intrinsics.e(this.order, dVar.order) && Intrinsics.e(this.dashOrders, dVar.dashOrders) && Intrinsics.e(this.orderFallback, dVar.orderFallback) && Intrinsics.e(this.invalidCouponResponseData, dVar.invalidCouponResponseData) && Intrinsics.e(this.inventoryInsufficientResponseData, dVar.inventoryInsufficientResponseData) && Intrinsics.e(this.retryDelayTime, dVar.retryDelayTime) && Intrinsics.e(this.retryCount, dVar.retryCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final c getPaymentFallBack() {
        return this.paymentFallBack;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getRetryCount() {
        return this.retryCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getRetryDelayTime() {
        return this.retryDelayTime;
    }

    public final int hashCode() {
        c cVar = this.paymentFallBack;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        Order order = this.order;
        int iHashCode2 = (iHashCode + (order == null ? 0 : order.hashCode())) * 31;
        List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> list = this.dashOrders;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        OrderFallback orderFallback = this.orderFallback;
        int iHashCode4 = (this.inventoryInsufficientResponseData.hashCode() + ((this.invalidCouponResponseData.hashCode() + ((iHashCode3 + (orderFallback == null ? 0 : orderFallback.hashCode())) * 31)) * 31)) * 31;
        Long l2 = this.retryDelayTime;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.retryCount;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PlaceAndConfirmOrderResponseData(paymentFallBack=" + this.paymentFallBack + ", order=" + this.order + ", dashOrders=" + this.dashOrders + ", orderFallback=" + this.orderFallback + ", invalidCouponResponseData=" + this.invalidCouponResponseData + ", inventoryInsufficientResponseData=" + this.inventoryInsufficientResponseData + ", retryDelayTime=" + this.retryDelayTime + ", retryCount=" + this.retryCount + ")";
    }
}
