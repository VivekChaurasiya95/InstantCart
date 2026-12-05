package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/o;", "Lin/swiggy/android/tejas/payment/model/juspay/request/q;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "b", "()Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class o extends q {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final p payload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/o$a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/p;", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "bankName", "getBankName", "orderId", "a", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "authToken", "getAuthToken", "", PaymentConstants.END_URLS, "[Ljava/lang/String;", "getEndUrls", "()[Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends p {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        private final String authToken;

        @SerializedName("paymentMethod")
        @NotNull
        private final String bankName;

        @SerializedName(PaymentConstants.END_URLS)
        @NotNull
        private final String[] endUrls;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        private final String merchantId;

        @SerializedName("orderId")
        @NotNull
        private final String orderId;

        public a(String str, String[] strArr, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            this.action = "nbTxn";
            this.bankName = str;
            this.orderId = str2;
            this.merchantId = str3;
            this.authToken = str4;
            this.endUrls = strArr;
        }

        @Override // in.swiggy.android.tejas.payment.model.juspay.request.p
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }
    }

    public o(a aVar) {
        this.payload = aVar;
    }

    @Override // in.swiggy.android.tejas.payment.model.juspay.request.q
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p getPayload() {
        return this.payload;
    }
}
