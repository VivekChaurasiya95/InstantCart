package in.swiggy.android.tejas.payment.model.juspaywallet;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenEntry;", "Ljava/io/Serializable;", "", "authToken", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "authExpiryIso", "getAuthExpiryIso", "extendedCustomerId", "b", "mid", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class JuspayAuthTokenEntry implements Serializable {

    @SerializedName("client_auth_token_expiry")
    private final String authExpiryIso;

    @SerializedName("client_auth_token")
    private final String authToken;

    @SerializedName("extended_customer_id")
    private final String extendedCustomerId;

    @SerializedName("mid")
    private final String mid;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExtendedCustomerId() {
        return this.extendedCustomerId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JuspayAuthTokenEntry)) {
            return false;
        }
        JuspayAuthTokenEntry juspayAuthTokenEntry = (JuspayAuthTokenEntry) obj;
        return Intrinsics.e(this.authToken, juspayAuthTokenEntry.authToken) && Intrinsics.e(this.authExpiryIso, juspayAuthTokenEntry.authExpiryIso) && Intrinsics.e(this.extendedCustomerId, juspayAuthTokenEntry.extendedCustomerId) && Intrinsics.e(this.mid, juspayAuthTokenEntry.mid);
    }

    public final int hashCode() {
        String str = this.authToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authExpiryIso;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extendedCustomerId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mid;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.authToken;
        String str2 = this.authExpiryIso;
        return l.w(w.w("JuspayAuthTokenEntry(authToken=", str, ", authExpiryIso=", str2, ", extendedCustomerId="), this.extendedCustomerId, ", mid=", this.mid, ")");
    }
}
