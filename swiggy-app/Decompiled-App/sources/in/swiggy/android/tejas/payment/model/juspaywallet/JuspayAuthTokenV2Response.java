package in.swiggy.android.tejas.payment.model.juspaywallet;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenV2Response;", "Ljava/io/Serializable;", "", "authToken", "Ljava/lang/String;", "getAuthToken", "()Ljava/lang/String;", "setAuthToken", "(Ljava/lang/String;)V", "authExpiryIso", "getAuthExpiryIso", "extendedCustomerId", "getExtendedCustomerId", "setExtendedCustomerId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class JuspayAuthTokenV2Response implements Serializable {

    @SerializedName("client_auth_token_expiry_iso")
    private final String authExpiryIso;

    @SerializedName("client_auth_token")
    private String authToken;

    @SerializedName("extended_customer_id")
    private String extendedCustomerId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JuspayAuthTokenV2Response)) {
            return false;
        }
        JuspayAuthTokenV2Response juspayAuthTokenV2Response = (JuspayAuthTokenV2Response) obj;
        return Intrinsics.e(this.authToken, juspayAuthTokenV2Response.authToken) && Intrinsics.e(this.authExpiryIso, juspayAuthTokenV2Response.authExpiryIso) && Intrinsics.e(this.extendedCustomerId, juspayAuthTokenV2Response.extendedCustomerId);
    }

    public final int hashCode() {
        String str = this.authToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authExpiryIso;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extendedCustomerId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.authToken;
        String str2 = this.authExpiryIso;
        return l.v(w.w("JuspayAuthTokenV2Response(authToken=", str, ", authExpiryIso=", str2, ", extendedCustomerId="), this.extendedCustomerId, ")");
    }
}
