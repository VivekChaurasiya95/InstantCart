package in.swiggy.android.dls.cardcontainer;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44053a;

    public g(int i2) {
        this.f44053a = i2;
    }

    public final int a() {
        return this.f44053a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f44053a == ((g) obj).f44053a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44053a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f44053a, "Custom(customElevation=", ")");
    }
}
