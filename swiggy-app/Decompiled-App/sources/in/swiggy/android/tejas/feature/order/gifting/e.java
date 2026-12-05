package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/e;", "", "", "orderId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/order/gifting/m;", "tenancyInfo", "Lin/swiggy/android/tejas/feature/order/gifting/m;", "getTenancyInfo", "()Lin/swiggy/android/tejas/feature/order/gifting/m;", "Lin/swiggy/android/tejas/feature/order/gifting/b;", "customerInfo", "Lin/swiggy/android/tejas/feature/order/gifting/b;", "getCustomerInfo", "()Lin/swiggy/android/tejas/feature/order/gifting/b;", "Lin/swiggy/android/tejas/feature/order/gifting/c;", "deliveryAddress", "Lin/swiggy/android/tejas/feature/order/gifting/c;", "b", "()Lin/swiggy/android/tejas/feature/order/gifting/c;", "", "Lin/swiggy/android/tejas/feature/order/gifting/a;", "blOrderDetails", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/order/gifting/l;", "pricingInfo", "Lin/swiggy/android/tejas/feature/order/gifting/l;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/order/gifting/l;", "Lin/swiggy/android/tejas/feature/order/gifting/i;", "paymentInfo", "Lin/swiggy/android/tejas/feature/order/gifting/i;", "getPaymentInfo", "()Lin/swiggy/android/tejas/feature/order/gifting/i;", "Lin/swiggy/android/tejas/feature/order/gifting/j;", "presentationDetails", "Lin/swiggy/android/tejas/feature/order/gifting/j;", "getPresentationDetails", "()Lin/swiggy/android/tejas/feature/order/gifting/j;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("order_id")
    private final String orderId = null;

    @SerializedName("tenancy_info")
    private final m tenancyInfo = null;

    @SerializedName("customer_info")
    private final b customerInfo = null;

    @SerializedName("delivery_address")
    private final c deliveryAddress = null;

    @SerializedName("bl_order_details")
    private final List<a> blOrderDetails = null;

    @SerializedName("pricing_info")
    private final l pricingInfo = null;

    @SerializedName("payment_info")
    private final i paymentInfo = null;

    @SerializedName("presentation_details")
    private final j presentationDetails = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getBlOrderDetails() {
        return this.blOrderDetails;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getDeliveryAddress() {
        return this.deliveryAddress;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final l getPricingInfo() {
        return this.pricingInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.orderId, eVar.orderId) && Intrinsics.e(this.tenancyInfo, eVar.tenancyInfo) && Intrinsics.e(this.customerInfo, eVar.customerInfo) && Intrinsics.e(this.deliveryAddress, eVar.deliveryAddress) && Intrinsics.e(this.blOrderDetails, eVar.blOrderDetails) && Intrinsics.e(this.pricingInfo, eVar.pricingInfo) && Intrinsics.e(this.paymentInfo, eVar.paymentInfo) && Intrinsics.e(this.presentationDetails, eVar.presentationDetails);
    }

    public final int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        m mVar = this.tenancyInfo;
        int iHashCode2 = (iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
        b bVar = this.customerInfo;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        c cVar = this.deliveryAddress;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List<a> list = this.blOrderDetails;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        l lVar = this.pricingInfo;
        int iHashCode6 = (iHashCode5 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        i iVar = this.paymentInfo;
        int iHashCode7 = (iHashCode6 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        j jVar = this.presentationDetails;
        return iHashCode7 + (jVar != null ? jVar.hashCode() : 0);
    }

    public final String toString() {
        return "GiftingOrderData(orderId=" + this.orderId + ", tenancyInfo=" + this.tenancyInfo + ", customerInfo=" + this.customerInfo + ", deliveryAddress=" + this.deliveryAddress + ", blOrderDetails=" + this.blOrderDetails + ", pricingInfo=" + this.pricingInfo + ", paymentInfo=" + this.paymentInfo + ", presentationDetails=" + this.presentationDetails + ")";
    }
}
