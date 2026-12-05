package in.swiggy.android.locationhalfcard;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55499a;

    public g(int i2) {
        this.f55499a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f55499a == ((g) obj).f55499a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55499a);
    }

    public final String toString() {
        return l.j(this.f55499a, "ShowToast(message=", ")");
    }
}
