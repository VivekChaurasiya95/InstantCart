package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/q;", "", "", "refundIntiated", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setRefundIntiated", "(Ljava/lang/String;)V", "refundProcessed", "b", "setRefundProcessed", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class q {

    @SerializedName("refund_initiated")
    private String refundIntiated = null;

    @SerializedName("refund_processed")
    private String refundProcessed = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRefundIntiated() {
        return this.refundIntiated;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRefundProcessed() {
        return this.refundProcessed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.refundIntiated, qVar.refundIntiated) && Intrinsics.e(this.refundProcessed, qVar.refundProcessed);
    }

    public final int hashCode() {
        String str = this.refundIntiated;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refundProcessed;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DashRefundDetails(refundIntiated=", this.refundIntiated, ", refundProcessed=", this.refundProcessed, ")");
    }
}
