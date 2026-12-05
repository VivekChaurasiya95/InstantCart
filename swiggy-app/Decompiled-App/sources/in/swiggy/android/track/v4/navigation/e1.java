package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackMapHeight f66863a;

    public e1(TrackMapHeight trackMapHeight) {
        trackMapHeight.getClass();
        this.f66863a = trackMapHeight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && this.f66863a == ((e1) obj).f66863a;
    }

    public final int hashCode() {
        return this.f66863a.hashCode();
    }

    public final String toString() {
        return "UpdateMapBottomPaddingWithAnimation(trackMapHeight=" + this.f66863a + ")";
    }
}
