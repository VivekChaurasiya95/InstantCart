package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.MapSourceDestinationPolylineType;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapSourceDestinationPolylineType f66851a;

    public a1(MapSourceDestinationPolylineType mapSourceDestinationPolylineType) {
        mapSourceDestinationPolylineType.getClass();
        this.f66851a = mapSourceDestinationPolylineType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && this.f66851a == ((a1) obj).f66851a;
    }

    public final int hashCode() {
        return this.f66851a.hashCode();
    }

    public final String toString() {
        return "ShowCurveArcPolyline(mapSourceDestinationPolylineType=" + this.f66851a + ")";
    }
}
