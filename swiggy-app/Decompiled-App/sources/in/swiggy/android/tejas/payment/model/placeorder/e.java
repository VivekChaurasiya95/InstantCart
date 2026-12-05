package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/e;", "", "Lin/swiggy/android/tejas/payment/model/placeorder/PaymentBottomSheetDataModel;", "paymentFallBack", "Lin/swiggy/android/tejas/payment/model/placeorder/PaymentBottomSheetDataModel;", "getPaymentFallBack", "()Lin/swiggy/android/tejas/payment/model/placeorder/PaymentBottomSheetDataModel;", "setPaymentFallBack", "(Lin/swiggy/android/tejas/payment/model/placeorder/PaymentBottomSheetDataModel;)V", "Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "orderFallback", "Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "getOrderFallback", "()Lin/swiggy/android/tejas/payment/model/placeorder/OrderFallback;", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "order", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "b", "()Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "setOrder", "(Lin/swiggy/android/tejas/feature/order/legacy/model/Order;)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/a;", "dashOrders", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/payment/model/placeorder/b;", "invalidCouponResponseData", "Lin/swiggy/android/tejas/payment/model/placeorder/b;", "getInvalidCouponResponseData", "()Lin/swiggy/android/tejas/payment/model/placeorder/b;", "setInvalidCouponResponseData", "(Lin/swiggy/android/tejas/payment/model/placeorder/b;)V", "Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "inventoryInsufficientResponseData", "Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "getInventoryInsufficientResponseData", "()Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;", "setInventoryInsufficientResponseData", "(Lin/swiggy/android/tejas/payment/model/placeorder/InventoryInsufficientResponseData;)V", "", "retryDelayTime", "Ljava/lang/Long;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Long;", "setRetryDelayTime", "(Ljava/lang/Long;)V", "", "retryCount", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "setRetryCount", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("orders")
    private final List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> dashOrders;

    @SerializedName("invalid_coupon_response")
    private b invalidCouponResponseData;

    @SerializedName("inventory_messages")
    private InventoryInsufficientResponseData inventoryInsufficientResponseData;

    @SerializedName("order_data")
    private Order order;

    @SerializedName("order_interruption_data")
    private final OrderFallback orderFallback;

    @SerializedName("payment_fallbacks")
    private PaymentBottomSheetDataModel paymentFallBack;

    @SerializedName("retry_count")
    private Integer retryCount;

    @SerializedName("retry_delay_time_in_ms")
    private Long retryDelayTime;

    public e(PaymentBottomSheetDataModel paymentBottomSheetDataModel, OrderFallback orderFallback, Order order, List list, b bVar, InventoryInsufficientResponseData inventoryInsufficientResponseData, Long l2, Integer num) {
        this.paymentFallBack = paymentBottomSheetDataModel;
        this.orderFallback = orderFallback;
        this.order = order;
        this.dashOrders = list;
        this.invalidCouponResponseData = bVar;
        this.inventoryInsufficientResponseData = inventoryInsufficientResponseData;
        this.retryDelayTime = l2;
        this.retryCount = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDashOrders() {
        return this.dashOrders;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getRetryCount() {
        return this.retryCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getRetryDelayTime() {
        return this.retryDelayTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.paymentFallBack, eVar.paymentFallBack) && Intrinsics.e(this.orderFallback, eVar.orderFallback) && Intrinsics.e(this.order, eVar.order) && Intrinsics.e(this.dashOrders, eVar.dashOrders) && Intrinsics.e(this.invalidCouponResponseData, eVar.invalidCouponResponseData) && Intrinsics.e(this.inventoryInsufficientResponseData, eVar.inventoryInsufficientResponseData) && Intrinsics.e(this.retryDelayTime, eVar.retryDelayTime) && Intrinsics.e(this.retryCount, eVar.retryCount);
    }

    public final int hashCode() {
        PaymentBottomSheetDataModel paymentBottomSheetDataModel = this.paymentFallBack;
        int iHashCode = (paymentBottomSheetDataModel == null ? 0 : paymentBottomSheetDataModel.hashCode()) * 31;
        OrderFallback orderFallback = this.orderFallback;
        int iHashCode2 = (iHashCode + (orderFallback == null ? 0 : orderFallback.hashCode())) * 31;
        Order order = this.order;
        int iHashCode3 = (iHashCode2 + (order == null ? 0 : order.hashCode())) * 31;
        List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> list = this.dashOrders;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        b bVar = this.invalidCouponResponseData;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        InventoryInsufficientResponseData inventoryInsufficientResponseData = this.inventoryInsufficientResponseData;
        int iHashCode6 = (iHashCode5 + (inventoryInsufficientResponseData == null ? 0 : inventoryInsufficientResponseData.hashCode())) * 31;
        Long l2 = this.retryDelayTime;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.retryCount;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PlaceAndConfirmOrderResponseDataModel(paymentFallBack=" + this.paymentFallBack + ", orderFallback=" + this.orderFallback + ", order=" + this.order + ", dashOrders=" + this.dashOrders + ", invalidCouponResponseData=" + this.invalidCouponResponseData + ", inventoryInsufficientResponseData=" + this.inventoryInsufficientResponseData + ", retryDelayTime=" + this.retryDelayTime + ", retryCount=" + this.retryCount + ")";
    }

    public e() {
        this(null, null, null, null, null, null, null, null);
    }
}
