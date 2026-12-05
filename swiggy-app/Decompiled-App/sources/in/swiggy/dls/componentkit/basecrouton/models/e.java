package in.swiggy.dls.componentkit.basecrouton.models;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends in.swiggy.android.discovery.viewmodels.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80015c;

    public e(int i2) {
        this.f80015c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f80015c == ((e) obj).f80015c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80015c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f80015c, "Custom(heightDimen=", ")");
    }
}
