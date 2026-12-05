package in.swiggy.android.tejas.payment.model.juspay.response;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload;", "<init>", "()V", "Payload", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class JuspayInAppUPIGstResponse extends JuspayBaseResponse<Payload> {
    public JuspayInAppUPIGstResponse() {
        super(null, null, 3, null);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload;", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "vpaAccounts", "", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount;", "status", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getVpaAccounts", "()Ljava/util/List;", "setVpaAccounts", "(Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "toString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "JuspayInAppUPIAccount", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Payload extends BasePayloadJuspay {

        @SerializedName("status")
        private final String status;

        @SerializedName("vpaAccounts")
        private List<JuspayInAppUPIAccount> vpaAccounts;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\nB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount;", "", CLConstants.LABEL_ACCOUNT, "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount$JuspayInAppUPIAccountDetails;", "<init>", "(Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount$JuspayInAppUPIAccountDetails;)V", "getAccount", "()Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount$JuspayInAppUPIAccountDetails;", "toString", "", "JuspayInAppUPIAccountDetails", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class JuspayInAppUPIAccount {

            @SerializedName(CLConstants.LABEL_ACCOUNT)
            private final JuspayInAppUPIAccountDetails account;

            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayInAppUPIGstResponse$Payload$JuspayInAppUPIAccount$JuspayInAppUPIAccountDetails;", "", "type", "", "referenceId", "name", "liteBalance", "mpinSet", "maskedAccountNumber", "isPrimary", "bankName", "bankCode", "juspayBankCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getReferenceId", "getName", "getLiteBalance", "getMpinSet", "getMaskedAccountNumber", "getBankName", "getBankCode", "getJuspayBankCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class JuspayInAppUPIAccountDetails {

                @SerializedName("bankCode")
                private final String bankCode;

                @SerializedName("bankName")
                private final String bankName;

                @SerializedName("isPrimary")
                private final String isPrimary;

                @SerializedName("juspayBankCode")
                private final String juspayBankCode;

                @SerializedName("liteBalance")
                private final String liteBalance;

                @SerializedName("maskedAccountNumber")
                private final String maskedAccountNumber;

                @SerializedName("mpinSet")
                private final String mpinSet;

                @SerializedName("name")
                private final String name;

                @SerializedName("referenceId")
                private final String referenceId;

                @SerializedName("type")
                private final String type;

                public JuspayInAppUPIAccountDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
                    this.type = str;
                    this.referenceId = str2;
                    this.name = str3;
                    this.liteBalance = str4;
                    this.mpinSet = str5;
                    this.maskedAccountNumber = str6;
                    this.isPrimary = str7;
                    this.bankName = str8;
                    this.bankCode = str9;
                    this.juspayBankCode = str10;
                }

                public final String getBankCode() {
                    return this.bankCode;
                }

                public final String getBankName() {
                    return this.bankName;
                }

                public final String getJuspayBankCode() {
                    return this.juspayBankCode;
                }

                public final String getLiteBalance() {
                    return this.liteBalance;
                }

                public final String getMaskedAccountNumber() {
                    return this.maskedAccountNumber;
                }

                public final String getMpinSet() {
                    return this.mpinSet;
                }

                public final String getName() {
                    return this.name;
                }

                public final String getReferenceId() {
                    return this.referenceId;
                }

                public final String getType() {
                    return this.type;
                }

                /* JADX INFO: renamed from: isPrimary, reason: from getter */
                public final String getIsPrimary() {
                    return this.isPrimary;
                }

                @NotNull
                public String toString() {
                    String str = this.type;
                    String str2 = this.referenceId;
                    String str3 = this.name;
                    String str4 = this.liteBalance;
                    String str5 = this.mpinSet;
                    String str6 = this.maskedAccountNumber;
                    String str7 = this.isPrimary;
                    String str8 = this.bankName;
                    String str9 = this.bankCode;
                    String str10 = this.juspayBankCode;
                    StringBuilder sbW = w.w("JuspayInAppUPIAccountDetails(type=", str, ", referenceId=", str2, ", name=");
                    a.z(sbW, str3, ", liteBalance=", str4, ", mpinSet=");
                    a.z(sbW, str5, ", maskedAccountNumber=", str6, ", isPrimary=");
                    a.z(sbW, str7, ", bankName=", str8, ", bankCode=");
                    return l.w(sbW, str9, ", juspayBankCode=", str10, ")");
                }
            }

            public JuspayInAppUPIAccount(JuspayInAppUPIAccountDetails juspayInAppUPIAccountDetails) {
                this.account = juspayInAppUPIAccountDetails;
            }

            public final JuspayInAppUPIAccountDetails getAccount() {
                return this.account;
            }

            @NotNull
            public String toString() {
                return "JuspayInAppUPIAccount(account=" + this.account + ")";
            }
        }

        public /* synthetic */ Payload(List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Payload copy$default(Payload payload, List list, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = payload.vpaAccounts;
            }
            if ((i2 & 2) != 0) {
                str = payload.status;
            }
            return payload.copy(list, str);
        }

        public final List<JuspayInAppUPIAccount> component1() {
            return this.vpaAccounts;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @NotNull
        public final Payload copy(List<JuspayInAppUPIAccount> vpaAccounts, String status) {
            return new Payload(vpaAccounts, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.e(this.vpaAccounts, payload.vpaAccounts) && Intrinsics.e(this.status, payload.status);
        }

        public final String getStatus() {
            return this.status;
        }

        public final List<JuspayInAppUPIAccount> getVpaAccounts() {
            return this.vpaAccounts;
        }

        public int hashCode() {
            List<JuspayInAppUPIAccount> list = this.vpaAccounts;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.status;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final void setVpaAccounts(List<JuspayInAppUPIAccount> list) {
            this.vpaAccounts = list;
        }

        @NotNull
        public String toString() {
            return "Payload(vpaAccounts=" + this.vpaAccounts + ", status=" + this.status + ")";
        }

        public Payload(List<JuspayInAppUPIAccount> list, String str) {
            super(null, 1, null);
            this.vpaAccounts = list;
            this.status = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Payload() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}
