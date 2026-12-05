package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57331a;

    public m2(int i2) {
        this.f57331a = i2;
    }

    public final int a() {
        return this.f57331a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m2) && this.f57331a == ((m2) obj).f57331a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57331a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f57331a, "PlaySound(sound=", ")");
    }
}
