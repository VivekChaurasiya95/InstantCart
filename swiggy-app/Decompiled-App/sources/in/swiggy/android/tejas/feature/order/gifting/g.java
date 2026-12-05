package in.swiggy.android.tejas.feature.order.gifting;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/g;", "", "", "chargeType", "Ljava/lang/String;", "getChargeType", "()Ljava/lang/String;", "", "amount", "D", "getAmount", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("charge_type")
    private final String chargeType = null;

    @SerializedName("amount")
    private final double amount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.chargeType, gVar.chargeType) && Double.compare(this.amount, gVar.amount) == 0;
    }

    public final int hashCode() {
        String str = this.chargeType;
        return Double.hashCode(this.amount) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbL = com.appsflyer.internal.k.l("OptinCharge(chargeType=", this.chargeType, this.amount, ", amount=");
        sbL.append(")");
        return sbL.toString();
    }
}
