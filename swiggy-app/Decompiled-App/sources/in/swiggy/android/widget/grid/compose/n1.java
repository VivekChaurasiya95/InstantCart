package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71685a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71686c;

    public n1(float f2, float f3, float f4) {
        this.f71685a = f2;
        this.b = f3;
        this.f71686c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Float.compare(this.f71685a, n1Var.f71685a) == 0 && Float.compare(this.b, n1Var.b) == 0 && Float.compare(this.f71686c, n1Var.f71686c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f71686c) + androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f71685a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f71686c, ")", defpackage.w.t("GridViewport(screenWidthDp=", this.f71685a, ", screenHeightDp=", this.b, ", fullScreenHeightDp="));
    }
}
