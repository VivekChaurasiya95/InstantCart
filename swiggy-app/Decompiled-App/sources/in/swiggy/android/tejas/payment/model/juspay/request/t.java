package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/t;", "Lin/swiggy/android/tejas/payment/model/juspay/request/q;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "b", "()Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class t extends q {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final p payload;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/t$a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "walletName", "getWalletName", "orderId", "a", "", PaymentConstants.END_URLS, "[Ljava/lang/String;", "getEndUrls", "()[Ljava/lang/String;", "directWalletToken", "getDirectWalletToken", "clientAuthToken", "getClientAuthToken", "", "shouldLink", "Z", "getShouldLink", "()Z", "sdkPresent", "getSdkPresent", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends p {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        private final String clientAuthToken;

        @SerializedName("directWalletToken")
        private final String directWalletToken;

        @SerializedName(PaymentConstants.END_URLS)
        @NotNull
        private final String[] endUrls;

        @SerializedName("orderId")
        @NotNull
        private final String orderId;

        @SerializedName("sdkPresent")
        @NotNull
        private final String sdkPresent;

        @SerializedName("shouldLink")
        private final boolean shouldLink;

        @SerializedName("paymentMethod")
        @NotNull
        private final String walletName;

        public a(String str, String str2, String str3, String[] strArr) {
            str.getClass();
            this.action = "walletTxn";
            this.walletName = "PAYPAL";
            this.orderId = str;
            this.endUrls = strArr;
            this.directWalletToken = str2;
            this.clientAuthToken = str3;
            this.shouldLink = true;
            this.sdkPresent = "ANDROID_PAYPAL";
        }

        @Override // in.swiggy.android.tejas.payment.model.juspay.request.p
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }
    }

    public t(a aVar) {
        this.payload = aVar;
    }

    @Override // in.swiggy.android.tejas.payment.model.juspay.request.q
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p getPayload() {
        return this.payload;
    }
}
