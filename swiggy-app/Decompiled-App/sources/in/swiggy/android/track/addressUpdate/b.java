package in.swiggy.android.track.addressUpdate;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationHalfCardAction f66177a;

    public b(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
        this.f66177a = locationHalfCardAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f66177a == ((b) obj).f66177a;
    }

    public final int hashCode() {
        return this.f66177a.hashCode();
    }

    public final String toString() {
        return "DismissedByUserAction(locationHalfCardAction=" + this.f66177a + ")";
    }
}
