package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69958a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69960d;

    public s0(int i2, float f2, float f3, int i3) {
        this.f69958a = f2;
        this.b = f3;
        this.f69959c = i2;
        this.f69960d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Float.compare(this.f69958a, s0Var.f69958a) == 0 && Float.compare(this.b, s0Var.b) == 0 && this.f69959c == s0Var.f69959c && this.f69960d == s0Var.f69960d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69960d) + androidx.camera.camera2.internal.l.b(this.f69959c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f69958a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f69959c, this.f69960d, ", height=", ")", defpackage.w.t("SharedViewBounds(positionX=", this.f69958a, ", positionY=", this.b, ", width="));
    }
}
