package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77847a;
    public final RigRestaurantCardCarouselChangeSource b;

    public y(int i2, RigRestaurantCardCarouselChangeSource rigRestaurantCardCarouselChangeSource) {
        rigRestaurantCardCarouselChangeSource.getClass();
        this.f77847a = i2;
        this.b = rigRestaurantCardCarouselChangeSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f77847a == yVar.f77847a && this.b == yVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f77847a) * 31);
    }

    public final String toString() {
        return "RigRestaurantCardCarouselPageChanged(index=" + this.f77847a + ", source=" + this.b + ")";
    }
}
