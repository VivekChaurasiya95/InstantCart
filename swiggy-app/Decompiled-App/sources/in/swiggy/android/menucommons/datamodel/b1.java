package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56045a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56046c;

    public b1(float f2, float f3, boolean z) {
        this.f56045a = f2;
        this.b = f3;
        this.f56046c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Float.compare(this.f56045a, b1Var.f56045a) == 0 && Float.compare(this.b, b1Var.b) == 0 && this.f56046c == b1Var.f56046c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56046c) + androidx.appcompat.widget.a1.c(this.b, androidx.appcompat.widget.a1.c(this.f56045a, 1215356747, 31), 31);
    }

    public final String toString() {
        return defpackage.w.q(defpackage.w.t("UpdateBrandPagesTouchPointListeners(tag=MenuFragmentViewModel, xValue=", this.f56045a, ", yValue=", this.b, ", isTouchUp="), this.f56046c, ")");
    }
}
