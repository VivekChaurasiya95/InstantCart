package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/e0;", "", "Lin/swiggy/android/tejas/oldapi/models/cart/j0;", "tabsFrequencyCapping", "Lin/swiggy/android/tejas/oldapi/models/cart/j0;", "getTabsFrequencyCapping", "()Lin/swiggy/android/tejas/oldapi/models/cart/j0;", "", "maxDeliveryCapping", "I", "getMaxDeliveryCapping", "()I", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e0 {

    @SerializedName("tabsFrequencyCapping")
    private final j0 tabsFrequencyCapping = null;

    @SerializedName("maxDeliveryCapping")
    private final int maxDeliveryCapping = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.tabsFrequencyCapping, e0Var.tabsFrequencyCapping) && this.maxDeliveryCapping == e0Var.maxDeliveryCapping;
    }

    public final int hashCode() {
        j0 j0Var = this.tabsFrequencyCapping;
        return Integer.hashCode(this.maxDeliveryCapping) + ((j0Var == null ? 0 : j0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "MroConfigurationData(tabsFrequencyCapping=" + this.tabsFrequencyCapping + ", maxDeliveryCapping=" + this.maxDeliveryCapping + ")";
    }
}
