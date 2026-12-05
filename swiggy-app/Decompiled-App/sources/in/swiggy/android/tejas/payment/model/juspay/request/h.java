package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0002\b\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/h;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/h$b;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/h$b;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/h$b;", "Companion", "b", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h extends a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final b payload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\nR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/h$b;", "", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "authToken", "getAuthToken", "setAuthToken", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "clientId", "getClientId", "extendedCustomerId", "getExtendedCustomerId", "setExtendedCustomerId", "", "shouldExitOnDeregister", "Z", "getShouldExitOnDeregister", "()Z", "setShouldExitOnDeregister", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class b {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        @NotNull
        private String authToken;

        @SerializedName("customerId")
        @NotNull
        private final String clientId;

        @SerializedName("extendedCustomerId")
        @NotNull
        private String extendedCustomerId;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        @NotNull
        private final String merchantId;

        @SerializedName("shouldExitOnDeregister")
        private boolean shouldExitOnDeregister;

        public b(String str, String str2, String str3, String str4) {
            androidx.compose.ui.unit.a.D(str, str2, str3, str4);
            this.action = "management";
            this.authToken = str;
            this.merchantId = str2;
            this.clientId = str3;
            this.extendedCustomerId = str4;
            this.shouldExitOnDeregister = true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.authToken, bVar.authToken) && Intrinsics.e(this.merchantId, bVar.merchantId) && Intrinsics.e(this.clientId, bVar.clientId) && Intrinsics.e(this.extendedCustomerId, bVar.extendedCustomerId) && this.shouldExitOnDeregister == bVar.shouldExitOnDeregister;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldExitOnDeregister) + w.b(w.b(w.b(w.b(this.action.hashCode() * 31, 31, this.authToken), 31, this.merchantId), 31, this.clientId), 31, this.extendedCustomerId);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.authToken;
            String str3 = this.merchantId;
            String str4 = this.clientId;
            String str5 = this.extendedCustomerId;
            boolean z = this.shouldExitOnDeregister;
            StringBuilder sbW = w.w("Payload(action=", str, ", authToken=", str2, ", merchantId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", clientId=", str4, ", extendedCustomerId=");
            return x0.n(sbW, str5, ", shouldExitOnDeregister=", z, ")");
        }
    }

    public h(b bVar) {
        super(0);
        this.payload = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.payload, ((h) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInAppUPIManagementRequest(payload=" + this.payload + ")";
    }
}
