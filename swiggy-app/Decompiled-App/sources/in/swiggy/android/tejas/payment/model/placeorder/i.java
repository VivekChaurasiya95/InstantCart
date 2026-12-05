package in.swiggy.android.tejas.payment.model.placeorder;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/i;", "", "", "transactionAmount", "Ljava/lang/Double;", "getTransactionAmount", "()Ljava/lang/Double;", "setTransactionAmount", "(Ljava/lang/Double;)V", "", "paymentType", "Ljava/lang/String;", "getPaymentType", "()Ljava/lang/String;", "setPaymentType", "(Ljava/lang/String;)V", "orderContext", "getOrderContext", "setOrderContext", "paymentMethod", "getPaymentMethod", "setPaymentMethod", "metadata", "getMetadata", "setMetadata", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("metadata")
    private String metadata;

    @SerializedName("transaction_amount")
    private Double transactionAmount = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    @SerializedName(FirebaseAnalytics.Param.PAYMENT_TYPE)
    private String paymentType = null;

    @SerializedName("order_context")
    private String orderContext = null;

    @SerializedName("payment_method")
    private String paymentMethod = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.transactionAmount, iVar.transactionAmount) && Intrinsics.e(this.paymentType, iVar.paymentType) && Intrinsics.e(this.orderContext, iVar.orderContext) && Intrinsics.e(this.paymentMethod, iVar.paymentMethod);
    }

    public final int hashCode() {
        Double d2 = this.transactionAmount;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        String str = this.paymentType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderContext;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethod;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Double d2 = this.transactionAmount;
        String str = this.paymentType;
        String str2 = this.orderContext;
        String str3 = this.paymentMethod;
        StringBuilder sb = new StringBuilder("PostablePaymentInfo(transactionAmount=");
        sb.append(d2);
        sb.append(", paymentType=");
        sb.append(str);
        sb.append(", orderContext=");
        return l.w(sb, str2, ", paymentMethod=", str3, ")");
    }
}
