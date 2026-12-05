package in.swiggy.android.tejas.ozone;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/ozone/b;", "", "", AnalyticsAttribute.USER_ID_ATTRIBUTE, "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "refreshToken", "getRefreshToken", "clientId", "getClientId", "guestAccessToken", "getGuestAccessToken", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(PaymentConstants.CLIENT_ID)
    @NotNull
    private final String clientId;

    @SerializedName("guest_access_token")
    private final String guestAccessToken;

    @SerializedName("refresh_token")
    private final String refreshToken;

    @SerializedName("user_id")
    @NotNull
    private final String userId;

    public b(String str, String str2, String str3, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        String str4 = (i2 & 4) == 0 ? "Swiggy-Android" : "";
        str3 = (i2 & 8) != 0 ? null : str3;
        str.getClass();
        this.userId = str;
        this.refreshToken = str2;
        this.clientId = str4;
        this.guestAccessToken = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.userId, bVar.userId) && Intrinsics.e(this.refreshToken, bVar.refreshToken) && Intrinsics.e(this.clientId, bVar.clientId) && Intrinsics.e(this.guestAccessToken, bVar.guestAccessToken);
    }

    public final int hashCode() {
        int iHashCode = this.userId.hashCode() * 31;
        String str = this.refreshToken;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.clientId);
        String str2 = this.guestAccessToken;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.userId;
        String str2 = this.refreshToken;
        return l.w(w.w("RefreshAccessTokenRequest(userId=", str, ", refreshToken=", str2, ", clientId="), this.clientId, ", guestAccessToken=", this.guestAccessToken, ")");
    }

    public b() {
        this(null, null, null, 15);
    }
}
