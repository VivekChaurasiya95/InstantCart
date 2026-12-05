package in.swiggy.android.tejas.feature.order.gifting;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/k;", "", "", "totalItemPrice", "D", "getTotalItemPrice", "()D", "totalFeePrice", "getTotalFeePrice", "totalDiscount", "b", "totalOptinCharges", "getTotalOptinCharges", "totalTax", "getTotalTax", "finalPrice", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("total_item_price")
    private final double totalItemPrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("total_fee_price")
    private final double totalFeePrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("total_discount")
    private final double totalDiscount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("total_optin_charges")
    private final double totalOptinCharges = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("total_tax")
    private final double totalTax = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("final_price")
    private final double finalPrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getFinalPrice() {
        return this.finalPrice;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getTotalDiscount() {
        return this.totalDiscount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Double.compare(this.totalItemPrice, kVar.totalItemPrice) == 0 && Double.compare(this.totalFeePrice, kVar.totalFeePrice) == 0 && Double.compare(this.totalDiscount, kVar.totalDiscount) == 0 && Double.compare(this.totalOptinCharges, kVar.totalOptinCharges) == 0 && Double.compare(this.totalTax, kVar.totalTax) == 0 && Double.compare(this.finalPrice, kVar.finalPrice) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.finalPrice) + a1.b(this.totalTax, a1.b(this.totalOptinCharges, a1.b(this.totalDiscount, a1.b(this.totalFeePrice, Double.hashCode(this.totalItemPrice) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        double d2 = this.totalItemPrice;
        double d3 = this.totalFeePrice;
        double d4 = this.totalDiscount;
        double d5 = this.totalOptinCharges;
        double d6 = this.totalTax;
        double d7 = this.finalPrice;
        StringBuilder sbP = a1.p("PriceTotal(totalItemPrice=", ", totalFeePrice=", d2);
        sbP.append(d3);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", totalDiscount=", d4, ", totalOptinCharges=");
        sbP.append(d5);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", totalTax=", d6, ", finalPrice=");
        return com.airbnb.lottie.compose.a.p(sbP, d7, ")");
    }
}
