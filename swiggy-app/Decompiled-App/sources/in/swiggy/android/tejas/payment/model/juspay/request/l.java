package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/l;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/l$a;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/l$a;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/l$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final a payload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\fR$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\fR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\fR$\u0010 \u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\f¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/l$a;", "", "", PaymentConstants.MERCHANT_ID_CAMEL, "Ljava/lang/String;", "getMerchantId", "()Ljava/lang/String;", "clientId", "getClientId", "customerId", "getCustomerId", "setCustomerId", "(Ljava/lang/String;)V", PaymentConstants.ENV, "getEnvironment", "setEnvironment", "action", "getAction", "", "merchantLoader", "Z", "getMerchantLoader", "()Z", "clientAuthToken", "getClientAuthToken", "setClientAuthToken", "extendedCustomerId", "getExtendedCustomerId", "a", "issuingPsp", "getIssuingPsp", "b", "shouldCreateCustomer", "Ljava/lang/Boolean;", "getShouldCreateCustomer", "()Ljava/lang/Boolean;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/Boolean;)V", "logLevel", "getLogLevel", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        @NotNull
        private String clientAuthToken;

        @SerializedName("clientId")
        @NotNull
        private final String clientId;

        @SerializedName("customerId")
        @NotNull
        private String customerId;

        @SerializedName(PaymentConstants.ENV)
        @NotNull
        private String environment;

        @SerializedName("extendedCustomerId")
        private String extendedCustomerId;

        @SerializedName("issuingPsp")
        private String issuingPsp;

        @SerializedName("logLevel")
        private String logLevel;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        @NotNull
        private final String merchantId;

        @SerializedName("merchantLoader")
        private final boolean merchantLoader;

        @SerializedName("shouldCreateCustomer")
        private Boolean shouldCreateCustomer;

        public a(String str, String str2, String str3, String str4, String str5) {
            androidx.compose.ui.unit.a.D(str, str3, str4, str5);
            this.merchantId = str;
            this.clientId = str2;
            this.customerId = str3;
            this.environment = str4;
            this.action = Labels.HyperSdk.INITIATE;
            this.merchantLoader = true;
            this.clientAuthToken = str5;
            this.extendedCustomerId = null;
            this.issuingPsp = null;
            this.shouldCreateCustomer = null;
            this.logLevel = null;
        }

        public final void a(String str) {
            this.extendedCustomerId = str;
        }

        public final void b(String str) {
            this.issuingPsp = str;
        }

        public final void c() {
            this.logLevel = "1";
        }

        public final void d() {
            this.shouldCreateCustomer = Boolean.FALSE;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.merchantId, aVar.merchantId) && Intrinsics.e(this.clientId, aVar.clientId) && Intrinsics.e(this.customerId, aVar.customerId) && Intrinsics.e(this.environment, aVar.environment) && Intrinsics.e(this.action, aVar.action) && this.merchantLoader == aVar.merchantLoader && Intrinsics.e(this.clientAuthToken, aVar.clientAuthToken) && Intrinsics.e(this.extendedCustomerId, aVar.extendedCustomerId) && Intrinsics.e(this.issuingPsp, aVar.issuingPsp) && Intrinsics.e(this.shouldCreateCustomer, aVar.shouldCreateCustomer) && Intrinsics.e(this.logLevel, aVar.logLevel);
        }

        public final int hashCode() {
            int iB = w.b(w.c(w.b(w.b(w.b(w.b(this.merchantId.hashCode() * 31, 31, this.clientId), 31, this.customerId), 31, this.environment), 31, this.action), 31, this.merchantLoader), 31, this.clientAuthToken);
            String str = this.extendedCustomerId;
            int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.issuingPsp;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.shouldCreateCustomer;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str3 = this.logLevel;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            String str = this.merchantId;
            String str2 = this.clientId;
            String str3 = this.customerId;
            String str4 = this.environment;
            String str5 = this.action;
            boolean z = this.merchantLoader;
            String str6 = this.clientAuthToken;
            String str7 = this.extendedCustomerId;
            String str8 = this.issuingPsp;
            Boolean bool = this.shouldCreateCustomer;
            String str9 = this.logLevel;
            StringBuilder sbW = w.w("Payload(merchantId=", str, ", clientId=", str2, ", customerId=");
            androidx.compose.ui.unit.a.z(sbW, str3, ", environment=", str4, ", action=");
            androidx.compose.ui.unit.a.A(sbW, str5, ", merchantLoader=", z, ", clientAuthToken=");
            androidx.compose.ui.unit.a.z(sbW, str6, ", extendedCustomerId=", str7, ", issuingPsp=");
            com.appsflyer.internal.k.B(sbW, str8, ", shouldCreateCustomer=", bool, ", logLevel=");
            return androidx.camera.camera2.internal.l.v(sbW, str9, ")");
        }
    }

    public l(a aVar) {
        super(0);
        this.payload = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.payload, ((l) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayInitWithClientAuthTokenRequest(payload=" + this.payload + ")";
    }
}
