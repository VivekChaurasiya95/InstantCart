package in.swiggy.android.tejas.feature.launch.model.network;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/e;", "", "Lin/swiggy/android/tejas/feature/launch/model/network/c;", "lastCompletedOrder", "Lin/swiggy/android/tejas/feature/launch/model/network/c;", "a", "()Lin/swiggy/android/tejas/feature/launch/model/network/c;", "setLastCompletedOrder", "(Lin/swiggy/android/tejas/feature/launch/model/network/c;)V", "", "Lin/swiggy/android/tejas/feature/launch/model/consumable/a;", "lastCompletedOrderV2", "Ljava/util/List;", "b", "()Ljava/util/List;", "setLastCompletedOrderV2", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("last_completed_order")
    private c lastCompletedOrder;

    @SerializedName("last_completed_orders_v2")
    @NotNull
    private List<in.swiggy.android.tejas.feature.launch.model.consumable.a> lastCompletedOrderV2;

    public e() {
        this(null, new ArrayList());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getLastCompletedOrder() {
        return this.lastCompletedOrder;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getLastCompletedOrderV2() {
        return this.lastCompletedOrderV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.lastCompletedOrder, eVar.lastCompletedOrder) && Intrinsics.e(this.lastCompletedOrderV2, eVar.lastCompletedOrderV2);
    }

    public final int hashCode() {
        c cVar = this.lastCompletedOrder;
        return this.lastCompletedOrderV2.hashCode() + ((cVar == null ? 0 : cVar.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchResponse(lastCompletedOrder=" + this.lastCompletedOrder + ", lastCompletedOrderV2=" + this.lastCompletedOrderV2 + ")";
    }

    public e(c cVar, ArrayList arrayList) {
        this.lastCompletedOrder = cVar;
        this.lastCompletedOrderV2 = arrayList;
    }
}
