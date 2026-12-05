package in.swiggy.android.reels.model;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62473a;

    public h(int i2) {
        this.f62473a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f62473a == ((h) obj).f62473a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f62473a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f62473a, "SeekTo(progress=", ")");
    }
}
