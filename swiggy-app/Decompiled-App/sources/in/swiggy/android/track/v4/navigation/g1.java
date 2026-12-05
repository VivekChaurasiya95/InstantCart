package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;

/* JADX INFO: loaded from: classes7.dex */
public final class g1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackMapHeight f66868a;

    public g1(TrackMapHeight trackMapHeight) {
        trackMapHeight.getClass();
        this.f66868a = trackMapHeight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && this.f66868a == ((g1) obj).f66868a;
    }

    public final int hashCode() {
        return this.f66868a.hashCode();
    }

    public final String toString() {
        return "UpdateMapHalfCardHeight(trackMapHeight=" + this.f66868a + ")";
    }
}
