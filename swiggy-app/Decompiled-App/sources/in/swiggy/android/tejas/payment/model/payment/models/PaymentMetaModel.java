package in.swiggy.android.tejas.payment.model.payment.models;

import android.graphics.drawable.Drawable;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentDefaultLogos;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\u0011R$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\u0011R$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\u0011R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\u0011R$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\u0011R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\u0011R$\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\u0011R*\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0004\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\u0011R$\u00109\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0004\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\u0011R$\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0004\u001a\u0004\b=\u0010\u0006\"\u0004\b>\u0010\u0011R*\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00101\u001a\u0004\bA\u00103\"\u0004\bB\u00105R$\u0010C\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0004\u001a\u0004\bD\u0010\u0006\"\u0004\bE\u0010\u0011¨\u0006F"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/models/PaymentMetaModel;", "Ljava/io/Serializable;", "", "mCode", "Ljava/lang/String;", "getMCode", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/payment/model/payment/models/CardData;", "cardData", "Lin/swiggy/android/tejas/payment/model/payment/models/CardData;", "getCardData", "()Lin/swiggy/android/tejas/payment/model/payment/models/CardData;", "setCardData", "(Lin/swiggy/android/tejas/payment/model/payment/models/CardData;)V", "mIconUrl", "getMIconUrl", "g", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "mIconResourceId", "Landroid/graphics/drawable/Drawable;", "getMIconResourceId", "()Landroid/graphics/drawable/Drawable;", "setMIconResourceId", "(Landroid/graphics/drawable/Drawable;)V", "mPromoMessage", "getMPromoMessage", "i", "infoText", "getInfoText", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "mDisableMessage", "getMDisableMessage", "f", "mCodAssuredMessage", "getMCodAssuredMessage", "e", "mPopupMessage", "getMPopupMessage", "h", "paymentDate", "getPaymentDate", "n", "bannerMessage", "getBannerMessage", "a", "", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentDefaultLogos;", "defaultLogos", "Ljava/util/List;", "getDefaultLogos", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "ctaMsg", "getCtaMsg", "b", "optInMessage", "getOptInMessage", "l", "optOutMessage", "getOptOutMessage", "m", "", "nonEligibleBins", "getNonEligibleBins", "k", "nonEligibilityReason", "getNonEligibilityReason", "j", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentMetaModel implements Serializable {
    private String bannerMessage;
    private CardData cardData;
    private String ctaMsg;
    private List<PaymentDefaultLogos> defaultLogos;
    private String infoText;
    private String mCodAssuredMessage;
    private final String mCode;
    private String mDisableMessage;
    private Drawable mIconResourceId;
    private String mIconUrl;
    private String mPopupMessage;
    private String mPromoMessage;
    private String nonEligibilityReason;
    private List<Long> nonEligibleBins;
    private String optInMessage;
    private String optOutMessage;
    private String paymentDate;

    public PaymentMetaModel(String str, CardData cardData) {
        this.mCode = str;
        this.cardData = cardData;
    }

    public final void a(String str) {
        this.bannerMessage = str;
    }

    public final void b(String str) {
        this.ctaMsg = str;
    }

    public final void c(List list) {
        this.defaultLogos = list;
    }

    public final void d(String str) {
        this.infoText = str;
    }

    public final void e(String str) {
        this.mCodAssuredMessage = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentMetaModel)) {
            return false;
        }
        PaymentMetaModel paymentMetaModel = (PaymentMetaModel) obj;
        return Intrinsics.e(this.mCode, paymentMetaModel.mCode) && Intrinsics.e(this.cardData, paymentMetaModel.cardData);
    }

    public final void f(String str) {
        this.mDisableMessage = str;
    }

    public final void g(String str) {
        this.mIconUrl = str;
    }

    public final void h(String str) {
        this.mPopupMessage = str;
    }

    public final int hashCode() {
        String str = this.mCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CardData cardData = this.cardData;
        return iHashCode + (cardData != null ? cardData.hashCode() : 0);
    }

    public final void i(String str) {
        this.mPromoMessage = str;
    }

    public final void j(String str) {
        this.nonEligibilityReason = str;
    }

    public final void k(List list) {
        this.nonEligibleBins = list;
    }

    public final void l(String str) {
        this.optInMessage = str;
    }

    public final void m(String str) {
        this.optOutMessage = str;
    }

    public final void n(String str) {
        this.paymentDate = str;
    }

    public final String toString() {
        return "PaymentMetaModel(mCode=" + this.mCode + ", cardData=" + this.cardData + ")";
    }
}
