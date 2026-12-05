package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackDisplayState f66900a;
    public final boolean b;

    public t0(TrackDisplayState trackDisplayState, boolean z) {
        trackDisplayState.getClass();
        this.f66900a = trackDisplayState;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f66900a == t0Var.f66900a && this.b == t0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f66900a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateImmersiveAds(newState=" + this.f66900a + ", playSwitchAnimation=" + this.b + ")";
    }
}
