package in.swiggy.android.feature.collection.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48122a;

    public s(int i2) {
        this.f48122a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f48122a == ((s) obj).f48122a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48122a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f48122a, "SetNavigationBarColor(statusBarColor=", ")");
    }
}
