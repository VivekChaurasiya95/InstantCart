package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class y1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35926a;
    public final boolean b;

    public y1(boolean z, boolean z2) {
        this.f35926a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f35926a == y1Var.f35926a && this.b == y1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f35926a) * 31);
    }

    public final String toString() {
        return "SetSystemBarsDark(isStatusBarDark=" + this.f35926a + ", isNavigationBarDark=" + this.b + ")";
    }
}
