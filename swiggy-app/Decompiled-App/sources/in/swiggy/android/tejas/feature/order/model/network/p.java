package in.swiggy.android.tejas.feature.order.model.network;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/p;", "", "", "transactionId", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "setTransactionId", "(Ljava/lang/String;)V", "paymentStatus", "b", "setPaymentStatus", "", "transactionAmount", "D", "getTransactionAmount", "()D", "setTransactionAmount", "(D)V", "paymentType", "c", "setPaymentType", "paymentMethod", "a", "setPaymentMethod", "orderContext", "getOrderContext", "setOrderContext", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "getReason", "setReason", "", "creationTime", "J", "getCreationTime", "()J", "setCreationTime", "(J)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class p {

    @SerializedName(alternate = {"transactionId"}, value = FirebaseAnalytics.Param.TRANSACTION_ID)
    private String transactionId = null;

    @SerializedName(alternate = {"paymentStatus"}, value = "payment_status")
    private String paymentStatus = null;

    @SerializedName(alternate = {"transactionAmount"}, value = "transaction_amount")
    private double transactionAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName(alternate = {"paymentType"}, value = FirebaseAnalytics.Param.PAYMENT_TYPE)
    private String paymentType = null;

    @SerializedName(alternate = {"paymentMethod"}, value = "payment_method")
    private String paymentMethod = null;

    @SerializedName(alternate = {"orderContext"}, value = "order_context")
    private String orderContext = null;

    @SerializedName(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE)
    private String reason = null;

    @SerializedName(alternate = {"createdAt"}, value = "created_at")
    private long creationTime = 0;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPaymentStatus() {
        return this.paymentStatus;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.transactionId, pVar.transactionId) && Intrinsics.e(this.paymentStatus, pVar.paymentStatus) && Double.compare(this.transactionAmount, pVar.transactionAmount) == 0 && Intrinsics.e(this.paymentType, pVar.paymentType) && Intrinsics.e(this.paymentMethod, pVar.paymentMethod) && Intrinsics.e(this.orderContext, pVar.orderContext) && Intrinsics.e(this.reason, pVar.reason) && this.creationTime == pVar.creationTime;
    }

    public final int hashCode() {
        String str = this.transactionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paymentStatus;
        int iB = a1.b(this.transactionAmount, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.paymentType;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentMethod;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orderContext;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.reason;
        return Long.hashCode(this.creationTime) + ((iHashCode4 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.transactionId;
        String str2 = this.paymentStatus;
        double d2 = this.transactionAmount;
        String str3 = this.paymentType;
        String str4 = this.paymentMethod;
        String str5 = this.orderContext;
        String str6 = this.reason;
        long j2 = this.creationTime;
        StringBuilder sbW = w.w("DashPaymentInfo(transactionId=", str, ", paymentStatus=", str2, ", transactionAmount=");
        sbW.append(d2);
        sbW.append(", paymentType=");
        sbW.append(str3);
        androidx.compose.ui.unit.a.z(sbW, ", paymentMethod=", str4, ", orderContext=", str5);
        a1.B(sbW, ", reason=", str6, ", creationTime=");
        return w.i(j2, ")", sbW);
    }
}
