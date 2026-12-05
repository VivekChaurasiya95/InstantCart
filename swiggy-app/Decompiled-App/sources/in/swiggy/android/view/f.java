package in.swiggy.android.view;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68207a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68210e;

    public f(int i2, int i3, int i4, int i5, int i6) {
        this.f68207a = i2;
        this.b = i3;
        this.f68208c = i4;
        this.f68209d = i5;
        this.f68210e = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f68207a == fVar.f68207a && this.b == fVar.b && this.f68208c == fVar.f68208c && this.f68209d == fVar.f68209d && this.f68210e == fVar.f68210e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68210e) + androidx.camera.camera2.internal.l.b(this.f68209d, androidx.camera.camera2.internal.l.b(this.f68208c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f68207a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ChildPlacement(index=", ", logicalStart=", this.f68207a, this.b, ", lineBaseTop=");
        androidx.camera.camera2.internal.l.B(this.f68208c, this.f68209d, ", startMargin=", ", endMargin=", sbU);
        return androidx.camera.camera2.internal.l.r(sbU, this.f68210e, ")");
    }
}
