package in.swiggy.android.tejas.payment.model.createorder;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\"\u0010-\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/payment/model/createorder/f;", "", "", "paymentMethod", "Ljava/lang/String;", "getPaymentMethod", "()Ljava/lang/String;", "setPaymentMethod", "(Ljava/lang/String;)V", "paymentTxnId", "getPaymentTxnId", "setPaymentTxnId", "Lin/swiggy/android/tejas/feature/payment/f;", "phoenPeRequisite", "Lin/swiggy/android/tejas/feature/payment/f;", "getPhoenPeRequisite", "()Lin/swiggy/android/tejas/feature/payment/f;", "setPhoenPeRequisite", "(Lin/swiggy/android/tejas/feature/payment/f;)V", "Lin/swiggy/android/tejas/feature/payment/a;", "amazonPayRequisites", "Lin/swiggy/android/tejas/feature/payment/a;", "getAmazonPayRequisites", "()Lin/swiggy/android/tejas/feature/payment/a;", "setAmazonPayRequisites", "(Lin/swiggy/android/tejas/feature/payment/a;)V", "Lin/swiggy/android/tejas/feature/order/g;", "juspayMeta", "Lin/swiggy/android/tejas/feature/order/g;", "getJuspayMeta", "()Lin/swiggy/android/tejas/feature/order/g;", "Lin/swiggy/android/tejas/feature/payment/b;", "juspayWalletMeta", "Lin/swiggy/android/tejas/feature/payment/b;", "getJuspayWalletMeta", "()Lin/swiggy/android/tejas/feature/payment/b;", "passId", "getPassId", "setPassId", "upiIntentUrl", "getUpiIntentUrl", "setUpiIntentUrl", "confirmationTimeInMinutes", "getConfirmationTimeInMinutes", "setConfirmationTimeInMinutes", "upiIntentConfirmTimeMilli", "getUpiIntentConfirmTimeMilli", "setUpiIntentConfirmTimeMilli", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("amazonPayResponse")
    private in.swiggy.android.tejas.feature.payment.a amazonPayRequisites;

    @SerializedName("confirmationTimeMinutes")
    private String confirmationTimeInMinutes;

    @SerializedName("juspay_meta")
    private final in.swiggy.android.tejas.feature.order.g juspayMeta;

    @SerializedName("juspay_wallet_redirect_meta")
    private final in.swiggy.android.tejas.feature.payment.b juspayWalletMeta;

    @SerializedName("paasId")
    private String passId;

    @SerializedName("paymentMethod")
    @NotNull
    private String paymentMethod;

    @SerializedName("paymentTxnId")
    @NotNull
    private String paymentTxnId;

    @SerializedName("phonePeApiRequisites")
    private in.swiggy.android.tejas.feature.payment.f phoenPeRequisite;

    @SerializedName("upiIntentConfirmTimeInMs")
    @NotNull
    private String upiIntentConfirmTimeMilli;

    @SerializedName("upiIntentUrl")
    private String upiIntentUrl;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.paymentMethod, fVar.paymentMethod) && Intrinsics.e(this.paymentTxnId, fVar.paymentTxnId) && Intrinsics.e(this.phoenPeRequisite, fVar.phoenPeRequisite) && Intrinsics.e(this.amazonPayRequisites, fVar.amazonPayRequisites) && Intrinsics.e(this.juspayMeta, fVar.juspayMeta) && Intrinsics.e(this.juspayWalletMeta, fVar.juspayWalletMeta) && Intrinsics.e(this.passId, fVar.passId) && Intrinsics.e(this.upiIntentUrl, fVar.upiIntentUrl) && Intrinsics.e(this.confirmationTimeInMinutes, fVar.confirmationTimeInMinutes) && Intrinsics.e(this.upiIntentConfirmTimeMilli, fVar.upiIntentConfirmTimeMilli);
    }

    public final int hashCode() {
        int iB = w.b(this.paymentMethod.hashCode() * 31, 31, this.paymentTxnId);
        in.swiggy.android.tejas.feature.payment.f fVar = this.phoenPeRequisite;
        int iHashCode = (iB + (fVar == null ? 0 : fVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.payment.a aVar = this.amazonPayRequisites;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.order.g gVar = this.juspayMeta;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.payment.b bVar = this.juspayWalletMeta;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.passId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.upiIntentUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmationTimeInMinutes;
        return this.upiIntentConfirmTimeMilli.hashCode() + ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.paymentMethod;
        String str2 = this.paymentTxnId;
        in.swiggy.android.tejas.feature.payment.f fVar = this.phoenPeRequisite;
        in.swiggy.android.tejas.feature.payment.a aVar = this.amazonPayRequisites;
        in.swiggy.android.tejas.feature.order.g gVar = this.juspayMeta;
        in.swiggy.android.tejas.feature.payment.b bVar = this.juspayWalletMeta;
        String str3 = this.passId;
        String str4 = this.upiIntentUrl;
        String str5 = this.confirmationTimeInMinutes;
        String str6 = this.upiIntentConfirmTimeMilli;
        StringBuilder sbW = w.w("CreateTransactionDetails(paymentMethod=", str, ", paymentTxnId=", str2, ", phoenPeRequisite=");
        sbW.append(fVar);
        sbW.append(", amazonPayRequisites=");
        sbW.append(aVar);
        sbW.append(", juspayMeta=");
        sbW.append(gVar);
        sbW.append(", juspayWalletMeta=");
        sbW.append(bVar);
        sbW.append(", passId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", upiIntentUrl=", str4, ", confirmationTimeInMinutes=");
        return l.w(sbW, str5, ", upiIntentConfirmTimeMilli=", str6, ")");
    }
}
