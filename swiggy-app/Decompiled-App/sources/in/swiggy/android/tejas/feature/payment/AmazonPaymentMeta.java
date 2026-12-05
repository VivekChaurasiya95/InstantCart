package in.swiggy.android.tejas.feature.payment;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "Ljava/io/Serializable;", "", PaymentConstants.PAYLOAD, "Ljava/lang/String;", "getPayload", "()Ljava/lang/String;", "setPayload", "(Ljava/lang/String;)V", "iv", "getIv", "setIv", PayU3DS2Constants.KEY, "getKey", "setKey", "", "getChargeStatusRetryCount", "I", "getGetChargeStatusRetryCount", "()I", "setGetChargeStatusRetryCount", "(I)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AmazonPaymentMeta implements Serializable {

    @SerializedName(PaymentConstants.PAYLOAD)
    private String payload = null;

    @SerializedName("iv")
    private String iv = null;

    @SerializedName(PayU3DS2Constants.KEY)
    private String key = null;

    @SerializedName("getChargeStatusRetryCount")
    private int getChargeStatusRetryCount = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AmazonPaymentMeta)) {
            return false;
        }
        AmazonPaymentMeta amazonPaymentMeta = (AmazonPaymentMeta) obj;
        return Intrinsics.e(this.payload, amazonPaymentMeta.payload) && Intrinsics.e(this.iv, amazonPaymentMeta.iv) && Intrinsics.e(this.key, amazonPaymentMeta.key) && this.getChargeStatusRetryCount == amazonPaymentMeta.getChargeStatusRetryCount;
    }

    public final int hashCode() {
        String str = this.payload;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iv;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.key;
        return Integer.hashCode(this.getChargeStatusRetryCount) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.payload;
        String str2 = this.iv;
        String str3 = this.key;
        int i2 = this.getChargeStatusRetryCount;
        StringBuilder sbW = w.w("AmazonPaymentMeta(payload=", str, ", iv=", str2, ", key=");
        sbW.append(str3);
        sbW.append(", getChargeStatusRetryCount=");
        sbW.append(i2);
        sbW.append(")");
        return sbW.toString();
    }
}
