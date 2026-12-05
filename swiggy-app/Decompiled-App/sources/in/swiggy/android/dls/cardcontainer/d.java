package in.swiggy.android.dls.cardcontainer;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f44047k;

    public d(int i2) {
        this.f44047k = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f44047k == ((d) obj).f44047k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44047k);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f44047k, "Custom(radius=", ")");
    }
}
