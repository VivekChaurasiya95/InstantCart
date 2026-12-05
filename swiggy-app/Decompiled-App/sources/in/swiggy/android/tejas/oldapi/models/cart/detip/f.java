package in.swiggy.android.tejas.oldapi.models.cart.detip;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/f;", "", "", "minTipTitle", "Ljava/lang/String;", "getMinTipTitle", "()Ljava/lang/String;", "setMinTipTitle", "(Ljava/lang/String;)V", "maxTipTitle", "getMaxTipTitle", "setMaxTipTitle", "minTipDescription", "getMinTipDescription", "setMinTipDescription", "maxTipDescription", "getMaxTipDescription", "setMaxTipDescription", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("minTipHeadMessage")
    private String minTipTitle = null;

    @SerializedName("maxTipHeadMessage")
    private String maxTipTitle = null;

    @SerializedName("minTipDescription")
    private String minTipDescription = null;

    @SerializedName("maxTipDescription")
    private String maxTipDescription = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.minTipTitle, fVar.minTipTitle) && Intrinsics.e(this.maxTipTitle, fVar.maxTipTitle) && Intrinsics.e(this.minTipDescription, fVar.minTipDescription) && Intrinsics.e(this.maxTipDescription, fVar.maxTipDescription);
    }

    public final int hashCode() {
        String str = this.minTipTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.maxTipTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.minTipDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.maxTipDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.minTipTitle;
        String str2 = this.maxTipTitle;
        return l.w(w.w("DETipWarningMessage(minTipTitle=", str, ", maxTipTitle=", str2, ", minTipDescription="), this.minTipDescription, ", maxTipDescription=", this.maxTipDescription, ")");
    }
}
