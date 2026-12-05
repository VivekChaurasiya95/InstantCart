package in.swiggy.android.tejas.payment.model.payment.response;

import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0010\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R$\u0010$\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0006¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMethod;", "Ljava/io/Serializable;", "<init>", "()V", "", "mName", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "setMName", "(Ljava/lang/String;)V", "mDisplayName", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setMDisplayName", "", "mEnabled", "Z", "e", "()Z", "setMEnabled", "(Z)V", "mCouponApplicable", "c", "setMCouponApplicable", "mPaymentCode", "g", "setMPaymentCode", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMeta;", "mPaymentMeta", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMeta;", "h", "()Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMeta;", "setMPaymentMeta", "(Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMeta;)V", "isFullView", "setFullView", "splitPayEnabled", "Ljava/lang/Boolean;", "i", "()Ljava/lang/Boolean;", "setSplitPayEnabled", "(Ljava/lang/Boolean;)V", "eligibleBalanceString", "balanceString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PaymentMethod implements Serializable {

    @SerializedName("balance")
    private String balanceString;

    @SerializedName(alternate = {"eligibleBalance"}, value = "eligible_balance")
    private String eligibleBalanceString;

    @SerializedName(alternate = {"fullView"}, value = "full_view")
    private boolean isFullView;

    @SerializedName(alternate = {"couponApplicable"}, value = "coupon_applicable")
    private boolean mCouponApplicable;

    @SerializedName(alternate = {"displayName"}, value = "display_name")
    private String mDisplayName;

    @SerializedName("enabled")
    private boolean mEnabled;

    @SerializedName("name")
    private String mName;

    @SerializedName(alternate = {"paymentCode"}, value = "payment_code")
    private String mPaymentCode;

    @SerializedName("meta")
    private PaymentMeta mPaymentMeta;

    @SerializedName(alternate = {"splitPayEnabled"}, value = "split_pay_enabled")
    private Boolean splitPayEnabled = Boolean.FALSE;

    public final double a() {
        return j.Q(this.balanceString, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public final double b() {
        return j.Q(this.eligibleBalanceString, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getMCouponApplicable() {
        return this.mCouponApplicable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMDisplayName() {
        return this.mDisplayName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getMEnabled() {
        return this.mEnabled;
    }

    public final boolean equals(Object obj) {
        boolean zE;
        boolean zE2;
        boolean zE3;
        if (obj == null || !(obj instanceof PaymentMethod)) {
            return this == obj;
        }
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        String str = this.mName;
        String str2 = paymentMethod.mName;
        if (str == null) {
            zE = str2 == null;
        } else {
            zE = Intrinsics.e(str, str2);
        }
        if (zE) {
            String str3 = this.mDisplayName;
            String str4 = paymentMethod.mDisplayName;
            if (str3 == null) {
                zE2 = str4 == null;
            } else {
                zE2 = Intrinsics.e(str3, str4);
            }
            if (zE2) {
                String str5 = this.mPaymentCode;
                String str6 = paymentMethod.mPaymentCode;
                if (str5 == null) {
                    zE3 = str6 == null;
                } else {
                    zE3 = Intrinsics.e(str5, str6);
                }
                if (zE3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMName() {
        return this.mName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMPaymentCode() {
        return this.mPaymentCode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PaymentMeta getMPaymentMeta() {
        return this.mPaymentMeta;
    }

    public final int hashCode() {
        return (this.mName + ":" + this.mDisplayName).hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getSplitPayEnabled() {
        return this.splitPayEnabled;
    }
}
