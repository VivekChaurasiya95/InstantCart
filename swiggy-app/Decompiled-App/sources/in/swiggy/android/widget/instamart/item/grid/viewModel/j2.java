package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74226a;
    public final String b;

    public j2(String str, String str2) {
        this.f74226a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return Intrinsics.e(this.f74226a, j2Var.f74226a) && Intrinsics.e(this.b, j2Var.b);
    }

    public final int hashCode() {
        String str = this.f74226a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SwitchStyleKey(borderColor=", this.f74226a, ", offerPriceColor=", this.b, ")");
    }
}
