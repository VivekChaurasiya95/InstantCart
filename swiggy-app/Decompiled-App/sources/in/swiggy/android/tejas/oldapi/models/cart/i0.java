package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/i0;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "", "sla", "I", "getSla", "()I", "strategy", "getStrategy", "unavailabilityReason", "getUnavailabilityReason", "slaRangeMin", "getSlaRangeMin", "slaRangeMax", "getSlaRangeMax", "slaMessage", "getSlaMessage", "Lin/swiggy/android/tejas/oldapi/models/cart/h0;", "o2r", "Lin/swiggy/android/tejas/oldapi/models/cart/h0;", "getO2r", "()Lin/swiggy/android/tejas/oldapi/models/cart/h0;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i0 {

    @SerializedName("type")
    private final String type = null;

    @SerializedName("sla")
    private final int sla = 0;

    @SerializedName("strategy")
    private final String strategy = null;

    @SerializedName("unavailabilityReason")
    private final String unavailabilityReason = null;

    @SerializedName("sla_range_min")
    private final int slaRangeMin = 0;

    @SerializedName("sla_range_max")
    private final int slaRangeMax = 0;

    @SerializedName("sla_message")
    private final String slaMessage = null;

    @SerializedName("o2r")
    private final h0 o2r = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.type, i0Var.type) && this.sla == i0Var.sla && Intrinsics.e(this.strategy, i0Var.strategy) && Intrinsics.e(this.unavailabilityReason, i0Var.unavailabilityReason) && this.slaRangeMin == i0Var.slaRangeMin && this.slaRangeMax == i0Var.slaRangeMax && Intrinsics.e(this.slaMessage, i0Var.slaMessage) && Intrinsics.e(this.o2r, i0Var.o2r);
    }

    public final int hashCode() {
        String str = this.type;
        int iB = androidx.camera.camera2.internal.l.b(this.sla, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.strategy;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unavailabilityReason;
        int iB2 = androidx.camera.camera2.internal.l.b(this.slaRangeMax, androidx.camera.camera2.internal.l.b(this.slaRangeMin, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        String str4 = this.slaMessage;
        int iHashCode2 = (iB2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        h0 h0Var = this.o2r;
        return iHashCode2 + (h0Var != null ? h0Var.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        int i2 = this.sla;
        String str2 = this.strategy;
        String str3 = this.unavailabilityReason;
        int i3 = this.slaRangeMin;
        int i4 = this.slaRangeMax;
        String str4 = this.slaMessage;
        h0 h0Var = this.o2r;
        StringBuilder sbR = androidx.activity.a.r(i2, "MroSlaOption(type=", str, ", sla=", ", strategy=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", unavailabilityReason=", str3, ", slaRangeMin=");
        androidx.camera.camera2.internal.l.B(i3, i4, ", slaRangeMax=", ", slaMessage=", sbR);
        sbR.append(str4);
        sbR.append(", o2r=");
        sbR.append(h0Var);
        sbR.append(")");
        return sbR.toString();
    }
}
