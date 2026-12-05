package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentMethod;
import in.swiggy.android.tejas.payment.model.swiggypay.SplitPay;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "h", "()Ljava/lang/String;", "message", "b", "icon", "a", "", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMethod;", "paymentMethods", "Ljava/util/List;", "e", "()Ljava/util/List;", "", "paymentAmountWithSplitpay", "Ljava/lang/Double;", "c", "()Ljava/lang/Double;", "setPaymentAmountWithSplitpay", "(Ljava/lang/Double;)V", "paymentAmountWithSplitpayWithoutDiscount", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setPaymentAmountWithSplitpayWithoutDiscount", "swiggyPayEligibleBalance", "g", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "splitPay", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "f", "()Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "setSplitPay", "(Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(alternate = {"failureIcon"}, value = "failure_icon")
    @NotNull
    private final String icon;

    @SerializedName(alternate = {"failureMessage"}, value = "failure_message")
    @NotNull
    private final String message;

    @SerializedName(alternate = {"paymentAmountWithSplitpay"}, value = "payment_amount_with_splitpay")
    private Double paymentAmountWithSplitpay;

    @SerializedName(alternate = {"paymentAmountWithSplitpayWithoutDiscount"}, value = "payment_amount_with_splitpay_without_discount")
    private Double paymentAmountWithSplitpayWithoutDiscount;

    @SerializedName(alternate = {"paymentMethods"}, value = "payment_methods")
    private final List<PaymentMethod> paymentMethods;

    @SerializedName("splitpay")
    private SplitPay splitPay;

    @SerializedName(alternate = {"swiggyPayEligibleBalance"}, value = "swiggy_pay_eligible_balance")
    private final Double swiggyPayEligibleBalance;

    @SerializedName(alternate = {"failureTitle"}, value = "failure_title")
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getPaymentAmountWithSplitpay() {
        return this.paymentAmountWithSplitpay;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Double getPaymentAmountWithSplitpayWithoutDiscount() {
        return this.paymentAmountWithSplitpayWithoutDiscount;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getPaymentMethods() {
        return this.paymentMethods;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.message, cVar.message) && Intrinsics.e(this.icon, cVar.icon) && Intrinsics.e(this.paymentMethods, cVar.paymentMethods) && Intrinsics.e(this.paymentAmountWithSplitpay, cVar.paymentAmountWithSplitpay) && Intrinsics.e(this.paymentAmountWithSplitpayWithoutDiscount, cVar.paymentAmountWithSplitpayWithoutDiscount) && Intrinsics.e(this.swiggyPayEligibleBalance, cVar.swiggyPayEligibleBalance) && Intrinsics.e(this.splitPay, cVar.splitPay);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SplitPay getSplitPay() {
        return this.splitPay;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getSwiggyPayEligibleBalance() {
        return this.swiggyPayEligibleBalance;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.title.hashCode() * 31, 31, this.message), 31, this.icon);
        List<PaymentMethod> list = this.paymentMethods;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        Double d2 = this.paymentAmountWithSplitpay;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.paymentAmountWithSplitpayWithoutDiscount;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.swiggyPayEligibleBalance;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        SplitPay splitPay = this.splitPay;
        return iHashCode4 + (splitPay != null ? splitPay.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.message;
        String str3 = this.icon;
        List<PaymentMethod> list = this.paymentMethods;
        Double d2 = this.paymentAmountWithSplitpay;
        Double d3 = this.paymentAmountWithSplitpayWithoutDiscount;
        Double d4 = this.swiggyPayEligibleBalance;
        SplitPay splitPay = this.splitPay;
        StringBuilder sbW = w.w("PaymentBottomSheetData(title=", str, ", message=", str2, ", icon=");
        androidx.activity.a.A(sbW, str3, ", paymentMethods=", list, ", paymentAmountWithSplitpay=");
        sbW.append(d2);
        sbW.append(", paymentAmountWithSplitpayWithoutDiscount=");
        sbW.append(d3);
        sbW.append(", swiggyPayEligibleBalance=");
        sbW.append(d4);
        sbW.append(", splitPay=");
        sbW.append(splitPay);
        sbW.append(")");
        return sbW.toString();
    }
}
