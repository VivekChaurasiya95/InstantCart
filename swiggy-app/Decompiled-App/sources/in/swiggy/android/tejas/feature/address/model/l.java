package in.swiggy.android.tejas.feature.address.model;

import com.swiggy.locationplatform.centraladdressservice.v1.UpdateType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    private final k address;

    @NotNull
    private final UpdateType updateType;

    public l(k kVar, UpdateType updateType) {
        updateType.getClass();
        this.address = kVar;
        this.updateType = updateType;
    }

    public final k a() {
        return this.address;
    }

    public final UpdateType b() {
        return this.updateType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.address, lVar.address) && Intrinsics.e(this.updateType, lVar.updateType);
    }

    public final int hashCode() {
        return this.updateType.hashCode() + (this.address.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateAddress(address=" + this.address + ", updateType=" + this.updateType + ")";
    }
}
