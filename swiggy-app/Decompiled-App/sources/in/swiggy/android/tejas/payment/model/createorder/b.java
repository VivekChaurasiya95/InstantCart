package in.swiggy.android.tejas.payment.model.createorder;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/payment/model/createorder/b;", "", "", "jobId", "Ljava/lang/String;", "getJobId", "()Ljava/lang/String;", "setJobId", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "setMerchantId", "status", "getStatus", "setStatus", "metadata", "getMetadata", "setMetadata", "statusMeta", "getStatusMeta", "setStatusMeta", "", "creationTime", "J", "getCreationTime", "()J", "setCreationTime", "(J)V", "updatedTime", "getUpdatedTime", "setUpdatedTime", "", "Lin/swiggy/android/tejas/payment/model/createorder/c;", "paymentInfo", "Ljava/util/List;", "getPaymentInfo", "()Ljava/util/List;", "setPaymentInfo", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("order_job_id")
    private String jobId = null;

    @SerializedName(PaymentConstants.MERCHANT_ID)
    private String merchantId = null;

    @SerializedName("status")
    private String status = null;

    @SerializedName("metadata")
    private String metadata = null;

    @SerializedName("status_meta")
    private String statusMeta = null;

    @SerializedName("created_at")
    private long creationTime = 0;

    @SerializedName("updated_at")
    private long updatedTime = 0;

    @SerializedName("payment_info")
    private List<c> paymentInfo = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.jobId, bVar.jobId) && Intrinsics.e(this.merchantId, bVar.merchantId) && Intrinsics.e(this.status, bVar.status) && Intrinsics.e(this.metadata, bVar.metadata) && Intrinsics.e(this.statusMeta, bVar.statusMeta) && this.creationTime == bVar.creationTime && this.updatedTime == bVar.updatedTime && Intrinsics.e(this.paymentInfo, bVar.paymentInfo);
    }

    public final int hashCode() {
        String str = this.jobId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metadata;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.statusMeta;
        int iC = l.c(l.c((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.creationTime), 31, this.updatedTime);
        List<c> list = this.paymentInfo;
        return iC + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.jobId;
        String str2 = this.merchantId;
        String str3 = this.status;
        String str4 = this.metadata;
        String str5 = this.statusMeta;
        long j2 = this.creationTime;
        long j3 = this.updatedTime;
        List<c> list = this.paymentInfo;
        StringBuilder sbW = w.w("CreateOrderJob(jobId=", str, ", merchantId=", str2, ", status=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", metadata=", str4, ", statusMeta=");
        k.r(j2, str5, ", creationTime=", sbW);
        l.C(j3, ", updatedTime=", ", paymentInfo=", sbW);
        return a1.m(sbW, list, ")");
    }
}
