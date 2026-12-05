package in.swiggy.android.nux.loginsignup.ephemeral;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/nux/loginsignup/ephemeral/a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "sessionData", "", "b", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "statusCode", "c", "getStatusMessage", "statusMessage", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sessionData")
    private final String sessionData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("statusCode")
    private final Integer statusCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSessionData() {
        return this.sessionData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.sessionData, aVar.sessionData) && Intrinsics.e(this.statusCode, aVar.statusCode) && Intrinsics.e(this.statusMessage, aVar.statusMessage);
    }

    public final int hashCode() {
        String str = this.sessionData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.statusMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.sessionData;
        Integer num = this.statusCode;
        return l.v(k.m("EphemeralOTPResponse(sessionData=", str, ", statusCode=", ", statusMessage=", num), this.statusMessage, ")");
    }
}
