package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72685a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f72687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72689f;

    public r(int i2, int i3, boolean z, boolean z2, boolean z3, String str) {
        this.f72685a = i2;
        this.b = i3;
        this.f72686c = z;
        this.f72687d = z2;
        this.f72688e = z3;
        this.f72689f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f72685a == rVar.f72685a && this.b == rVar.b && this.f72686c == rVar.f72686c && this.f72687d == rVar.f72687d && this.f72688e == rVar.f72688e && Intrinsics.e(this.f72689f, rVar.f72689f);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f72685a) * 31, 31), 31, this.f72686c), 31, this.f72687d), 31, this.f72688e);
        String str = this.f72689f;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("OpenItemV4MaxSaverUiModel(price=", ", mov=", this.f72685a, this.b, ", isUnlocked=");
        com.airbnb.lottie.compose.a.A(sbU, this.f72686c, ", isAvailable=", this.f72687d, ", isInstarush=");
        sbU.append(this.f72688e);
        sbU.append(", instarushEndTime=");
        sbU.append(this.f72689f);
        sbU.append(")");
        return sbU.toString();
    }
}
