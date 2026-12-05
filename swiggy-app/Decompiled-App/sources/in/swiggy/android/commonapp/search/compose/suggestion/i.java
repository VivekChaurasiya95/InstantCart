package in.swiggy.android.commonapp.search.compose.suggestion;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31779a;

    public i(int i2) {
        this.f31779a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f31779a == ((i) obj).f31779a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31779a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f31779a, "Tap(index=", ")");
    }
}
