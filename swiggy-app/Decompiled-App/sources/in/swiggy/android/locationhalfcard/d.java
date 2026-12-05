package in.swiggy.android.locationhalfcard;

import in.swiggy.android.mndutils.enums.LocationHalfCardAction;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationHalfCardAction f55496a;

    public d(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
        this.f55496a = locationHalfCardAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f55496a == ((d) obj).f55496a;
    }

    public final int hashCode() {
        return this.f55496a.hashCode();
    }

    public final String toString() {
        return "DismissedByUserAction(locationHalfCardAction=" + this.f55496a + ")";
    }
}
