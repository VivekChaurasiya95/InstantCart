package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/j0;", "", "", "lifetimeMaxCount", "I", "getLifetimeMaxCount", "()I", "counterResetInDays", "getCounterResetInDays", "counterMaxCount", "getCounterMaxCount", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j0 {

    @SerializedName("lifetimeMaxCount")
    private final int lifetimeMaxCount = 0;

    @SerializedName("counterResetInDays")
    private final int counterResetInDays = 0;

    @SerializedName("counterMaxCount")
    private final int counterMaxCount = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.lifetimeMaxCount == j0Var.lifetimeMaxCount && this.counterResetInDays == j0Var.counterResetInDays && this.counterMaxCount == j0Var.counterMaxCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.counterMaxCount) + androidx.camera.camera2.internal.l.b(this.counterResetInDays, Integer.hashCode(this.lifetimeMaxCount) * 31, 31);
    }

    public final String toString() {
        int i2 = this.lifetimeMaxCount;
        int i3 = this.counterResetInDays;
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("MroTabsFrequencyCapping(lifetimeMaxCount=", ", counterResetInDays=", i2, i3, ", counterMaxCount="), this.counterMaxCount, ")");
    }
}
