package in.swiggy.android.atlas.tower;

import com.google.android.gms.maps.model.LatLng;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30491a;
    public final LatLng b;

    public b(LatLng latLng, String str) {
        str.getClass();
        this.f30491a = str;
        this.b = latLng;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f30491a, bVar.f30491a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f30491a.hashCode() * 31);
    }

    public final String toString() {
        return "TowerData(id=" + this.f30491a + ", latlng=" + this.b + ")";
    }
}
