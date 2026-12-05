package in.swiggy.android.tejas.payment.model.placeorder;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/a;", "", "Lin/swiggy/android/tejas/payment/model/placeorder/i;", "paymentInfo", "Lin/swiggy/android/tejas/payment/model/placeorder/i;", "getPaymentInfo", "()Lin/swiggy/android/tejas/payment/model/placeorder/i;", "", "paymentType", "Ljava/lang/String;", "getPaymentType", "()Ljava/lang/String;", "orderJobId", "getOrderJobId", "addressId", "getAddressId", "cartId", "getCartId", "setCartId", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    private final String addressId;

    @SerializedName("cart_id")
    private String cartId;

    @SerializedName("order_job_id")
    private final String orderJobId;

    @SerializedName("payment_info")
    private final i paymentInfo;

    @SerializedName(FirebaseAnalytics.Param.PAYMENT_TYPE)
    private final String paymentType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.paymentInfo, aVar.paymentInfo) && Intrinsics.e(this.paymentType, aVar.paymentType) && Intrinsics.e(this.orderJobId, aVar.orderJobId) && Intrinsics.e(this.addressId, aVar.addressId);
    }

    public final int hashCode() {
        i iVar = this.paymentInfo;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        String str = this.paymentType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderJobId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        i iVar = this.paymentInfo;
        String str = this.paymentType;
        String str2 = this.orderJobId;
        String str3 = this.addressId;
        StringBuilder sb = new StringBuilder("CheckoutPostableCreateOrder(paymentInfo=");
        sb.append(iVar);
        sb.append(", paymentType=");
        sb.append(str);
        sb.append(", orderJobId=");
        return l.w(sb, str2, ", addressId=", str3, ")");
    }
}
