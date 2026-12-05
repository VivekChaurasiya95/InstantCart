package in.swiggy.android.tejas.feature.payment;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/payment/f;", "", "", "base64Body", "Ljava/lang/String;", "getBase64Body", "()Ljava/lang/String;", "setBase64Body", "(Ljava/lang/String;)V", "checksumeString", "getChecksumeString", "setChecksumeString", "apiEndPoint", "getApiEndPoint", "setApiEndPoint", "transactionId", "getTransactionId", "setTransactionId", "serverToServerCallbackUrl", "getServerToServerCallbackUrl", "setServerToServerCallbackUrl", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName(alternate = {"base64Body"}, value = "base_64_body")
    private String base64Body = null;

    @SerializedName("checksum")
    private String checksumeString = null;

    @SerializedName(alternate = {"apiEndPoint"}, value = "api_end_point")
    private String apiEndPoint = null;

    @SerializedName(alternate = {"transactionId"}, value = FirebaseAnalytics.Param.TRANSACTION_ID)
    private String transactionId = null;

    @SerializedName(alternate = {"s2sCallBackUrl"}, value = "s2s_call_back_url")
    private String serverToServerCallbackUrl = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.base64Body, fVar.base64Body) && Intrinsics.e(this.checksumeString, fVar.checksumeString) && Intrinsics.e(this.apiEndPoint, fVar.apiEndPoint) && Intrinsics.e(this.transactionId, fVar.transactionId) && Intrinsics.e(this.serverToServerCallbackUrl, fVar.serverToServerCallbackUrl);
    }

    public final int hashCode() {
        String str = this.base64Body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checksumeString;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.apiEndPoint;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.transactionId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.serverToServerCallbackUrl;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.base64Body;
        String str2 = this.checksumeString;
        String str3 = this.apiEndPoint;
        String str4 = this.transactionId;
        String str5 = this.serverToServerCallbackUrl;
        StringBuilder sbW = w.w("PhonePePreRequisites(base64Body=", str, ", checksumeString=", str2, ", apiEndPoint=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", transactionId=", str4, ", serverToServerCallbackUrl=");
        return l.v(sbW, str5, ")");
    }
}
