package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72130a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72133e;

    public b0(String str, String str2, String str3, boolean z, String str4) {
        this.f72130a = str;
        this.b = str2;
        this.f72131c = z;
        this.f72132d = str3;
        this.f72133e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f72130a.equals(b0Var.f72130a) && Intrinsics.e(this.b, b0Var.b) && this.f72131c == b0Var.f72131c && Intrinsics.e(this.f72132d, b0Var.f72132d) && Intrinsics.e(this.f72133e, b0Var.f72133e);
    }

    public final int hashCode() {
        int iHashCode = this.f72130a.hashCode() * 31;
        String str = this.b;
        int iC = defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f72131c);
        String str2 = this.f72132d;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72133e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstToingPricing(price=", this.f72130a, ", struckThroughPrice=", this.b, ", isDealRush=");
        androidx.compose.ui.unit.a.B(sbW, this.f72131c, ", offerHeader=", this.f72132d, ", offerSubHeader=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f72133e, ")");
    }
}
