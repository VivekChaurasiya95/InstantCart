package in.swiggy.android.tejas.feature.order.gifting;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/d;", "", "", "feeType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "finalFee", "D", "b", "()D", "baseFee", "getBaseFee", "totalFeeDiscount", "getTotalFeeDiscount", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("fee_type")
    private final String feeType = null;

    @SerializedName("final_fee")
    private final double finalFee = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("base_fee")
    private final double baseFee = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("total_fee_discount")
    private final double totalFeeDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFeeType() {
        return this.feeType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getFinalFee() {
        return this.finalFee;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.feeType, dVar.feeType) && Double.compare(this.finalFee, dVar.finalFee) == 0 && Double.compare(this.baseFee, dVar.baseFee) == 0 && Double.compare(this.totalFeeDiscount, dVar.totalFeeDiscount) == 0;
    }

    public final int hashCode() {
        String str = this.feeType;
        return Double.hashCode(this.totalFeeDiscount) + a1.b(this.baseFee, a1.b(this.finalFee, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        String str = this.feeType;
        double d2 = this.finalFee;
        double d3 = this.baseFee;
        double d4 = this.totalFeeDiscount;
        StringBuilder sbL = com.appsflyer.internal.k.l("FeePrice(feeType=", str, d2, ", finalFee=");
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbL, ", baseFee=", d3, ", totalFeeDiscount=");
        return com.airbnb.lottie.compose.a.p(sbL, d4, ")");
    }
}
