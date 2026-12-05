package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.referral.model.Cta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/p;", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "", "isEnabled", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class p {

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("is_enabled")
    private final Boolean isEnabled;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.cta, pVar.cta) && Intrinsics.e(this.isEnabled, pVar.isEnabled);
    }

    public final int hashCode() {
        Cta cta = this.cta;
        int iHashCode = (cta == null ? 0 : cta.hashCode()) * 31;
        Boolean bool = this.isEnabled;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "WalletInfo(cta=" + this.cta + ", isEnabled=" + this.isEnabled + ")";
    }
}
