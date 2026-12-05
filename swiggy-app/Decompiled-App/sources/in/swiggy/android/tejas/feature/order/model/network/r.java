package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR$\u0010$\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001d¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/r;", "", "", "clientOrderId", "Ljava/lang/String;", "getClientOrderId", "()Ljava/lang/String;", "setClientOrderId", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/order/model/network/e;", "deDetails", "Lin/swiggy/android/tejas/feature/order/model/network/e;", "a", "()Lin/swiggy/android/tejas/feature/order/model/network/e;", "setDeDetails", "(Lin/swiggy/android/tejas/feature/order/model/network/e;)V", "Lin/swiggy/android/tejas/feature/order/model/network/f;", "financeDetails", "Lin/swiggy/android/tejas/feature/order/model/network/f;", "getFinanceDetails", "()Lin/swiggy/android/tejas/feature/order/model/network/f;", "setFinanceDetails", "(Lin/swiggy/android/tejas/feature/order/model/network/f;)V", "", "jobId", "Ljava/lang/Long;", "getJobId", "()Ljava/lang/Long;", "setJobId", "(Ljava/lang/Long;)V", "source", "getSource", "setSource", "status", "getStatus", "setStatus", "time", "getTime", "setTime", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class r {

    @SerializedName("clientOrderId")
    private String clientOrderId = null;

    @SerializedName("deDetails")
    private e deDetails = null;

    @SerializedName("financeDetails")
    private f financeDetails = null;

    @SerializedName("jobId")
    private Long jobId = null;

    @SerializedName("source")
    private String source = null;

    @SerializedName("status")
    private String status = null;

    @SerializedName("time")
    private Long time = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getDeDetails() {
        return this.deDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.clientOrderId, rVar.clientOrderId) && Intrinsics.e(this.deDetails, rVar.deDetails) && Intrinsics.e(this.financeDetails, rVar.financeDetails) && Intrinsics.e(this.jobId, rVar.jobId) && Intrinsics.e(this.source, rVar.source) && Intrinsics.e(this.status, rVar.status) && Intrinsics.e(this.time, rVar.time);
    }

    public final int hashCode() {
        String str = this.clientOrderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        e eVar = this.deDetails;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        f fVar = this.financeDetails;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Long l2 = this.jobId;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.source;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.time;
        return iHashCode6 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.clientOrderId;
        e eVar = this.deDetails;
        f fVar = this.financeDetails;
        Long l2 = this.jobId;
        String str2 = this.source;
        String str3 = this.status;
        Long l3 = this.time;
        StringBuilder sb = new StringBuilder("DashStatusMetadata(clientOrderId=");
        sb.append(str);
        sb.append(", deDetails=");
        sb.append(eVar);
        sb.append(", financeDetails=");
        sb.append(fVar);
        sb.append(", jobId=");
        sb.append(l2);
        sb.append(", source=");
        androidx.compose.ui.unit.a.z(sb, str2, ", status=", str3, ", time=");
        sb.append(l3);
        sb.append(")");
        return sb.toString();
    }
}
