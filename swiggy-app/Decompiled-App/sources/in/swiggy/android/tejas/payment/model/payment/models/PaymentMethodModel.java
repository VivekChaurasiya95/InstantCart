package in.swiggy.android.tejas.payment.model.payment.models;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u0010-\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0011\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010\u0015R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\"\u00103\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0011\u001a\u0004\b4\u0010\u0013\"\u0004\b5\u0010\u0015R\"\u00106\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0011\u001a\u0004\b6\u0010\u0013\"\u0004\b7\u0010\u0015R\"\u00108\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0011\u001a\u0004\b8\u0010\u0013\"\u0004\b9\u0010\u0015R\"\u0010:\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0011\u001a\u0004\b;\u0010\u0013\"\u0004\b<\u0010\u0015R\"\u0010=\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0011\u001a\u0004\b=\u0010\u0013\"\u0004\b>\u0010\u0015R\"\u0010?\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0011\u001a\u0004\b?\u0010\u0013\"\u0004\b@\u0010\u0015¨\u0006A"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMethodModel;", "Ljava/io/Serializable;", "", "mName", "Ljava/lang/String;", "getMName", "()Ljava/lang/String;", "setMName", "(Ljava/lang/String;)V", "paymentType", "getPaymentType", "setPaymentType", "mDisplayName", "getMDisplayName", "setMDisplayName", "", "mEnabled", "Z", "getMEnabled", "()Z", "setMEnabled", "(Z)V", "mCouponApplicable", "getMCouponApplicable", "setMCouponApplicable", "mPaymentCode", "getMPaymentCode", "setMPaymentCode", "Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "mPaymentMeta", "Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "getMPaymentMeta", "()Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "setMPaymentMeta", "(Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;)V", "", "walletBalance", "D", "getWalletBalance", "()D", "setWalletBalance", "(D)V", "eligibleBalance", "getEligibleBalance", "setEligibleBalance", "splitPayEnabled", "getSplitPayEnabled", "setSplitPayEnabled", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "showPaymentSelectedTick", "getShowPaymentSelectedTick", "setShowPaymentSelectedTick", "isFullView", "setFullView", "isBothFoodCardAndNormalCard", "setBothFoodCardAndNormalCard", "savePaymentMethod", "getSavePaymentMethod", "setSavePaymentMethod", "isNewCardFromAccount", "setNewCardFromAccount", "isLimitless", "setLimitless", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentMethodModel implements Serializable {
    private double eligibleBalance;
    private boolean isFullView;
    private boolean isLimitless;
    private boolean isNewCardFromAccount;
    private boolean mCouponApplicable;
    private String mDisplayName;
    private boolean mEnabled;
    private String mName;
    private String mPaymentCode;
    private PaymentMetaModel mPaymentMeta;

    @NotNull
    private String paymentType;
    private boolean splitPayEnabled;
    private double walletBalance;
    private String phoneNumber = "";
    private boolean showPaymentSelectedTick = true;
    private boolean isBothFoodCardAndNormalCard = true;
    private boolean savePaymentMethod = true;

    public PaymentMethodModel(String str, String str2, String str3, boolean z, boolean z2, String str4, PaymentMetaModel paymentMetaModel, double d2, double d3, boolean z3) {
        this.mName = str;
        this.paymentType = str2;
        this.mDisplayName = str3;
        this.mEnabled = z;
        this.mCouponApplicable = z2;
        this.mPaymentCode = str4;
        this.mPaymentMeta = paymentMetaModel;
        this.walletBalance = d2;
        this.eligibleBalance = d3;
        this.splitPayEnabled = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentMethodModel)) {
            return false;
        }
        PaymentMethodModel paymentMethodModel = (PaymentMethodModel) obj;
        return Intrinsics.e(this.mName, paymentMethodModel.mName) && Intrinsics.e(this.paymentType, paymentMethodModel.paymentType) && Intrinsics.e(this.mDisplayName, paymentMethodModel.mDisplayName) && this.mEnabled == paymentMethodModel.mEnabled && this.mCouponApplicable == paymentMethodModel.mCouponApplicable && Intrinsics.e(this.mPaymentCode, paymentMethodModel.mPaymentCode) && Intrinsics.e(this.mPaymentMeta, paymentMethodModel.mPaymentMeta) && Double.compare(this.walletBalance, paymentMethodModel.walletBalance) == 0 && Double.compare(this.eligibleBalance, paymentMethodModel.eligibleBalance) == 0 && this.splitPayEnabled == paymentMethodModel.splitPayEnabled && Intrinsics.e(this.phoneNumber, paymentMethodModel.phoneNumber);
    }

    public final int hashCode() {
        String str = this.mName;
        int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.paymentType);
        String str2 = this.mDisplayName;
        int iC = w.c(w.c((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.mEnabled), 31, this.mCouponApplicable);
        String str3 = this.mPaymentCode;
        int iHashCode = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        PaymentMetaModel paymentMetaModel = this.mPaymentMeta;
        int iC2 = w.c(a1.b(this.eligibleBalance, a1.b(this.walletBalance, (iHashCode + (paymentMetaModel == null ? 0 : paymentMetaModel.hashCode())) * 31, 31), 31), 31, this.splitPayEnabled);
        String str4 = this.phoneNumber;
        return iC2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.mDisplayName;
        return str == null ? "" : str;
    }
}
