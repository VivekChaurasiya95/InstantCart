package in.swiggy.android.tejas.payment.model.payment.response;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.oldapi.models.cart.SurgeCrouton;
import in.swiggy.android.tejas.payment.model.banner.PaymentBanner;
import in.swiggy.android.tejas.payment.model.swiggypay.SplitPay;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u001c\u0010.\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+R\u001c\u00100\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u001c\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010\u0004\u001a\u0004\b=\u0010\u0006R\u001c\u0010?\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/PaymentContent;", "Ljava/io/Serializable;", "", "mPaymentBannerMessage", "Ljava/lang/String;", "getMPaymentBannerMessage", "()Ljava/lang/String;", "mSwiggySelectMessage", "getMSwiggySelectMessage", "mCartBannerMessage", "getMCartBannerMessage", "", "mCouponApplied", "Z", "getMCouponApplied", "()Z", "mCouponCode", "getMCouponCode", "", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentGroup;", "mPaymentGroup", "Ljava/util/List;", "getMPaymentGroup", "()Ljava/util/List;", "", "itemQuantity", "I", "getItemQuantity", "()I", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "splitpay", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "getSplitpay", "()Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "Lin/swiggy/android/tejas/payment/model/banner/PaymentBanner;", "paymentBanner", "Lin/swiggy/android/tejas/payment/model/banner/PaymentBanner;", "getPaymentBanner", "()Lin/swiggy/android/tejas/payment/model/banner/PaymentBanner;", "", "paymentAmount", "Ljava/lang/Double;", "getPaymentAmount", "()Ljava/lang/Double;", "paymentAmountWithoutDiscount", "getPaymentAmountWithoutDiscount", "paymentAmountWithSplitpay", "getPaymentAmountWithSplitpay", "paymentAmountWithSplitpayWithoutDiscount", "getPaymentAmountWithSplitpayWithoutDiscount", "Lin/swiggy/android/tejas/oldapi/models/cart/SurgeCrouton;", "crouton", "Lin/swiggy/android/tejas/oldapi/models/cart/SurgeCrouton;", "getCrouton", "()Lin/swiggy/android/tejas/oldapi/models/cart/SurgeCrouton;", "Lin/swiggy/android/tejas/payment/model/payment/response/JuspayMerchantMeta;", "juspayMeta", "Lin/swiggy/android/tejas/payment/model/payment/response/JuspayMerchantMeta;", "getJuspayMeta", "()Lin/swiggy/android/tejas/payment/model/payment/response/JuspayMerchantMeta;", "tenant", "getTenant", "Lin/swiggy/android/tejas/payment/model/payment/response/b;", "presentationDetails", "Lin/swiggy/android/tejas/payment/model/payment/response/b;", "getPresentationDetails", "()Lin/swiggy/android/tejas/payment/model/payment/response/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentContent implements Serializable {

    @SerializedName("crouton")
    private final SurgeCrouton crouton;

    @SerializedName("item_quantity")
    private final int itemQuantity;

    @SerializedName("juspay_meta")
    private final JuspayMerchantMeta juspayMeta;

    @SerializedName("cart_banner_message")
    private final String mCartBannerMessage;

    @SerializedName("coupon_applied")
    private final boolean mCouponApplied;

    @SerializedName("coupon_code")
    private final String mCouponCode;

    @SerializedName("payment_banner_message")
    private final String mPaymentBannerMessage;

    @SerializedName("payment_group")
    @NotNull
    private final List<PaymentGroup> mPaymentGroup;

    @SerializedName("swiggy_select_message")
    private final String mSwiggySelectMessage;

    @SerializedName("payment_amount")
    private final Double paymentAmount;

    @SerializedName("payment_amount_with_splitpay")
    private final Double paymentAmountWithSplitpay;

    @SerializedName("payment_amount_with_splitpay_without_discount")
    private final Double paymentAmountWithSplitpayWithoutDiscount;

    @SerializedName("payment_amount_without_discount")
    private final Double paymentAmountWithoutDiscount;

    @SerializedName("banner")
    private final PaymentBanner paymentBanner;

    @SerializedName("presentation_details")
    private final b presentationDetails;

    @SerializedName("splitpay")
    private final SplitPay splitpay;

    @SerializedName("tenant")
    private final String tenant;

    public PaymentContent() {
        ArrayList arrayList = new ArrayList();
        this.mPaymentBannerMessage = null;
        this.mSwiggySelectMessage = null;
        this.mCartBannerMessage = null;
        this.mCouponApplied = false;
        this.mCouponCode = null;
        this.mPaymentGroup = arrayList;
        this.itemQuantity = 0;
        this.splitpay = null;
        this.paymentBanner = null;
        this.paymentAmount = null;
        this.paymentAmountWithoutDiscount = null;
        this.paymentAmountWithSplitpay = null;
        this.paymentAmountWithSplitpayWithoutDiscount = null;
        this.crouton = null;
        this.juspayMeta = null;
        this.tenant = "";
        this.presentationDetails = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentContent)) {
            return false;
        }
        PaymentContent paymentContent = (PaymentContent) obj;
        return Intrinsics.e(this.mPaymentBannerMessage, paymentContent.mPaymentBannerMessage) && Intrinsics.e(this.mSwiggySelectMessage, paymentContent.mSwiggySelectMessage) && Intrinsics.e(this.mCartBannerMessage, paymentContent.mCartBannerMessage) && this.mCouponApplied == paymentContent.mCouponApplied && Intrinsics.e(this.mCouponCode, paymentContent.mCouponCode) && Intrinsics.e(this.mPaymentGroup, paymentContent.mPaymentGroup) && this.itemQuantity == paymentContent.itemQuantity && Intrinsics.e(this.splitpay, paymentContent.splitpay) && Intrinsics.e(this.paymentBanner, paymentContent.paymentBanner) && Intrinsics.e(this.paymentAmount, paymentContent.paymentAmount) && Intrinsics.e(this.paymentAmountWithoutDiscount, paymentContent.paymentAmountWithoutDiscount) && Intrinsics.e(this.paymentAmountWithSplitpay, paymentContent.paymentAmountWithSplitpay) && Intrinsics.e(this.paymentAmountWithSplitpayWithoutDiscount, paymentContent.paymentAmountWithSplitpayWithoutDiscount) && Intrinsics.e(this.crouton, paymentContent.crouton) && Intrinsics.e(this.juspayMeta, paymentContent.juspayMeta) && Intrinsics.e(this.tenant, paymentContent.tenant) && Intrinsics.e(this.presentationDetails, paymentContent.presentationDetails);
    }

    public final int hashCode() {
        String str = this.mPaymentBannerMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mSwiggySelectMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mCartBannerMessage;
        int iC = w.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.mCouponApplied);
        String str4 = this.mCouponCode;
        int iB = l.b(this.itemQuantity, l.d((iC + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.mPaymentGroup), 31);
        SplitPay splitPay = this.splitpay;
        int iHashCode3 = (iB + (splitPay == null ? 0 : splitPay.hashCode())) * 31;
        PaymentBanner paymentBanner = this.paymentBanner;
        int iHashCode4 = (iHashCode3 + (paymentBanner == null ? 0 : paymentBanner.hashCode())) * 31;
        Double d2 = this.paymentAmount;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.paymentAmountWithoutDiscount;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.paymentAmountWithSplitpay;
        int iHashCode7 = (iHashCode6 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.paymentAmountWithSplitpayWithoutDiscount;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        SurgeCrouton surgeCrouton = this.crouton;
        int iHashCode9 = (iHashCode8 + (surgeCrouton == null ? 0 : surgeCrouton.hashCode())) * 31;
        JuspayMerchantMeta juspayMerchantMeta = this.juspayMeta;
        int iHashCode10 = (iHashCode9 + (juspayMerchantMeta == null ? 0 : juspayMerchantMeta.hashCode())) * 31;
        String str5 = this.tenant;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        b bVar = this.presentationDetails;
        return iHashCode11 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.mPaymentBannerMessage;
        String str2 = this.mSwiggySelectMessage;
        String str3 = this.mCartBannerMessage;
        boolean z = this.mCouponApplied;
        String str4 = this.mCouponCode;
        List<PaymentGroup> list = this.mPaymentGroup;
        int i2 = this.itemQuantity;
        SplitPay splitPay = this.splitpay;
        PaymentBanner paymentBanner = this.paymentBanner;
        Double d2 = this.paymentAmount;
        Double d3 = this.paymentAmountWithoutDiscount;
        Double d4 = this.paymentAmountWithSplitpay;
        Double d5 = this.paymentAmountWithSplitpayWithoutDiscount;
        SurgeCrouton surgeCrouton = this.crouton;
        JuspayMerchantMeta juspayMerchantMeta = this.juspayMeta;
        String str5 = this.tenant;
        b bVar = this.presentationDetails;
        StringBuilder sbW = w.w("PaymentContent(mPaymentBannerMessage=", str, ", mSwiggySelectMessage=", str2, ", mCartBannerMessage=");
        androidx.compose.ui.unit.a.A(sbW, str3, ", mCouponApplied=", z, ", mCouponCode=");
        androidx.activity.a.A(sbW, str4, ", mPaymentGroup=", list, ", itemQuantity=");
        sbW.append(i2);
        sbW.append(", splitpay=");
        sbW.append(splitPay);
        sbW.append(", paymentBanner=");
        sbW.append(paymentBanner);
        sbW.append(", paymentAmount=");
        sbW.append(d2);
        sbW.append(", paymentAmountWithoutDiscount=");
        sbW.append(d3);
        sbW.append(", paymentAmountWithSplitpay=");
        sbW.append(d4);
        sbW.append(", paymentAmountWithSplitpayWithoutDiscount=");
        sbW.append(d5);
        sbW.append(", crouton=");
        sbW.append(surgeCrouton);
        sbW.append(", juspayMeta=");
        sbW.append(juspayMerchantMeta);
        sbW.append(", tenant=");
        sbW.append(str5);
        sbW.append(", presentationDetails=");
        sbW.append(bVar);
        sbW.append(")");
        return sbW.toString();
    }
}
