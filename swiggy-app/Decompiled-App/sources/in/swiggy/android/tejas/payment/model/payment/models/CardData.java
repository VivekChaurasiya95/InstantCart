package in.swiggy.android.tejas.payment.model.payment.models;

import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.tejas.utils.CardBrandType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u0000 U2\u00020\u0001:\u0001VR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010&\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R$\u00104\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0004\u001a\u0004\b5\u0010\u0006\"\u0004\b6\u0010\bR$\u00107\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0004\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010\bR$\u0010:\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010&\u001a\u0004\b:\u0010(\"\u0004\b;\u0010*R$\u0010<\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R$\u0010?\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0004\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\bR$\u0010B\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0004\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010L\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0006\"\u0004\bN\u0010\bR\"\u0010O\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/models/CardData;", "Ljava/io/Serializable;", "", "mCardToken", "Ljava/lang/String;", "getMCardToken", "()Ljava/lang/String;", "setMCardToken", "(Ljava/lang/String;)V", "mCardReference", "getMCardReference", "setMCardReference", "mCardNumber", "getMCardNumber", "setMCardNumber", "mCardISIN", "getMCardISIN", "setMCardISIN", "mCardExpiryYear", "getMCardExpiryYear", "setMCardExpiryYear", "mCardExpiryMonth", "getMCardExpiryMonth", "setMCardExpiryMonth", "mCardType", "getMCardType", "setMCardType", "mCardBrand", "getMCardBrand", "setMCardBrand", "cardIssuerName", "getCardIssuerName", "setCardIssuerName", "mNameOnCard", "getMNameOnCard", "setMNameOnCard", "", "mIsCVVMandatory", "Ljava/lang/Boolean;", "getMIsCVVMandatory", "()Ljava/lang/Boolean;", "setMIsCVVMandatory", "(Ljava/lang/Boolean;)V", "", "cardBalance", "Ljava/lang/Double;", "getCardBalance", "()Ljava/lang/Double;", "setCardBalance", "(Ljava/lang/Double;)V", "isFoodCard", "setFoodCard", "cardFingerPrint", "getCardFingerPrint", "setCardFingerPrint", "nickname", "getNickname", "setNickname", "isSecured", "setSecured", "tokenizeSupport", "getTokenizeSupport", "setTokenizeSupport", "mDisplayName", "getMDisplayName", "setMDisplayName", "iconUrl", "getIconUrl", "setIconUrl", "Lin/swiggy/android/tejas/utils/CardBrandType;", "mCardBrandType", "Lin/swiggy/android/tejas/utils/CardBrandType;", "getMCardBrandType", "()Lin/swiggy/android/tejas/utils/CardBrandType;", "setMCardBrandType", "(Lin/swiggy/android/tejas/utils/CardBrandType;)V", "mCvv", "getMCvv", "setMCvv", "saveCard", "Z", "getSaveCard", "()Z", "setSaveCard", "(Z)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardData implements Serializable {

    @NotNull
    private static final String MAESTRO_REGEX = "^(5018|5081|5044|504681|504993|5020|502260|5038|603845|603123|6304|6759|676[1-3]|6220|504834|504817|504645)[0-9]{0,10}$";

    @NotNull
    private static final String SODEXO_REGEX = "^(6375)[0-9]{0,10}$";

    @SerializedName("card_balance")
    private Double cardBalance;

    @SerializedName("card_fingerprint")
    private String cardFingerPrint;

    @SerializedName("card_issuer")
    private String cardIssuerName;

    @SerializedName("is_food_card")
    private Boolean isFoodCard;

    @SerializedName("is_secured")
    private Boolean isSecured;

    @SerializedName("card_brand")
    private String mCardBrand;
    private CardBrandType mCardBrandType;

    @SerializedName("card_exp_month")
    private String mCardExpiryMonth;

    @SerializedName("card_exp_year")
    private String mCardExpiryYear;

    @SerializedName("card_isin")
    private String mCardISIN;

    @SerializedName("card_number")
    private String mCardNumber;

    @SerializedName("card_reference")
    private String mCardReference;

    @SerializedName("card_token")
    private String mCardToken;

    @SerializedName(APIConstants.BIN_INFO_CARD_TYPE)
    private String mCardType;
    private transient String mCvv;
    private Boolean mIsCVVMandatory;

    @SerializedName("name_on_card")
    private String mNameOnCard;

    @SerializedName("nickname")
    private String nickname;
    private boolean saveCard;

    @SerializedName("tokenize_support")
    private Boolean tokenizeSupport;

    @SerializedName("display_name")
    private String mDisplayName = "";

    @SerializedName("icon_url")
    private String iconUrl = null;

    public CardData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, Double d2, Boolean bool2, String str11, String str12, Boolean bool3, Boolean bool4) {
        this.mCardToken = str;
        this.mCardReference = str2;
        this.mCardNumber = str3;
        this.mCardISIN = str4;
        this.mCardExpiryYear = str5;
        this.mCardExpiryMonth = str6;
        this.mCardType = str7;
        this.mCardBrand = str8;
        this.cardIssuerName = str9;
        this.mNameOnCard = str10;
        this.mIsCVVMandatory = bool;
        this.cardBalance = d2;
        this.isFoodCard = bool2;
        this.cardFingerPrint = str11;
        this.nickname = str12;
        this.isSecured = bool3;
        this.tokenizeSupport = bool4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardData)) {
            return false;
        }
        CardData cardData = (CardData) obj;
        return Intrinsics.e(this.mCardToken, cardData.mCardToken) && Intrinsics.e(this.mCardReference, cardData.mCardReference) && Intrinsics.e(this.mCardNumber, cardData.mCardNumber) && Intrinsics.e(this.mCardISIN, cardData.mCardISIN) && Intrinsics.e(this.mCardExpiryYear, cardData.mCardExpiryYear) && Intrinsics.e(this.mCardExpiryMonth, cardData.mCardExpiryMonth) && Intrinsics.e(this.mCardType, cardData.mCardType) && Intrinsics.e(this.mCardBrand, cardData.mCardBrand) && Intrinsics.e(this.cardIssuerName, cardData.cardIssuerName) && Intrinsics.e(this.mNameOnCard, cardData.mNameOnCard) && Intrinsics.e(this.mIsCVVMandatory, cardData.mIsCVVMandatory) && Intrinsics.e(this.cardBalance, cardData.cardBalance) && Intrinsics.e(this.isFoodCard, cardData.isFoodCard) && Intrinsics.e(this.cardFingerPrint, cardData.cardFingerPrint) && Intrinsics.e(this.nickname, cardData.nickname) && Intrinsics.e(this.isSecured, cardData.isSecured) && Intrinsics.e(this.tokenizeSupport, cardData.tokenizeSupport) && Intrinsics.e(this.mDisplayName, cardData.mDisplayName) && Intrinsics.e(this.iconUrl, cardData.iconUrl);
    }

    public final int hashCode() {
        String str = this.mCardToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mCardReference;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mCardNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mCardISIN;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mCardExpiryYear;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mCardExpiryMonth;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mCardType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mCardBrand;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cardIssuerName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mNameOnCard;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.mIsCVVMandatory;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d2 = this.cardBalance;
        int iHashCode12 = (iHashCode11 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool2 = this.isFoodCard;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str11 = this.cardFingerPrint;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.nickname;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool3 = this.isSecured;
        int iHashCode16 = (iHashCode15 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.tokenizeSupport;
        int iHashCode17 = (iHashCode16 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str13 = this.mDisplayName;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.iconUrl;
        return iHashCode18 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
