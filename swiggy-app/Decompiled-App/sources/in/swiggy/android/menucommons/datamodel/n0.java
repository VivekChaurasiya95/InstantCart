package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56083a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56084c;

    public n0(boolean z, int i2, int i3) {
        this.f56083a = z;
        this.b = i2;
        this.f56084c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f56083a == n0Var.f56083a && this.b == n0Var.b && this.f56084c == n0Var.f56084c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56084c) + androidx.camera.camera2.internal.l.b(this.b, defpackage.w.c(1215356747, 31, this.f56083a), 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.ads.a.i("SetBrandPagesLayoutConfig(tag=MenuFragmentViewModel, isBrandPageAvailable=", ", completeMenuHeaderHeight=", this.b, ", menuHeaderCardHeight=", this.f56083a), this.f56084c, ")");
    }
}
