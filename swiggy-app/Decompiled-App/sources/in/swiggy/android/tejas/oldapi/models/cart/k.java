package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/k;", "", "", "statusMessage", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "statusTitle", "getStatusTitle", "ctaText", "getCtaText", "ctaAction", "getCtaAction", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("statusMessage")
    private final String statusMessage = null;

    @SerializedName("statusTitle")
    private final String statusTitle = null;

    @SerializedName("ctaText")
    private final String ctaText = null;

    @SerializedName("ctaAction")
    private final String ctaAction = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.statusMessage, kVar.statusMessage) && Intrinsics.e(this.statusTitle, kVar.statusTitle) && Intrinsics.e(this.ctaText, kVar.ctaText) && Intrinsics.e(this.ctaAction, kVar.ctaAction);
    }

    public final int hashCode() {
        String str = this.statusMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaAction;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.statusMessage;
        String str2 = this.statusTitle;
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("CollapsedCartErrorData(statusMessage=", str, ", statusTitle=", str2, ", ctaText="), this.ctaText, ", ctaAction=", this.ctaAction, ")");
    }
}
