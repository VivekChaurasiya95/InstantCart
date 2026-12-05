package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72270a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72273e;

    public x(String str, String str2, String str3, boolean z, String str4) {
        this.f72270a = str;
        this.b = str2;
        this.f72271c = z;
        this.f72272d = str3;
        this.f72273e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f72270a.equals(xVar.f72270a) && Intrinsics.e(this.b, xVar.b) && this.f72271c == xVar.f72271c && Intrinsics.e(this.f72272d, xVar.f72272d) && Intrinsics.e(this.f72273e, xVar.f72273e);
    }

    public final int hashCode() {
        int iHashCode = this.f72270a.hashCode() * 31;
        String str = this.b;
        int iC = defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f72271c);
        String str2 = this.f72272d;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72273e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstToingBoldV2PricingUi(price=", this.f72270a, ", struckThroughPrice=", this.b, ", isDealRush=");
        androidx.compose.ui.unit.a.B(sbW, this.f72271c, ", offerHeader=", this.f72272d, ", offerSubHeader=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f72273e, ")");
    }
}
