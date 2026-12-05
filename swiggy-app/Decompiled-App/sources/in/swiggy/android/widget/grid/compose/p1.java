package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71713a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f71716e;

    public p1(int i2, int i3, String str, String str2, h0 h0Var) {
        this.f71713a = i2;
        this.b = i3;
        this.f71714c = str;
        this.f71715d = str2;
        this.f71716e = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f71713a == p1Var.f71713a && this.b == p1Var.b && Intrinsics.e(this.f71714c, p1Var.f71714c) && Intrinsics.e(this.f71715d, p1Var.f71715d) && this.f71716e.equals(p1Var.f71716e);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f71713a) * 31, 31);
        String str = this.f71714c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f71715d;
        return this.f71716e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("ScrollBarConfig(widthDp=", ", heightDp=", this.f71713a, this.b, ", thumbColorHex=");
        androidx.compose.ui.unit.a.z(sbU, this.f71714c, ", trackColorHex=", this.f71715d, ", padding=");
        sbU.append(this.f71716e);
        sbU.append(")");
        return sbU.toString();
    }
}
