package in.swiggy.android.mvvm.home;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57566a;

    public e(int i2) {
        this.f57566a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f57566a == ((e) obj).f57566a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57566a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f57566a, "ChangeNavigationBarColor(color=", ")");
    }
}
