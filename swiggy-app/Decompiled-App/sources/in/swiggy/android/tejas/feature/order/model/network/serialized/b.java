package in.swiggy.android.tejas.feature.order.model.network.serialized;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.order.model.network.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR*\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/serialized/b;", "", "", "jobId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setJobId", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setMerchantId", "status", "g", "setStatus", "metadata", "e", "setMetadata", "statusMeta", "h", "setStatusMeta", "customerMeta", "b", "setCustomerMeta", "", "creationTime", "J", "a", "()J", "setCreationTime", "(J)V", "updatedTime", "i", "setUpdatedTime", "dineoutSubpage", "getDineoutSubpage", "setDineoutSubpage", "", "Lin/swiggy/android/tejas/feature/order/model/network/p;", "paymentInfo", "Ljava/util/List;", "f", "()Ljava/util/List;", "setPaymentInfo", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(alternate = {"orderJobId"}, value = "order_job_id")
    private String jobId = null;

    @SerializedName(alternate = {PaymentConstants.MERCHANT_ID_CAMEL}, value = PaymentConstants.MERCHANT_ID)
    private String merchantId = null;

    @SerializedName("status")
    private String status = null;

    @SerializedName("metadata")
    private String metadata = null;

    @SerializedName(alternate = {"statusMeta"}, value = "status_meta")
    private String statusMeta = null;

    @SerializedName(alternate = {"customerInfo"}, value = "customer_info")
    private String customerMeta = null;

    @SerializedName(alternate = {"createdAt"}, value = "created_at")
    private long creationTime = 0;

    @SerializedName(alternate = {"updatedAt"}, value = "updated_at")
    private long updatedTime = 0;

    @SerializedName(alternate = {"dineoutSubpage"}, value = "dineout_subpage")
    private String dineoutSubpage = null;

    @SerializedName(alternate = {"paymentInfo"}, value = "payment_info")
    private List<p> paymentInfo = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCustomerMeta() {
        return this.customerMeta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.jobId, bVar.jobId) && Intrinsics.e(this.merchantId, bVar.merchantId) && Intrinsics.e(this.status, bVar.status) && Intrinsics.e(this.metadata, bVar.metadata) && Intrinsics.e(this.statusMeta, bVar.statusMeta) && Intrinsics.e(this.customerMeta, bVar.customerMeta) && this.creationTime == bVar.creationTime && this.updatedTime == bVar.updatedTime && Intrinsics.e(this.dineoutSubpage, bVar.dineoutSubpage) && Intrinsics.e(this.paymentInfo, bVar.paymentInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getPaymentInfo() {
        return this.paymentInfo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getStatusMeta() {
        return this.statusMeta;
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.customerMeta;
        int iC = l.c(l.c((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.creationTime), 31, this.updatedTime);
        String str7 = this.dineoutSubpage;
        int iHashCode6 = (iC + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<p> list = this.paymentInfo;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getUpdatedTime() {
        return this.updatedTime;
    }

    public final String toString() {
        String str = this.jobId;
        String str2 = this.merchantId;
        String str3 = this.status;
        String str4 = this.metadata;
        String str5 = this.statusMeta;
        String str6 = this.customerMeta;
        long j2 = this.creationTime;
        long j3 = this.updatedTime;
        String str7 = this.dineoutSubpage;
        List<p> list = this.paymentInfo;
        StringBuilder sbW = w.w("DashSerializedOrderJob(jobId=", str, ", merchantId=", str2, ", status=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", metadata=", str4, ", statusMeta=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", customerMeta=", str6, ", creationTime=");
        sbW.append(j2);
        l.C(j3, ", updatedTime=", ", dineoutSubpage=", sbW);
        return h.q(sbW, str7, ", paymentInfo=", list, ")");
    }
}
