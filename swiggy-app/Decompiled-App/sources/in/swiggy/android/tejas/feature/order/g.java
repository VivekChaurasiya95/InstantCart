package in.swiggy.android.tejas.feature.order;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/order/g;", "", "", "authTypeForCard", "Ljava/lang/String;", "getAuthTypeForCard", "()Ljava/lang/String;", "juspayAuthToken", "getJuspayAuthToken", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName(alternate = {"authTypeForCard"}, value = "auth_type_for_card")
    private final String authTypeForCard = null;

    @SerializedName(alternate = {"juspayClientAuthToken"}, value = "juspay_client_auth_token")
    private final String juspayAuthToken = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.authTypeForCard, gVar.authTypeForCard) && Intrinsics.e(this.juspayAuthToken, gVar.juspayAuthToken);
    }

    public final int hashCode() {
        String str = this.authTypeForCard;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.juspayAuthToken;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("JuspayMeta(authTypeForCard=", this.authTypeForCard, ", juspayAuthToken=", this.juspayAuthToken, ")");
    }
}
