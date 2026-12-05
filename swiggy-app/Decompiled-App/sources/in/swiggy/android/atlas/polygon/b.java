package in.swiggy.android.atlas.polygon;

import android.graphics.Bitmap;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30483a;
    public final LatLngBounds b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap f30484c;

    public b(ArrayList arrayList, LatLngBounds latLngBounds, Bitmap bitmap) {
        bitmap.getClass();
        this.f30483a = arrayList;
        this.b = latLngBounds;
        this.f30484c = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f30483a.equals(bVar.f30483a) && this.b.equals(bVar.b) && Intrinsics.e(this.f30484c, bVar.f30484c);
    }

    public final int hashCode() {
        return this.f30484c.hashCode() + ((this.b.hashCode() + (this.f30483a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PolygonData(pointsList=" + this.f30483a + ", bounds=" + this.b + ", markerBitmap=" + this.f30484c + ")";
    }
}
