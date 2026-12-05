package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class u2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57397a;

    public u2(int i2) {
        this.f57397a = i2;
    }

    public final int a() {
        return this.f57397a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u2) && this.f57397a == ((u2) obj).f57397a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57397a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f57397a, "SetNavigationBarColor(statusBarColor=", ")");
    }
}
