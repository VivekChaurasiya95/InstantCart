package in.swiggy.android.tejas.feature.order.legacy.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/b;", "", "", "reorderNotAllowed", "Ljava/lang/Boolean;", "getReorderNotAllowed", "()Ljava/lang/Boolean;", "setReorderNotAllowed", "(Ljava/lang/Boolean;)V", "helpDisabled", "getHelpDisabled", "setHelpDisabled", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(alternate = {"helpDisabled"}, value = "help_disabled")
    private Boolean helpDisabled;

    @SerializedName(alternate = {"reorderNotAllowed"}, value = "reorder_not_allowed")
    private Boolean reorderNotAllowed;

    public b() {
        Boolean bool = Boolean.FALSE;
        this.reorderNotAllowed = bool;
        this.helpDisabled = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.reorderNotAllowed, bVar.reorderNotAllowed) && Intrinsics.e(this.helpDisabled, bVar.helpDisabled);
    }

    public final int hashCode() {
        Boolean bool = this.reorderNotAllowed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.helpDisabled;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "OrderConfiguration(reorderNotAllowed=" + this.reorderNotAllowed + ", helpDisabled=" + this.helpDisabled + ")";
    }
}
