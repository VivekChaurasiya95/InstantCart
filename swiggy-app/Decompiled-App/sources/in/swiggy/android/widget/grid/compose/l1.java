package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71657a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f71658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridSeparatorStyleUi f71659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f71660e;

    public l1(String str, float f2, h0 h0Var, GridSeparatorStyleUi gridSeparatorStyleUi, boolean z, int i2) {
        gridSeparatorStyleUi = (i2 & 8) != 0 ? GridSeparatorStyleUi.Solid : gridSeparatorStyleUi;
        z = (i2 & 16) != 0 ? false : z;
        gridSeparatorStyleUi.getClass();
        this.f71657a = str;
        this.b = f2;
        this.f71658c = h0Var;
        this.f71659d = gridSeparatorStyleUi;
        this.f71660e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.f71657a, l1Var.f71657a) && Float.compare(this.b, l1Var.b) == 0 && Intrinsics.e(this.f71658c, l1Var.f71658c) && this.f71659d == l1Var.f71659d && this.f71660e == l1Var.f71660e;
    }

    public final int hashCode() {
        String str = this.f71657a;
        return Boolean.hashCode(this.f71660e) + ((this.f71659d.hashCode() + ((this.f71658c.hashCode() + androidx.appcompat.widget.a1.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("GridSeparatorUiModel(colorHex=", this.f71657a, ", heightDp=", this.b, ", padding=");
        sbJ.append(this.f71658c);
        sbJ.append(", style=");
        sbJ.append(this.f71659d);
        sbJ.append(", isDashed=");
        return defpackage.w.q(sbJ, this.f71660e, ")");
    }
}
