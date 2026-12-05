package in.swiggy.android.tejas.payment.model.paytm;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\"\u0010\u0019\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/payment/model/paytm/a;", "", "", "walletBalance", "Ljava/lang/String;", "getWalletBalance", "()Ljava/lang/String;", "setWalletBalance", "(Ljava/lang/String;)V", "responseCode", "getResponseCode", "setResponseCode", "status", "getStatus", "setStatus", "", "useOldFlow", "Ljava/lang/Boolean;", "getUseOldFlow", "()Ljava/lang/Boolean;", "setUseOldFlow", "(Ljava/lang/Boolean;)V", "number", "getNumber", "setNumber", "addMoneyAllowed", "Z", "getAddMoneyAllowed", "()Z", "setAddMoneyAllowed", "(Z)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("addMoneyAllowed")
    private boolean addMoneyAllowed;

    @SerializedName("mobileNumber")
    private String number;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private String status;

    @SerializedName("isOld")
    private Boolean useOldFlow;

    @SerializedName("walletBalance")
    private String walletBalance;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.walletBalance, aVar.walletBalance) && Intrinsics.e(this.responseCode, aVar.responseCode) && Intrinsics.e(this.status, aVar.status) && Intrinsics.e(this.useOldFlow, aVar.useOldFlow) && Intrinsics.e(this.number, aVar.number) && this.addMoneyAllowed == aVar.addMoneyAllowed;
    }

    public final int hashCode() {
        String str = this.walletBalance;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.responseCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.useOldFlow;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.number;
        return Boolean.hashCode(this.addMoneyAllowed) + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.walletBalance;
        String str2 = this.responseCode;
        String str3 = this.status;
        Boolean bool = this.useOldFlow;
        String str4 = this.number;
        boolean z = this.addMoneyAllowed;
        StringBuilder sbW = w.w("PaytmCheckBalanceResponse(walletBalance=", str, ", responseCode=", str2, ", status=");
        k.B(sbW, str3, ", useOldFlow=", bool, ", number=");
        return x0.n(sbW, str4, ", addMoneyAllowed=", z, ")");
    }
}
