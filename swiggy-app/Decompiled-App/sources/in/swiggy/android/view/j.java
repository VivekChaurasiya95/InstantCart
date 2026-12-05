package in.swiggy.android.view;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f68269a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68270c;

    public j(boolean z, int i2, int i3) {
        this.f68269a = z;
        this.b = i2;
        this.f68270c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f68269a == jVar.f68269a && this.b == jVar.b && this.f68270c == jVar.f68270c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f68270c) + androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f68269a) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.ads.a.i("OrientationState(isPortrait=", ", containerWidth=", this.b, ", containerHeight=", this.f68269a), this.f68270c, ")");
    }
}
