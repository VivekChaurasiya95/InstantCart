package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/l;", "", "", "jobId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "status", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/feature/order/model/network/j;", "metadata", "Lin/swiggy/android/tejas/feature/order/model/network/j;", "c", "()Lin/swiggy/android/tejas/feature/order/model/network/j;", "Lin/swiggy/android/tejas/feature/order/model/network/r;", "statusMeta", "Lin/swiggy/android/tejas/feature/order/model/network/r;", "e", "()Lin/swiggy/android/tejas/feature/order/model/network/r;", "Lin/swiggy/android/tejas/feature/order/model/network/d;", "customerMeta", "Lin/swiggy/android/tejas/feature/order/model/network/d;", "getCustomerMeta", "()Lin/swiggy/android/tejas/feature/order/model/network/d;", "", "creationTime", "J", "a", "()J", "updatedTime", "f", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("creationTime")
    private final long creationTime;

    @SerializedName("customerMeta")
    private final d customerMeta;

    @SerializedName("jobId")
    private final String jobId;

    @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
    private final String merchantId;

    @SerializedName("metadata")
    private final j metadata;

    @SerializedName("status")
    private final String status;

    @SerializedName("statusMeta")
    private final r statusMeta;

    @SerializedName("updatedTime")
    private final long updatedTime;

    public l(String str, String str2, String str3, j jVar, r rVar, d dVar, long j2, long j3) {
        this.jobId = str;
        this.merchantId = str2;
        this.status = str3;
        this.metadata = jVar;
        this.statusMeta = rVar;
        this.customerMeta = dVar;
        this.creationTime = j2;
        this.updatedTime = j3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final j getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final r getStatusMeta() {
        return this.statusMeta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.jobId, lVar.jobId) && Intrinsics.e(this.merchantId, lVar.merchantId) && Intrinsics.e(this.status, lVar.status) && Intrinsics.e(this.metadata, lVar.metadata) && Intrinsics.e(this.statusMeta, lVar.statusMeta) && Intrinsics.e(this.customerMeta, lVar.customerMeta) && this.creationTime == lVar.creationTime && this.updatedTime == lVar.updatedTime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getUpdatedTime() {
        return this.updatedTime;
    }

    public final int hashCode() {
        String str = this.jobId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        j jVar = this.metadata;
        int iHashCode4 = (iHashCode3 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        r rVar = this.statusMeta;
        int iHashCode5 = (iHashCode4 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        d dVar = this.customerMeta;
        return Long.hashCode(this.updatedTime) + androidx.camera.camera2.internal.l.c((iHashCode5 + (dVar != null ? dVar.hashCode() : 0)) * 31, 31, this.creationTime);
    }

    public final String toString() {
        String str = this.jobId;
        String str2 = this.merchantId;
        String str3 = this.status;
        j jVar = this.metadata;
        r rVar = this.statusMeta;
        d dVar = this.customerMeta;
        long j2 = this.creationTime;
        long j3 = this.updatedTime;
        StringBuilder sbW = w.w("DashOrderJob(jobId=", str, ", merchantId=", str2, ", status=");
        sbW.append(str3);
        sbW.append(", metadata=");
        sbW.append(jVar);
        sbW.append(", statusMeta=");
        sbW.append(rVar);
        sbW.append(", customerMeta=");
        sbW.append(dVar);
        sbW.append(", creationTime=");
        sbW.append(j2);
        return androidx.compose.ui.unit.a.k(j3, ", updatedTime=", ")", sbW);
    }
}
