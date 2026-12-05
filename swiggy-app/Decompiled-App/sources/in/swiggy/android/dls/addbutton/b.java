package in.swiggy.android.dls.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43940a;

    public b(int i2) {
        this.f43940a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f43940a == ((b) obj).f43940a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f43940a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f43940a, "AddButtonLocalLottie(rawResId=", ")");
    }
}
