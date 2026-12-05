package in.swiggy.android.widget.restaurant.collection.header.compose.kit;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77176a;

    public d(int i2) {
        this.f77176a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f77176a == ((d) obj).f77176a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f77176a);
    }

    public final String toString() {
        return l.j(this.f77176a, "V2(topPaddingPx=", ")");
    }
}
