package in.swiggy.dls.componentkit.menuitem;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81087a;

    public j0(int i2) {
        this.f81087a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && this.f81087a == ((j0) obj).f81087a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81087a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f81087a, "VegIconViewConfig(vegIconSize=", ")");
    }
}
