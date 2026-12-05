package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/j;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/j$a;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/j$a;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/j$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final a payload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/j$a;", "", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "authToken", "getAuthToken", "setAuthToken", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "clientId", "getClientId", "extendedCustomerId", "getExtendedCustomerId", "amount", "getAmount", "orderId", "getOrderId", "accountRefId", "getAccountRefId", "", "showStatusScreen", "Z", "getShowStatusScreen", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("accountRefId")
        private final String accountRefId;

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("amount")
        private final String amount;

        @SerializedName("clientAuthToken")
        private String authToken;

        @SerializedName("customerId")
        @NotNull
        private final String clientId;

        @SerializedName("extendedCustomerId")
        @NotNull
        private final String extendedCustomerId;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        @NotNull
        private final String merchantId;

        @SerializedName("orderId")
        private final String orderId;

        @SerializedName("showStatusScreen")
        private final boolean showStatusScreen;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            androidx.compose.ui.unit.a.u(str2, str3, str4);
            this.action = "onboardingAndPay";
            this.authToken = str;
            this.merchantId = str2;
            this.clientId = str3;
            this.extendedCustomerId = str4;
            this.amount = str5;
            this.orderId = str6;
            this.accountRefId = str7;
            this.showStatusScreen = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.authToken, aVar.authToken) && Intrinsics.e(this.merchantId, aVar.merchantId) && Intrinsics.e(this.clientId, aVar.clientId) && Intrinsics.e(this.extendedCustomerId, aVar.extendedCustomerId) && Intrinsics.e(this.amount, aVar.amount) && Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.accountRefId, aVar.accountRefId) && this.showStatusScreen == aVar.showStatusScreen;
        }

        public final int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            String str = this.authToken;
            int iB = w.b(w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.merchantId), 31, this.clientId), 31, this.extendedCustomerId);
            String str2 = this.amount;
            int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.orderId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.accountRefId;
            return Boolean.hashCode(this.showStatusScreen) + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.authToken;
            String str3 = this.merchantId;
            String str4 = this.clientId;
            String str5 = this.extendedCustomerId;
            String str6 = this.amount;
            String str7 = this.orderId;
            String str8 = this.accountRefId;
            boolean z = this.showStatusScreen;
            StringBuilder sbW = w.w("Payload(action=", str, ", authToken=", str2, ", merchantId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", clientId=", str4, ", extendedCustomerId=");
            androidx.compose.ui.unit.a.z(sbW, str5, ", amount=", str6, ", orderId=");
            androidx.compose.ui.unit.a.z(sbW, str7, ", accountRefId=", str8, ", showStatusScreen=");
            return w.q(sbW, z, ")");
        }
    }

    public j(a aVar) {
        super(0);
        this.payload = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.payload, ((j) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInAppUPIPayRequest(payload=" + this.payload + ")";
    }
}
