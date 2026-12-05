package in.swiggy.android.tejas.ozone;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/ozone/a;", "", "", "accessToken", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "refreshToken", "c", "", "expiresAt", "J", "b", "()J", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("access_token")
    @NotNull
    private final String accessToken;

    @SerializedName("expires_at")
    private final long expiresAt;

    @SerializedName("refresh_token")
    @NotNull
    private final String refreshToken;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.accessToken, aVar.accessToken) && Intrinsics.e(this.refreshToken, aVar.refreshToken) && this.expiresAt == aVar.expiresAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.expiresAt) + w.b(this.accessToken.hashCode() * 31, 31, this.refreshToken);
    }

    public final String toString() {
        return w.i(this.expiresAt, ")", w.w("OzoneDataResponse(accessToken=", this.accessToken, ", refreshToken=", this.refreshToken, ", expiresAt="));
    }
}
