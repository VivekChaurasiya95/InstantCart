package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/n;", "", "", "temporaryToken", "Ljava/lang/String;", "getTemporaryToken", "()Ljava/lang/String;", "providerCategory", "getProviderCategory", "requesterId", "getRequesterId", "tokenType", "getTokenType", "provider", "getProvider", "providerReferenceId", "getProviderReferenceId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class n {

    @SerializedName("temporaryToken")
    private final String temporaryToken = null;

    @SerializedName("providerCategory")
    private final String providerCategory = null;

    @SerializedName("requesterId")
    private final String requesterId = null;

    @SerializedName("tokenType")
    private final String tokenType = null;

    @SerializedName("provider")
    private final String provider = null;

    @SerializedName("providerReferenceId")
    private final String providerReferenceId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.temporaryToken, nVar.temporaryToken) && Intrinsics.e(this.providerCategory, nVar.providerCategory) && Intrinsics.e(this.requesterId, nVar.requesterId) && Intrinsics.e(this.tokenType, nVar.tokenType) && Intrinsics.e(this.provider, nVar.provider) && Intrinsics.e(this.providerReferenceId, nVar.providerReferenceId);
    }

    public final int hashCode() {
        String str = this.temporaryToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.providerCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.requesterId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tokenType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.provider;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.providerReferenceId;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.temporaryToken;
        String str2 = this.providerCategory;
        String str3 = this.requesterId;
        String str4 = this.tokenType;
        String str5 = this.provider;
        String str6 = this.providerReferenceId;
        StringBuilder sbW = w.w("JuspayMetaDataPayload(temporaryToken=", str, ", providerCategory=", str2, ", requesterId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", tokenType=", str4, ", provider=");
        return androidx.camera.camera2.internal.l.w(sbW, str5, ", providerReferenceId=", str6, ")");
    }
}
