package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/k;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/k$a;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/k$a;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/k$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final a payload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/k$a;", "", "", PaymentConstants.MERCHANT_ID_CAMEL, "Ljava/lang/String;", "getMerchantId", "()Ljava/lang/String;", "clientId", "getClientId", "customerId", "getCustomerId", PaymentConstants.ENV, "getEnvironment", "action", "getAction", "", "merchantLoader", "Z", "getMerchantLoader", "()Z", "safetynetApiKey", "getSafetynetApiKey", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientId")
        @NotNull
        private final String clientId;

        @SerializedName("customerId")
        @NotNull
        private final String customerId;

        @SerializedName(PaymentConstants.ENV)
        @NotNull
        private final String environment;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        @NotNull
        private final String merchantId;

        @SerializedName("merchantLoader")
        private final boolean merchantLoader;

        @SerializedName("safetynetApiKey")
        private final String safetynetApiKey;

        public a(String str, String str2, String str3, String str4) {
            androidx.compose.ui.unit.a.u(str, str3, str4);
            this.merchantId = str;
            this.clientId = str2;
            this.customerId = str3;
            this.environment = str4;
            this.action = Labels.HyperSdk.INITIATE;
            this.merchantLoader = true;
            this.safetynetApiKey = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.merchantId, aVar.merchantId) && Intrinsics.e(this.clientId, aVar.clientId) && Intrinsics.e(this.customerId, aVar.customerId) && Intrinsics.e(this.environment, aVar.environment) && Intrinsics.e(this.action, aVar.action) && this.merchantLoader == aVar.merchantLoader && Intrinsics.e(this.safetynetApiKey, aVar.safetynetApiKey);
        }

        public final int hashCode() {
            int iC = w.c(w.b(w.b(w.b(w.b(this.merchantId.hashCode() * 31, 31, this.clientId), 31, this.customerId), 31, this.environment), 31, this.action), 31, this.merchantLoader);
            String str = this.safetynetApiKey;
            return iC + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            String str = this.merchantId;
            String str2 = this.clientId;
            String str3 = this.customerId;
            String str4 = this.environment;
            String str5 = this.action;
            boolean z = this.merchantLoader;
            String str6 = this.safetynetApiKey;
            StringBuilder sbW = w.w("Payload(merchantId=", str, ", clientId=", str2, ", customerId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", environment=", str4, ", action=");
            androidx.compose.ui.unit.a.A(sbW, str5, ", merchantLoader=", z, ", safetynetApiKey=");
            return androidx.camera.camera2.internal.l.v(sbW, str6, ")");
        }
    }

    public k(a aVar) {
        super(0);
        this.payload = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.payload, ((k) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInitRequest(payload=" + this.payload + ")";
    }
}
