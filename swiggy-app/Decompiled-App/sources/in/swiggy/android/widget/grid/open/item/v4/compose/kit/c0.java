package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72631a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f72632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72633d;

    public c0(float f2, int i2, int i3, int i4) {
        this.f72631a = i2;
        this.b = i3;
        this.f72632c = f2;
        this.f72633d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f72631a == c0Var.f72631a && this.b == c0Var.b && Float.compare(this.f72632c, c0Var.f72632c) == 0 && this.f72633d == c0Var.f72633d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f72633d) + a1.c(this.f72632c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f72631a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("OpenItemV4VideoFrame(width=", ", height=", this.f72631a, this.b, ", pixelWidthHeightRatio=");
        sbU.append(this.f72632c);
        sbU.append(", unappliedRotationDegrees=");
        sbU.append(this.f72633d);
        sbU.append(")");
        return sbU.toString();
    }
}
