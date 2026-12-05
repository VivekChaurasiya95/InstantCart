package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/d;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/d$a;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/d$a;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/d$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final a payload;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/d$a;", "", "", "action", "Ljava/lang/String;", "clientAuthToken", "getClientAuthToken", "()Ljava/lang/String;", "walletId", "getWalletId", "walletName", "getWalletName", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("clientAuthToken")
        @NotNull
        private final String clientAuthToken;

        @SerializedName("walletId")
        @NotNull
        private final String walletId;

        @SerializedName("walletName")
        @NotNull
        private final String walletName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.action, aVar.action) && Intrinsics.e(this.clientAuthToken, aVar.clientAuthToken) && Intrinsics.e(this.walletId, aVar.walletId) && Intrinsics.e(this.walletName, aVar.walletName);
        }

        public final int hashCode() {
            return this.walletName.hashCode() + w.b(w.b(this.action.hashCode() * 31, 31, this.clientAuthToken), 31, this.walletId);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.clientAuthToken;
            return androidx.camera.camera2.internal.l.w(w.w("Payload(action=", str, ", clientAuthToken=", str2, ", walletId="), this.walletId, ", walletName=", this.walletName, ")");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.payload, ((d) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayDelinkWallet(payload=" + this.payload + ")";
    }
}
