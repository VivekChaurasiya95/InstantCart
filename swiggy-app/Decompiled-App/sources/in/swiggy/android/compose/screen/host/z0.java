package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35958a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35959c;

    public z0(int i2, boolean z, boolean z2) {
        this.f35958a = i2;
        this.b = z;
        this.f35959c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f35958a == z0Var.f35958a && this.b == z0Var.b && this.f35959c == z0Var.f35959c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35959c) + defpackage.w.c(Integer.hashCode(this.f35958a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AipOverlayGeometryUi(heightPx=");
        sb.append(this.f35958a);
        sb.append(", isFullScreen=");
        sb.append(this.b);
        sb.append(", isVisible=");
        return defpackage.w.q(sb, this.f35959c, ")");
    }
}
