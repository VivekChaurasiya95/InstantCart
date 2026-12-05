package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/f;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/f$a;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/f$a;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/f$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final a payload;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/f$a;", "", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "authToken", "getAuthToken", "setAuthToken", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "clientId", "getClientId", "extendedCustomerId", "getExtendedCustomerId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("action")
        @NotNull
        private final String action;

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

        public a(String str, String str2, String str3, String str4) {
            androidx.compose.ui.unit.a.u(str2, str3, str4);
            this.action = "getBankList";
            this.authToken = str;
            this.merchantId = str2;
            this.clientId = str3;
            this.extendedCustomerId = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.authToken, aVar.authToken) && Intrinsics.e(this.merchantId, aVar.merchantId) && Intrinsics.e(this.clientId, aVar.clientId) && Intrinsics.e(this.extendedCustomerId, aVar.extendedCustomerId);
        }

        public final int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            String str = this.authToken;
            return this.extendedCustomerId.hashCode() + w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.merchantId), 31, this.clientId);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.authToken;
            String str3 = this.merchantId;
            String str4 = this.clientId;
            String str5 = this.extendedCustomerId;
            StringBuilder sbW = w.w("Payload(action=", str, ", authToken=", str2, ", merchantId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", clientId=", str4, ", extendedCustomerId=");
            return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
        }
    }

    public f(a aVar) {
        super(0);
        this.payload = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.payload, ((f) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInAppUPIGetBankListRequest(payload=" + this.payload + ")";
    }
}
