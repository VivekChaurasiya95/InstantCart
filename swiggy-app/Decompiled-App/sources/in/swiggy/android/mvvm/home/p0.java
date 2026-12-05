package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57601a;
    public final boolean b;

    public p0(boolean z, boolean z2) {
        this.f57601a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f57601a == p0Var.f57601a && this.b == p0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f57601a) * 31);
    }

    public final String toString() {
        return "ShowBottomBar(show=" + this.f57601a + ", animate=" + this.b + ")";
    }
}
