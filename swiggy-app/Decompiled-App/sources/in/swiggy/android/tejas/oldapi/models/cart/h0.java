package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/h0;", "", "", "point", "I", "getPoint", "()I", "min", "getMin", "max", "getMax", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h0 {

    @SerializedName("point")
    private final int point = 0;

    @SerializedName("min")
    private final int min = 0;

    @SerializedName("max")
    private final int max = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.point == h0Var.point && this.min == h0Var.min && this.max == h0Var.max;
    }

    public final int hashCode() {
        return Integer.hashCode(this.max) + androidx.camera.camera2.internal.l.b(this.min, Integer.hashCode(this.point) * 31, 31);
    }

    public final String toString() {
        int i2 = this.point;
        int i3 = this.min;
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("MroSlaO2r(point=", ", min=", i2, i3, ", max="), this.max, ")");
    }
}
