package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57245a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f57247d;

    public d0(int i2, int i3, boolean z, boolean z2) {
        this.f57245a = i2;
        this.b = i3;
        this.f57246c = z;
        this.f57247d = z2;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.f57247d;
    }

    public final int c() {
        return this.f57245a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f57245a == d0Var.f57245a && this.b == d0Var.b && this.f57246c == d0Var.f57246c && this.f57247d == d0Var.f57247d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57247d) + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f57245a) * 31, 31), 31, this.f57246c);
    }

    public final String toString() {
        return com.appsflyer.internal.k.k(defpackage.w.u("HandleHomePageRevampStaticLayoutTranslationY(translationY=", ", searchTopSpacing=", this.f57245a, this.b, ", isVerticalBlPathwaysVisible="), this.f57246c, ", shouldUseVerticalBlPathwaysTheme=", this.f57247d, ")");
    }
}
