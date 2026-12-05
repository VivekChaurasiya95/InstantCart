package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f83554a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83557e;

    public i0(float f2, boolean z, int i2, String str, String str2) {
        this.f83554a = f2;
        this.b = z;
        this.f83555c = i2;
        this.f83556d = str;
        this.f83557e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Float.compare(this.f83554a, i0Var.f83554a) == 0 && this.b == i0Var.b && this.f83555c == i0Var.f83555c && this.f83556d.equals(i0Var.f83556d) && Intrinsics.e(this.f83557e, i0Var.f83557e);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f83555c, defpackage.w.c(Float.hashCode(this.f83554a) * 31, 31, this.b), 31), 31, this.f83556d);
        String str = this.f83557e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressNudge(progressPercentage=");
        sb.append(this.f83554a);
        sb.append(", expanded=");
        sb.append(this.b);
        sb.append(", timeout=");
        androidx.compose.ui.unit.a.x(sb, this.f83555c, ", nudgeText=", this.f83556d, ", nudgeTextColor=");
        return androidx.camera.camera2.internal.l.v(sb, this.f83557e, ")");
    }
}
