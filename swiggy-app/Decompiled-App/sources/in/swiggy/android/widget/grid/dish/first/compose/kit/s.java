package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72259a;
    public final GridDishFirstMenuTagLocalAsset b;

    public s(String str, GridDishFirstMenuTagLocalAsset gridDishFirstMenuTagLocalAsset, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        gridDishFirstMenuTagLocalAsset = (i2 & 2) != 0 ? null : gridDishFirstMenuTagLocalAsset;
        this.f72259a = str;
        this.b = gridDishFirstMenuTagLocalAsset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f72259a, sVar.f72259a) && this.b == sVar.b;
    }

    public final int hashCode() {
        String str = this.f72259a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GridDishFirstMenuTagLocalAsset gridDishFirstMenuTagLocalAsset = this.b;
        return iHashCode + (gridDishFirstMenuTagLocalAsset != null ? gridDishFirstMenuTagLocalAsset.hashCode() : 0);
    }

    public final String toString() {
        return "GridDishFirstMenuTagUi(assetId=" + this.f72259a + ", localAsset=" + this.b + ")";
    }
}
