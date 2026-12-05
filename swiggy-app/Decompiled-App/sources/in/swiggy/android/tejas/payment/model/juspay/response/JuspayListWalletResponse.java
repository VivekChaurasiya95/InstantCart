package in.swiggy.android.tejas.payment.model.juspay.response;

import androidx.activity.a;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload;", "<init>", "()V", "Payload", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class JuspayListWalletResponse extends JuspayBaseResponse<Payload> {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload;", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "walletsList", "", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data;", "<init>", "(Ljava/util/List;)V", "getWalletsList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Data", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Payload extends BasePayloadJuspay {

        @SerializedName("list")
        private final List<Data> walletsList;

        @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u001cBK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data;", "", "walletName", "", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "linked", "", "id", "currentBalance", "metadata", "serializedMetadata", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data$Metadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data$Metadata;)V", "getWalletName", "()Ljava/lang/String;", "getToken", "getLinked", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "getCurrentBalance", "getMetadata", "()Ljava/lang/Object;", "getSerializedMetadata", "()Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data$Metadata;", "setSerializedMetadata", "(Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data$Metadata;)V", "Metadata", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Data {

            @SerializedName("currentBalance")
            @NotNull
            private final String currentBalance;

            @SerializedName("id")
            private final String id;

            @SerializedName("linked")
            private final Boolean linked;

            @SerializedName("metadata")
            private final Object metadata;
            private Metadata serializedMetadata;

            @SerializedName(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN)
            private final String token;

            @SerializedName("wallet")
            private final String walletName;

            @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayListWalletResponse$Payload$Data$Metadata;", "", "email", "", "playerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPlayerId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Metadata {

                @SerializedName("email")
                private final String email;

                @SerializedName("payerId")
                private final String playerId;

                public Metadata(String str, String str2) {
                    this.email = str;
                    this.playerId = str2;
                }

                public final String getEmail() {
                    return this.email;
                }

                public final String getPlayerId() {
                    return this.playerId;
                }
            }

            public Data(String str, String str2, Boolean bool, String str3, @NotNull String str4, Object obj, Metadata metadata) {
                str4.getClass();
                this.walletName = str;
                this.token = str2;
                this.linked = bool;
                this.id = str3;
                this.currentBalance = str4;
                this.metadata = obj;
                this.serializedMetadata = metadata;
            }

            @NotNull
            public final String getCurrentBalance() {
                return this.currentBalance;
            }

            public final String getId() {
                return this.id;
            }

            public final Boolean getLinked() {
                return this.linked;
            }

            public final Object getMetadata() {
                return this.metadata;
            }

            public final Metadata getSerializedMetadata() {
                return this.serializedMetadata;
            }

            public final String getToken() {
                return this.token;
            }

            public final String getWalletName() {
                return this.walletName;
            }

            public final void setSerializedMetadata(Metadata metadata) {
                this.serializedMetadata = metadata;
            }
        }

        public Payload(List<Data> list) {
            super(null, 1, null);
            this.walletsList = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Payload copy$default(Payload payload, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = payload.walletsList;
            }
            return payload.copy(list);
        }

        public final List<Data> component1() {
            return this.walletsList;
        }

        @NotNull
        public final Payload copy(List<Data> walletsList) {
            return new Payload(walletsList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Payload) && Intrinsics.e(this.walletsList, ((Payload) other).walletsList);
        }

        public final List<Data> getWalletsList() {
            return this.walletsList;
        }

        public int hashCode() {
            List<Data> list = this.walletsList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return a.k("Payload(walletsList=", ")", this.walletsList);
        }
    }

    public JuspayListWalletResponse() {
        super(null, null, 3, null);
    }
}
