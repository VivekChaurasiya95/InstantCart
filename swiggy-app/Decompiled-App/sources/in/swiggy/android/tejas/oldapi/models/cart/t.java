package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/t;", "", "", "limitReachedMessage", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "limitExceededMessage", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class t {

    @SerializedName("limit_reached_message")
    private final String limitReachedMessage = null;

    @SerializedName("limit_exceeded_message")
    private final String limitExceededMessage = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLimitExceededMessage() {
        return this.limitExceededMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLimitReachedMessage() {
        return this.limitReachedMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.limitReachedMessage, tVar.limitReachedMessage) && Intrinsics.e(this.limitExceededMessage, tVar.limitExceededMessage);
    }

    public final int hashCode() {
        String str = this.limitReachedMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.limitExceededMessage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DealsMessageInfo(limitReachedMessage=", this.limitReachedMessage, ", limitExceededMessage=", this.limitExceededMessage, ")");
    }
}
