package in.swiggy.android.tejas.payment.model.payment.response;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.APIConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR$\u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR$\u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR$\u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010\nR$\u0010*\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\b\"\u0004\b,\u0010\nR$\u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\b\"\u0004\b/\u0010\nR$\u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\nR$\u00103\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR$\u00106\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\b\"\u0004\b8\u0010\nR$\u00109\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\b\"\u0004\b;\u0010\nR$\u0010<\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0006\u001a\u0004\b=\u0010\b\"\u0004\b>\u0010\nR$\u0010?\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0006\u001a\u0004\b@\u0010\b\"\u0004\bA\u0010\nR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010I\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\b\"\u0004\bK\u0010\nR\"\u0010L\u001a\u00020B8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010D\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR$\u0010O\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\b\"\u0004\bQ\u0010\nR$\u0010R\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\b\"\u0004\bT\u0010\nR\"\u0010U\u001a\u00020B8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010D\u001a\u0004\bV\u0010F\"\u0004\bW\u0010HR$\u0010Y\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010_\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\b\"\u0004\ba\u0010\nR$\u0010b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0006\u001a\u0004\bc\u0010\b\"\u0004\bd\u0010\nR$\u0010e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\b\"\u0004\bg\u0010\nR\u001c\u0010h\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bi\u0010\bR\"\u0010k\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bk\u0010\u0011\u001a\u0004\bl\u0010\u0013R\u001c\u0010m\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR$\u0010o\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010u\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010p\u001a\u0004\bv\u0010r\"\u0004\bw\u0010t¨\u0006x"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/PaymentMeta;", "Ljava/io/Serializable;", "<init>", "()V", "", "mIconUrl", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "setMIconUrl", "(Ljava/lang/String;)V", "mPromoMessage", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "setMPromoMessage", "", "Lin/swiggy/android/tejas/payment/model/payment/response/PaymentDefaultLogos;", "mDefaultLogos", "Ljava/util/List;", "q", "()Ljava/util/List;", "setMDefaultLogos", "(Ljava/util/List;)V", "infoText", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "mDisableMessage", "r", "setMDisableMessage", "mCodAssuredMessage", "o", "setMCodAssuredMessage", "mCode", "p", "setMCode", "mCardToken", "m", "setMCardToken", "mCardReference", "l", "setMCardReference", "mCardNumber", "k", "setMCardNumber", "mCardISIN", "i", "setMCardISIN", "mCardExpiryYear", "g", "setMCardExpiryYear", "mCardExpiryMonth", "f", "setMCardExpiryMonth", "mCardType", "n", "setMCardType", "mCardIssuer", "j", "setMCardIssuer", "mCardBrand", "e", "setMCardBrand", "mNickName", "v", "setMNickName", "mNameOnCard", "u", "setMNameOnCard", "", "mIsExpired", "Z", "getMIsExpired", "()Z", "setMIsExpired", "(Z)V", "mCardFingerPrint", "h", "setMCardFingerPrint", "mIsCVVMandatory", "t", "setMIsCVVMandatory", "mPopupMessage", "w", "setMPopupMessage", "paymentDate", "C", "setPaymentDate", "isFoodCard", "E", "setFoodCard", "", "cardBalance", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "setCardBalance", "(Ljava/lang/Double;)V", "ctaMsg", "c", "setCtaMsg", "optInMessage", "A", "setOptInMessage", "optOutMessage", "B", "setOptOutMessage", "bannerMessage", "a", "", "nonEligibleBins", "z", "nonEligibilityReason", "y", "isSecured", "Ljava/lang/Boolean;", "F", "()Ljava/lang/Boolean;", "setSecured", "(Ljava/lang/Boolean;)V", "tokenizeSupport", "D", "setTokenizeSupport", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PaymentMeta implements Serializable {

    @SerializedName(alternate = {"bannerMessage"}, value = "banner_message")
    private final String bannerMessage;

    @SerializedName(alternate = {"cardBalance"}, value = "card_balance")
    private Double cardBalance;

    @SerializedName(alternate = {"ctaMsg"}, value = "cta_msg")
    private String ctaMsg;

    @SerializedName(alternate = {"infoText"}, value = "info_text")
    private final String infoText;

    @SerializedName(alternate = {"isFoodCard"}, value = "is_food_card")
    private boolean isFoodCard;

    @SerializedName(alternate = {"isSecured"}, value = "is_secured")
    private Boolean isSecured;

    @SerializedName(alternate = {"cardBrand"}, value = "card_brand")
    private String mCardBrand;

    @SerializedName(alternate = {"cardExpMonth"}, value = "card_exp_month")
    private String mCardExpiryMonth;

    @SerializedName(alternate = {"cardExpYear"}, value = "card_exp_year")
    private String mCardExpiryYear;

    @SerializedName(alternate = {"cardFingerprint"}, value = "card_fingerprint")
    private String mCardFingerPrint;

    @SerializedName(alternate = {"cardIsin"}, value = "card_isin")
    private String mCardISIN;

    @SerializedName(alternate = {"cardIssuer"}, value = "card_issuer")
    private String mCardIssuer;

    @SerializedName(alternate = {"cardNumber"}, value = "card_number")
    private String mCardNumber;

    @SerializedName(alternate = {"cardReference"}, value = "card_reference")
    private String mCardReference;

    @SerializedName(alternate = {"cardToken"}, value = "card_token")
    private String mCardToken;

    @SerializedName(alternate = {"cardType"}, value = APIConstants.BIN_INFO_CARD_TYPE)
    private String mCardType;

    @SerializedName(alternate = {"codAssuredMessage"}, value = "cod_assured_message")
    private String mCodAssuredMessage;

    @SerializedName("code")
    private String mCode;

    @SerializedName(alternate = {"defaultLogos"}, value = "default_logos")
    @NotNull
    private List<PaymentDefaultLogos> mDefaultLogos = new ArrayList();

    @SerializedName(alternate = {"disableMessage"}, value = "disable_message")
    private String mDisableMessage;

    @SerializedName(alternate = {"iconUrl"}, value = "icon_url")
    private String mIconUrl;

    @SerializedName(alternate = {"cvvMandatory"}, value = "cvv_mandatory")
    private boolean mIsCVVMandatory;

    @SerializedName("expired")
    private boolean mIsExpired;

    @SerializedName(alternate = {"nameOnCard"}, value = "name_on_card")
    private String mNameOnCard;

    @SerializedName("nickname")
    private String mNickName;

    @SerializedName(alternate = {"popupMessage"}, value = "popup_message")
    private String mPopupMessage;

    @SerializedName(alternate = {"promoMsg"}, value = "promo_msg")
    private String mPromoMessage;

    @SerializedName(alternate = {"nonEligibilityReason"}, value = "non_eligibility_reason")
    private final String nonEligibilityReason;

    @SerializedName(alternate = {"nonEligibleBins"}, value = "non_eligible_bins")
    private final List<Long> nonEligibleBins;

    @SerializedName(alternate = {"optInMessage"}, value = "opt_in_message")
    private String optInMessage;

    @SerializedName(alternate = {"optOutMessage"}, value = "opt_out_message")
    private String optOutMessage;

    @SerializedName(alternate = {"dueDateMessage"}, value = "due_date_message")
    private String paymentDate;

    @SerializedName(alternate = {"tokenizeSupport"}, value = "tokenize_support")
    private Boolean tokenizeSupport;

    public PaymentMeta() {
        Boolean bool = Boolean.FALSE;
        this.isSecured = bool;
        this.tokenizeSupport = bool;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getOptInMessage() {
        return this.optInMessage;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getOptOutMessage() {
        return this.optOutMessage;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getPaymentDate() {
        return this.paymentDate;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Boolean getTokenizeSupport() {
        return this.tokenizeSupport;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getIsFoodCard() {
        return this.isFoodCard;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Boolean getIsSecured() {
        return this.isSecured;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBannerMessage() {
        return this.bannerMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getCardBalance() {
        return this.cardBalance;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaMsg() {
        return this.ctaMsg;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getInfoText() {
        return this.infoText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMCardBrand() {
        return this.mCardBrand;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMCardExpiryMonth() {
        return this.mCardExpiryMonth;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMCardExpiryYear() {
        return this.mCardExpiryYear;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMCardFingerPrint() {
        return this.mCardFingerPrint;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getMCardISIN() {
        return this.mCardISIN;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMCardIssuer() {
        return this.mCardIssuer;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getMCardNumber() {
        return this.mCardNumber;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getMCardReference() {
        return this.mCardReference;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getMCardToken() {
        return this.mCardToken;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getMCardType() {
        return this.mCardType;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getMCodAssuredMessage() {
        return this.mCodAssuredMessage;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getMCode() {
        return this.mCode;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final List getMDefaultLogos() {
        return this.mDefaultLogos;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getMDisableMessage() {
        return this.mDisableMessage;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getMIconUrl() {
        return this.mIconUrl;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getMIsCVVMandatory() {
        return this.mIsCVVMandatory;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getMNameOnCard() {
        return this.mNameOnCard;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getMNickName() {
        return this.mNickName;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getMPopupMessage() {
        return this.mPopupMessage;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getMPromoMessage() {
        return this.mPromoMessage;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getNonEligibilityReason() {
        return this.nonEligibilityReason;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final List getNonEligibleBins() {
        return this.nonEligibleBins;
    }
}
