package in.swiggy.dls.componentkit.restaurantcard.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends in.swiggy.android.dovoucher.di.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81796c;

    public n(int i2) {
        this.f81796c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f81796c == ((n) obj).f81796c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81796c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f81796c, "LocalAsset(resourceId=", ")");
    }
}
