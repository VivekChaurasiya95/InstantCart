package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/b;", "Lin/swiggy/android/tejas/payment/model/juspay/request/q;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "b", "()Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b extends q {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final p payload;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u001c\u0010)\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u001c\u0010/\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b1\u0010&R\"\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010\u0019\u001a\u0004\b4\u0010\u001bR\u001c\u00105\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006R\u001c\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010\u0004\u001a\u0004\b>\u0010\u0006R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010\u0004\u001a\u0004\b@\u0010\u0006R\u001c\u0010A\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/b$a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "amount", "getAmount", "orderId", "a", "paymentMethod", "getPaymentMethod", "cardToken", "getCardToken", "cvv", "getCvv", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "authToken", "getAuthToken", "authType", "getAuthType", "", "endURls", "Ljava/util/List;", "getEndURls", "()Ljava/util/List;", "cardNumber", "getCardNumber", "expiryMonth", "getExpiryMonth", "expiryYear", "getExpiryYear", "", "saveCard", "Ljava/lang/Boolean;", "getSaveCard", "()Ljava/lang/Boolean;", "cardBin", "getCardBin", "tokenize", "getTokenize", "cardNickname", "getCardNickname", "nameOnCard", "getNameOnCard", "emiBank", "getEmiBank", "isEmi", "", "supportedGatewayId", "getSupportedGatewayId", "emiType", "getEmiType", "emiTenure", "Ljava/lang/Integer;", "getEmiTenure", "()Ljava/lang/Integer;", "providerCategory", "getProviderCategory", "requesterId", "getRequesterId", "tokenType", "getTokenType", "provider", "getProvider", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends p {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("amount")
        @NotNull
        private final String amount;

        @SerializedName("clientAuthToken")
        private final String authToken;

        @SerializedName("authType")
        private final String authType;

        @SerializedName("cardBin")
        private final String cardBin;

        @SerializedName("cardNickName")
        private final String cardNickname;

        @SerializedName("cardNumber")
        private final String cardNumber;

        @SerializedName("cardToken")
        private final String cardToken;

        @SerializedName("cardSecurityCode")
        private final String cvv;

        @SerializedName("emiBank")
        private final String emiBank;

        @SerializedName("emiTenure")
        private final Integer emiTenure;

        @SerializedName("emiType")
        private final String emiType;

        @SerializedName(PaymentConstants.END_URLS)
        @NotNull
        private final List<String> endURls;

        @SerializedName("cardExpMonth")
        private final String expiryMonth;

        @SerializedName("cardExpYear")
        private final String expiryYear;

        @SerializedName("isEmi")
        private final Boolean isEmi;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        private final String merchantId;

        @SerializedName("nameOnCard")
        private final String nameOnCard;

        @SerializedName("orderId")
        @NotNull
        private final String orderId;

        @SerializedName("paymentMethod")
        private final String paymentMethod;

        @SerializedName("provider")
        private final String provider;

        @SerializedName("providerCategory")
        private final String providerCategory;

        @SerializedName("requestorId")
        private final String requesterId;

        @SerializedName("saveToLocker")
        private final Boolean saveCard;

        @SerializedName("supportedGatewayId")
        private final List<Integer> supportedGatewayId;

        @SerializedName("tokenType")
        private final String tokenType;

        @SerializedName("tokenize")
        private final Boolean tokenize;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, String str9, String str10, String str11, Boolean bool, String str12, Boolean bool2, String str13, String str14, String str15, Boolean bool3, List list2, String str16, Integer num, String str17, String str18, String str19, String str20) {
            str.getClass();
            str2.getClass();
            list.getClass();
            this.action = "cardTxn";
            this.amount = str;
            this.orderId = str2;
            this.paymentMethod = str3;
            this.cardToken = str4;
            this.cvv = str5;
            this.merchantId = str6;
            this.authToken = str7;
            this.authType = str8;
            this.endURls = list;
            this.cardNumber = str9;
            this.expiryMonth = str10;
            this.expiryYear = str11;
            this.saveCard = bool;
            this.cardBin = str12;
            this.tokenize = bool2;
            this.cardNickname = str13;
            this.nameOnCard = str14;
            this.emiBank = str15;
            this.isEmi = bool3;
            this.supportedGatewayId = list2;
            this.emiType = str16;
            this.emiTenure = num;
            this.providerCategory = str17;
            this.requesterId = str18;
            this.tokenType = str19;
            this.provider = str20;
        }

        @Override // in.swiggy.android.tejas.payment.model.juspay.request.p
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }
    }

    public b(a aVar) {
        this.payload = aVar;
    }

    @Override // in.swiggy.android.tejas.payment.model.juspay.request.q
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p getPayload() {
        return this.payload;
    }
}
