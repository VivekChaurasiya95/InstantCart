package in.swiggy.android.tejas.payment.model.createorder;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/payment/model/createorder/c;", "", "", "transactionId", "Ljava/lang/String;", "getTransactionId", "()Ljava/lang/String;", "setTransactionId", "(Ljava/lang/String;)V", "paymentStatus", "getPaymentStatus", "setPaymentStatus", "", "transactionAmount", "D", "getTransactionAmount", "()D", "setTransactionAmount", "(D)V", "paymentType", "getPaymentType", "setPaymentType", "orderContext", "getOrderContext", "setOrderContext", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "getReason", "setReason", "", "creationTime", "J", "getCreationTime", "()J", "setCreationTime", "(J)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(FirebaseAnalytics.Param.TRANSACTION_ID)
    private String transactionId = null;

    @SerializedName("payment_status")
    private String paymentStatus = null;

    @SerializedName("transaction_amount")
    private double transactionAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName(FirebaseAnalytics.Param.PAYMENT_TYPE)
    private String paymentType = null;

    @SerializedName("order_context")
    private String orderContext = null;

    @SerializedName(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE)
    private String reason = null;

    @SerializedName("created_at")
    private long creationTime = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.transactionId, cVar.transactionId) && Intrinsics.e(this.paymentStatus, cVar.paymentStatus) && Double.compare(this.transactionAmount, cVar.transactionAmount) == 0 && Intrinsics.e(this.paymentType, cVar.paymentType) && Intrinsics.e(this.orderContext, cVar.orderContext) && Intrinsics.e(this.reason, cVar.reason) && this.creationTime == cVar.creationTime;
    }

    public final int hashCode() {
        String str = this.transactionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paymentStatus;
        int iB = a1.b(this.transactionAmount, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.paymentType;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.orderContext;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.reason;
        return Long.hashCode(this.creationTime) + ((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.transactionId;
        String str2 = this.paymentStatus;
        double d2 = this.transactionAmount;
        String str3 = this.paymentType;
        String str4 = this.orderContext;
        String str5 = this.reason;
        long j2 = this.creationTime;
        StringBuilder sbW = w.w("CreateOrderPaymentInfo(transactionId=", str, ", paymentStatus=", str2, ", transactionAmount=");
        sbW.append(d2);
        sbW.append(", paymentType=");
        sbW.append(str3);
        androidx.compose.ui.unit.a.z(sbW, ", orderContext=", str4, ", reason=", str5);
        return androidx.compose.ui.unit.a.k(j2, ", creationTime=", ")", sbW);
    }
}
