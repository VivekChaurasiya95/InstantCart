package in.swiggy.android.tejas.feature.payment;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/payment/a;", "", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "paymentTxnId", "getPaymentTxnId", "setPaymentTxnId", "Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "amazonPayLoad", "Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "getAmazonPayLoad", "()Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "setAmazonPayLoad", "(Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("amazonPayLoad")
    @NotNull
    private AmazonPaymentMeta amazonPayLoad;

    @SerializedName("orderId")
    @NotNull
    private String orderId;

    @SerializedName("paymentTxnId")
    @NotNull
    private String paymentTxnId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.paymentTxnId, aVar.paymentTxnId) && Intrinsics.e(this.amazonPayLoad, aVar.amazonPayLoad);
    }

    public final int hashCode() {
        return this.amazonPayLoad.hashCode() + w.b(this.orderId.hashCode() * 31, 31, this.paymentTxnId);
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.paymentTxnId;
        AmazonPaymentMeta amazonPaymentMeta = this.amazonPayLoad;
        StringBuilder sbW = w.w("AmazonPayResponse(orderId=", str, ", paymentTxnId=", str2, ", amazonPayLoad=");
        sbW.append(amazonPaymentMeta);
        sbW.append(")");
        return sbW.toString();
    }
}
