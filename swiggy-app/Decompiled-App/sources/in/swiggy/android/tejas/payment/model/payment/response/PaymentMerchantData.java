package in.swiggy.android.tejas.payment.model.payment.response;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMerchantData;", "Ljava/io/Serializable;", "", "mMerchantIdCard", "Ljava/lang/String;", "getMMerchantIdCard", "()Ljava/lang/String;", "mMerchantIdNB", "getMMerchantIdNB", "mMerchantNameCard", "getMMerchantNameCard", "mMerchantNameNB", "getMMerchantNameNB", "mReturnToUrl", "getMReturnToUrl", "mClientId", "getMClientId", "", "collectFoldSize", "Ljava/lang/Integer;", "getCollectFoldSize", "()Ljava/lang/Integer;", "intentFoldSize", "getIntentFoldSize", "Lin/swiggy/android/tejas/payment/model/payment/response/a;", "ribbon", "Lin/swiggy/android/tejas/payment/model/payment/response/a;", "getRibbon", "()Lin/swiggy/android/tejas/payment/model/payment/response/a;", "bannerMessage", "getBannerMessage", "disableMessage", "getDisableMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentMerchantData implements Serializable {

    @SerializedName("merchant_id_card")
    private final String mMerchantIdCard = null;

    @SerializedName("merchant_id_nb")
    private final String mMerchantIdNB = null;

    @SerializedName("merchant_name_card")
    private final String mMerchantNameCard = null;

    @SerializedName("merchant_name_nb")
    private final String mMerchantNameNB = null;

    @SerializedName("return_to_url")
    private final String mReturnToUrl = null;

    @SerializedName(PaymentConstants.CLIENT_ID)
    private final String mClientId = null;

    @SerializedName("collect_fold_size")
    private final Integer collectFoldSize = null;

    @SerializedName("intent_fold_size")
    private final Integer intentFoldSize = null;

    @SerializedName("ribbon")
    private final a ribbon = null;

    @SerializedName("banner_message")
    private final String bannerMessage = null;

    @SerializedName("disable_message")
    private final String disableMessage = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentMerchantData)) {
            return false;
        }
        PaymentMerchantData paymentMerchantData = (PaymentMerchantData) obj;
        return Intrinsics.e(this.mMerchantIdCard, paymentMerchantData.mMerchantIdCard) && Intrinsics.e(this.mMerchantIdNB, paymentMerchantData.mMerchantIdNB) && Intrinsics.e(this.mMerchantNameCard, paymentMerchantData.mMerchantNameCard) && Intrinsics.e(this.mMerchantNameNB, paymentMerchantData.mMerchantNameNB) && Intrinsics.e(this.mReturnToUrl, paymentMerchantData.mReturnToUrl) && Intrinsics.e(this.mClientId, paymentMerchantData.mClientId) && Intrinsics.e(this.collectFoldSize, paymentMerchantData.collectFoldSize) && Intrinsics.e(this.intentFoldSize, paymentMerchantData.intentFoldSize) && Intrinsics.e(this.ribbon, paymentMerchantData.ribbon) && Intrinsics.e(this.bannerMessage, paymentMerchantData.bannerMessage) && Intrinsics.e(this.disableMessage, paymentMerchantData.disableMessage);
    }

    public final int hashCode() {
        String str = this.mMerchantIdCard;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mMerchantIdNB;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mMerchantNameCard;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mMerchantNameNB;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mReturnToUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mClientId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.collectFoldSize;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.intentFoldSize;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        a aVar = this.ribbon;
        int iHashCode9 = (iHashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str7 = this.bannerMessage;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.disableMessage;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.mMerchantIdCard;
        String str2 = this.mMerchantIdNB;
        String str3 = this.mMerchantNameCard;
        String str4 = this.mMerchantNameNB;
        String str5 = this.mReturnToUrl;
        String str6 = this.mClientId;
        Integer num = this.collectFoldSize;
        Integer num2 = this.intentFoldSize;
        a aVar = this.ribbon;
        String str7 = this.bannerMessage;
        String str8 = this.disableMessage;
        StringBuilder sbW = w.w("PaymentMerchantData(mMerchantIdCard=", str, ", mMerchantIdNB=", str2, ", mMerchantNameCard=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", mMerchantNameNB=", str4, ", mReturnToUrl=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", mClientId=", str6, ", collectFoldSize=");
        a1.A(sbW, num, ", intentFoldSize=", num2, ", ribbon=");
        sbW.append(aVar);
        sbW.append(", bannerMessage=");
        sbW.append(str7);
        sbW.append(", disableMessage=");
        return l.v(sbW, str8, ")");
    }
}
