package in.swiggy.android.tejas.feature.order.refund.api;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/api/a;", "", "", "compositeRefundId", "Ljava/lang/String;", "getCompositeRefundId", "()Ljava/lang/String;", "refundId", "getRefundId", "tenant", "getTenant", "userInput", "getUserInput", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("composite_refund_id")
    @NotNull
    private final String compositeRefundId;

    @SerializedName("refund_id")
    @NotNull
    private final String refundId;

    @SerializedName("tenant")
    @NotNull
    private final String tenant;

    @SerializedName("user_input")
    @NotNull
    private final String userInput;

    public a(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.compositeRefundId = str;
        this.refundId = str2;
        this.tenant = str3;
        this.userInput = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.compositeRefundId, aVar.compositeRefundId) && Intrinsics.e(this.refundId, aVar.refundId) && Intrinsics.e(this.tenant, aVar.tenant) && Intrinsics.e(this.userInput, aVar.userInput);
    }

    public final int hashCode() {
        return this.userInput.hashCode() + w.b(w.b(this.compositeRefundId.hashCode() * 31, 31, this.refundId), 31, this.tenant);
    }

    public final String toString() {
        String str = this.compositeRefundId;
        String str2 = this.refundId;
        return l.w(w.w("FeedbackRequest(compositeRefundId=", str, ", refundId=", str2, ", tenant="), this.tenant, ", userInput=", this.userInput, ")");
    }
}
