package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackMapHeight f66902a;

    public u0(TrackMapHeight trackMapHeight) {
        trackMapHeight.getClass();
        this.f66902a = trackMapHeight;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && this.f66902a == ((u0) obj).f66902a;
    }

    public final int hashCode() {
        return this.f66902a.hashCode();
    }

    public final String toString() {
        return "UpdateImmersiveAdsFabMarginWithAnimation(trackMapHeight=" + this.f66902a + ")";
    }
}
