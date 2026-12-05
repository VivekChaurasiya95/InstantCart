package in.swiggy.android.tejas.feature.address.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/g;", "", "", "proximityWeight", "Ljava/lang/Double;", "getProximityWeight", "()Ljava/lang/Double;", "setProximityWeight", "(Ljava/lang/Double;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("proximity_weight")
    private Double proximityWeight;

    public g(Double d2) {
        this.proximityWeight = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.proximityWeight, ((g) obj).proximityWeight);
    }

    public final int hashCode() {
        Double d2 = this.proximityWeight;
        if (d2 == null) {
            return 0;
        }
        return d2.hashCode();
    }

    public final String toString() {
        return "DefaultingAddressInfo(proximityWeight=" + this.proximityWeight + ")";
    }
}
