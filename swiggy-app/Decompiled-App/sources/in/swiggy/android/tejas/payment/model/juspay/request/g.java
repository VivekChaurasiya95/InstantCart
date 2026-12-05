package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0002\u0005\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/g;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/g$b;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/g$b;", "b", "()Lin/swiggy/android/tejas/payment/model/juspay/request/g$b;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g extends a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final b payload;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/g$b;", "", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "authToken", "getAuthToken", "a", "(Ljava/lang/String;)V", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "customerId", "getCustomerId", "extendedCustomerId", "getExtendedCustomerId", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class b {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        @NotNull
        private String authToken;

        @SerializedName("customerId")
        @NotNull
        private final String customerId;

        @SerializedName("extendedCustomerId")
        @NotNull
        private String extendedCustomerId;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        @NotNull
        private final String merchantId;

        public b(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.action = "upiGetSessionToken";
            this.authToken = "";
            this.merchantId = str;
            this.customerId = str2;
            this.extendedCustomerId = "";
        }

        public final void a(String str) {
            str.getClass();
            this.authToken = str;
        }

        public final void b(String str) {
            str.getClass();
            this.extendedCustomerId = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.authToken, bVar.authToken) && Intrinsics.e(this.merchantId, bVar.merchantId) && Intrinsics.e(this.customerId, bVar.customerId) && Intrinsics.e(this.extendedCustomerId, bVar.extendedCustomerId);
        }

        public final int hashCode() {
            return this.extendedCustomerId.hashCode() + w.b(w.b(w.b(this.action.hashCode() * 31, 31, this.authToken), 31, this.merchantId), 31, this.customerId);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.authToken;
            String str3 = this.merchantId;
            String str4 = this.customerId;
            String str5 = this.extendedCustomerId;
            StringBuilder sbW = w.w("Payload(action=", str, ", authToken=", str2, ", merchantId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", customerId=", str4, ", extendedCustomerId=");
            return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
        }
    }

    public g(b bVar) {
        super(0);
        this.payload = bVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getPayload() {
        return this.payload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.payload, ((g) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInAppUPIGetSessionTokenRequest(payload=" + this.payload + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static g a(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new g(new b(str, str2));
        }

        private Companion() {
        }
    }
}
