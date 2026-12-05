package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/j;", "", "Lin/swiggy/android/tejas/feature/order/gifting/n;", "tickScreenComms", "Lin/swiggy/android/tejas/feature/order/gifting/n;", "getTickScreenComms", "()Lin/swiggy/android/tejas/feature/order/gifting/n;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("tick_screen_comms")
    private final n tickScreenComms = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.tickScreenComms, ((j) obj).tickScreenComms);
    }

    public final int hashCode() {
        n nVar = this.tickScreenComms;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    public final String toString() {
        return "PresentationDetails(tickScreenComms=" + this.tickScreenComms + ")";
    }
}
