package in.swiggy.android.track.addressUpdate.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/track/addressUpdate/models/g;", "", "", "a", "Ljava/lang/Integer;", "getHttpStatusCode", "()Ljava/lang/Integer;", "httpStatusCode", "b", "statusCode", "", "c", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "statusMessage", "Lin/swiggy/android/track/addressUpdate/models/e;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/track/addressUpdate/models/e;", "()Lin/swiggy/android/track/addressUpdate/models/e;", "data", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("httpStatusCode")
    private final Integer httpStatusCode = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("statusCode")
    private final Integer statusCode = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusMessage")
    private final String statusMessage = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("data")
    private final e data = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.httpStatusCode, gVar.httpStatusCode) && Intrinsics.e(this.statusCode, gVar.statusCode) && Intrinsics.e(this.statusMessage, gVar.statusMessage) && Intrinsics.e(this.data, gVar.data);
    }

    public final int hashCode() {
        Integer num = this.httpStatusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.statusCode;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        e eVar = this.data;
        return iHashCode3 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "EligibleAddressesResponse(httpStatusCode=" + this.httpStatusCode + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", data=" + this.data + ")";
    }
}
