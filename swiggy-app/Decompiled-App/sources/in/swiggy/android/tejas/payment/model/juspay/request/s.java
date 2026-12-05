package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0007\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/s;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/s$b;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/s$b;", "getPayload", "()Lin/swiggy/android/tejas/payment/model/juspay/request/s$b;", "b", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class s extends in.swiggy.android.tejas.payment.model.juspay.request.a {

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final b payload;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/s$a;", "", "", APIConstants.BIN_INFO_BIN, "Ljava/lang/String;", "getBin", "()Ljava/lang/String;", "alias", "getAlias", "maskedCard", "getMaskedCard", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("alias")
        @NotNull
        private final String alias;

        @SerializedName(APIConstants.BIN_INFO_BIN)
        @NotNull
        private final String bin;

        @SerializedName("masked_card")
        @NotNull
        private final String maskedCard;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.bin, aVar.bin) && Intrinsics.e(this.alias, aVar.alias) && Intrinsics.e(this.maskedCard, aVar.maskedCard);
        }

        public final int hashCode() {
            return this.maskedCard.hashCode() + w.b(this.bin.hashCode() * 31, 31, this.alias);
        }

        public final String toString() {
            String str = this.bin;
            String str2 = this.alias;
            return androidx.camera.camera2.internal.l.v(w.w("Card(bin=", str, ", alias=", str2, ", maskedCard="), this.maskedCard, ")");
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/s$b;", "", "", "action", "Ljava/lang/String;", "sessionToken", "getSessionToken", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/payment/model/juspay/request/s$a;", "card", "Lin/swiggy/android/tejas/payment/model/juspay/request/s$a;", "getCard", "()Lin/swiggy/android/tejas/payment/model/juspay/request/s$a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class b {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("card")
        @NotNull
        private final a card;

        @SerializedName(PaymentConstants.CLIENT_AUTH_TOKEN)
        @NotNull
        private final String sessionToken;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.sessionToken, bVar.sessionToken) && Intrinsics.e(this.card, bVar.card);
        }

        public final int hashCode() {
            return this.card.hashCode() + w.b(this.action.hashCode() * 31, 31, this.sessionToken);
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.sessionToken;
            a aVar = this.card;
            StringBuilder sbW = w.w("Payload(action=", str, ", sessionToken=", str2, ", card=");
            sbW.append(aVar);
            sbW.append(")");
            return sbW.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.e(this.payload, ((s) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayVSCRequest(payload=" + this.payload + ")";
    }
}
