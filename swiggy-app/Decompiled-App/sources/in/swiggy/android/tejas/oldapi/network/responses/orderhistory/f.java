package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/f;", "", "", AppsFlyerProperties.CURRENCY_CODE, "Ljava/lang/String;", "getCurrencyCode", "()Ljava/lang/String;", "", "units", "D", "a", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("currency_code")
    @NotNull
    private final String currencyCode;
    private final double units;

    public f(int i2) {
        this.currencyCode = "INR";
        this.units = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getUnits() {
        return this.units;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.currencyCode, fVar.currencyCode) && Double.compare(this.units, fVar.units) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.units) + (this.currencyCode.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbL = k.l("OrderTotal(currencyCode=", this.currencyCode, this.units, ", units=");
        sbL.append(")");
        return sbL.toString();
    }

    public f() {
        this(0);
    }
}
