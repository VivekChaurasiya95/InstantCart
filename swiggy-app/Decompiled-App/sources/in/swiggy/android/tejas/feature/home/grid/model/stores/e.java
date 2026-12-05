package in.swiggy.android.tejas.feature.home.grid.model.stores;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final boolean isOrderable;
    private final f serviceabilityInfo;

    @NotNull
    private final String storeId;

    public e(String str, boolean z, f fVar) {
        str.getClass();
        this.storeId = str;
        this.isOrderable = z;
        this.serviceabilityInfo = fVar;
    }

    public final f a() {
        return this.serviceabilityInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.storeId, eVar.storeId) && this.isOrderable == eVar.isOrderable && Intrinsics.e(this.serviceabilityInfo, eVar.serviceabilityInfo);
    }

    public final int hashCode() {
        int iC = w.c(this.storeId.hashCode() * 31, 31, this.isOrderable);
        f fVar = this.serviceabilityInfo;
        return iC + (fVar == null ? 0 : fVar.hashCode());
    }

    public final String toString() {
        String str = this.storeId;
        boolean z = this.isOrderable;
        f fVar = this.serviceabilityInfo;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("StoreOrderability(storeId=", str, ", isOrderable=", z, ", serviceabilityInfo=");
        sbR.append(fVar);
        sbR.append(")");
        return sbR.toString();
    }
}
