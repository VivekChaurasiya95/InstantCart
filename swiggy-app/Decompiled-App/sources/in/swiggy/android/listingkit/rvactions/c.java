package in.swiggy.android.listingkit.rvactions;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f55457a;

    public c(float f2) {
        this.f55457a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f55457a, ((c) obj).f55457a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f55457a);
    }

    public final String toString() {
        return a1.j("SetFeedbackAnchor(xCoordinate=", this.f55457a, ")");
    }
}
