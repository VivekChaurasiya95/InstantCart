package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72163a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72166e;

    public g0(String str, String str2, String str3, boolean z, String str4) {
        this.f72163a = str;
        this.b = str2;
        this.f72164c = z;
        this.f72165d = str3;
        this.f72166e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f72163a.equals(g0Var.f72163a) && Intrinsics.e(this.b, g0Var.b) && this.f72164c == g0Var.f72164c && Intrinsics.e(this.f72165d, g0Var.f72165d) && Intrinsics.e(this.f72166e, g0Var.f72166e);
    }

    public final int hashCode() {
        int iHashCode = this.f72163a.hashCode() * 31;
        String str = this.b;
        int iC = defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f72164c);
        String str2 = this.f72165d;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72166e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstToingV2PricingUi(price=", this.f72163a, ", struckThroughPrice=", this.b, ", isDealRush=");
        androidx.compose.ui.unit.a.B(sbW, this.f72164c, ", offerHeader=", this.f72165d, ", offerSubHeader=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f72166e, ")");
    }
}
