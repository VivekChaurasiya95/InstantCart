package in.swiggy.android.tejas.feature.order.model.network.serialized;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/serialized/e;", "", "", "requestId", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "setRequestId", "(Ljava/lang/String;)V", "", "statusCode", "I", "getStatusCode", "()I", "setStatusCode", "(I)V", "statusMessage", "getStatusMessage", "setStatusMessage", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/f;", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lin/swiggy/android/tejas/feature/order/model/network/serialized/f;", "getBody", "()Lin/swiggy/android/tejas/feature/order/model/network/serialized/f;", "setBody", "(Lin/swiggy/android/tejas/feature/order/model/network/serialized/f;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("requestId")
    private String requestId = null;

    @SerializedName("statusCode")
    private int statusCode = 0;

    @SerializedName("statusMsg")
    private String statusMessage = null;

    @SerializedName("data")
    private f body = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.requestId, eVar.requestId) && this.statusCode == eVar.statusCode && Intrinsics.e(this.statusMessage, eVar.statusMessage) && Intrinsics.e(this.body, eVar.body);
    }

    public final int hashCode() {
        String str = this.requestId;
        int iB = l.b(this.statusCode, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.statusMessage;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        f fVar = this.body;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.requestId;
        int i2 = this.statusCode;
        String str2 = this.statusMessage;
        f fVar = this.body;
        StringBuilder sbR = androidx.activity.a.r(i2, "DashSerializedUpdateOrderResponse(requestId=", str, ", statusCode=", ", statusMessage=");
        sbR.append(str2);
        sbR.append(", body=");
        sbR.append(fVar);
        sbR.append(")");
        return sbR.toString();
    }
}
