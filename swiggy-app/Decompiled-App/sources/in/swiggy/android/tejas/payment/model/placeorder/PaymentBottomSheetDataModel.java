package in.swiggy.android.tejas.payment.model.placeorder;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.payment.model.payment.models.PaymentMethodModel;
import in.swiggy.android.tejas.payment.model.swiggypay.SplitPay;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/PaymentBottomSheetDataModel;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "icon", "getIcon", "", "Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMethodModel;", "paymentMethods", "Ljava/util/List;", "getPaymentMethods", "()Ljava/util/List;", "", "paymentAmountWithSplitpay", "Ljava/lang/Double;", "getPaymentAmountWithSplitpay", "()Ljava/lang/Double;", "setPaymentAmountWithSplitpay", "(Ljava/lang/Double;)V", "paymentAmountWithSplitpayWithoutDiscount", "getPaymentAmountWithSplitpayWithoutDiscount", "setPaymentAmountWithSplitpayWithoutDiscount", "swiggyPayEligibleBalance", "getSwiggyPayEligibleBalance", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "splitPay", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "getSplitPay", "()Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "setSplitPay", "(Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentBottomSheetDataModel implements Serializable {

    @SerializedName("failure_icon")
    @NotNull
    private final String icon;

    @SerializedName("failure_message")
    @NotNull
    private final String message;

    @SerializedName("payment_amount_with_splitpay")
    private Double paymentAmountWithSplitpay;

    @SerializedName("payment_amount_with_splitpay_without_discount")
    private Double paymentAmountWithSplitpayWithoutDiscount;

    @SerializedName("payment_methods")
    @NotNull
    private final List<PaymentMethodModel> paymentMethods;

    @SerializedName("splitpay")
    private SplitPay splitPay;

    @SerializedName("swiggy_pay_eligible_balance")
    private final Double swiggyPayEligibleBalance;

    @SerializedName("failure_title")
    @NotNull
    private final String title;

    public PaymentBottomSheetDataModel(String str, String str2, String str3, ArrayList arrayList, Double d2, Double d3, Double d4, SplitPay splitPay) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.title = str;
        this.message = str2;
        this.icon = str3;
        this.paymentMethods = arrayList;
        this.paymentAmountWithSplitpay = d2;
        this.paymentAmountWithSplitpayWithoutDiscount = d3;
        this.swiggyPayEligibleBalance = d4;
        this.splitPay = splitPay;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentBottomSheetDataModel)) {
            return false;
        }
        PaymentBottomSheetDataModel paymentBottomSheetDataModel = (PaymentBottomSheetDataModel) obj;
        return Intrinsics.e(this.title, paymentBottomSheetDataModel.title) && Intrinsics.e(this.message, paymentBottomSheetDataModel.message) && Intrinsics.e(this.icon, paymentBottomSheetDataModel.icon) && Intrinsics.e(this.paymentMethods, paymentBottomSheetDataModel.paymentMethods) && Intrinsics.e(this.paymentAmountWithSplitpay, paymentBottomSheetDataModel.paymentAmountWithSplitpay) && Intrinsics.e(this.paymentAmountWithSplitpayWithoutDiscount, paymentBottomSheetDataModel.paymentAmountWithSplitpayWithoutDiscount) && Intrinsics.e(this.swiggyPayEligibleBalance, paymentBottomSheetDataModel.swiggyPayEligibleBalance) && Intrinsics.e(this.splitPay, paymentBottomSheetDataModel.splitPay);
    }

    public final int hashCode() {
        int iD = l.d(w.b(w.b(this.title.hashCode() * 31, 31, this.message), 31, this.icon), 31, this.paymentMethods);
        Double d2 = this.paymentAmountWithSplitpay;
        int iHashCode = (iD + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.paymentAmountWithSplitpayWithoutDiscount;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.swiggyPayEligibleBalance;
        int iHashCode3 = (iHashCode2 + (d4 == null ? 0 : d4.hashCode())) * 31;
        SplitPay splitPay = this.splitPay;
        return iHashCode3 + (splitPay != null ? splitPay.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.message;
        String str3 = this.icon;
        List<PaymentMethodModel> list = this.paymentMethods;
        Double d2 = this.paymentAmountWithSplitpay;
        Double d3 = this.paymentAmountWithSplitpayWithoutDiscount;
        Double d4 = this.swiggyPayEligibleBalance;
        SplitPay splitPay = this.splitPay;
        StringBuilder sbW = w.w("PaymentBottomSheetDataModel(title=", str, ", message=", str2, ", icon=");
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
