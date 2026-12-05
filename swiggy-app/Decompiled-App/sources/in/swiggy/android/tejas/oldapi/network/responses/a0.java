package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/a0;", "", "", "isUserRefundStatusChanged", "Z", "c", "()Z", "", "refundId", "Ljava/lang/String;", "getRefundId", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a0 {

    @SerializedName("is_user_refund_status_changed")
    private final boolean isUserRefundStatusChanged;

    @SerializedName("refund_id")
    @NotNull
    private final String refundId;

    public a0(boolean z, String str) {
        str.getClass();
        this.isUserRefundStatusChanged = z;
        this.refundId = str;
    }

    public static a0 a(a0 a0Var) {
        String str = a0Var.refundId;
        str.getClass();
        return new a0(false, str);
    }

    public final String b() {
        return defpackage.w.k("refund_id=", this.refundId);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsUserRefundStatusChanged() {
        return this.isUserRefundStatusChanged;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.isUserRefundStatusChanged == a0Var.isUserRefundStatusChanged && Intrinsics.e(this.refundId, a0Var.refundId);
    }

    public final int hashCode() {
        return this.refundId.hashCode() + (Boolean.hashCode(this.isUserRefundStatusChanged) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("RefundsStatusDetails(isUserRefundStatusChanged=", ", refundId=", this.refundId, this.isUserRefundStatusChanged, ")");
    }

    public a0() {
        this(0);
    }

    public /* synthetic */ a0(int i2) {
        this(false, "");
    }
}
