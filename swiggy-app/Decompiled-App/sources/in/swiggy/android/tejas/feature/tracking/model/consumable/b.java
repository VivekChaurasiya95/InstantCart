package in.swiggy.android.tejas.feature.tracking.model.consumable;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.tejas.feature.timeline.model.Callout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final Callout callout;

    @NotNull
    private final LatLng position;

    public b(LatLng latLng, Callout callout) {
        this.position = latLng;
        this.callout = callout;
    }

    public final Callout a() {
        return this.callout;
    }

    public final LatLng b() {
        return this.position;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.position, bVar.position) && Intrinsics.e(this.callout, bVar.callout);
    }

    public final int hashCode() {
        int iHashCode = this.position.hashCode() * 31;
        Callout callout = this.callout;
        return iHashCode + (callout == null ? 0 : callout.hashCode());
    }

    public final String toString() {
        return "IntermediateMarkerData(position=" + this.position + ", callout=" + this.callout + ")";
    }
}
