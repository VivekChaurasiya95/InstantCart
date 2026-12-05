package in.swiggy.android.tejas.oldapi.models.track;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/track/a;", "", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "orderType", "getOrderType", "", "showRateApp", "Z", "getShowRateApp", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("orderType")
    @NotNull
    private final String orderType;

    @SerializedName("showRateApp")
    private final boolean showRateApp;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.orderType, aVar.orderType) && this.showRateApp == aVar.showRateApp;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.showRateApp) + w.b(this.orderId.hashCode() * 31, 31, this.orderType);
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.orderType;
        return w.q(w.w("PostableTrackCardsV2(orderId=", str, ", orderType=", str2, ", showRateApp="), this.showRateApp, ")");
    }
}
