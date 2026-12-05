package in.swiggy.android.orderdetails.decx;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/orderdetails/decx/e;", "", "", "a", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "statusCode", "c", "getStatusMessage", "statusMessage", "Lin/swiggy/android/orderdetails/decx/c;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/orderdetails/decx/c;", "()Lin/swiggy/android/orderdetails/decx/c;", "data", "orderdetails"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("status")
    private final String status = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("statusCode")
    private final Integer statusCode = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusMessage")
    private final String statusMessage = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("data")
    private final c data = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getData() {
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
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.status, eVar.status) && Intrinsics.e(this.statusCode, eVar.statusCode) && Intrinsics.e(this.statusMessage, eVar.statusMessage) && Intrinsics.e(this.data, eVar.data);
    }

    public final int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.statusCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.statusMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        c cVar = this.data;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.status;
        Integer num = this.statusCode;
        String str2 = this.statusMessage;
        c cVar = this.data;
        StringBuilder sbM = k.m("DecxConversationResponse(status=", str, ", statusCode=", ", statusMessage=", num);
        sbM.append(str2);
        sbM.append(", data=");
        sbM.append(cVar);
        sbM.append(")");
        return sbM.toString();
    }
}
