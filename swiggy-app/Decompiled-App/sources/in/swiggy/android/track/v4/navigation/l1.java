package in.swiggy.android.track.v4.navigation;

import in.swiggy.android.track.v4.repository.TrackOrderType;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackOrderType f66886a;

    public l1(TrackOrderType trackOrderType) {
        this.f66886a = trackOrderType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l1) && this.f66886a == ((l1) obj).f66886a;
    }

    public final int hashCode() {
        return this.f66886a.hashCode();
    }

    public final String toString() {
        return "ShowSettingsDialog(trackOrderType=" + this.f66886a + ")";
    }
}
