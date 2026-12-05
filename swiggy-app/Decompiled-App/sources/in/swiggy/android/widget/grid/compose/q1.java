package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71728a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71730d;

    public q1(int i2, int i3, boolean z, boolean z2) {
        this.f71728a = z;
        this.b = z2;
        this.f71729c = i2;
        this.f71730d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f71728a == q1Var.f71728a && this.b == q1Var.b && this.f71729c == q1Var.f71729c && this.f71730d == q1Var.f71730d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f71730d) + androidx.camera.camera2.internal.l.b(this.f71729c, defpackage.w.c(Boolean.hashCode(this.f71728a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f71729c, this.f71730d, ", autoScrollResetDuration=", ")", com.swiggy.assure.v1.x0.q("ScrollConfig(isCircular=", ", autoScroll=", ", autoScrollDuration=", this.f71728a, this.b));
    }
}
