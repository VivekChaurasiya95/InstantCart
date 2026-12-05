package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackMapHeight f66911a;

    public z(TrackMapHeight trackMapHeight) {
        trackMapHeight.getClass();
        this.f66911a = trackMapHeight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && this.f66911a == ((z) obj).f66911a;
    }

    public final int hashCode() {
        return this.f66911a.hashCode();
    }

    public final String toString() {
        return "SetBottomsheetMinHeightAndRemoveHalfExpandedState(trackMapHeight=" + this.f66911a + ")";
    }
}
