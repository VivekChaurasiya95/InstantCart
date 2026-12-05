package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71568a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f71571e;

    public f0(float f2, float f3, String str, String str2, h0 h0Var) {
        this.f71568a = f2;
        this.b = f3;
        this.f71569c = str;
        this.f71570d = str2;
        this.f71571e = h0Var;
    }

    @Override // in.swiggy.android.widget.grid.compose.g0
    public final h0 a() {
        return this.f71571e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Float.compare(this.f71568a, f0Var.f71568a) == 0 && Float.compare(this.b, f0Var.b) == 0 && Intrinsics.e(this.f71569c, f0Var.f71569c) && Intrinsics.e(this.f71570d, f0Var.f71570d) && this.f71571e.equals(f0Var.f71571e);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f71568a) * 31, 31);
        String str = this.f71569c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f71570d;
        return this.f71571e.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = defpackage.w.t("ScrollBar(widthDp=", this.f71568a, ", heightDp=", this.b, ", thumbColorHex=");
        androidx.compose.ui.unit.a.z(sbT, this.f71569c, ", trackColorHex=", this.f71570d, ", padding=");
        sbT.append(this.f71571e);
        sbT.append(")");
        return sbT.toString();
    }
}
